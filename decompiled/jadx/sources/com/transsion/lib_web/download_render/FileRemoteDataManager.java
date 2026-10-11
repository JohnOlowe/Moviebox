package com.transsion.lib_web.download_render;

import com.tencent.mmkv.MMKV;
import com.transsion.lib_web.download_render.timer.SyncDataTimerTask;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.m1;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import nm.b;
import zg.c;

/* compiled from: source */
public final class FileRemoteDataManager {

    /* renamed from: a  reason: collision with root package name */
    public static final FileRemoteDataManager f55115a = new FileRemoteDataManager();

    /* renamed from: b  reason: collision with root package name */
    private static final AtomicBoolean f55116b = new AtomicBoolean(false);

    /* renamed from: c  reason: collision with root package name */
    private static final b f55117c = new b();

    /* renamed from: d  reason: collision with root package name */
    private static final SyncDataTimerTask f55118d = new SyncDataTimerTask();

    /* renamed from: e  reason: collision with root package name */
    private static final n0 f55119e;

    /* renamed from: f  reason: collision with root package name */
    private static final Lazy f55120f = LazyKt.b(new e());

    /* renamed from: g  reason: collision with root package name */
    private static final Lazy f55121g = LazyKt.b(new f());
    /* access modifiers changed from: private */

    /* renamed from: h  reason: collision with root package name */
    public static final String f55122h = "requestTime";

    /* renamed from: i  reason: collision with root package name */
    private static String f55123i = "wefeed-mobile-bff";

    static {
        ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor();
        Intrinsics.g(newSingleThreadExecutor, "newSingleThreadExecutor(...)");
        f55119e = o0.a(m1.c(newSingleThreadExecutor));
    }

    private FileRemoteDataManager() {
    }

    /* access modifiers changed from: private */
    public static final g f() {
        return (g) c.f2522e.a().h(g.class);
    }

    /* access modifiers changed from: private */
    public final g g() {
        return (g) f55120f.getValue();
    }

    /* access modifiers changed from: private */
    public final MMKV h() {
        Object value = f55121g.getValue();
        Intrinsics.g(value, "getValue(...)");
        return (MMKV) value;
    }

    /* access modifiers changed from: private */
    public static final MMKV j() {
        return MMKV.I("web_file_download_with_render_request");
    }

    public final String i() {
        return f55123i;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0032, code lost:
        if (r8 == null) goto L_0x0034;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void k() {
        /*
            r9 = this;
            com.tencent.mmkv.MMKV r0 = r9.h()     // Catch:{ all -> 0x0069 }
            java.lang.String r1 = f55122h     // Catch:{ all -> 0x0069 }
            r2 = 0
            long r0 = r0.getLong(r1, r2)     // Catch:{ all -> 0x0069 }
            long r2 = java.lang.System.currentTimeMillis()     // Catch:{ all -> 0x0069 }
            long r2 = r2 - r0
            r0 = 3600000(0x36ee80, double:1.7786363E-317)
            sm.f$a r4 = sm.f.f2508c     // Catch:{ all -> 0x0062 }
            sm.f r4 = r4.a()     // Catch:{ all -> 0x0062 }
            java.lang.String r5 = "dr_config"
            r6 = 0
            r7 = 2
            r8 = 0
            com.transsion.mb.config.manager.ConfigBean r4 = sm.f.d(r4, r5, r6, r7, r8)     // Catch:{ all -> 0x0062 }
            if (r4 == 0) goto L_0x0034
            java.lang.String r4 = r4.getValue()     // Catch:{ all -> 0x0062 }
            if (r4 == 0) goto L_0x0034
            boolean r5 = kotlin.text.StringsKt.q0(r4)     // Catch:{ all -> 0x0062 }
            if (r5 != 0) goto L_0x0032
            r8 = r4
        L_0x0032:
            if (r8 != 0) goto L_0x0036
        L_0x0034:
            java.lang.String r8 = "{}"
        L_0x0036:
            java.lang.Class<com.transsion.lib_web.download_render.data.config.ConfigData> r4 = com.transsion.lib_web.download_render.data.config.ConfigData.class
            java.lang.Object r4 = com.blankj.utilcode.util.o.d(r8, r4)     // Catch:{ all -> 0x0062 }
            com.transsion.lib_web.download_render.data.config.ConfigData r4 = (com.transsion.lib_web.download_render.data.config.ConfigData) r4     // Catch:{ all -> 0x0062 }
            long r0 = r4.getRequestMinInterval()     // Catch:{ all -> 0x0062 }
            gm.i r4 = gm.i.f61582a     // Catch:{ all -> 0x0062 }
            java.lang.String r5 = "DR_Config"
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch:{ all -> 0x0062 }
            r6.<init>()     // Catch:{ all -> 0x0062 }
            java.lang.String r7 = "config:"
            r6.append(r7)     // Catch:{ all -> 0x0062 }
            r6.append(r8)     // Catch:{ all -> 0x0062 }
            java.lang.String r7 = ", intervalTime:"
            r6.append(r7)     // Catch:{ all -> 0x0062 }
            r6.append(r0)     // Catch:{ all -> 0x0062 }
            java.lang.String r6 = r6.toString()     // Catch:{ all -> 0x0062 }
            r4.a(r5, r6)     // Catch:{ all -> 0x0062 }
        L_0x0062:
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 <= 0) goto L_0x0069
            r9.m()     // Catch:{ all -> 0x0069 }
        L_0x0069:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.lib_web.download_render.FileRemoteDataManager.k():void");
    }

    public final void l(String str) {
        Intrinsics.h(str, "<set-?>");
        f55123i = str;
    }

    public final void m() {
        t1 unused = k.d(f55119e, (CoroutineContext) null, (CoroutineStart) null, new FileRemoteDataManager$syncData$1((Continuation<? super FileRemoteDataManager$syncData$1>) null), 3, (Object) null);
    }
}
