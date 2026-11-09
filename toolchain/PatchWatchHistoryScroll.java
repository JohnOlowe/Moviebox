import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import com.android.tools.smali.dexlib2.Opcode;
import com.android.tools.smali.dexlib2.Opcodes;
import com.android.tools.smali.dexlib2.dexbacked.DexBackedDexFile;
import com.android.tools.smali.dexlib2.iface.ClassDef;
import com.android.tools.smali.dexlib2.iface.Method;
import com.android.tools.smali.dexlib2.iface.MethodImplementation;
import com.android.tools.smali.dexlib2.iface.instruction.Instruction;
import com.android.tools.smali.dexlib2.iface.instruction.ReferenceInstruction;
import com.android.tools.smali.dexlib2.iface.instruction.FiveRegisterInstruction;
import com.android.tools.smali.dexlib2.iface.reference.MethodReference;
import com.android.tools.smali.dexlib2.immutable.ImmutableClassDef;
import com.android.tools.smali.dexlib2.immutable.ImmutableDexFile;
import com.android.tools.smali.dexlib2.immutable.ImmutableMethod;
import com.android.tools.smali.dexlib2.immutable.ImmutableMethodImplementation;
import com.android.tools.smali.dexlib2.immutable.instruction.ImmutableInstruction35c;
import com.android.tools.smali.dexlib2.immutable.reference.ImmutableMethodReference;
import com.android.tools.smali.dexlib2.writer.pool.DexPool;

/** Route Watch History list replacement through a scroll-anchor preserving helper. */
public final class PatchWatchHistoryScroll {
    private static final String FRAGMENT = "Lcom/transsnet/downloader/fragment/AllHistoricalPlayRecordFragment;";
    private static final String ADAPTER = "Lcom/chad/library/adapter/base/BaseQuickAdapter;";
    private static final String HELPER = "Lhx/WatchHistoryScrollAnchor;";

    private static void require(boolean value, String message) {
        if (!value) throw new IllegalStateException(message);
    }

    private static Method patch(Method method) {
        MethodImplementation impl = method.getImplementation();
        require(impl != null && impl.getTryBlocks().isEmpty(), "Unexpected Watch History list observer layout");
        int fragmentRegister = impl.getRegisterCount() - method.getParameterTypes().size();
        require(fragmentRegister >= 0 && fragmentRegister < 16, "Watch History fragment register out of range");
        List<Instruction> rewritten = new ArrayList<Instruction>();
        int replacements = 0;
        for (Instruction instruction : impl.getInstructions()) {
            if (instruction.getOpcode() == Opcode.INVOKE_VIRTUAL && instruction instanceof ReferenceInstruction
                    && instruction instanceof FiveRegisterInstruction) {
                MethodReference ref = (MethodReference) ((ReferenceInstruction) instruction).getReference();
                if (ref.getDefiningClass().equals(ADAPTER) && ref.getName().equals("n1")
                        && ref.getParameterTypes().size() == 1
                        && ref.getParameterTypes().get(0).toString().equals("Ljava/util/Collection;")
                        && ref.getReturnType().equals("V")) {
                    FiveRegisterInstruction call = (FiveRegisterInstruction) instruction;
                    require(call.getRegisterCount() == 2, "Unexpected BaseQuickAdapter.n1 call shape");
                    int adapterRegister = call.getRegisterC();
                    int rowsRegister = call.getRegisterD();
                    require(adapterRegister < 16 && rowsRegister < 16, "Watch History update registers out of range");
                    rewritten.add(new ImmutableInstruction35c(Opcode.INVOKE_STATIC, 3,
                            fragmentRegister, adapterRegister, rowsRegister, 0, 0,
                            new ImmutableMethodReference(HELPER, "replaceData",
                                    Arrays.asList("Ljava/lang/Object;", "Ljava/lang/Object;", "Ljava/lang/Object;"), "V")));
                    replacements++;
                } else rewritten.add(instruction);
            } else rewritten.add(instruction);
        }
        require(replacements == 1, "Expected one list replacement in " + method.getName() + ", got " + replacements);
        MethodImplementation result = new ImmutableMethodImplementation(impl.getRegisterCount(), rewritten,
                impl.getTryBlocks(), impl.getDebugItems());
        return new ImmutableMethod(method.getDefiningClass(), method.getName(), method.getParameters(),
                method.getReturnType(), method.getAccessFlags(), method.getAnnotations(),
                method.getHiddenApiRestrictions(), result);
    }

    public static void patch(String input, String output) throws Exception {
        DexBackedDexFile dex = new DexBackedDexFile(Opcodes.forApi(23), Files.readAllBytes(Paths.get(input)));
        List<ClassDef> classes = new ArrayList<ClassDef>();
        int patchedMethods = 0;
        for (ClassDef cls : dex.getClasses()) {
            if (!cls.getType().equals(FRAGMENT)) { classes.add(cls); continue; }
            List<Method> methods = new ArrayList<Method>();
            for (Method method : cls.getMethods()) {
                if ((method.getName().equals("R0") || method.getName().equals("S0"))
                        && method.getParameterTypes().size() == 2
                        && method.getParameterTypes().get(0).toString().equals(FRAGMENT)
                        && method.getParameterTypes().get(1).toString().equals("Ljava/util/List;")
                        && method.getReturnType().equals("Lkotlin/Unit;")) {
                    methods.add(patch(method));
                    patchedMethods++;
                } else methods.add(method);
            }
            classes.add(new ImmutableClassDef(cls.getType(), cls.getAccessFlags(), cls.getSuperclass(), cls.getInterfaces(),
                    cls.getSourceFile(), cls.getAnnotations(), cls.getFields(), methods));
        }
        require(patchedMethods == 2, "Expected both Watch History list observers (R0/S0), patched " + patchedMethods);
        DexPool.writeTo(output, new ImmutableDexFile(dex.getOpcodes(), classes));
    }

    public static void main(String[] args) throws Exception {
        require(args.length == 2, "Usage: PatchWatchHistoryScroll input.dex output.dex");
        patch(args[0], args[1]);
        System.out.println("    ok   Watch History keeps its visible row anchored during list refreshes");
    }
}
