/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.tinker.lib.custom.download;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Handler;
import android.os.Looper;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import com.tencent.tinker.loader.shareutil.ShareTinkerLog;
import com.transsion.tinker.lib.custom.api.DownloadPolicy;
import com.transsion.tinker.lib.custom.download.DownloadManager$NetworkPolicyException;
import com.transsion.tinker.lib.custom.download.DownloadManager$a;
import java.io.File;
import java.io.FileOutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import ou.a;
import ou.d;
import ru.b;
import uc.c;

public class DownloadManager {
    private final Context a;
    private final Handler b;
    private int c = 15000;
    private int d = 30000;
    private int e = -1;
    private long f = -1;
    private volatile boolean g = false;
    private volatile Thread h;

    public DownloadManager(Context object) {
        int n8;
        int n9;
        object = ((Context)object).getApplicationContext();
        this.a = object;
        Looper looper = Looper.getMainLooper();
        this.b = object = new Handler(looper);
        object = ou.a.s();
        this.c = n9 = ((a)object).z();
        this.d = n8 = ((a)object).A();
    }

    public static /* synthetic */ void a(DownloadManager$a downloadManager$a, long l8, long l9) {
        downloadManager$a.a(l8, l9);
    }

    public static /* synthetic */ void b(DownloadManager$a downloadManager$a, Exception exception) {
        downloadManager$a.b(exception);
    }

    public static /* synthetic */ void c(DownloadManager downloadManager, int n8, DownloadManager$a downloadManager$a, long l8, d d9, File file) {
        downloadManager.j(n8, downloadManager$a, l8, d9, file);
    }

    public static /* synthetic */ void d(DownloadManager$a downloadManager$a, String string2) {
        downloadManager$a.onSuccess(string2);
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void e(String var1_1, File var2_2, DownloadManager$a var3_3) {
        block36: {
            block34: {
                block35: {
                    block33: {
                        block29: {
                            block37: {
                                block30: {
                                    block32: {
                                        block31: {
                                            var4_4 = this;
                                            var5_5 = var2_2;
                                            var6_11 = null;
                                            var7_12 = 1;
                                            var8_13 = 0;
                                            var9_14 = null;
                                            try {
                                                var10_15 = var2_2.exists();
                                                var11_16 = 0L;
                                                var13_17 = var10_15 != 0 ? var2_2.length() : var11_16;
                                            }
                                            catch (Throwable var5_6) {
                                                var7_12 = 0;
                                                var15_18 = null;
                                                var16_21 = false;
                                                var17_23 = null;
                                                break block29;
                                            }
                                            var10_15 = var13_17 == var11_16 ? 0 : (var13_17 < var11_16 ? -1 : 1);
                                            var18_24 = "Tinker.DownloadManager";
                                            if (var10_15 > 0 && (var21_26 = (cfr_temp_0 = (var19_25 = this.g(var1_1)) - var11_16) == 0L ? 0 : (cfr_temp_0 < 0L ? -1 : 1)) > 0 && (var16_22 = var13_17 == var19_25 ? 0 : (var13_17 < var19_25 ? -1 : 1)) >= 0) {
                                                var5_5 = "local file already complete (%d bytes), skip download";
                                                var22_27 = var13_17;
                                                var15_19 = new Object[var7_12];
                                                var15_19[0] = var22_27;
                                                ShareTinkerLog.i((String)var18_24, (String)var5_5, var15_19);
                                                return;
                                            }
                                            if (var10_15 > 0) {
                                                var10_15 = var7_12;
                                            } else {
                                                var10_15 = 0;
                                                var22_28 = null;
                                            }
                                            var23_29 = var1_1;
                                            var17_23 = new URL(var1_1);
                                            var17_23 = var17_23.openConnection();
                                            var17_23 = FirebasePerfUrlConnection.instrument(var17_23);
                                            var17_23 = (URLConnection)var17_23;
                                            var17_23 = (HttpURLConnection)var17_23;
                                            var23_29 = "GET";
                                            var17_23.setRequestMethod(var23_29);
                                            var24_30 = var4_4.c;
                                            var17_23.setConnectTimeout(var24_30);
                                            var24_30 = var4_4.d;
                                            var17_23.setReadTimeout(var24_30);
                                            if (var10_15 != 0) {
                                                var23_29 = "Range";
                                                var25_31 = new StringBuilder();
                                                var26_32 /* !! */  = "bytes=";
                                                var25_31.append((String)var26_32 /* !! */ );
                                                var25_31.append(var13_17);
                                                var26_32 /* !! */  = "-";
                                                var25_31.append((String)var26_32 /* !! */ );
                                                var25_31 = var25_31.toString();
                                                var17_23.setRequestProperty(var23_29, (String)var25_31);
                                                var23_29 = "resuming download from byte %d";
                                                var25_31 = var13_17;
                                                var26_32 /* !! */  = new Object[var7_12];
                                                var26_32 /* !! */ [0] = var25_31;
                                                ShareTinkerLog.i((String)var18_24, var23_29, var26_32 /* !! */ );
                                            }
                                            var17_23.connect();
                                            var24_30 = var17_23.getResponseCode();
                                            var21_26 = 200;
                                            if (var24_30 == var21_26) {
                                                var10_15 = 0;
                                                var22_28 = null;
                                                var13_17 = var11_16;
                                            } else {
                                                var21_26 = 206;
                                                if (var24_30 != var21_26) break block30;
                                            }
                                            var27_33 = uc.c.a((HttpURLConnection)var17_23);
                                            var7_12 = var27_33 == var11_16 ? 0 : (var27_33 < var11_16 ? -1 : 1);
                                            var27_33 = var7_12 > 0 ? (var27_33 += var13_17) : (long)-1;
                                            var15_18 = var17_23.getInputStream();
                                            var18_24 = new FileOutputStream((File)var5_5, (boolean)var10_15);
                                            var29_34 = 8192;
                                            try {
                                                var5_5 = new byte[var29_34];
                                                while ((var8_13 = var15_18.read((byte[])var5_5)) != (var10_15 = -1)) {
                                                    var10_15 = (int)var4_4.g;
                                                    if (var10_15 == 0 && (var10_15 = (int)(var22_28 = Thread.currentThread()).isInterrupted()) == 0) {
                                                        var18_24.write((byte[])var5_5, 0, var8_13);
                                                        var30_35 = var8_13;
                                                        var13_17 += var30_35;
                                                        if (var3_3 == null || (var8_13 = (int)(var27_33 == var11_16 ? 0 : (var27_33 < var11_16 ? -1 : 1))) <= 0) continue;
                                                        var9_14 = var4_4.b;
                                                        var26_32 /* !! */  = var22_28;
                                                        var22_28 = new b(var3_3, var13_17, var27_33);
                                                        var9_14.post((Runnable)var22_28);
                                                        continue;
                                                    }
                                                    break block31;
                                                }
                                                break block32;
                                            }
                                            catch (Throwable var5_8) {
                                                var9_14 = var18_24;
                                                break block29;
                                            }
                                        }
                                        var6_11 = "download_cancelled";
                                        var5_5 = new InterruptedException((String)var6_11);
                                        throw var5_5;
                                    }
                                    try {
                                        var18_24.close();
                                        break block33;
                                    }
                                    catch (Exception v0) {}
                                    catch (Throwable var5_9) {}
                                    break block29;
                                }
                                var10_15 = 416;
                                var32_36 = "HTTP ";
                                if (var24_30 != var10_15) break block37;
                                var22_28 = "HTTP 416: range offset %d exceeds server file size, deleting partial file";
                                try {
                                    var33_37 = var13_17;
                                    var15_20 = new Object[var7_12];
                                    var15_20[0] = var33_37;
                                    ShareTinkerLog.w((String)var18_24, (String)var22_28, (Object[])var15_20);
                                    var7_12 = var2_2.exists();
                                    if (var7_12 == 0 || (var7_12 = var2_2.delete()) != 0) break block34;
                                    ** try [egrp 7[TRYBLOCK] [56 : 713->730)] { 
lbl123:
                                    // 1 sources

                                    ** GOTO lbl128
                                }
                                catch (Throwable var5_7) {
                                    var7_12 = 0;
                                    var15_18 = null;
                                }
                                {
                                    break block29;
lbl128:
                                    // 1 sources

                                    var15_20 = new FileOutputStream((File)var5_5);
                                    var15_20.close();
                                    break block35;
                                }
                            }
                            var6_11 = new StringBuilder();
                            var6_11.append(var32_36);
                            var6_11.append(var24_30);
                            var6_11 = var6_11.toString();
                            var5_5 = new RuntimeException((String)var6_11);
                            throw var5_5;
                        }
                        if (var9_14 == null) break block36;
                        try {
                            var9_14.close();
                            break block36;
                        }
                        catch (Exception v1) {}
                    }
                    try {
                        var15_18.close();
                    }
                    catch (Exception v2) {}
                    var17_23.disconnect();
                    return;
lbl153:
                    // 1 sources

                    catch (Exception v3) {}
                }
                var5_5 = "HTTP 416: delete failed, truncated file instead";
                var6_11 = new Object[]{};
                ShareTinkerLog.w((String)var18_24, (String)var5_5, (Object[])var6_11);
            }
            var6_11 = new StringBuilder();
            var6_11.append(var32_36);
            var6_11.append(var24_30);
            var6_11 = var6_11.toString();
            var5_5 = new RuntimeException((String)var6_11);
            throw var5_5;
        }
        if (var15_18 != null) {
            try {
                var15_18.close();
            }
            catch (Exception v4) {}
        }
        if (var17_23 != null) {
            var17_23.disconnect();
        }
        throw var5_10;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Loose catch block
     * WARNING - void declaration
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private long g(String object) {
        void var3_8;
        block10: {
            block12: {
                Object object2;
                Object object3;
                block11: {
                    int n8;
                    block9: {
                        n8 = 0;
                        object3 = null;
                        object2 = new URL((String)object);
                        object = ((URL)object2).openConnection();
                        object = FirebasePerfUrlConnection.instrument(object);
                        object = (URLConnection)object;
                        object = (HttpURLConnection)object;
                        object3 = "HEAD";
                        try {}
                        catch (Exception exception) {}
                        finally {
                            break block9;
                        }
                        catch (Throwable throwable) {
                            object = null;
                            break block10;
                        }
                        catch (Exception exception) {
                            object = null;
                            break block11;
                        }
                    }
                    ((HttpURLConnection)object).setRequestMethod((String)object3);
                    n8 = this.c;
                    ((URLConnection)object).setConnectTimeout(n8);
                    n8 = this.d;
                    ((URLConnection)object).setReadTimeout(n8);
                    ((URLConnection)object).connect();
                    n8 = ((HttpURLConnection)object).getResponseCode();
                    int n9 = 200;
                    if (n8 == n9) {
                        long l8 = uc.c.a((HttpURLConnection)object);
                        ((HttpURLConnection)object).disconnect();
                        return l8;
                    }
                    break block12;
                }
                object2 = "Tinker.DownloadManager";
                String string2 = "fetchContentLength failed: %s";
                {
                    object3 = ((Throwable)object3).getMessage();
                    int n10 = 1;
                    Object[] objectArray = new Object[n10];
                    objectArray[0] = object3;
                    ShareTinkerLog.w((String)object2, string2, objectArray);
                    if (object == null) return -1;
                }
            }
            ((HttpURLConnection)object).disconnect();
            return -1;
        }
        if (object == null) throw var3_8;
        ((HttpURLConnection)object).disconnect();
        throw var3_8;
    }

    private boolean h() {
        int n8;
        block8: {
            Object object;
            int n9;
            block7: {
                String string2;
                n8 = 0;
                Object[] objectArray = null;
                n9 = 1;
                try {
                    object = this.a;
                    string2 = "connectivity";
                }
                catch (SecurityException securityException) {
                    objectArray = new Object[]{};
                    ShareTinkerLog.w("Tinker.DownloadManager", "ACCESS_NETWORK_STATE not granted, skip wifi check", objectArray);
                    return n9 != 0;
                }
                object = ((Context)object).getSystemService(string2);
                object = (ConnectivityManager)object;
                if (object != null) break block7;
                return n9 != 0;
            }
            object = ((ConnectivityManager)object).getActiveNetworkInfo();
            if (object == null) break block8;
            boolean bl = ((NetworkInfo)object).isConnected();
            if (!bl) break block8;
            int n10 = ((NetworkInfo)object).getType();
            if (n10 != n9) break block8;
            n8 = n9;
        }
        return n8 != 0;
    }

    /*
     * Exception decompiling
     */
    private /* synthetic */ void j(int var1_1, DownloadManager$a var2_2, long var3_3, d var5_4, File var6_5) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Back jump on a try block [egrp 4[TRYBLOCK] [4 : 103->106)] java.lang.Throwable
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.insertExceptionBlocks(Op02WithProcessedDataAndRefs.java:2283)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:415)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1050)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    private void m(DownloadManager$a downloadManager$a, Exception exception) {
        if (downloadManager$a == null) {
            return;
        }
        Handler handler = this.b;
        ru.c c9 = new ru.c(downloadManager$a, exception);
        handler.post(c9);
    }

    private void n(DownloadManager$a downloadManager$a, String string2) {
        if (downloadManager$a == null) {
            return;
        }
        Handler handler = this.b;
        ru.d d9 = new ru.d(downloadManager$a, string2);
        handler.post(d9);
    }

    public void f(d object, File object2, DownloadManager$a downloadManager$a) {
        boolean n8;
        Object object3;
        int n9 = 0;
        StringBuilder stringBuilder = null;
        if (object != null && (object3 = ((d)object).c()) != null && !(n8 = (object3 = ((d)object).c()).isEmpty())) {
            long l8;
            long l9;
            boolean bl;
            boolean bl2;
            Object object4;
            object3 = ((d)object).c().toLowerCase();
            boolean bl3 = object3.startsWith((String)(object4 = "https://"));
            if (!bl3) {
                stringBuilder = new StringBuilder();
                stringBuilder.append("Only HTTPS URLs are allowed: ");
                object = ((d)object).c();
                stringBuilder.append((String)object);
                object = stringBuilder.toString();
                object2 = new SecurityException((String)object);
                this.m(downloadManager$a, (Exception)object2);
                return;
            }
            object3 = ((d)object).b();
            if (object3 == (object4 = DownloadPolicy.WIFI_ONLY) && !(bl2 = this.h())) {
                object = new DownloadManager$NetworkPolicyException("DownloadPolicy.WIFI_ONLY: current network is not Wi-Fi");
                this.m(downloadManager$a, (Exception)object);
                return;
            }
            this.g = false;
            boolean bl4 = ((File)object2).exists();
            if (!bl4 && !(bl = ((File)object2).mkdirs())) {
                stringBuilder = new StringBuilder();
                stringBuilder.append("Cannot create dir: ");
                stringBuilder.append(object2);
                object2 = stringBuilder.toString();
                object = new IllegalStateException((String)object2);
                this.m(downloadManager$a, (Exception)object);
                return;
            }
            object3 = ((d)object).f().replaceAll("[^a-zA-Z0-9._\\-]", "_");
            object4 = new StringBuilder();
            Object object5 = "patch_";
            ((StringBuilder)object4).append((String)object5);
            ((StringBuilder)object4).append((String)object3);
            ((StringBuilder)object4).append(".apk");
            object3 = ((StringBuilder)object4).toString();
            File file = new File((File)object2, (String)object3);
            long l10 = ((d)object).i();
            long l11 = 0L;
            long l12 = l10 == l11 ? 0 : (l10 < l11 ? -1 : 1);
            if (l12 > 0 && (l12 = (long)file.exists()) != false && (l12 = (l9 = (l10 = file.length()) - (l8 = ((d)object).i())) == 0L ? 0 : (l9 < 0L ? -1 : 1)) == false) {
                object = file.length();
                object2 = new Object[]{object};
                ShareTinkerLog.i("Tinker.DownloadManager", "local file already complete (size=%d), skip download", (Object[])object2);
                object = file.getAbsolutePath();
                this.n(downloadManager$a, (String)object);
                return;
            }
            object2 = ou.a.s();
            n9 = ((d)object).g();
            if (n9 > 0) {
                n9 = ((d)object).g();
            } else {
                n9 = this.e;
                if (n9 < 0) {
                    n9 = ((a)object2).x();
                }
            }
            l10 = ((d)object).h();
            long l13 = l10 == l11 ? 0 : (l10 < l11 ? -1 : 1);
            if (l13 > 0) {
                l10 = ((d)object).h();
            } else {
                l10 = this.f;
                long l14 = l10 - l11;
                long l15 = l14 == 0L ? 0 : (l14 < 0L ? -1 : 1);
                if (l15 < 0) {
                    l10 = ((a)object2).y();
                }
            }
            object4 = object3;
            object5 = this;
            object3 = new ru.a(this, n9, downloadManager$a, l10, (d)object, file);
            this.h = object2 = new Thread((Runnable)object3, "tinker-download");
            ((Thread)object2).start();
            return;
        }
        object = new IllegalArgumentException("PatchInfo or url is null");
        this.m(downloadManager$a, (Exception)object);
    }
}

