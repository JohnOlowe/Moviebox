import brut.androlib.src.SmaliBuilder;
import brut.directory.ExtFile;

import java.io.File;

/**
 * SmaliToDex -- assemble a directory of .smali files back into one dex file.
 *
 *   java -cp .:apktool.jar SmaliToDex <smaliDir> <classes.dex> <apiLevel>
 *
 * Apktool 2.4.1 drives exactly this class when it rebuilds (brut.androlib.src.SmaliBuilder),
 * but its build step always runs its bundled 2019 aapt first, and that aapt cannot link
 * an API-35 app's resources. The smali -> dex half is fine, so it is called directly
 * here: it is the part that matters, because editing smali is how behaviour changes.
 *
 * apiLevel picks the opcode set the assembler emits; pass the app's target (35).
 */
public class SmaliToDex {
    public static void main(String[] args) throws Exception {
        if (args.length != 3) {
            System.err.println("usage: java SmaliToDex <smaliDir> <out.dex> <apiLevel>");
            System.exit(2);
        }
        File smaliDir = new File(args[0]);
        File out = new File(args[1]);
        int apiLevel = Integer.parseInt(args[2]);
        if (!smaliDir.isDirectory()) {
            System.err.println("no such directory: " + smaliDir);
            System.exit(1);
        }
        SmaliBuilder.build(new ExtFile(smaliDir), out, apiLevel);
        System.out.println("wrote " + out + " (" + out.length() + " bytes)");
    }
}
