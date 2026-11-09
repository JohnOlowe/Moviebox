import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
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
import com.android.tools.smali.dexlib2.immutable.ImmutableClassDef;
import com.android.tools.smali.dexlib2.immutable.ImmutableDexFile;
import com.android.tools.smali.dexlib2.immutable.ImmutableMethod;
import com.android.tools.smali.dexlib2.immutable.ImmutableMethodImplementation;
import com.android.tools.smali.dexlib2.immutable.instruction.ImmutableInstruction35c;
import com.android.tools.smali.dexlib2.immutable.reference.ImmutableMethodReference;
import com.android.tools.smali.dexlib2.writer.pool.DexPool;

/** Symbolically route DownloadUtil.s target creation through the crash-safe allocator. */
public final class PatchDownloadTargets {
    private static final String UTIL = "Lcom/transsnet/downloader/util/DownloadUtil;";
    private static final String ALLOCATOR = "Lhx/DownloadFileAllocator;";
    private static final String BEAN = "Lcom/transsion/baselib/db/download/DownloadBean;";

    private static void require(boolean value, String message) {
        if (!value) throw new IllegalStateException(message);
    }

    private static Method patch(Method method) {
        MethodImplementation impl = method.getImplementation();
        require(impl != null, "DownloadUtil.s has no implementation");
        List<Instruction> result = new ArrayList<Instruction>();
        int replacements = 0;
        for (Instruction instruction : impl.getInstructions()) {
            if (instruction.getOpcode().name().startsWith("INVOKE_") && instruction instanceof ReferenceInstruction) {
                MethodReference ref = (MethodReference) ((ReferenceInstruction) instruction).getReference();
                if (ref.getDefiningClass().equals(UTIL) && ref.getName().equals("u")
                        && ref.getParameterTypes().size() == 1
                        && ref.getParameterTypes().get(0).toString().equals("Ljava/lang/String;")
                        && ref.getReturnType().equals("Ljava/io/File;")) {
                    // DownloadUtil.s has nine registers; v7 is p0 (DownloadBean), v0 is its proposed path.
                    require(impl.getRegisterCount() == 9, "Unexpected DownloadUtil.s register layout");
                    result.add(new ImmutableInstruction35c(Opcode.INVOKE_STATIC, 2, 7, 0, 0, 0, 0,
                            new ImmutableMethodReference(ALLOCATOR, "allocate",
                                    java.util.Arrays.asList("Ljava/lang/Object;", "Ljava/lang/String;"),
                                    "Ljava/io/File;")));
                    replacements++;
                } else result.add(instruction);
            } else result.add(instruction);
        }
        require(replacements == 1, "Expected one DownloadUtil.u call in DownloadUtil.s, found " + replacements);
        MethodImplementation rewritten = new ImmutableMethodImplementation(impl.getRegisterCount(), result,
                impl.getTryBlocks(), impl.getDebugItems());
        return new ImmutableMethod(method.getDefiningClass(), method.getName(), method.getParameters(),
                method.getReturnType(), method.getAccessFlags(), method.getAnnotations(),
                method.getHiddenApiRestrictions(), rewritten);
    }

    public static void patch(String input, String output) throws Exception {
        DexBackedDexFile dex = new DexBackedDexFile(Opcodes.forApi(23), Files.readAllBytes(Paths.get(input)));
        List<ClassDef> classes = new ArrayList<ClassDef>();
        int patched = 0;
        for (ClassDef cls : dex.getClasses()) {
            if (!cls.getType().equals(UTIL)) { classes.add(cls); continue; }
            List<Method> methods = new ArrayList<Method>();
            for (Method method : cls.getMethods()) {
                if (method.getName().equals("s") && method.getParameterTypes().size() == 1
                        && method.getParameterTypes().get(0).toString().equals(BEAN)
                        && method.getReturnType().equals("Ljava/lang/String;")) {
                    methods.add(patch(method));
                    patched++;
                } else methods.add(method);
            }
            classes.add(new ImmutableClassDef(cls.getType(), cls.getAccessFlags(), cls.getSuperclass(), cls.getInterfaces(),
                    cls.getSourceFile(), cls.getAnnotations(), cls.getFields(), methods));
        }
        require(patched == 1, "Expected one DownloadUtil.s method, found " + patched);
        DexPool.writeTo(output, new ImmutableDexFile(dex.getOpcodes(), classes));
    }

    public static void main(String[] args) throws Exception {
        require(args.length == 2, "Usage: PatchDownloadTargets input.dex output.dex");
        patch(args[0], args[1]);
        System.out.println("    ok   DownloadUtil.s uses crash-safe identity-based target allocation");
    }
}
