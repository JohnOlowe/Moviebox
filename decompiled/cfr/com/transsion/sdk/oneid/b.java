/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.sdk.oneid;

import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.Signature;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.Uri;
import android.os.BaseBundle;
import android.os.Build;
import android.os.Environment;
import android.os.Handler;
import android.os.PowerManager;
import android.os.Process;
import android.system.Os;
import android.system.StructStatVfs;
import android.text.TextUtils;
import com.apm.insight.l.o;
import com.transsion.core.log.ObjectLogUtils;
import com.transsion.core.log.ObjectLogUtils$a;
import com.transsion.sdk.oneid.d;
import java.io.File;
import java.io.FileInputStream;
import java.lang.reflect.Constructor;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.Method;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.List;
import java.util.Locale;
import java.util.UUID;

public abstract class b {
    private static ObjectLogUtils a;

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static String a() {
        try {
            Object object = Environment.getExternalStorageDirectory();
            object = ((File)object).getPath();
            object = Os.statvfs((String)object);
            long l8 = ((StructStatVfs)object).f_fsid;
            object = String.valueOf(l8);
            object = ((String)object).getBytes();
            object = UUID.nameUUIDFromBytes((byte[])object);
            return ((UUID)object).toString();
        }
        catch (Exception exception) {}
        finally {
            Throwable throwable;
            throw throwable;
        }
    }

    /*
     * Unable to fully structure code
     */
    public static String b(long var0) {
        var2_1 = 1;
        var3_2 = 0x40000000L;
        cfr_temp_0 = var0 - var3_2;
        var5_3 = cfr_temp_0 == 0L ? 0 : (cfr_temp_0 < 0L ? -1 : 1);
        if (var5_3 >= 0) {
            var6_4 = Locale.ENGLISH;
            var7_5 = "%.1fGB";
            var8_6 = var0;
            var9_9 = var3_2;
            var8_6 /= var9_9;
            var10_12 = Float.valueOf(var8_6);
            var11_16 = new Object[var2_1];
            var11_16[0] = var10_12;
            return String.format(var6_4, var7_5, var11_16);
        }
        var3_2 = 0x100000L;
        var5_3 = var0 == var3_2 ? 0 : (var0 < var3_2 ? -1 : 1);
        var12_20 = 100.0f;
        if (var5_3 >= 0) {
            var8_7 = var0;
            var9_10 = var3_2;
            var8_7 /= var9_10;
            var11_17 = Locale.ENGLISH;
            var13_21 = var8_7 == var12_20 ? 0 : (var8_7 > var12_20 ? 1 : -1);
            var14_23 = var13_21 > 0 ? "%.0fMB" : "%.1fMB";
            var10_13 = Float.valueOf(var8_7);
            var15_26 = new Object[var2_1];
            var15_26[0] = var10_13;
            return String.format(var11_17, var14_23, var15_26);
        }
        var3_2 = 1024L;
        cfr_temp_1 = var0 - var3_2;
        var5_3 = cfr_temp_1 == 0L ? 0 : (cfr_temp_1 < 0L ? -1 : 1);
        if (var5_3 < 0) ** GOTO lbl60
        var8_8 = var0;
        var9_11 = var3_2;
        var8_8 /= var9_11;
        try {
            var11_18 = Locale.ENGLISH;
            var13_22 = var8_8 == var12_20 ? 0 : (var8_8 > var12_20 ? 1 : -1);
            var14_24 = var13_22 > 0 ? "%.0fKB" : "%.1fKB";
        }
        catch (Throwable v0) {
            return "0";
        }
        var10_14 = Float.valueOf(var8_8);
        var15_27 = new Object[var2_1];
        var15_27[0] = var10_14;
        return String.format(var11_18, var14_24, var15_27);
lbl60:
        // 1 sources

        var14_25 = Locale.ENGLISH;
        var16_28 = "%dB";
        var10_15 = var0;
        var11_19 = new Object[var2_1];
        var11_19[0] = var10_15;
        return String.format(var14_25, var16_28, var11_19);
    }

    public static String c(Context object) {
        double d9;
        GenericDeclaration genericDeclaration = null;
        int n8 = 1;
        String string2 = "com.android.internal.os.PowerProfile";
        GenericDeclaration genericDeclaration2 = Class.forName(string2);
        Class[] classArray = new Class[n8];
        Class<Context> clazz = Context.class;
        classArray[0] = clazz;
        genericDeclaration2 = ((Class)genericDeclaration2).getConstructor(classArray);
        Object object2 = new Object[n8];
        object2[0] = object;
        object = ((Constructor)genericDeclaration2).newInstance(object2);
        genericDeclaration = Class.forName(string2);
        object2 = "getBatteryCapacity";
        string2 = null;
        genericDeclaration = ((Class)genericDeclaration).getMethod((String)object2, null);
        object = ((Method)genericDeclaration).invoke(object, null);
        object = (Double)object;
        try {
            d9 = (Double)object;
        }
        catch (Throwable throwable) {
            d9 = 0.0;
        }
        return String.valueOf(d9);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static String d(Context var0, Handler.Callback var1_3) {
        block9: {
            block8: {
                var2_4 = null;
                if (var1_3 != null) ** GOTO lbl-1000
                try {
                    var3_5 = var0.getContentResolver();
                    var0 = "content://com.transsion.dataservice.provider/property";
                    var4_7 = Uri.parse((String)var0);
                    var5_8 = "prop_key = ?";
                    var0 = "oneid";
                    var6_9 = new String[]{var0};
                    var2_4 = var3_5.query(var4_7, null, var5_8, var6_9, null);
                    if (var2_4 != null && (var7_10 = var2_4.moveToNext())) {
                        var7_10 = false;
                        var0 = null;
                        var0 = var2_4.getString(0);
                        var2_4.close();
                        return var0;
                    }
                    break block8;
                }
                catch (Throwable var0_1) {
                    break block9;
                }
                catch (Exception var0_2) {
                    throw var0_2;
                }
lbl-1000:
                // 1 sources

                {
                    var3_6 = new d((Context)var0, var1_3);
                    var3_6.b();
                }
            }
            if (var2_4 == null) return "";
            var2_4.close();
            return "";
        }
        if (var2_4 == null) throw var0_1;
        var2_4.close();
        throw var0_1;
    }

    public static String e(Context object, String objectArray) {
        IllegalArgumentException illegalArgumentException2;
        block12: {
            int n8 = 1;
            object = ((Context)object).getClassLoader();
            Object object2 = "android.os.SystemProperties";
            object = ((ClassLoader)object).loadClass((String)object2);
            object2 = new Class[n8];
            Object object3 = String.class;
            object2[0] = object3;
            object3 = "get";
            object2 = ((Class)object).getMethod((String)object3, (Class<?>)object2);
            object3 = new String((String)objectArray);
            objectArray = new Object[n8];
            objectArray[0] = object3;
            object = ((Method)object2).invoke(object, objectArray);
            try {
                object = (String)object;
            }
            catch (IllegalArgumentException illegalArgumentException2) {
                break block12;
            }
            catch (Exception exception) {
                object = "";
            }
            return object;
        }
        throw illegalArgumentException2;
    }

    public static String f(File object) {
        Throwable throwable2;
        FileInputStream fileInputStream;
        block9: {
            String string2;
            block8: {
                block7: {
                    fileInputStream = new FileInputStream((File)object);
                    int n8 = 1024;
                    try {
                        object = new byte[n8];
                    }
                    catch (Throwable throwable2) {
                        break block9;
                    }
                    int n9 = fileInputStream.read((byte[])object);
                    if (n9 <= 0) break block7;
                    string2 = new String((byte[])object, 0, n9);
                    break block8;
                }
                string2 = null;
            }
            fileInputStream.close();
            return string2;
        }
        try {
            fileInputStream.close();
        }
        catch (Throwable throwable3) {
            throwable2.addSuppressed(throwable3);
        }
        throw throwable2;
    }

    public static String g(String string2) {
        Object object = "SHA-256";
        object = MessageDigest.getInstance((String)object);
        Object object2 = string2.getBytes();
        ((MessageDigest)object).update((byte[])object2);
        object = ((MessageDigest)object).digest();
        object2 = new StringBuilder;
        ((StringBuilder)object2)();
        int n8 = 0;
        while (true) {
            String string3;
            block14: {
                int n9 = ((Object)object).length;
                if (n8 >= n9) break;
                n9 = object[n8] & 0xFF;
                string3 = Integer.toHexString(n9);
                char c9 = string3.length();
                char c10 = '\u0001';
                if (c9 != c10) break block14;
                c9 = '0';
                ((StringBuilder)object2).append(c9);
            }
            ((StringBuilder)object2).append(string3);
            ++n8;
            continue;
            break;
        }
        try {
            string2 = ((StringBuilder)object2).toString();
        }
        catch (NoSuchAlgorithmException noSuchAlgorithmException) {
            int n10 = string2.hashCode();
            string2 = String.valueOf(n10);
        }
        return string2;
    }

    /*
     * Exception decompiling
     */
    public static void h(Context var0, List var1_5) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Back jump on a try block [egrp 7[TRYBLOCK] [7 : 175->180)] java.lang.Exception
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.insertExceptionBlocks(Op02WithProcessedDataAndRefs.java:2283)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:415)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    public static void i(Object object) {
        ObjectLogUtils objectLogUtils = a;
        if (objectLogUtils != null) {
            objectLogUtils.g(object);
        }
    }

    public static String j() {
        long l8;
        long l9;
        long l10;
        File file = Environment.getDataDirectory();
        long l11 = file.getTotalSpace();
        File file2 = Environment.getRootDirectory();
        long l12 = file2.getTotalSpace();
        l11 += l12;
        long l13 = l12 = 1L;
        long l14 = l12;
        while ((l10 = (l9 = (l8 = l13 * l14) - l11) == 0L ? 0 : (l9 < 0L ? -1 : 1)) < 0) {
            l8 = 512L;
            long l15 = (l13 <<= 1) - l8;
            long l16 = l15 == 0L ? 0 : (l15 < 0L ? -1 : 1);
            if (l16 <= 0) continue;
            l14 *= 1000L;
            l13 = l12;
        }
        try {
            return b.b(l8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return "0";
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static String k(Context context) {
        int n8;
        String string2;
        block6: {
            Exception exception2;
            block5: {
                block4: {
                    string2 = null;
                    try {
                        n8 = Build.VERSION.SDK_INT;
                        int n9 = 28;
                        if (n8 < n9) break block4;
                        string2 = o.a();
                    }
                    catch (Exception exception2) {
                        break block5;
                    }
                }
                n8 = Process.myPid();
                Object object = "activity";
                object = context.getSystemService((String)object);
                object = (ActivityManager)object;
                if ((object = ((ActivityManager)object).getRunningAppProcesses()) != null) {
                    boolean bl;
                    object = object.iterator();
                    while (bl = object.hasNext()) {
                        Object object2 = object.next();
                        object2 = (ActivityManager.RunningAppProcessInfo)object2;
                        int n10 = ((ActivityManager.RunningAppProcessInfo)object2).pid;
                        if (n10 != n8) continue;
                        string2 = ((ActivityManager.RunningAppProcessInfo)object2).processName;
                    }
                }
                break block6;
            }
            exception2.printStackTrace();
        }
        n8 = TextUtils.isEmpty(string2) ? 1 : 0;
        if (n8 == 0) return string2;
        return context.getPackageName();
    }

    public static String l(Context object, String object2) {
        block19: {
            PackageManager packageManager = ((Context)object).getPackageManager();
            object = ((Context)object).getPackageName();
            int n8 = 64;
            object = packageManager.getPackageInfo((String)object, n8);
            object2 = MessageDigest.getInstance((String)object2);
            object = ((PackageInfo)object).signatures;
            if (object == null) break block19;
            int n9 = ((Signature[])object).length;
            if (n9 <= 0) break block19;
            packageManager = null;
            object = object[0];
            object = ((Signature)object).toByteArray();
            object = ((MessageDigest)object2).digest((byte[])object);
            object2 = new StringBuilder();
            n8 = ((Signature[])object).length;
            for (n9 = 0; n9 < n8; ++n9) {
                int n10 = object[n9] & 0xFF | 0x100;
                String string2 = Integer.toHexString(n10);
                int n11 = 3;
                int n12 = 1;
                string2 = string2.substring(n12, n11);
                ((StringBuilder)object2).append(string2);
                continue;
            }
            try {
                object = ((StringBuilder)object2).toString();
            }
            catch (Exception exception) {}
            return ((String)object).toLowerCase();
        }
        return "";
    }

    public static void m(Object object) {
        ObjectLogUtils objectLogUtils = a;
        if (objectLogUtils != null) {
            objectLogUtils.i(object);
        }
    }

    public static String n(Context object) {
        Object object2 = "activity";
        try {
            object = ((Context)object).getSystemService((String)object2);
        }
        catch (Throwable throwable) {
            return "0";
        }
        object = (ActivityManager)object;
        object2 = new ActivityManager.MemoryInfo();
        ((ActivityManager)object).getMemoryInfo((ActivityManager.MemoryInfo)object2);
        long l8 = ((ActivityManager.MemoryInfo)object2).totalMem;
        return b.b(l8);
    }

    public static void o() {
        ObjectLogUtils$a objectLogUtils$a = new ObjectLogUtils$a();
        a = objectLogUtils$a.p("OneID").q(true).n(false).m();
    }

    public static boolean p(Context object) {
        block8: {
            Exception exception22;
            block11: {
                boolean bl;
                block10: {
                    boolean bl2;
                    block9: {
                        Network network;
                        object = (ConnectivityManager)((Context)object).getApplicationContext().getSystemService("connectivity");
                        bl = false;
                        if (object == null) {
                            return false;
                        }
                        try {
                            network = ((ConnectivityManager)object).getActiveNetwork();
                            if (network == null) break block8;
                        }
                        catch (Exception exception22) {}
                        object = ((ConnectivityManager)object).getNetworkCapabilities(network);
                        if (object == null) break block8;
                        bl2 = true;
                        boolean n8 = ((NetworkCapabilities)object).hasTransport(bl2 ? 1 : 0);
                        if (n8) break block9;
                        boolean bl3 = ((NetworkCapabilities)object).hasTransport(0);
                        if (bl3) break block9;
                        int n9 = 4;
                        boolean bl4 = ((NetworkCapabilities)object).hasTransport(n9);
                        if (bl4) break block9;
                        int n10 = 3;
                        boolean bl5 = ((NetworkCapabilities)object).hasTransport(n10);
                        if (!bl5) break block10;
                        break block11;
                    }
                    bl = bl2;
                }
                return bl;
            }
            exception22.printStackTrace();
        }
        return false;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static boolean q(Context object) {
        boolean bl = false;
        String string2 = "power";
        try {
            object = ((Context)object).getSystemService(string2);
        }
        catch (Exception exception) {
            return bl;
        }
        object = (PowerManager)object;
        if (object == null) return bl;
        boolean bl2 = ((PowerManager)object).isScreenOn();
        if (!bl2) return bl;
        return true;
    }

    public static boolean r(Context object) {
        block9: {
            String string2;
            String string3;
            try {
                object = ((Context)object).getPackageManager();
                string3 = "com.hoffnung";
                string2 = "com.transsion.dataservice.provider.DCSProvider";
            }
            catch (Exception exception) {}
            Object object2 = new ComponentName(string3, string2);
            int n8 = 128;
            object = ((PackageManager)object).getProviderInfo((ComponentName)object2, n8);
            if (object == null) break block9;
            object = ((ProviderInfo)object).metaData;
            if (object == null) break block9;
            object2 = "tran_dcs_version";
            object = ((BaseBundle)object).getString((String)object2);
            if (object == null) break block9;
            object2 = "1.0.2.1";
            int n9 = ((String)object).compareTo((String)object2);
            if (n9 >= 0) {
                return true;
            }
        }
        return false;
    }
}

