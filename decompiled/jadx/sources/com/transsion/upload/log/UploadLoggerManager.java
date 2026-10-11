package com.transsion.upload.log;

import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.util.Log;
import com.blankj.utilcode.util.Utils;
import com.blankj.utilcode.util.i;
import com.blankj.utilcode.util.w;
import com.transsion.upload.bean.UploadTstTokenStorageType;
import cw.a;
import cw.b;
import cw.c;
import java.io.File;
import java.io.PrintWriter;
import kotlin.KotlinNothingValueException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;

/* compiled from: source */
public final class UploadLoggerManager {

    /* renamed from: a  reason: collision with root package name */
    public static final UploadLoggerManager f68772a = new UploadLoggerManager();

    private UploadLoggerManager() {
    }

    /* access modifiers changed from: private */
    public final void c(String str, String str2) {
        String str3;
        try {
            File file = new File(str2);
            if (file.exists()) {
                file.delete();
            }
            File file2 = new File(str);
            if (file2.exists()) {
                b c11 = c.f72861a.c();
                if (c11 != null) {
                    str3 = c11.b();
                } else {
                    str3 = null;
                }
                File[] listFiles = file2.listFiles();
                if (listFiles != null) {
                    for (File file3 : listFiles) {
                        file3.delete();
                        if (!Intrinsics.c(file3.getName(), str3)) {
                            file3.delete();
                        }
                    }
                }
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:49:0x00bc  */
    /* JADX WARNING: Removed duplicated region for block: B:53:0x00c5  */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x00ca  */
    /* JADX WARNING: Removed duplicated region for block: B:62:0x0014 A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void d() {
        /*
            r11 = this;
            cw.c r0 = cw.c.f72861a
            cw.b r0 = r0.c()
            if (r0 == 0) goto L_0x00ce
            java.util.List r0 = r0.c()
            if (r0 == 0) goto L_0x00ce
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.Iterator r0 = r0.iterator()
        L_0x0014:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L_0x00ce
            java.lang.Object r1 = r0.next()
            java.lang.String r1 = (java.lang.String) r1
            android.app.Application r2 = com.blankj.utilcode.util.Utils.a()
            if (r2 == 0) goto L_0x0014
            java.lang.String r3 = "getApp()"
            kotlin.jvm.internal.Intrinsics.g(r2, r3)
            r3 = 0
            java.io.File r2 = r2.getDatabasePath(r1)     // Catch:{ Exception -> 0x0047, all -> 0x0043 }
            boolean r4 = r2.exists()     // Catch:{ Exception -> 0x0047, all -> 0x0043 }
            if (r4 == 0) goto L_0x00aa
            cw.c r4 = cw.c.f72861a     // Catch:{ Exception -> 0x0047, all -> 0x0043 }
            cw.b r4 = r4.c()     // Catch:{ Exception -> 0x0047, all -> 0x0043 }
            if (r4 == 0) goto L_0x004b
            java.lang.String r4 = r4.d()     // Catch:{ Exception -> 0x0047, all -> 0x0043 }
            goto L_0x004c
        L_0x0043:
            r0 = move-exception
            r2 = r3
            goto L_0x00c3
        L_0x0047:
            r1 = move-exception
            r2 = r3
            goto L_0x00b7
        L_0x004b:
            r4 = r3
        L_0x004c:
            java.io.File r5 = new java.io.File     // Catch:{ Exception -> 0x0047, all -> 0x0043 }
            r5.<init>(r4)     // Catch:{ Exception -> 0x0047, all -> 0x0043 }
            boolean r6 = r5.exists()     // Catch:{ Exception -> 0x0047, all -> 0x0043 }
            if (r6 != 0) goto L_0x005a
            r5.mkdirs()     // Catch:{ Exception -> 0x0047, all -> 0x0043 }
        L_0x005a:
            r5 = 4096(0x1000, float:5.74E-42)
            byte[] r6 = new byte[r5]     // Catch:{ Exception -> 0x0047, all -> 0x0043 }
            java.io.File r7 = new java.io.File     // Catch:{ Exception -> 0x0047, all -> 0x0043 }
            java.lang.String r8 = java.io.File.separator     // Catch:{ Exception -> 0x0047, all -> 0x0043 }
            java.lang.StringBuilder r9 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0047, all -> 0x0043 }
            r9.<init>()     // Catch:{ Exception -> 0x0047, all -> 0x0043 }
            r9.append(r4)     // Catch:{ Exception -> 0x0047, all -> 0x0043 }
            r9.append(r8)     // Catch:{ Exception -> 0x0047, all -> 0x0043 }
            r9.append(r1)     // Catch:{ Exception -> 0x0047, all -> 0x0043 }
            java.lang.String r1 = r9.toString()     // Catch:{ Exception -> 0x0047, all -> 0x0043 }
            r7.<init>(r1)     // Catch:{ Exception -> 0x0047, all -> 0x0043 }
            java.io.BufferedInputStream r1 = new java.io.BufferedInputStream     // Catch:{ Exception -> 0x0047, all -> 0x0043 }
            java.io.FileInputStream r4 = new java.io.FileInputStream     // Catch:{ Exception -> 0x0047, all -> 0x0043 }
            r4.<init>(r2)     // Catch:{ Exception -> 0x0047, all -> 0x0043 }
            r1.<init>(r4)     // Catch:{ Exception -> 0x0047, all -> 0x0043 }
            java.io.BufferedOutputStream r2 = new java.io.BufferedOutputStream     // Catch:{ Exception -> 0x00a4, all -> 0x00a1 }
            java.io.FileOutputStream r4 = new java.io.FileOutputStream     // Catch:{ Exception -> 0x00a4, all -> 0x00a1 }
            r4.<init>(r7)     // Catch:{ Exception -> 0x00a4, all -> 0x00a1 }
            r2.<init>(r4)     // Catch:{ Exception -> 0x00a4, all -> 0x00a1 }
        L_0x008b:
            r3 = 0
            int r4 = r1.read(r6, r3, r5)     // Catch:{ Exception -> 0x009a, all -> 0x0097 }
            r7 = -1
            if (r4 == r7) goto L_0x009f
            r2.write(r6, r3, r4)     // Catch:{ Exception -> 0x009a, all -> 0x0097 }
            goto L_0x008b
        L_0x0097:
            r0 = move-exception
        L_0x0098:
            r3 = r1
            goto L_0x00c3
        L_0x009a:
            r3 = move-exception
            r10 = r3
            r3 = r1
            r1 = r10
            goto L_0x00b7
        L_0x009f:
            r3 = r1
            goto L_0x00ab
        L_0x00a1:
            r0 = move-exception
            r2 = r3
            goto L_0x0098
        L_0x00a4:
            r2 = move-exception
            r10 = r3
            r3 = r1
            r1 = r2
            r2 = r10
            goto L_0x00b7
        L_0x00aa:
            r2 = r3
        L_0x00ab:
            if (r3 == 0) goto L_0x00b0
            r3.close()
        L_0x00b0:
            if (r2 == 0) goto L_0x0014
        L_0x00b2:
            r2.close()
            goto L_0x0014
        L_0x00b7:
            r1.printStackTrace()     // Catch:{ all -> 0x00c2 }
            if (r3 == 0) goto L_0x00bf
            r3.close()
        L_0x00bf:
            if (r2 == 0) goto L_0x0014
            goto L_0x00b2
        L_0x00c2:
            r0 = move-exception
        L_0x00c3:
            if (r3 == 0) goto L_0x00c8
            r3.close()
        L_0x00c8:
            if (r2 == 0) goto L_0x00cd
            r2.close()
        L_0x00cd:
            throw r0
        L_0x00ce:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.upload.log.UploadLoggerManager.d():void");
    }

    /* JADX WARNING: Removed duplicated region for block: B:20:0x00b5  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void e() {
        /*
            r9 = this;
            android.app.Application r0 = com.blankj.utilcode.util.Utils.a()
            if (r0 == 0) goto L_0x00b9
            r0 = 0
            com.transsion.upload.log.UploadLoggerManager r1 = f68772a     // Catch:{ all -> 0x0027 }
            java.lang.String r2 = r1.f()     // Catch:{ all -> 0x0027 }
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ all -> 0x0027 }
            r3.<init>()     // Catch:{ all -> 0x0027 }
            java.lang.String r4 = "headerInfo "
            r3.append(r4)     // Catch:{ all -> 0x0027 }
            r3.append(r2)     // Catch:{ all -> 0x0027 }
            cw.c r3 = cw.c.f72861a     // Catch:{ all -> 0x0027 }
            cw.b r3 = r3.c()     // Catch:{ all -> 0x0027 }
            if (r3 == 0) goto L_0x002a
            java.lang.String r3 = r3.d()     // Catch:{ all -> 0x0027 }
            goto L_0x002b
        L_0x0027:
            r1 = move-exception
            goto L_0x00b3
        L_0x002a:
            r3 = r0
        L_0x002b:
            java.io.File r4 = new java.io.File     // Catch:{ all -> 0x0027 }
            r4.<init>(r3)     // Catch:{ all -> 0x0027 }
            boolean r5 = r4.exists()     // Catch:{ all -> 0x0027 }
            if (r5 != 0) goto L_0x0039
            r4.mkdirs()     // Catch:{ all -> 0x0027 }
        L_0x0039:
            java.util.Date r4 = new java.util.Date     // Catch:{ all -> 0x0027 }
            long r5 = java.lang.System.currentTimeMillis()     // Catch:{ all -> 0x0027 }
            r4.<init>(r5)     // Catch:{ all -> 0x0027 }
            java.text.SimpleDateFormat r5 = new java.text.SimpleDateFormat     // Catch:{ all -> 0x0027 }
            java.lang.String r6 = "yyyy-MM-dd"
            java.util.Locale r7 = java.util.Locale.getDefault()     // Catch:{ all -> 0x0027 }
            r5.<init>(r6, r7)     // Catch:{ all -> 0x0027 }
            java.lang.String r5 = r5.format(r4)     // Catch:{ all -> 0x0027 }
            java.io.File r6 = new java.io.File     // Catch:{ all -> 0x0027 }
            java.lang.String r7 = java.io.File.separator     // Catch:{ all -> 0x0027 }
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch:{ all -> 0x0027 }
            r8.<init>()     // Catch:{ all -> 0x0027 }
            r8.append(r3)     // Catch:{ all -> 0x0027 }
            r8.append(r7)     // Catch:{ all -> 0x0027 }
            java.lang.String r3 = "deviceInfo"
            r8.append(r3)     // Catch:{ all -> 0x0027 }
            r8.append(r5)     // Catch:{ all -> 0x0027 }
            java.lang.String r3 = ".txt"
            r8.append(r3)     // Catch:{ all -> 0x0027 }
            java.lang.String r3 = r8.toString()     // Catch:{ all -> 0x0027 }
            r6.<init>(r3)     // Catch:{ all -> 0x0027 }
            java.io.PrintWriter r3 = new java.io.PrintWriter     // Catch:{ all -> 0x0027 }
            java.io.BufferedWriter r5 = new java.io.BufferedWriter     // Catch:{ all -> 0x0027 }
            java.io.FileWriter r7 = new java.io.FileWriter     // Catch:{ all -> 0x0027 }
            r8 = 1
            r7.<init>(r6, r8)     // Catch:{ all -> 0x0027 }
            r5.<init>(r7)     // Catch:{ all -> 0x0027 }
            r3.<init>(r5)     // Catch:{ all -> 0x0027 }
            java.text.SimpleDateFormat r0 = new java.text.SimpleDateFormat     // Catch:{ all -> 0x00b1 }
            java.lang.String r5 = "yyyy-MM-dd hh-mm-ss"
            java.util.Locale r6 = java.util.Locale.getDefault()     // Catch:{ all -> 0x00b1 }
            r0.<init>(r5, r6)     // Catch:{ all -> 0x00b1 }
            java.lang.String r0 = r0.format(r4)     // Catch:{ all -> 0x00b1 }
            r3.println(r0)     // Catch:{ all -> 0x00b1 }
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch:{ all -> 0x00b1 }
            r0.<init>()     // Catch:{ all -> 0x00b1 }
            java.lang.String r4 = "headerInfo = "
            r0.append(r4)     // Catch:{ all -> 0x00b1 }
            r0.append(r2)     // Catch:{ all -> 0x00b1 }
            java.lang.String r0 = r0.toString()     // Catch:{ all -> 0x00b1 }
            r3.println(r0)     // Catch:{ all -> 0x00b1 }
            r1.j(r3)     // Catch:{ all -> 0x00b1 }
            r3.close()
            goto L_0x00b9
        L_0x00b1:
            r1 = move-exception
            r0 = r3
        L_0x00b3:
            if (r0 == 0) goto L_0x00b8
            r0.close()
        L_0x00b8:
            throw r1
        L_0x00b9:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.upload.log.UploadLoggerManager.e():void");
    }

    private final String f() {
        try {
            Result.Companion companion = Result.Companion;
            b c11 = c.f72861a.c();
            if (c11 != null) {
                return c11.a();
            }
            return null;
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            if (Result.m4exceptionOrNullimpl(Result.m1constructorimpl(ResultKt.a(th2))) != null) {
                return null;
            }
            throw new KotlinNothingValueException();
        }
    }

    private final ActivityManager.MemoryInfo h(Context context) {
        Object systemService = context.getSystemService("activity");
        Intrinsics.f(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        ((ActivityManager) systemService).getMemoryInfo(memoryInfo);
        return memoryInfo;
    }

    private final void j(PrintWriter printWriter) {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            Application a11 = Utils.a();
            Intrinsics.g(a11, "getApp()");
            ActivityManager.MemoryInfo h11 = h(a11);
            String b11 = i.b(h11.totalMem, 2);
            String b12 = i.b(h11.availMem, 2);
            String b13 = i.b(h11.threshold, 2);
            String a12 = i.a(w.b());
            String a13 = i.a(w.a());
            int availableProcessors = Runtime.getRuntime().availableProcessors();
            if (printWriter != null) {
                printWriter.println("memoryInfo totalMem=" + b11 + " availMem=" + b12 + " threshold=" + b13 + " totalSize=" + a12 + " availableSize=" + a13 + " coreSize=" + availableProcessors);
            }
            obj = Result.m1constructorimpl(Integer.valueOf(Log.d("UploadLoggerManager", "memoryInfo totalMem=" + b11 + " availMem=" + b12 + " threshold=" + b13 + " totalSize=" + a12 + " availableSize=" + a13 + " coreSize=" + availableProcessors)));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m1constructorimpl(ResultKt.a(th2));
        }
        Result.m4exceptionOrNullimpl(obj);
    }

    public static /* synthetic */ void l(UploadLoggerManager uploadLoggerManager, a aVar, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            aVar = null;
        }
        uploadLoggerManager.k(aVar);
    }

    /* access modifiers changed from: private */
    public final void m(String str, String str2, String str3, a aVar, String str4, Function1 function1) {
        t1 unused = k.d(o0.a(y0.b()), (CoroutineContext) null, (CoroutineStart) null, new UploadLoggerManager$reportUploadLogsResult$1(str, str4, aVar, str2, function1, str3, (Continuation<? super UploadLoggerManager$reportUploadLogsResult$1>) null), 3, (Object) null);
    }

    private final void n() {
        t1 unused = k.d(o0.a(y0.b()), (CoroutineContext) null, (CoroutineStart) null, new UploadLoggerManager$requestConfig$1((Continuation<? super UploadLoggerManager$requestConfig$1>) null), 3, (Object) null);
    }

    public final void g() {
        b c11 = c.f72861a.c();
        if (c11 != null && c11.i()) {
            n();
        }
    }

    public final synchronized void i(a aVar) {
        String str;
        String path;
        try {
            b c11 = c.f72861a.c();
            if (c11 != null) {
                str = c11.d();
            } else {
                str = null;
            }
            File parentFile = new File(str).getParentFile();
            if (!(parentFile == null || (path = parentFile.getPath()) == null)) {
                String str2 = path + File.separator + "logger.zip";
                File file = new File(str2);
                if (file.exists()) {
                    file.delete();
                }
                ew.b.f72998a.a(str, str2, new UploadLoggerManager$packLoggerFile$1$1(str2, aVar, str));
            }
        } catch (Exception unused) {
            if (aVar != null) {
                a.C0798a.a(aVar, "", "packLoggerFile() 异常", "", (UploadTstTokenStorageType) null, 8, (Object) null);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final void k(a aVar) {
        try {
            d();
            e();
            i(aVar);
        } catch (Exception unused) {
            if (aVar != null) {
                a.C0798a.a(aVar, "", "", "", (UploadTstTokenStorageType) null, 8, (Object) null);
            }
        }
    }
}
