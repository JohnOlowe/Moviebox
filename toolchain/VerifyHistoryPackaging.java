import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

import org.jf.dexlib2.Opcodes;
import org.jf.dexlib2.dexbacked.DexBackedDexFile;
import org.jf.dexlib2.iface.ClassDef;
import org.jf.dexlib2.iface.Method;
import org.jf.dexlib2.iface.instruction.Instruction;
import org.jf.dexlib2.iface.instruction.ReferenceInstruction;
import org.jf.dexlib2.iface.reference.MethodReference;
import org.jf.dexlib2.iface.reference.Reference;

/** Verify actual packaged call sites: recompiling a source file alone does not overlay its native DEX. */
public final class VerifyHistoryPackaging {
    private static void require(boolean condition, String message) {
        if (!condition) throw new IllegalStateException(message);
    }
    private static byte[] bytes(InputStream stream) throws Exception {
        try (InputStream in = stream; ByteArrayOutputStream out = new ByteArrayOutputStream()) {
            byte[] buffer = new byte[16384]; int count;
            while ((count = in.read(buffer)) > 0) out.write(buffer, 0, count);
            return out.toByteArray();
        }
    }
    private static Method method(ClassDef type, String name) {
        require(type != null, "Missing packaged class for " + name);
        for (Method method : type.getMethods()) if (method.getName().equals(name)) return method;
        throw new IllegalStateException("Missing packaged method " + type.getType() + "->" + name);
    }
    private static List<String> calls(Method method) {
        List<String> calls = new ArrayList<String>();
        if (method.getImplementation() == null) return calls;
        for (Instruction instruction : method.getImplementation().getInstructions()) {
            if (instruction instanceof ReferenceInstruction && instruction.getOpcode().name().startsWith("INVOKE_")) {
                Reference reference = ((ReferenceInstruction) instruction).getReference();
                if (reference instanceof MethodReference) {
                    MethodReference call = (MethodReference) reference;
                    calls.add(call.getDefiningClass() + "->" + call.getName());
                }
            }
        }
        return calls;
    }
    private static int named(List<String> calls, String name) {
        for (int i = 0; i < calls.size(); i++) if (calls.get(i).endsWith("->" + name)) return i;
        return -1;
    }
    public static void main(String[] args) throws Exception {
        require(args.length == 2, "Usage: VerifyHistoryPackaging APK history-asset.json");
        Map<String, ClassDef> classes = new HashMap<String, ClassDef>();
        try (ZipFile apk = new ZipFile(args[0])) {
            for (int i = 1; ; i++) {
                ZipEntry dex = apk.getEntry(i == 1 ? "classes.dex" : "classes" + i + ".dex");
                if (dex == null) break;
                DexBackedDexFile file = new DexBackedDexFile(Opcodes.forApi(23), bytes(apk.getInputStream(dex)));
                for (ClassDef type : file.getClasses()) require(classes.put(type.getType(), type) == null,
                        "Duplicate packaged definition " + type.getType());
            }
            ClassDef splash = classes.get("Lcom/transsion/subroom/activity/SplashActivity;");
            List<String> create = calls(method(splash, "onCreate"));
            int preload = create.indexOf("Lhx/DownloadHistoryManager;->loadLocalHistoryAsync");
            require(preload >= 0, "Local preload hook is missing from the packaged splash entry");
            require(preload < create.indexOf("Lhx/AppPatch;->install"), "Local preload must precede network patch initialization");
            List<String> navigation = calls(method(splash, "e0"));
            int gate = navigation.indexOf("Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet");
            require(gate >= 0 && gate < named(navigation, "startActivity"), "Packaged navigation is not guarded before startActivity");
            require(calls(method(splash, "Z")).contains("Ljava/util/concurrent/atomic/AtomicBoolean;->get"),
                    "Late splash callbacks must check the one-shot guard");
            require(calls(method(splash, "onDestroy")).contains("Landroid/os/Handler;->removeCallbacksAndMessages"),
                    "Splash destruction must remove callbacks");
            for (Method m : splash.getMethods()) {
                require(named(calls(m), "postDelayed") < 0, "Splash still schedules a delayed launch/ad callback");
                require(!calls(m).contains("Ljava/lang/Thread;->sleep"), "Splash still sleeps");
            }
            require(calls(method(classes.get("Lhx/FileNameHelper;"), "init"))
                    .contains("Lhx/DownloadHistoryManager;->ensureInitializedAsync"), "Packaged history initialization is missing");
            List<String> search = calls(method(classes.get("Lhx/HistoryMatcherRequests;"), "search"));
            require(search.contains("Lhx/HistoryNativeSearch;->search"), "Matcher bypasses native search in the APK");
            List<String> nativeSearch = calls(method(classes.get("Lhx/HistoryNativeSearch;"), "search"));
            require(nativeSearch.contains("Lhx/HistoryNativeSearch;->copyWithCalls") && nativeSearch.contains("Lhx/HistoryNativeSearch;->await"),
                    "Native search ownership/continuation bridge missing from the APK");
            require(calls(method(classes.get("Lhx/AppPatch;"), "intercept"))
                    .contains("Lhx/HistoryMatcherRequests;->isMetadata"), "Typed metadata bypass missing from the APK");
            require(!calls(method(classes.get("Lhx/DownloadHistoryPortDialog;"), "showInternal"))
                    .contains("Lhx/DownloadHistoryManager;->ensureLoaded"), "Dialog still blocks on local I/O before showing");
            ClassDef dialog = classes.get("Lhx/DownloadHistoryPortDialog;");
            int completionCallbacks = 0;
            for (CharSequence parameter : method(dialog, "commitCandidateMatch").getParameterTypes()) {
                if (parameter.toString().equals("Ljava/lang/Runnable;")) completionCallbacks++;
            }
            require(completionCallbacks == 1, "Saved-match completion still uses independent refresh/search callbacks");
            boolean advances = false, checksSavedChoice = false;
            for (ClassDef type : classes.values()) {
                if (!type.getType().startsWith("Lhx/DownloadHistoryPortDialog$")) continue;
                for (Method m : type.getMethods()) {
                    List<String> invoked = calls(m);
                    advances |= invoked.contains("Lhx/HistoryMatcherNavigation;->afterVerification");
                    checksSavedChoice |= invoked.contains("Lhx/HistoryMatcherNavigation;->savedSelectionMatches");
                }
            }
            require(advances && checksSavedChoice, "Packaged verification must validate the save and advance its unverified queue");
            String vm = "Lcom/transsnet/downloader/viewmodel/DownloadViewModel;";
            String local = "Lcom/transsnet/downloader/viewmodel/LocalFileViewModel;";
            String bridge = "Lhx/NativeListLoads;";
            for (String[] hook : new String[][]{{vm, "M", "downloaded", "hxLoadDownloaded"},
                    {vm, "P", "downloading", "hxLoadDownloading"}, {local, "j", "localFiles", "hxLoadLocalFiles"}}) {
                List<String> wrapper = calls(method(classes.get(hook[0]), hook[1]));
                require(wrapper.size() == 1 && wrapper.get(0).equals(bridge + "->" + hook[2]),
                        "Native list load bypasses the coalescing bridge: " + hook[1]);
                Method originalLauncher = method(classes.get(hook[0]), hook[3]);
                require(originalLauncher.getReturnType().equals("Lkotlinx/coroutines/t1;")
                        && calls(originalLauncher).contains("Lkotlinx/coroutines/i;->d"), "Native lifecycle launcher/Job was lost");
            }
            boolean completionBound = false;
            for (ClassDef type : classes.values()) if (type.getType().startsWith("Lhx/NativeListLoads$")) {
                for (Method m : type.getMethods()) completionBound |= calls(m).contains("Lkotlinx/coroutines/t1;->invokeOnCompletion");
            }
            require(completionBound, "Native reload ownership is not tied to real Job completion");
            require(calls(method(classes.get("Lhx/DashFile;"), "prefetch"))
                    .contains("Ljava/util/concurrent/Semaphore;->tryAcquire"), "DASH global prefetch bound missing");
            require(calls(method(classes.get("Lhx/DashFile;"), "write"))
                    .contains("Lhx/DashFile;->openRangeStream"), "Socket and direct transfers must share the bounded reader");
            require(calls(method(classes.get("Lhx/AppPatch;"), "intercept"))
                    .contains("Lhx/PlayInfoRequestGuard;->shouldBypass"), "Original recursive play-info protection missing");
            require(Arrays.equals(Files.readAllBytes(Paths.get(args[1])), bytes(apk.getInputStream(apk.getEntry("assets/download_history.json")))),
                    "Packaged history asset differs from source");
            for (String type : classes.keySet()) require(!type.startsWith("Lorg/junit/") && !type.endsWith("MatcherTest;")
                    && !type.endsWith("StartupTest;") && !type.endsWith("NativeSearchTest;") && !type.endsWith("NavigationTest;"), "Test code entered the APK: " + type);
        }
        System.out.println("    ok   packaged history startup, native search, verification auto-advance, native load/prefetch bounds, splash guards and unchanged history asset verified");
    }
}
