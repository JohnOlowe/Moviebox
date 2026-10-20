import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import com.android.tools.smali.dexlib2.Opcode;
import com.android.tools.smali.dexlib2.Opcodes;
import com.android.tools.smali.dexlib2.dexbacked.DexBackedDexFile;
import com.android.tools.smali.dexlib2.iface.ClassDef;
import com.android.tools.smali.dexlib2.iface.Method;
import com.android.tools.smali.dexlib2.iface.MethodImplementation;
import com.android.tools.smali.dexlib2.iface.instruction.Instruction;
import com.android.tools.smali.dexlib2.iface.instruction.ReferenceInstruction;
import com.android.tools.smali.dexlib2.iface.reference.MethodReference;
import com.android.tools.smali.dexlib2.iface.reference.TypeReference;
import com.android.tools.smali.dexlib2.immutable.ImmutableClassDef;
import com.android.tools.smali.dexlib2.immutable.ImmutableDexFile;
import com.android.tools.smali.dexlib2.immutable.ImmutableMethod;
import com.android.tools.smali.dexlib2.immutable.ImmutableMethodImplementation;
import com.android.tools.smali.dexlib2.immutable.instruction.ImmutableInstruction10x;
import com.android.tools.smali.dexlib2.immutable.instruction.ImmutableInstruction11x;
import com.android.tools.smali.dexlib2.immutable.instruction.ImmutableInstruction35c;
import com.android.tools.smali.dexlib2.immutable.reference.ImmutableMethodReference;
import com.android.tools.smali.dexlib2.writer.pool.DexPool;

/** Run AFTER fixed-offset patches. Retain native workers/scopes and capture their real completion Jobs. */
public final class PatchNativeListLoads {
    public static final String JOB = "Lkotlinx/coroutines/t1;";
    public static final String BRIDGE = "Lhx/NativeListLoads;";
    private static final String DOWNLOAD_VM = "Lcom/transsnet/downloader/viewmodel/DownloadViewModel;";
    private static final String LOCAL_VM = "Lcom/transsnet/downloader/viewmodel/LocalFileViewModel;";

    private static void require(boolean condition, String message) {
        if (!condition) throw new IllegalStateException(message);
    }
    public static String bridgeName(Method method) {
        String owner = method.getDefiningClass(), name = method.getName();
        if (owner.equals(DOWNLOAD_VM) && name.equals("M")) return "downloaded";
        if (owner.equals(DOWNLOAD_VM) && name.equals("P")) return "downloading";
        if (owner.equals(LOCAL_VM) && name.equals("j")) return "localFiles";
        return null;
    }
    public static String launcherName(String bridge) {
        return bridge.equals("downloaded") ? "hxLoadDownloaded" : bridge.equals("downloading") ? "hxLoadDownloading" : "hxLoadLocalFiles";
    }

    public static List<Method> wrap(Method method, String bridge) {
        boolean flag = !bridge.equals("downloading");
        require(method.getReturnType().equals("V") && method.getParameterTypes().size() == (flag ? 1 : 0)
                && (!flag || method.getParameterTypes().get(0).toString().equals("Z")), "Unexpected native signature " + method);
        MethodImplementation impl = method.getImplementation();
        require(impl != null && impl.getRegisterCount() == (flag ? 8 : 7) && impl.getTryBlocks().isEmpty(),
                "Unexpected native launcher layout " + method);
        List<Instruction> original = new ArrayList<Instruction>();
        for (Instruction instruction : impl.getInstructions()) original.add(instruction);
        require(original.size() == 11 && original.get(original.size() - 1).getOpcode() == Opcode.RETURN_VOID,
                "Unexpected native launcher instructions " + method);
        Instruction launch = original.get(original.size() - 2);
        require(launch.getOpcode() == Opcode.INVOKE_STATIC_RANGE, "Native launcher no longer returns its coroutine job");
        MethodReference call = (MethodReference) ((ReferenceInstruction) launch).getReference();
        require(call.getDefiningClass().equals("Lkotlinx/coroutines/i;") && call.getName().equals("d")
                && call.getReturnType().equals(JOB), "Unexpected native launch API " + call);
        String worker = method.getDefiningClass().substring(0, method.getDefiningClass().length() - 1)
                + (bridge.equals("downloaded") ? "$getDownloadedList$1;" : bridge.equals("downloading")
                    ? "$getDownloadingList$1;" : "$getOutsideLocalVideoList$1;");
        boolean found = false;
        for (Instruction instruction : original) if (instruction.getOpcode() == Opcode.NEW_INSTANCE) {
            found |= ((TypeReference) ((ReferenceInstruction) instruction).getReference()).getType().equals(worker);
        }
        require(found, "Unexpected native worker for " + method);

        // Preserve the original launch instructions and register layout verbatim. Only its
        // discarded Job becomes the return value, so the bridge can wait for actual completion.
        List<Instruction> body = new ArrayList<Instruction>(original.subList(0, original.size() - 1));
        body.add(new ImmutableInstruction11x(Opcode.MOVE_RESULT_OBJECT, 0));
        body.add(new ImmutableInstruction11x(Opcode.RETURN_OBJECT, 0));
        Method nativeLauncher = new ImmutableMethod(method.getDefiningClass(), launcherName(bridge), method.getParameters(),
                JOB, 0x1011, Collections.emptySet(), method.getHiddenApiRestrictions(),
                new ImmutableMethodImplementation(impl.getRegisterCount(), body, Collections.emptyList(), Collections.emptyList()));

        List<String> parameters = flag ? Arrays.asList("Ljava/lang/Object;", "Z") : Arrays.asList("Ljava/lang/Object;");
        List<Instruction> gate = Arrays.<Instruction>asList(
                new ImmutableInstruction35c(Opcode.INVOKE_STATIC, flag ? 2 : 1, 0, 1, 0, 0, 0,
                        new ImmutableMethodReference(BRIDGE, bridge, parameters, "V")),
                new ImmutableInstruction10x(Opcode.RETURN_VOID));
        Method wrapper = new ImmutableMethod(method.getDefiningClass(), method.getName(), method.getParameters(), "V",
                method.getAccessFlags(), method.getAnnotations(), method.getHiddenApiRestrictions(),
                new ImmutableMethodImplementation(flag ? 2 : 1, gate, Collections.emptyList(), Collections.emptyList()));
        return Arrays.asList(wrapper, nativeLauncher);
    }

    public static void patch(String input, String output) throws Exception {
        DexBackedDexFile dex = new DexBackedDexFile(Opcodes.forApi(23), Files.readAllBytes(Paths.get(input)));
        List<ClassDef> classes = new ArrayList<ClassDef>(); int wrapped = 0;
        for (ClassDef cls : dex.getClasses()) {
            if (!cls.getType().equals(DOWNLOAD_VM) && !cls.getType().equals(LOCAL_VM)) { classes.add(cls); continue; }
            List<Method> methods = new ArrayList<Method>();
            for (Method method : cls.getMethods()) {
                require(!method.getName().startsWith("hxLoad"), "Native list wrapper already installed");
                String bridge = bridgeName(method);
                if (bridge == null) methods.add(method);
                else { methods.addAll(wrap(method, bridge)); wrapped++; }
            }
            classes.add(new ImmutableClassDef(cls.getType(), cls.getAccessFlags(), cls.getSuperclass(), cls.getInterfaces(),
                    cls.getSourceFile(), cls.getAnnotations(), cls.getFields(), methods));
        }
        require(wrapped == 3, "Expected exactly three native list launchers, got " + wrapped);
        DexPool.writeTo(output, new ImmutableDexFile(dex.getOpcodes(), classes));
    }

    public static void main(String[] args) throws Exception {
        require(args.length == 2, "Usage: PatchNativeListLoads input.dex output.dex");
        patch(args[0], args[1]);
        System.out.println("    ok   native Downloads, downloading and local-file loads now use completion-based coalescing");
    }
}
