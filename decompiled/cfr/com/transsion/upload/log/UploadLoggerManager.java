/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.upload.log;

import android.app.ActivityManager;
import android.content.Context;
import android.util.Log;
import com.blankj.utilcode.util.Utils;
import com.blankj.utilcode.util.w;
import com.transsion.upload.log.UploadLoggerManager$packLoggerFile$1$1;
import com.transsion.upload.log.UploadLoggerManager$reportUploadLogsResult$1;
import com.transsion.upload.log.UploadLoggerManager$requestConfig$1;
import cw.a;
import cw.a$a;
import cw.b;
import cw.c;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.io.Serializable;
import java.io.Writer;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import kotlin.Result;
import kotlin.Result$Companion;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;

public final class UploadLoggerManager {
    public static final UploadLoggerManager a;

    static {
        UploadLoggerManager uploadLoggerManager;
        a = uploadLoggerManager = new UploadLoggerManager();
    }

    private UploadLoggerManager() {
    }

    public static final /* synthetic */ void a(UploadLoggerManager uploadLoggerManager, String string2, String string3) {
        uploadLoggerManager.c(string2, string3);
    }

    public static final /* synthetic */ void b(UploadLoggerManager uploadLoggerManager, String string2, String string3, String string4, a a9, String string5, Function1 function1) {
        uploadLoggerManager.m(string2, string3, string4, a9, string5, function1);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final void c(String object, String fileArray) {
        Exception exception2;
        block7: {
            boolean bl;
            block6: {
                try {
                    File file = new File((String)fileArray);
                    boolean bl2 = file.exists();
                    if (!bl2) break block6;
                    file.delete();
                }
                catch (Exception exception2) {
                    break block7;
                }
            }
            if (!(bl = (fileArray = new File((String)object)).exists())) return;
            object = c.a;
            if ((object = ((c)object).c()) != null) {
                object = ((b)object).b();
            } else {
                bl = false;
                object = null;
            }
            fileArray = fileArray.listFiles();
            if (fileArray == null) return;
            for (File file : fileArray) {
                file.delete();
                String string2 = file.getName();
                boolean bl3 = Intrinsics.c(string2, object);
                if (bl3) continue;
                file.delete();
            }
            return;
        }
        exception2.printStackTrace();
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final void d() {
        block24: {
            var1_1 = c.a.c();
            if (var1_1 == null || (var1_1 = var1_1.c()) == null) break block24;
            var1_1 = ((Iterable)var1_1).iterator();
            while (var2_7 = var1_1.hasNext()) {
                block20: {
                    block26: {
                        block23: {
                            block21: {
                                block25: {
                                    block22: {
                                        block17: {
                                            block19: {
                                                block18: {
                                                    var3_8 = (String)var1_1.next();
                                                    var4_10 = Utils.a();
                                                    if (var4_10 == null) continue;
                                                    Intrinsics.g(var4_10, "getApp()");
                                                    var5_12 = null;
                                                    try {
                                                        var4_10 = var4_10.getDatabasePath((String)var3_8);
                                                        var6_13 = var4_10.exists();
                                                        if (var6_13 == 0) break block17;
                                                        var7_14 = c.a;
                                                        if ((var7_14 = var7_14.c()) == null) break block18;
                                                        var7_14 = var7_14.d();
                                                        break block19;
                                                    }
                                                    catch (Throwable var1_2) {
                                                        var4_10 = null;
                                                        break block20;
                                                    }
                                                    catch (Exception var3_9) {
                                                        var4_10 = null;
                                                        break block21;
                                                    }
                                                }
                                                var6_13 = 0;
                                                var7_14 = null;
                                            }
                                            var8_15 = new File((String)var7_14);
                                            var9_16 = var8_15.exists();
                                            if (!var9_16) {
                                                var8_15.mkdirs();
                                            }
                                            var10_17 = 4096;
                                            var11_18 = new byte[var10_17];
                                            var13_20 = File.separator;
                                            var14_21 = new StringBuilder();
                                            var14_21.append((String)var7_14);
                                            var14_21.append(var13_20);
                                            var14_21.append((String)var3_8);
                                            var3_8 = var14_21.toString();
                                            var12_19 = new File((String)var3_8);
                                            var7_14 = new FileInputStream((File)var4_10);
                                            var3_8 = new BufferedInputStream((InputStream)var7_14);
                                            try {
                                                var7_14 = new FileOutputStream(var12_19);
                                                var4_10 = new BufferedOutputStream((OutputStream)var7_14);
                                                break block22;
                                            }
                                            catch (Throwable var1_5) {
                                                var4_10 = null;
                                                ** GOTO lbl-1000
                                            }
                                            catch (Exception var4_11) {
                                                var16_23 = null;
                                                var5_12 = var3_8;
                                                var3_8 = var4_11;
                                                var4_10 = null;
                                                break block21;
                                            }
                                        }
                                        var4_10 = null;
                                        break block25;
                                    }
                                    while (true) {
                                        var5_12 = null;
                                        try {
                                            var6_13 = var3_8.read(var11_18, 0, var10_17);
                                            var15_22 = -1;
                                            if (var6_13 == var15_22) break;
                                            var4_10.write(var11_18, 0, var6_13);
                                        }
                                        catch (Throwable var1_3) lbl-1000:
                                        // 2 sources

                                        {
                                            var5_12 = var3_8;
                                            break block20;
                                        }
                                        catch (Exception var16_24) {
                                            var5_12 = var3_8;
                                            var3_8 = var16_24;
                                            break block21;
                                        }
                                    }
                                    var5_12 = var3_8;
                                }
                                if (var5_12 != null) {
                                    var5_12.close();
                                }
                                if (var4_10 == null) continue;
                                break block26;
                            }
                            try {
                                var3_8.printStackTrace();
                                if (var5_12 == null) break block23;
                            }
                            catch (Throwable var1_6) {
                                // empty catch block
                                break block20;
                            }
                            var5_12.close();
                        }
                        if (var4_10 == null) continue;
                    }
                    var4_10.close();
                    continue;
                }
                if (var5_12 != null) {
                    var5_12.close();
                }
                if (var4_10 != null) {
                    var4_10.close();
                }
                throw var1_4;
            }
        }
    }

    /*
     * WARNING - void declaration
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final void e() {
        void var2_5;
        Object object;
        block5: {
            Object object2;
            Object object3;
            String string2;
            UploadLoggerManager uploadLoggerManager;
            object = Utils.a();
            if (object == null) return;
            object = null;
            try {
                uploadLoggerManager = a;
                string2 = uploadLoggerManager.f();
                object3 = new StringBuilder();
                object2 = "headerInfo ";
                ((StringBuilder)object3).append((String)object2);
                ((StringBuilder)object3).append(string2);
                object3 = c.a;
                object3 = ((c)object3).c();
                object3 = object3 != null ? ((b)object3).d() : null;
            }
            catch (Throwable throwable) {
                break block5;
            }
            object2 = new File((String)object3);
            boolean bl = ((File)object2).exists();
            if (!bl) {
                ((File)object2).mkdirs();
            }
            long l8 = System.currentTimeMillis();
            object2 = new Date(l8);
            Object object4 = "yyyy-MM-dd";
            Object object5 = Locale.getDefault();
            Object object6 = new SimpleDateFormat((String)object4, (Locale)object5);
            object6 = ((DateFormat)object6).format((Date)object2);
            object5 = File.separator;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append((String)object3);
            stringBuilder.append((String)object5);
            object3 = "deviceInfo";
            stringBuilder.append((String)object3);
            stringBuilder.append((String)object6);
            object3 = ".txt";
            stringBuilder.append((String)object3);
            object3 = stringBuilder.toString();
            object4 = new File((String)object3);
            boolean bl2 = true;
            object5 = new FileWriter((File)object4, bl2);
            object6 = new BufferedWriter((Writer)object5);
            object3 = new PrintWriter((Writer)object6);
            try {
                object6 = "yyyy-MM-dd hh-mm-ss";
                object4 = Locale.getDefault();
                object = new SimpleDateFormat((String)object6, (Locale)object4);
                object = ((DateFormat)object).format((Date)object2);
                ((PrintWriter)object3).println((String)object);
                object = new StringBuilder();
                object2 = "headerInfo = ";
                ((StringBuilder)object).append((String)object2);
                ((StringBuilder)object).append(string2);
                object = ((StringBuilder)object).toString();
                ((PrintWriter)object3).println((String)object);
                uploadLoggerManager.j((PrintWriter)object3);
                ((PrintWriter)object3).close();
                return;
            }
            catch (Throwable throwable) {
                object = object3;
            }
        }
        if (object == null) throw var2_5;
        ((PrintWriter)object).close();
        throw var2_5;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private final String f() {
        Object object;
        Object object2 = null;
        try {
            object = Result.Companion;
        }
        catch (Throwable throwable) {}
        object = c.a;
        object = ((c)object).c();
        if (object == null) return object2;
        try {
            object2 = ((b)object).a();
            return object2;
        }
        finally {
            return object2;
        }
    }

    private final ActivityManager.MemoryInfo h(Context object) {
        object = ((Context)object).getSystemService("activity");
        Intrinsics.f(object, "null cannot be cast to non-null type android.app.ActivityManager");
        object = (ActivityManager)object;
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        ((ActivityManager)object).getMemoryInfo(memoryInfo);
        return memoryInfo;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final void j(PrintWriter object) {
        block4: {
            Throwable throwable2;
            block3: {
                CharSequence charSequence;
                String string2;
                String string3;
                String string4;
                String string5;
                String string6;
                String string7;
                int n8;
                String string8;
                String string9;
                String string10;
                String string11;
                Object object2;
                block2: {
                    try {
                        object2 = Result.Companion;
                        object2 = Utils.a();
                        string11 = "getApp()";
                        Intrinsics.g(object2, string11);
                        object2 = this.h((Context)object2);
                        long l8 = ((ActivityManager.MemoryInfo)object2).totalMem;
                        int n9 = 2;
                        string11 = com.blankj.utilcode.util.i.b(l8, n9);
                        long l9 = ((ActivityManager.MemoryInfo)object2).availMem;
                        string10 = com.blankj.utilcode.util.i.b(l9, n9);
                        l9 = ((ActivityManager.MemoryInfo)object2).threshold;
                        object2 = com.blankj.utilcode.util.i.b(l9, n9);
                        long l10 = w.b();
                        string9 = com.blankj.utilcode.util.i.a(l10);
                        l9 = w.a();
                        string8 = com.blankj.utilcode.util.i.a(l9);
                        Runtime runtime = Runtime.getRuntime();
                        n8 = runtime.availableProcessors();
                        string7 = " coreSize=";
                        string6 = " availableSize=";
                        string5 = " totalSize=";
                        string4 = " threshold=";
                        string3 = " availMem=";
                        string2 = "memoryInfo totalMem=";
                        if (object == null) break block2;
                        charSequence = new StringBuilder();
                        ((StringBuilder)charSequence).append(string2);
                        ((StringBuilder)charSequence).append(string11);
                        ((StringBuilder)charSequence).append(string3);
                        ((StringBuilder)charSequence).append(string10);
                        ((StringBuilder)charSequence).append(string4);
                        ((StringBuilder)charSequence).append((String)object2);
                        ((StringBuilder)charSequence).append(string5);
                        ((StringBuilder)charSequence).append(string9);
                        ((StringBuilder)charSequence).append(string6);
                        ((StringBuilder)charSequence).append(string8);
                        ((StringBuilder)charSequence).append(string7);
                        ((StringBuilder)charSequence).append(n8);
                        charSequence = ((StringBuilder)charSequence).toString();
                        ((PrintWriter)object).println((String)charSequence);
                    }
                    catch (Throwable throwable2) {
                        break block3;
                    }
                }
                object = "UploadLoggerManager";
                charSequence = new StringBuilder();
                ((StringBuilder)charSequence).append(string2);
                ((StringBuilder)charSequence).append(string11);
                ((StringBuilder)charSequence).append(string3);
                ((StringBuilder)charSequence).append(string10);
                ((StringBuilder)charSequence).append(string4);
                ((StringBuilder)charSequence).append((String)object2);
                ((StringBuilder)charSequence).append(string5);
                ((StringBuilder)charSequence).append(string9);
                ((StringBuilder)charSequence).append(string6);
                ((StringBuilder)charSequence).append(string8);
                ((StringBuilder)charSequence).append(string7);
                ((StringBuilder)charSequence).append(n8);
                object2 = ((StringBuilder)charSequence).toString();
                int n10 = Log.d((String)object, (String)object2);
                object = n10;
                object = Result.constructor-impl(object);
                break block4;
            }
            Result$Companion result$Companion = Result.Companion;
            object = Result.constructor-impl(ResultKt.a(throwable2));
        }
        Result.exceptionOrNull-impl(object);
    }

    public static /* synthetic */ void l(UploadLoggerManager uploadLoggerManager, a a9, int n8, Object object) {
        if ((n8 &= 1) != 0) {
            a9 = null;
        }
        uploadLoggerManager.k(a9);
    }

    private final void m(String object, String string2, String string3, a object2, String string4, Function1 function1) {
        n0 n02 = o0.a(y0.b());
        UploadLoggerManager$reportUploadLogsResult$1 uploadLoggerManager$reportUploadLogsResult$1 = new UploadLoggerManager$reportUploadLogsResult$1((String)object, string4, (a)object2, string2, function1, string3, null);
        object = n02;
        object2 = uploadLoggerManager$reportUploadLogsResult$1;
        int n8 = 3;
        i.d(n02, null, null, uploadLoggerManager$reportUploadLogsResult$1, n8, null);
    }

    private final void n() {
        n0 n02 = o0.a(y0.b());
        UploadLoggerManager$requestConfig$1 uploadLoggerManager$requestConfig$1 = new UploadLoggerManager$requestConfig$1(null);
        i.d(n02, null, null, uploadLoggerManager$requestConfig$1, 3, null);
    }

    public final void g() {
        boolean bl;
        boolean bl2;
        b b9 = c.a.c();
        if (b9 != null && (bl2 = b9.i()) == (bl = true)) {
            this.n();
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void i(a a9) {
        synchronized (this) {
            block7: {
                Throwable throwable22222;
                Object object = c.a;
                object = ((c)object).c();
                object = object != null ? ((b)object).d() : null;
                Object object2 = new File((String)object);
                object2 = ((File)object2).getParentFile();
                if (object2 != null && (object2 = ((File)object2).getPath()) != null) {
                    Object object3 = File.separator;
                    Serializable serializable = new StringBuilder();
                    serializable.append((String)object2);
                    serializable.append((String)object3);
                    object2 = "logger.zip";
                    serializable.append((String)object2);
                    object2 = serializable.toString();
                    object3 = new File((String)object2);
                    boolean bl = ((File)object3).exists();
                    if (bl) {
                        ((File)object3).delete();
                    }
                    object3 = ew.b.a;
                    serializable = new UploadLoggerManager$packLoggerFile$1$1((String)object2, a9, (String)object);
                    ((ew.b)object3).a((String)object, (String)object2, (Function1)((Object)serializable));
                }
                break block7;
                {
                    catch (Throwable throwable22222) {
                    }
                    catch (Exception exception) {}
                    if (a9 == null) break block7;
                    String string2 = "";
                    String string3 = "packLoggerFile() \u5f02\u5e38";
                    String string4 = "";
                    int n8 = 8;
                    a a10 = a9;
                    {
                        a$a.a(a9, string2, string3, string4, null, n8, null);
                        break block7;
                    }
                }
                throw throwable22222;
            }
            return;
        }
    }

    public final void k(a a9) {
        block3: {
            this.d();
            this.e();
            try {
                this.i(a9);
            }
            catch (Exception exception) {
                if (a9 == null) break block3;
                int n8 = 8;
                String string2 = "";
                String string3 = "";
                String string4 = "";
                a$a.a(a9, string2, string3, string4, null, n8, null);
            }
        }
    }
}

