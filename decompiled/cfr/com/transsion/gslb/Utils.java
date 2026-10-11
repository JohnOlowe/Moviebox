/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.gslb;

import android.app.ActivityManager;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import com.apm.insight.l.o;
import com.transsion.core.deviceinfo.DeviceInfo;
import com.transsion.core.log.ObjectLogUtils;
import com.transsion.core.log.ObjectLogUtils$a;
import com.transsion.gslb.NetResponse;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import javax.net.ssl.SSLSocketFactory;

public class Utils {
    public static ObjectLogUtils LOG;
    public static final String SEPARATOR = "#";
    public static SSLSocketFactory sslSocketFactory;

    static {
        ObjectLogUtils$a objectLogUtils$a = new ObjectLogUtils$a();
        LOG = objectLogUtils$a.p("GSLB_SDK_LOG").q(true).n(false).m();
        sslSocketFactory = null;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static String bufferRead(File var0) {
        block15: {
            var1_6 = "";
            if (var0 == null) {
                return var1_6;
            }
            var2_7 = null;
            var3_8 = var0.exists();
            if (!var3_8) {
                return var1_6;
            }
            var4_9 = new FileInputStream((File)var0);
            var5_10 = var4_9.available();
            var0 = new byte[var5_10];
            var4_9.read((byte[])var0);
            var2_7 = new String((byte[])var0);
            try {
                var4_9.close();
                return var2_7;
            }
            catch (IOException v0) {
                return var2_7;
            }
            catch (Throwable var0_1) {
                var2_7 = var4_9;
                break block15;
            }
            catch (Exception var0_2) {
                var2_7 = var4_9;
                ** GOTO lbl-1000
            }
            catch (Throwable var0_3) {
                break block15;
            }
            catch (Exception var0_4) {
                // empty catch block
            }
lbl-1000:
            // 2 sources

            {
                var4_9 = Utils.LOG;
                var0 = Log.getStackTraceString((Throwable)var0);
                var4_9.i(var0);
                if (var2_7 == null) return var1_6;
            }
            try {
                var2_7.close();
                return var1_6;
            }
            catch (IOException v1) {
                return var1_6;
            }
        }
        if (var2_7 == null) throw var0_5;
        try {
            var2_7.close();
        }
        catch (IOException v2) {
            throw var0_5;
        }
        throw var0_5;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void bufferSave(String var0, String var1_6) {
        block12: {
            var2_7 = null;
            var3_8 = new FileOutputStream((String)var0);
            var0 = var1_6.getBytes();
            var3_8.write((byte[])var0);
            try {
                var3_8.close();
                return;
            }
            catch (IOException v0) {
                return;
            }
            catch (Throwable var0_1) {
                var2_7 = var3_8;
                break block12;
            }
            catch (Exception var0_2) {
                var2_7 = var3_8;
                ** GOTO lbl-1000
            }
            catch (Throwable var0_3) {
                break block12;
            }
            catch (Exception var0_4) {
                // empty catch block
            }
lbl-1000:
            // 2 sources

            {
                var1_6 = Utils.LOG;
                var0 = Log.getStackTraceString((Throwable)var0);
                var1_6.i(var0);
                if (var2_7 == null) return;
            }
            var2_7.close();
            return;
        }
        if (var2_7 == null) throw var0_5;
        try {}
        catch (IOException v1) {
            throw var0_5;
        }
        var2_7.close();
        throw var0_5;
    }

    /*
     * Exception decompiling
     */
    public static NetResponse doPost(String var0, String var1_6) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Back jump on a try block [egrp 40[TRYBLOCK] [48 : 497->502)] java.lang.Throwable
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

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static String getCurProcessName(Context context) {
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

    public static String getDomain(String string2) {
        boolean bl;
        Object object;
        boolean bl2;
        if (string2 != null && (bl2 = string2.startsWith((String)(object = "http")))) {
            try {
                object = new URL(string2);
                object = ((URL)object).getHost();
            }
            catch (MalformedURLException malformedURLException) {
                malformedURLException.printStackTrace();
                object = "";
            }
        } else {
            object = string2;
        }
        if (bl = TextUtils.isEmpty((CharSequence)object)) {
            ObjectLogUtils objectLogUtils = LOG;
            StringBuilder stringBuilder = new StringBuilder();
            String string3 = "the url is illegal->";
            stringBuilder.append(string3);
            stringBuilder.append(string2);
            string2 = stringBuilder.toString();
            objectLogUtils.i(string2);
        }
        return object;
    }

    public static String getMcc() {
        int n8;
        String string2 = DeviceInfo.f();
        int n9 = TextUtils.isEmpty(string2);
        if (n9 == 0 && (n9 = string2.length()) >= (n8 = 3)) {
            return string2.substring(0, n8);
        }
        return "";
    }

    public static boolean isNetworkAvailable(Context object) {
        block8: {
            Exception exception22;
            Object object2;
            block11: {
                boolean bl;
                block10: {
                    boolean bl2;
                    block9: {
                        object = (ConnectivityManager)((Context)object).getApplicationContext().getSystemService("connectivity");
                        bl = false;
                        if (object == null) {
                            return false;
                        }
                        try {
                            object2 = ((ConnectivityManager)object).getActiveNetwork();
                            if (object2 == null) break block8;
                        }
                        catch (Exception exception22) {}
                        object = ((ConnectivityManager)object).getNetworkCapabilities((Network)object2);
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
            object2 = LOG;
            String string2 = Log.getStackTraceString(exception22);
            ((ObjectLogUtils)object2).i(string2);
        }
        return false;
    }

    public static String mapToString(Map object) {
        int n8;
        if (object != null && (n8 = object.size()) != 0) {
            boolean bl;
            StringBuilder stringBuilder = new StringBuilder();
            object = object.entrySet().iterator();
            while (bl = object.hasNext()) {
                Object object2 = (Map.Entry)object.next();
                String string2 = (String)object2.getKey();
                stringBuilder.append(string2);
                string2 = SEPARATOR;
                stringBuilder.append(string2);
                object2 = (String)object2.getValue();
                stringBuilder.append((String)object2);
                object2 = ",";
                stringBuilder.append((String)object2);
            }
            return stringBuilder.toString();
        }
        return "";
    }

    public static Map stringToMap(String stringArray) {
        int n8 = 8;
        ConcurrentHashMap<String, String> concurrentHashMap = new ConcurrentHashMap<String, String>(n8);
        if (stringArray != null && (n8 = stringArray.length()) != 0) {
            String string2 = ",";
            for (String string3 : stringArray.split(string2)) {
                int n9;
                String string4 = SEPARATOR;
                String[] stringArray2 = string3.split(string4);
                int n10 = stringArray2.length;
                if (n10 != (n9 = 2)) continue;
                string4 = stringArray2[0];
                n9 = 1;
                String string5 = stringArray2[n9];
                concurrentHashMap.put(string4, string5);
            }
        }
        return concurrentHashMap;
    }
}

