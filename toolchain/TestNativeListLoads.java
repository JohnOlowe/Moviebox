import org.junit.BeforeClass;
import org.junit.Test;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import com.android.tools.smali.dexlib2.Opcode;
import com.android.tools.smali.dexlib2.Opcodes;
import com.android.tools.smali.dexlib2.dexbacked.DexBackedDexFile;
import com.android.tools.smali.dexlib2.iface.ClassDef;
import com.android.tools.smali.dexlib2.iface.Method;
import com.android.tools.smali.dexlib2.iface.MethodImplementation;
import com.android.tools.smali.dexlib2.iface.instruction.*;
import com.android.tools.smali.dexlib2.iface.instruction.formats.ArrayPayload;
import com.android.tools.smali.dexlib2.iface.reference.MethodReference;
import com.android.tools.smali.dexlib2.immutable.ImmutableMethod;
import com.android.tools.smali.dexlib2.immutable.ImmutableMethodImplementation;
import static org.junit.Assert.*;

/** Tests operate on the actual native DEX after all existing fixed-offset patches. */
public class TestNativeListLoads {
    private static DexBackedDexFile before, after;
    private static Path output;
    private static Map<String, ClassDef> oldClasses, newClasses;
    private static Map<String, ClassDef> classes(DexBackedDexFile dex) {
        Map<String, ClassDef> out = new HashMap<String, ClassDef>();
        for (ClassDef type : dex.getClasses()) out.put(type.getType(), type);
        return out;
    }
    private static String key(Method method) { return method.getName() + method.getParameterTypes() + method.getReturnType(); }
    private static Method method(ClassDef cls, String name) {
        for (Method m : cls.getMethods()) if (m.getName().equals(name)) return m;
        throw new AssertionError("Missing method " + name);
    }
    private static List<Instruction> instructions(Method method) {
        List<Instruction> out = new ArrayList<Instruction>();
        if (method.getImplementation() != null) for (Instruction i : method.getImplementation().getInstructions()) out.add(i);
        return out;
    }
    private static String instruction(Instruction i) {
        StringBuilder s = new StringBuilder(i.getOpcode().name()).append(':').append(i.getCodeUnits());
        if (i instanceof ReferenceInstruction) s.append(':').append(((ReferenceInstruction) i).getReference());
        if (i instanceof DualReferenceInstruction) s.append(':').append(((DualReferenceInstruction) i).getReference2());
        if (i instanceof WideLiteralInstruction) s.append(':').append(((WideLiteralInstruction) i).getWideLiteral());
        if (i instanceof OffsetInstruction) s.append(':').append(((OffsetInstruction) i).getCodeOffset());
        if (i instanceof FiveRegisterInstruction) {
            FiveRegisterInstruction r = (FiveRegisterInstruction) i;
            s.append(':').append(r.getRegisterCount()).append(':').append(r.getRegisterC()).append(':').append(r.getRegisterD())
                    .append(':').append(r.getRegisterE()).append(':').append(r.getRegisterF()).append(':').append(r.getRegisterG());
        } else if (i instanceof RegisterRangeInstruction) {
            RegisterRangeInstruction r = (RegisterRangeInstruction) i;
            s.append(':').append(r.getStartRegister()).append(':').append(r.getRegisterCount());
        } else {
            if (i instanceof OneRegisterInstruction) s.append(':').append(((OneRegisterInstruction) i).getRegisterA());
            if (i instanceof TwoRegisterInstruction) s.append(':').append(((TwoRegisterInstruction) i).getRegisterB());
            if (i instanceof ThreeRegisterInstruction) s.append(':').append(((ThreeRegisterInstruction) i).getRegisterC());
        }
        if (i instanceof ArrayPayload) s.append(':').append(((ArrayPayload) i).getElementWidth()).append(':').append(((ArrayPayload) i).getArrayElements());
        if (i instanceof SwitchPayload) for (SwitchElement e : ((SwitchPayload) i).getSwitchElements()) s.append(':').append(e.getKey()).append(':').append(e.getOffset());
        return s.toString();
    }
    @BeforeClass public static void patchRealNativeDex() throws Exception {
        String input = System.getProperty("moviebox.native.input");
        assertNotNull(input);
        output = Files.createTempFile("moviebox-native-gated-", ".dex"); output.toFile().deleteOnExit();
        PatchNativeListLoads.patch(input, output.toString());
        before = new DexBackedDexFile(Opcodes.forApi(23), Files.readAllBytes(Paths.get(input)));
        after = new DexBackedDexFile(Opcodes.forApi(23), Files.readAllBytes(output));
        oldClasses = classes(before); newClasses = classes(after);
    }

    @Test public void allNativeClassesAndUnrelatedInstructionsRemainUnchanged() {
        assertEquals(oldClasses.keySet(), newClasses.keySet());
        int unchanged = 0;
        for (ClassDef cls : before.getClasses()) {
            ClassDef copied = newClasses.get(cls.getType());
            assertEquals(cls.getAccessFlags(), copied.getAccessFlags()); assertEquals(cls.getAnnotations(), copied.getAnnotations());
            Map<String, Method> methods = new HashMap<String, Method>();
            for (Method m : copied.getMethods()) methods.put(key(m), m);
            for (Method m : cls.getMethods()) {
                if (PatchNativeListLoads.bridgeName(m) != null) continue;
                Method copy = methods.get(key(m)); assertNotNull(copy);
                assertEquals(m.getAccessFlags(), copy.getAccessFlags()); assertEquals(m.getAnnotations(), copy.getAnnotations());
                List<Instruction> a = instructions(m), b = instructions(copy); assertEquals(key(m), a.size(), b.size());
                for (int i = 0; i < a.size(); i++) assertEquals(m + " instruction " + i, instruction(a.get(i)), instruction(b.get(i)));
                unchanged++;
            }
        }
        assertTrue(unchanged > 10000);
    }

    @Test public void wrapperPassesExactlyTheViewModelAndOriginalDatabaseFlag() {
        int count = 0;
        for (ClassDef cls : before.getClasses()) for (Method old : cls.getMethods()) {
            String bridge = PatchNativeListLoads.bridgeName(old); if (bridge == null) continue;
            Method wrapped = method(newClasses.get(cls.getType()), old.getName());
            List<Instruction> body = instructions(wrapped);
            assertEquals(2, body.size()); assertEquals(Opcode.INVOKE_STATIC, body.get(0).getOpcode());
            FiveRegisterInstruction call = (FiveRegisterInstruction) body.get(0);
            assertEquals(bridge.equals("downloading") ? 1 : 2, call.getRegisterCount());
            assertEquals(0, call.getRegisterC()); if (!bridge.equals("downloading")) assertEquals(1, call.getRegisterD());
            MethodReference reference = (MethodReference) ((ReferenceInstruction) body.get(0)).getReference();
            assertEquals(PatchNativeListLoads.BRIDGE, reference.getDefiningClass()); assertEquals(bridge, reference.getName());
            assertEquals(Opcode.RETURN_VOID, body.get(1).getOpcode()); count++;
        }
        assertEquals(3, count);
    }

    @Test public void nativeLifecycleScopeAndWorkerConstructionArePreservedAndTheRealJobIsReturned() {
        for (ClassDef cls : before.getClasses()) for (Method old : cls.getMethods()) {
            String bridge = PatchNativeListLoads.bridgeName(old); if (bridge == null) continue;
            Method preserved = method(newClasses.get(cls.getType()), PatchNativeListLoads.launcherName(bridge));
            List<Instruction> a = instructions(old), b = instructions(preserved);
            assertEquals(old.getImplementation().getRegisterCount(), preserved.getImplementation().getRegisterCount());
            assertEquals(a.size() + 1, b.size()); assertEquals(PatchNativeListLoads.JOB, preserved.getReturnType());
            for (int i = 0; i < a.size() - 1; i++) assertEquals(instruction(a.get(i)), instruction(b.get(i)));
            assertEquals(Opcode.MOVE_RESULT_OBJECT, b.get(b.size() - 2).getOpcode());
            assertEquals(Opcode.RETURN_OBJECT, b.get(b.size() - 1).getOpcode());
            assertEquals(0, ((OneRegisterInstruction) b.get(b.size() - 1)).getRegisterA());
        }
    }

    @Test public void actualJobInterfaceHasTheCompletionCallbackUsedByTheBridge() {
        ClassDef job = oldClasses.get(PatchNativeListLoads.JOB); assertNotNull(job);
        boolean found = false;
        for (Method m : job.getMethods()) if (m.getName().equals("invokeOnCompletion")
                && m.getParameterTypes().toString().equals("[Lkotlin/jvm/functions/Function1;]")) found = true;
        assertTrue(found);
    }

    @Test public void unexpectedNativeLauncherShapeIsRejectedRatherThanPatchedBlindly() {
        Method original = method(oldClasses.get("Lcom/transsnet/downloader/viewmodel/DownloadViewModel;"), "M");
        MethodImplementation impl = original.getImplementation();
        Method changed = new ImmutableMethod(original.getDefiningClass(), original.getName(), original.getParameters(), "V",
                original.getAccessFlags(), original.getAnnotations(), original.getHiddenApiRestrictions(),
                new ImmutableMethodImplementation(impl.getRegisterCount() + 1, impl.getInstructions(), Collections.emptyList(), Collections.emptyList()));
        try { PatchNativeListLoads.wrap(changed, "downloaded"); fail("Unexpected layout accepted"); }
        catch (IllegalStateException expected) { assertTrue(expected.getMessage().contains("layout")); }
    }

    @Test public void reapplyingTheNativeWrapperIsRejected() throws Exception {
        Path second = Files.createTempFile("moviebox-native-repatch-", ".dex");
        try {
            try { PatchNativeListLoads.patch(output.toString(), second.toString()); fail("Double patch accepted"); }
            catch (IllegalStateException expected) { /* original launchers only */ }
        } finally { Files.deleteIfExists(second); }
    }
}
