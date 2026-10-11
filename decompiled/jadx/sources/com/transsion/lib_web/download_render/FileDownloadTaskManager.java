package com.transsion.lib_web.download_render;

import android.app.Application;
import com.cloud.tmc.offline.download.constants.OfflineConstantsKt;
import com.tn.lib.logger.xlog.LogType;
import com.transsion.lib_web.download_render.init.b;
import gm.i;
import hj.j;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.m1;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.sync.g;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import mg.c;

/* compiled from: source */
public final class FileDownloadTaskManager {

    /* renamed from: a  reason: collision with root package name */
    public static final FileDownloadTaskManager f55104a = new FileDownloadTaskManager();

    /* renamed from: b  reason: collision with root package name */
    private static final AtomicBoolean f55105b = new AtomicBoolean(false);

    /* renamed from: c  reason: collision with root package name */
    private static AtomicLong f55106c = new AtomicLong(1);
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public static final kotlinx.coroutines.sync.a f55107d = g.b(false, 1, (Object) null);

    /* renamed from: e  reason: collision with root package name */
    private static final n0 f55108e;

    /* renamed from: f  reason: collision with root package name */
    private static final n0 f55109f = o0.a(y0.b());
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public static final LinkedHashMap f55110g = new LinkedHashMap();
    /* access modifiers changed from: private */

    /* renamed from: h  reason: collision with root package name */
    public static final AtomicBoolean f55111h = new AtomicBoolean(false);
    /* access modifiers changed from: private */

    /* renamed from: i  reason: collision with root package name */
    public static String f55112i;

    /* renamed from: j  reason: collision with root package name */
    private static d f55113j = new a();
    /* access modifiers changed from: private */

    /* renamed from: k  reason: collision with root package name */
    public static final List f55114k = new ArrayList();

    /* compiled from: source */
    public static final class a implements d {
        a() {
        }

        public void a(String str) {
            Intrinsics.h(str, "url");
            FileDownloadTaskManager.f55112i = str;
        }

        public void b() {
            FileDownloadTaskManager.f55112i = null;
        }
    }

    static {
        ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor();
        Intrinsics.g(newSingleThreadExecutor, "newSingleThreadExecutor(...)");
        f55108e = o0.a(m1.c(newSingleThreadExecutor));
    }

    private FileDownloadTaskManager() {
    }

    private final void k() {
        i iVar = i.f61582a;
        AtomicBoolean atomicBoolean = f55111h;
        boolean z10 = atomicBoolean.get();
        iVar.a("DR_FileDownloadTaskManager", "<startDownloadExecution> isDownloadRunning value: " + z10 + ", if value is true -> can't load download");
        if (atomicBoolean.compareAndSet(false, true)) {
            t1 unused = k.d(f55109f, (CoroutineContext) null, (CoroutineStart) null, new FileDownloadTaskManager$startDownloadExecution$1((Continuation<? super FileDownloadTaskManager$startDownloadExecution$1>) null), 3, (Object) null);
        }
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x0044  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x0080 A[Catch:{ all -> 0x00e3 }] */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x0158 A[Catch:{ all -> 0x00e3 }] */
    /* JADX WARNING: Removed duplicated region for block: B:62:0x018c A[SYNTHETIC, Splitter:B:62:0x018c] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x002a  */
    /* JADX WARNING: Removed duplicated region for block: B:91:0x0224 A[Catch:{ all -> 0x00e3 }, LOOP:4: B:89:0x021e->B:91:0x0224, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:95:0x02b4 A[Catch:{ all -> 0x00e3 }, LOOP:5: B:93:0x02ae->B:95:0x02b4, LOOP_END] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object m(java.util.List r22, kotlin.coroutines.Continuation r23) {
        /*
            r21 = this;
            r1 = r21
            r0 = r23
            r2 = 1
            boolean r3 = r0 instanceof com.transsion.lib_web.download_render.FileDownloadTaskManager$updateTask$1
            if (r3 == 0) goto L_0x0018
            r3 = r0
            com.transsion.lib_web.download_render.FileDownloadTaskManager$updateTask$1 r3 = (com.transsion.lib_web.download_render.FileDownloadTaskManager$updateTask$1) r3
            int r4 = r3.label
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            r6 = r4 & r5
            if (r6 == 0) goto L_0x0018
            int r4 = r4 - r5
            r3.label = r4
            goto L_0x001d
        L_0x0018:
            com.transsion.lib_web.download_render.FileDownloadTaskManager$updateTask$1 r3 = new com.transsion.lib_web.download_render.FileDownloadTaskManager$updateTask$1
            r3.<init>(r1, r0)
        L_0x001d:
            java.lang.Object r0 = r3.result
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r5 = r3.label
            java.lang.String r6 = "DR_FileDownloadTaskManager"
            r7 = 0
            if (r5 == 0) goto L_0x0044
            if (r5 != r2) goto L_0x003c
            java.lang.Object r4 = r3.L$2
            kotlinx.coroutines.sync.a r4 = (kotlinx.coroutines.sync.a) r4
            java.lang.Object r5 = r3.L$1
            java.util.List r5 = (java.util.List) r5
            java.lang.Object r3 = r3.L$0
            com.transsion.lib_web.download_render.FileDownloadTaskManager r3 = (com.transsion.lib_web.download_render.FileDownloadTaskManager) r3
            kotlin.ResultKt.b(r0)
            goto L_0x0063
        L_0x003c:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r2)
            throw r0
        L_0x0044:
            kotlin.ResultKt.b(r0)
            gm.i r0 = gm.i.f61582a
            java.lang.String r5 = "<updateTask> start"
            r0.a(r6, r5)
            kotlinx.coroutines.sync.a r0 = f55107d
            r3.L$0 = r1
            r5 = r22
            r3.L$1 = r5
            r3.L$2 = r0
            r3.label = r2
            java.lang.Object r3 = r0.h(r7, r3)
            if (r3 != r4) goto L_0x0061
            return r4
        L_0x0061:
            r4 = r0
            r3 = r1
        L_0x0063:
            java.util.LinkedHashSet r0 = new java.util.LinkedHashSet     // Catch:{ all -> 0x00e3 }
            r0.<init>()     // Catch:{ all -> 0x00e3 }
            java.util.LinkedHashSet r8 = new java.util.LinkedHashSet     // Catch:{ all -> 0x00e3 }
            r8.<init>()     // Catch:{ all -> 0x00e3 }
            java.util.LinkedHashSet r9 = new java.util.LinkedHashSet     // Catch:{ all -> 0x00e3 }
            r9.<init>()     // Catch:{ all -> 0x00e3 }
            r10 = r5
            java.lang.Iterable r10 = (java.lang.Iterable) r10     // Catch:{ all -> 0x00e3 }
            java.util.Iterator r10 = r10.iterator()     // Catch:{ all -> 0x00e3 }
            r11 = 0
        L_0x007a:
            boolean r12 = r10.hasNext()     // Catch:{ all -> 0x00e3 }
            if (r12 == 0) goto L_0x0145
            java.lang.Object r12 = r10.next()     // Catch:{ all -> 0x00e3 }
            int r13 = r11 + 1
            if (r11 >= 0) goto L_0x0090
            kotlin.collections.CollectionsKt.u()     // Catch:{ all -> 0x008c }
            goto L_0x0090
        L_0x008c:
            r0 = move-exception
            r1 = r7
            goto L_0x02d9
        L_0x0090:
            com.transsion.lib_web.download_render.data.PageData r12 = (com.transsion.lib_web.download_render.data.PageData) r12     // Catch:{ all -> 0x00e3 }
            kotlin.jvm.internal.Ref$ObjectRef r14 = new kotlin.jvm.internal.Ref$ObjectRef     // Catch:{ all -> 0x00e3 }
            r14.<init>()     // Catch:{ all -> 0x00e3 }
            kotlin.jvm.internal.Ref$LongRef r15 = new kotlin.jvm.internal.Ref$LongRef     // Catch:{ all -> 0x00e3 }
            r15.<init>()     // Catch:{ all -> 0x00e3 }
            r22 = r3
            r2 = -1
            r15.element = r2     // Catch:{ all -> 0x00e3 }
            java.util.LinkedHashMap r17 = f55110g     // Catch:{ all -> 0x00e3 }
            java.util.Set r17 = r17.entrySet()     // Catch:{ all -> 0x00e3 }
            java.util.Iterator r17 = r17.iterator()     // Catch:{ all -> 0x00e3 }
        L_0x00ac:
            boolean r18 = r17.hasNext()     // Catch:{ all -> 0x00e3 }
            if (r18 == 0) goto L_0x00ef
            java.lang.Object r18 = r17.next()     // Catch:{ all -> 0x00e3 }
            java.util.Map$Entry r18 = (java.util.Map.Entry) r18     // Catch:{ all -> 0x00e3 }
            java.lang.Object r19 = r18.getKey()     // Catch:{ all -> 0x00e3 }
            java.lang.Number r19 = (java.lang.Number) r19     // Catch:{ all -> 0x00e3 }
            r20 = r8
            long r7 = r19.longValue()     // Catch:{ all -> 0x00e3 }
            java.lang.Object r18 = r18.getValue()     // Catch:{ all -> 0x00e3 }
            r2 = r18
            jm.a r2 = (jm.a) r2     // Catch:{ all -> 0x00e3 }
            com.transsion.lib_web.download_render.data.PageData r3 = r2.a()     // Catch:{ all -> 0x00e3 }
            java.lang.String r3 = r3.getUrl()     // Catch:{ all -> 0x00e3 }
            java.lang.String r1 = r12.getUrl()     // Catch:{ all -> 0x00e3 }
            boolean r1 = kotlin.jvm.internal.Intrinsics.c(r3, r1)     // Catch:{ all -> 0x00e3 }
            if (r1 == 0) goto L_0x00e7
            r14.element = r2     // Catch:{ all -> 0x00e3 }
            r15.element = r7     // Catch:{ all -> 0x00e3 }
            goto L_0x00e7
        L_0x00e3:
            r0 = move-exception
            r1 = 0
            goto L_0x02d9
        L_0x00e7:
            r1 = r21
            r8 = r20
            r2 = -1
            r7 = 0
            goto L_0x00ac
        L_0x00ef:
            r20 = r8
            long r1 = r15.element     // Catch:{ all -> 0x00e3 }
            r7 = -1
            int r1 = (r1 > r7 ? 1 : (r1 == r7 ? 0 : -1))
            if (r1 != 0) goto L_0x0103
            java.lang.Integer r1 = kotlin.coroutines.jvm.internal.Boxing.d(r11)     // Catch:{ all -> 0x00e3 }
            r9.add(r1)     // Catch:{ all -> 0x00e3 }
        L_0x0100:
            r2 = r20
            goto L_0x013b
        L_0x0103:
            java.lang.String r1 = r12.getVersionCode()     // Catch:{ all -> 0x00e3 }
            T r2 = r14.element     // Catch:{ all -> 0x00e3 }
            jm.a r2 = (jm.a) r2     // Catch:{ all -> 0x00e3 }
            if (r2 == 0) goto L_0x0118
            com.transsion.lib_web.download_render.data.PageData r2 = r2.a()     // Catch:{ all -> 0x00e3 }
            if (r2 == 0) goto L_0x0118
            java.lang.String r2 = r2.getVersionCode()     // Catch:{ all -> 0x00e3 }
            goto L_0x0119
        L_0x0118:
            r2 = 0
        L_0x0119:
            boolean r1 = kotlin.jvm.internal.Intrinsics.c(r1, r2)     // Catch:{ all -> 0x00e3 }
            if (r1 != 0) goto L_0x0130
            long r1 = r15.element     // Catch:{ all -> 0x00e3 }
            java.lang.Long r1 = kotlin.coroutines.jvm.internal.Boxing.e(r1)     // Catch:{ all -> 0x00e3 }
            r0.add(r1)     // Catch:{ all -> 0x00e3 }
            java.lang.Integer r1 = kotlin.coroutines.jvm.internal.Boxing.d(r11)     // Catch:{ all -> 0x00e3 }
            r9.add(r1)     // Catch:{ all -> 0x00e3 }
            goto L_0x0100
        L_0x0130:
            long r1 = r15.element     // Catch:{ all -> 0x00e3 }
            java.lang.Long r1 = kotlin.coroutines.jvm.internal.Boxing.e(r1)     // Catch:{ all -> 0x00e3 }
            r2 = r20
            r2.add(r1)     // Catch:{ all -> 0x00e3 }
        L_0x013b:
            r1 = r21
            r3 = r22
            r8 = r2
            r11 = r13
            r2 = 1
            r7 = 0
            goto L_0x007a
        L_0x0145:
            r22 = r3
            r2 = r8
            java.util.LinkedHashMap r1 = f55110g     // Catch:{ all -> 0x00e3 }
            java.util.Set r1 = r1.entrySet()     // Catch:{ all -> 0x00e3 }
            java.util.Iterator r1 = r1.iterator()     // Catch:{ all -> 0x00e3 }
        L_0x0152:
            boolean r3 = r1.hasNext()     // Catch:{ all -> 0x00e3 }
            if (r3 == 0) goto L_0x017a
            java.lang.Object r3 = r1.next()     // Catch:{ all -> 0x00e3 }
            java.util.Map$Entry r3 = (java.util.Map.Entry) r3     // Catch:{ all -> 0x00e3 }
            java.lang.Object r3 = r3.getKey()     // Catch:{ all -> 0x00e3 }
            java.lang.Number r3 = (java.lang.Number) r3     // Catch:{ all -> 0x00e3 }
            long r7 = r3.longValue()     // Catch:{ all -> 0x00e3 }
            java.lang.Long r3 = kotlin.coroutines.jvm.internal.Boxing.e(r7)     // Catch:{ all -> 0x00e3 }
            boolean r3 = r2.contains(r3)     // Catch:{ all -> 0x00e3 }
            if (r3 != 0) goto L_0x0152
            java.lang.Long r3 = kotlin.coroutines.jvm.internal.Boxing.e(r7)     // Catch:{ all -> 0x00e3 }
            r0.add(r3)     // Catch:{ all -> 0x00e3 }
            goto L_0x0152
        L_0x017a:
            java.util.Iterator r0 = r0.iterator()     // Catch:{ all -> 0x00e3 }
        L_0x017e:
            boolean r1 = r0.hasNext()     // Catch:{ all -> 0x00e3 }
            java.lang.String r2 = ", manifestUrl:"
            java.lang.String r3 = ", priority:"
            java.lang.String r7 = ", versionCode:"
            java.lang.String r8 = ", url:"
            if (r1 == 0) goto L_0x021a
            java.lang.Object r1 = r0.next()     // Catch:{ all -> 0x00e3 }
            java.lang.Number r1 = (java.lang.Number) r1     // Catch:{ all -> 0x00e3 }
            long r10 = r1.longValue()     // Catch:{ all -> 0x00e3 }
            java.util.LinkedHashMap r1 = f55110g     // Catch:{ all -> 0x00e3 }
            java.lang.Long r10 = kotlin.coroutines.jvm.internal.Boxing.e(r10)     // Catch:{ all -> 0x00e3 }
            java.lang.Object r1 = r1.remove(r10)     // Catch:{ all -> 0x00e3 }
            jm.a r1 = (jm.a) r1     // Catch:{ all -> 0x00e3 }
            gm.i r10 = gm.i.f61582a     // Catch:{ all -> 0x00e3 }
            if (r1 == 0) goto L_0x01af
            long r11 = r1.b()     // Catch:{ all -> 0x00e3 }
            java.lang.Long r11 = kotlin.coroutines.jvm.internal.Boxing.e(r11)     // Catch:{ all -> 0x00e3 }
            goto L_0x01b0
        L_0x01af:
            r11 = 0
        L_0x01b0:
            if (r1 == 0) goto L_0x01bd
            com.transsion.lib_web.download_render.data.PageData r12 = r1.a()     // Catch:{ all -> 0x00e3 }
            if (r12 == 0) goto L_0x01bd
            java.lang.String r12 = r12.getUrl()     // Catch:{ all -> 0x00e3 }
            goto L_0x01be
        L_0x01bd:
            r12 = 0
        L_0x01be:
            if (r1 == 0) goto L_0x01cb
            com.transsion.lib_web.download_render.data.PageData r13 = r1.a()     // Catch:{ all -> 0x00e3 }
            if (r13 == 0) goto L_0x01cb
            java.lang.String r13 = r13.getVersionCode()     // Catch:{ all -> 0x00e3 }
            goto L_0x01cc
        L_0x01cb:
            r13 = 0
        L_0x01cc:
            if (r1 == 0) goto L_0x01d9
            com.transsion.lib_web.download_render.data.PageData r14 = r1.a()     // Catch:{ all -> 0x00e3 }
            if (r14 == 0) goto L_0x01d9
            java.lang.Long r14 = r14.getPriority()     // Catch:{ all -> 0x00e3 }
            goto L_0x01da
        L_0x01d9:
            r14 = 0
        L_0x01da:
            if (r1 == 0) goto L_0x01e7
            com.transsion.lib_web.download_render.data.PageData r1 = r1.a()     // Catch:{ all -> 0x00e3 }
            if (r1 == 0) goto L_0x01e7
            java.lang.String r1 = r1.getManifestUrl()     // Catch:{ all -> 0x00e3 }
            goto L_0x01e8
        L_0x01e7:
            r1 = 0
        L_0x01e8:
            java.lang.StringBuilder r15 = new java.lang.StringBuilder     // Catch:{ all -> 0x00e3 }
            r15.<init>()     // Catch:{ all -> 0x00e3 }
            r16 = r0
            java.lang.String r0 = "<updateTask> downloadTaskQueue 移除掉的任务 taskId: "
            r15.append(r0)     // Catch:{ all -> 0x00e3 }
            r15.append(r11)     // Catch:{ all -> 0x00e3 }
            r15.append(r8)     // Catch:{ all -> 0x00e3 }
            r15.append(r12)     // Catch:{ all -> 0x00e3 }
            r15.append(r7)     // Catch:{ all -> 0x00e3 }
            r15.append(r13)     // Catch:{ all -> 0x00e3 }
            r15.append(r3)     // Catch:{ all -> 0x00e3 }
            r15.append(r14)     // Catch:{ all -> 0x00e3 }
            r15.append(r2)     // Catch:{ all -> 0x00e3 }
            r15.append(r1)     // Catch:{ all -> 0x00e3 }
            java.lang.String r0 = r15.toString()     // Catch:{ all -> 0x00e3 }
            r10.a(r6, r0)     // Catch:{ all -> 0x00e3 }
            r0 = r16
            goto L_0x017e
        L_0x021a:
            java.util.Iterator r0 = r9.iterator()     // Catch:{ all -> 0x00e3 }
        L_0x021e:
            boolean r1 = r0.hasNext()     // Catch:{ all -> 0x00e3 }
            if (r1 == 0) goto L_0x0291
            java.lang.Object r1 = r0.next()     // Catch:{ all -> 0x00e3 }
            java.lang.Number r1 = (java.lang.Number) r1     // Catch:{ all -> 0x00e3 }
            int r1 = r1.intValue()     // Catch:{ all -> 0x00e3 }
            java.util.concurrent.atomic.AtomicLong r9 = f55106c     // Catch:{ all -> 0x00e3 }
            r10 = 1
            long r9 = r9.getAndAdd(r10)     // Catch:{ all -> 0x00e3 }
            java.lang.Object r1 = r5.get(r1)     // Catch:{ all -> 0x00e3 }
            com.transsion.lib_web.download_render.data.PageData r1 = (com.transsion.lib_web.download_render.data.PageData) r1     // Catch:{ all -> 0x00e3 }
            gm.i r11 = gm.i.f61582a     // Catch:{ all -> 0x00e3 }
            java.lang.String r12 = r1.getUrl()     // Catch:{ all -> 0x00e3 }
            java.lang.String r13 = r1.getVersionCode()     // Catch:{ all -> 0x00e3 }
            java.lang.Long r14 = r1.getPriority()     // Catch:{ all -> 0x00e3 }
            java.lang.String r15 = r1.getManifestUrl()     // Catch:{ all -> 0x00e3 }
            r16 = r0
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch:{ all -> 0x00e3 }
            r0.<init>()     // Catch:{ all -> 0x00e3 }
            r17 = r5
            java.lang.String r5 = "<updateTask> downloadTaskQueue 添加新任务 taskId: "
            r0.append(r5)     // Catch:{ all -> 0x00e3 }
            r0.append(r9)     // Catch:{ all -> 0x00e3 }
            r0.append(r8)     // Catch:{ all -> 0x00e3 }
            r0.append(r12)     // Catch:{ all -> 0x00e3 }
            r0.append(r7)     // Catch:{ all -> 0x00e3 }
            r0.append(r13)     // Catch:{ all -> 0x00e3 }
            r0.append(r3)     // Catch:{ all -> 0x00e3 }
            r0.append(r14)     // Catch:{ all -> 0x00e3 }
            r0.append(r2)     // Catch:{ all -> 0x00e3 }
            r0.append(r15)     // Catch:{ all -> 0x00e3 }
            java.lang.String r0 = r0.toString()     // Catch:{ all -> 0x00e3 }
            r11.a(r6, r0)     // Catch:{ all -> 0x00e3 }
            java.lang.Long r0 = kotlin.coroutines.jvm.internal.Boxing.e(r9)     // Catch:{ all -> 0x00e3 }
            java.util.LinkedHashMap r5 = f55110g     // Catch:{ all -> 0x00e3 }
            jm.a r11 = new jm.a     // Catch:{ all -> 0x00e3 }
            r11.<init>(r9, r1)     // Catch:{ all -> 0x00e3 }
            r5.put(r0, r11)     // Catch:{ all -> 0x00e3 }
            r0 = r16
            r5 = r17
            goto L_0x021e
        L_0x0291:
            java.util.LinkedHashMap r0 = f55110g     // Catch:{ all -> 0x00e3 }
            java.util.Collection r1 = r0.values()     // Catch:{ all -> 0x00e3 }
            java.lang.String r2 = "<get-values>(...)"
            kotlin.jvm.internal.Intrinsics.g(r1, r2)     // Catch:{ all -> 0x00e3 }
            java.lang.Iterable r1 = (java.lang.Iterable) r1     // Catch:{ all -> 0x00e3 }
            com.transsion.lib_web.download_render.FileDownloadTaskManager$updateTask$lambda$9$$inlined$sortedByDescending$1 r2 = new com.transsion.lib_web.download_render.FileDownloadTaskManager$updateTask$lambda$9$$inlined$sortedByDescending$1     // Catch:{ all -> 0x00e3 }
            r2.<init>()     // Catch:{ all -> 0x00e3 }
            java.util.List r1 = kotlin.collections.CollectionsKt.I0(r1, r2)     // Catch:{ all -> 0x00e3 }
            r0.clear()     // Catch:{ all -> 0x00e3 }
            java.util.Iterator r0 = r1.iterator()     // Catch:{ all -> 0x00e3 }
        L_0x02ae:
            boolean r1 = r0.hasNext()     // Catch:{ all -> 0x00e3 }
            if (r1 == 0) goto L_0x02cd
            java.lang.Object r1 = r0.next()     // Catch:{ all -> 0x00e3 }
            java.lang.String r2 = "next(...)"
            kotlin.jvm.internal.Intrinsics.g(r1, r2)     // Catch:{ all -> 0x00e3 }
            jm.a r1 = (jm.a) r1     // Catch:{ all -> 0x00e3 }
            java.util.LinkedHashMap r2 = f55110g     // Catch:{ all -> 0x00e3 }
            long r5 = r1.b()     // Catch:{ all -> 0x00e3 }
            java.lang.Long r3 = kotlin.coroutines.jvm.internal.Boxing.e(r5)     // Catch:{ all -> 0x00e3 }
            r2.put(r3, r1)     // Catch:{ all -> 0x00e3 }
            goto L_0x02ae
        L_0x02cd:
            kotlin.Unit r0 = kotlin.Unit.f74408a     // Catch:{ all -> 0x00e3 }
            r1 = 0
            r4.unlock(r1)
            r22.k()
            kotlin.Unit r0 = kotlin.Unit.f74408a
            return r0
        L_0x02d9:
            r4.unlock(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.lib_web.download_render.FileDownloadTaskManager.m(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void g(List list) {
        if (!f55105b.get()) {
            i.f61582a.b("DR_FileDownloadTaskManager", "<executeTask> fail, plz init first");
            return;
        }
        if (list != null) {
            if (list.isEmpty()) {
                list = null;
            }
            if (!(list == null || k.d(f55108e, (CoroutineContext) null, (CoroutineStart) null, new FileDownloadTaskManager$executeTask$2$1(list, (Continuation<? super FileDownloadTaskManager$executeTask$2$1>) null), 3, (Object) null) == null)) {
                return;
            }
        }
        i.f61582a.f("DR_FileDownloadTaskManager", "<executeTask> fail: h5Pages is null or empty");
        Unit unit = Unit.f74408a;
    }

    public final d h() {
        return f55113j;
    }

    public final String i() {
        return f55112i;
    }

    public final void j(Application application, boolean z10, boolean z11, boolean z12, j jVar, String str) {
        Application application2 = application;
        Intrinsics.h(application, "context");
        Intrinsics.h(jVar, OfflineConstantsKt.TRIGGER_API);
        Intrinsics.h(str, "path");
        if (z11) {
            c.a.g(c.f27403a, application, LogType.TYPE_LOGCAT, z12, (String) null, 0, 24, (Object) null);
        }
        if (f55105b.compareAndSet(false, true)) {
            i.f61582a.a("DR_FileDownloadTaskManager", "<init> start");
            t1 unused = k.d(f55108e, (CoroutineContext) null, (CoroutineStart) null, new FileDownloadTaskManager$init$1(str, application, z10, jVar, (Continuation<? super FileDownloadTaskManager$init$1>) null), 3, (Object) null);
            return;
        }
        i.f61582a.f("DR_FileDownloadTaskManager", "<init> already done");
    }

    public final void l() {
        new b().invoke();
    }
}
