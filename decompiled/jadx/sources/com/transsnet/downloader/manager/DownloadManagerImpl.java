package com.transsnet.downloader.manager;

import android.app.Application;
import android.os.SystemClock;
import android.text.TextUtils;
import com.blankj.utilcode.util.ThreadUtils;
import com.blankj.utilcode.util.Utils;
import com.cloud.config.utils.XLogUtil;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.therouter.TheRouter;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.baselib.db.AppDatabase;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baselib.db.download.DownloadException;
import com.transsion.postdetailapi.IPostDetailApi;
import com.transsnet.downloader.callback.DownloadTaskStat;
import com.transsnet.downloader.core.DownloadResponseImpl;
import com.transsnet.downloader.core.DownloadTaskImpl;
import com.transsnet.downloader.core.DownloadTaskImpl2;
import com.transsnet.downloader.core.task.DownloadTaskUtil;
import com.transsnet.downloader.core.task.c;
import com.transsnet.downloader.manager.g;
import com.transsnet.downloader.notification.DownloadNotificationUtils;
import com.transsnet.downloader.util.DownloadUtil;
import com.transsnet.downloader.viewmodel.DownloadListManager;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import lg.a;
import lj.m0;
import lj.s0;
import my.e;
import nh.m;
import nh.n;
import ny.b;

/* compiled from: source */
public final class DownloadManagerImpl implements g, c {

    /* renamed from: y  reason: collision with root package name */
    public static final a f2208y = new a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */

    /* renamed from: z  reason: collision with root package name */
    public static final Lazy f2209z = LazyKt.a(LazyThreadSafetyMode.SYNCHRONIZED, new h());
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public String f2210a = "DownloadImp";
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public ConcurrentHashMap f2211b = new ConcurrentHashMap();
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public List f2212c = new CopyOnWriteArrayList();
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public com.transsnet.downloader.core.c f2213d;

    /* renamed from: e  reason: collision with root package name */
    private oy.c f2214e;

    /* renamed from: f  reason: collision with root package name */
    private long f2215f;

    /* renamed from: g  reason: collision with root package name */
    private n f2216g;
    /* access modifiers changed from: private */

    /* renamed from: h  reason: collision with root package name */
    public ConcurrentHashMap f2217h = new ConcurrentHashMap();
    /* access modifiers changed from: private */

    /* renamed from: i  reason: collision with root package name */
    public ConcurrentHashMap f2218i = new ConcurrentHashMap();

    /* renamed from: j  reason: collision with root package name */
    private b f2219j;

    /* renamed from: k  reason: collision with root package name */
    private final Set f2220k = new CopyOnWriteArraySet();

    /* renamed from: l  reason: collision with root package name */
    private final Set f2221l = new CopyOnWriteArraySet();

    /* renamed from: m  reason: collision with root package name */
    private final Set f2222m = new CopyOnWriteArraySet();

    /* renamed from: n  reason: collision with root package name */
    private final Set f2223n = new CopyOnWriteArraySet();

    /* renamed from: o  reason: collision with root package name */
    private final Lazy f2224o = LazyKt.b(new i());

    /* renamed from: p  reason: collision with root package name */
    private DownloadTaskStat f2225p = new DownloadTaskStat(0, 0, 0, 0);

    /* renamed from: q  reason: collision with root package name */
    private Set f2226q = new CopyOnWriteArraySet();
    /* access modifiers changed from: private */

    /* renamed from: r  reason: collision with root package name */
    public Set f2227r = new CopyOnWriteArraySet();

    /* renamed from: s  reason: collision with root package name */
    private final Lazy f2228s = LazyKt.b(new j());
    /* access modifiers changed from: private */

    /* renamed from: t  reason: collision with root package name */
    public final com.transsnet.downloader.proxy.b f2229t;

    /* renamed from: u  reason: collision with root package name */
    private final n0 f2230u = o0.a(y0.c());

    /* renamed from: v  reason: collision with root package name */
    private final n0 f2231v = o0.a(y0.b());

    /* renamed from: w  reason: collision with root package name */
    private final Lazy f2232w = LazyKt.b(new k());

    /* renamed from: x  reason: collision with root package name */
    private final Lazy f2233x = LazyKt.b(new l());

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.transsnet.downloader.manager.DownloadManagerImpl$3", f = "DownloadManagerImpl.kt", l = {1265}, m = "invokeSuspend")
    /* renamed from: com.transsnet.downloader.manager.DownloadManagerImpl$3  reason: invalid class name */
    /* compiled from: source */
    static final class AnonymousClass3 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ DownloadManagerImpl this$0;

        {
            this.this$0 = r1;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass3(this.this$0, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object f11 = IntrinsicsKt.f();
            int i11 = this.label;
            if (i11 == 0) {
                ResultKt.b(obj);
                DownloadManagerImpl downloadManagerImpl = this.this$0;
                this.label = 1;
                if (downloadManagerImpl.C(this) == f11) {
                    return f11;
                }
            } else if (i11 == 1) {
                ResultKt.b(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.f74408a;
        }

        public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
        }
    }

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final g a() {
            return (g) DownloadManagerImpl.f2209z.getValue();
        }

        private a() {
        }
    }

    public DownloadManagerImpl(oy.c cVar) {
        if (cVar == null) {
            this.f2214e = new oy.c();
        } else {
            this.f2214e = cVar;
        }
        com.transsnet.downloader.proxy.b bVar = new com.transsnet.downloader.proxy.b();
        Application a11 = Utils.a();
        Intrinsics.g(a11, "getApp(...)");
        bVar.g(a11);
        m0 e11 = bVar.e();
        if (e11 != null) {
            e(e11);
        }
        this.f2229t = bVar;
        DownloadEsHelper.f2194m.a();
        this.f2213d = new DownloadResponseImpl(this, this.f2226q, this.f2214e);
        DownloadNotificationUtils.f2257a.E();
        t1 unused = k.d(o0.a(y0.b()), (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass3(this, (Continuation<? super AnonymousClass3>) null), 3, (Object) null);
        H0();
        DownloadListManager.I(DownloadListManager.f2287m.a(), false, false, (BiddingNativeManager) null, 7, (Object) null);
        e(new FinishDownloadHelper());
    }

    /* access modifiers changed from: private */
    public static final IPostDetailApi A0() {
        return (IPostDetailApi) TheRouter.d(IPostDetailApi.class, new Object[0]);
    }

    private final boolean B0(DownloadBean downloadBean) {
        long j11;
        com.transsnet.downloader.core.c cVar;
        if (A(downloadBean) || downloadBean.isDownloading()) {
            a.C0299a aVar = lg.a.f27369a;
            String str = this.f2210a;
            String name = downloadBean.getName();
            aVar.p(str, new String[]{"preDownload, isDownloading name = " + name + " "}, true);
            return false;
        }
        if (m.f34545a.e() && downloadBean.isVideo()) {
            Long size = downloadBean.getSize();
            if (size != null) {
                j11 = size.longValue();
            } else {
                j11 = 0;
            }
            if (j11 >= 52428800) {
                if (downloadBean.getProgress() >= 5242880) {
                    a.C0299a aVar2 = lg.a.f27369a;
                    String totalTitleName = downloadBean.getTotalTitleName();
                    aVar2.p("download", new String[]{"preDownload, is downloaded do nothing, name = " + totalTitleName}, true);
                    return false;
                } else if (this.f2217h.size() > 0) {
                    ConcurrentHashMap concurrentHashMap = this.f2218i;
                    String resourceId = downloadBean.getResourceId();
                    if (resourceId == null) {
                        resourceId = downloadBean.getUrl();
                    }
                    concurrentHashMap.put(resourceId, downloadBean);
                    a.C0299a aVar3 = lg.a.f27369a;
                    String totalTitleName2 = downloadBean.getTotalTitleName();
                    aVar3.p("download", new String[]{"preDownload, 当前已有任务在预下载，加入等待队列, name = " + totalTitleName2}, true);
                    return false;
                } else {
                    z0(downloadBean);
                    downloadBean.setPreDownload(true);
                    ConcurrentHashMap concurrentHashMap2 = this.f2218i;
                    String resourceId2 = downloadBean.getResourceId();
                    if (resourceId2 == null) {
                        resourceId2 = downloadBean.getUrl();
                    }
                    concurrentHashMap2.remove(resourceId2);
                    oy.c cVar2 = this.f2214e;
                    com.transsnet.downloader.core.task.b bVar = null;
                    if (!(cVar2 == null || (cVar = this.f2213d) == null)) {
                        bVar = k0(cVar2, cVar, downloadBean);
                    }
                    a.C0299a aVar4 = lg.a.f27369a;
                    String totalTitleName3 = downloadBean.getTotalTitleName();
                    aVar4.p("download", new String[]{"start preDownload, name = " + totalTitleName3}, true);
                    if (bVar != null) {
                        ConcurrentHashMap concurrentHashMap3 = this.f2217h;
                        String resourceId3 = downloadBean.getResourceId();
                        if (resourceId3 == null) {
                            resourceId3 = downloadBean.getUrl();
                        }
                        concurrentHashMap3.put(resourceId3, bVar);
                    }
                    downloadBean.setStatus(1);
                    com.transsnet.downloader.core.c cVar3 = this.f2213d;
                    if (cVar3 != null) {
                        cVar3.a(downloadBean);
                    }
                    if (bVar != null) {
                        bVar.start();
                    }
                    return true;
                }
            }
        }
        return false;
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0097, code lost:
        r1 = lg.a.f27369a;
        r3 = r2.getTotalTitleName();
        r1.p("download", new java.lang.String[]{"preDownloadNextTask, try start, name = " + r3}, true);
        B0(r2);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void C0() {
        /*
            r11 = this;
            nh.m r0 = nh.m.f34545a
            boolean r0 = r0.e()
            if (r0 != 0) goto L_0x0009
            return
        L_0x0009:
            lg.a$a r1 = lg.a.f27369a
            java.lang.String r2 = r11.f2210a
            java.util.concurrent.ConcurrentHashMap r0 = r11.f2218i
            int r0 = r0.size()
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "preDownloadNextTask, pool size = "
            r3.append(r4)
            r3.append(r0)
            java.lang.String r3 = r3.toString()
            r5 = 4
            r6 = 0
            r4 = 0
            lg.a.C0299a.f(r1, r2, r3, r4, r5, r6)
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.concurrent.ConcurrentHashMap r1 = r11.f2218i
            java.util.Set r1 = r1.entrySet()
            java.util.Iterator r1 = r1.iterator()
        L_0x0039:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L_0x00ba
            java.lang.Object r2 = r1.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            java.lang.Object r3 = r2.getKey()
            java.lang.String r3 = (java.lang.String) r3
            java.lang.Object r2 = r2.getValue()
            com.transsion.baselib.db.download.DownloadBean r2 = (com.transsion.baselib.db.download.DownloadBean) r2
            long r4 = r2.getProgress()
            r6 = 5242880(0x500000, double:2.590327E-317)
            int r4 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r4 < 0) goto L_0x007f
            lg.a$a r5 = lg.a.f27369a
            java.lang.String r6 = r11.f2210a
            java.lang.String r2 = r2.getName()
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r7 = "preDownloadNextTask, is downloaded do nothing, name = "
            r4.append(r7)
            r4.append(r2)
            java.lang.String r7 = r4.toString()
            r9 = 4
            r10 = 0
            r8 = 0
            lg.a.C0299a.f(r5, r6, r7, r8, r9, r10)
            r0.add(r3)
            goto L_0x0039
        L_0x007f:
            int r3 = r2.getStatus()
            r4 = 6
            r5 = 1
            if (r3 != r4) goto L_0x0097
            int r3 = r2.getErrorCount()
            r4 = 3
            if (r3 < r4) goto L_0x008f
            goto L_0x0039
        L_0x008f:
            int r1 = r2.getErrorCount()
            int r1 = r1 + r5
            r2.setErrorCount(r1)
        L_0x0097:
            lg.a$a r1 = lg.a.f27369a
            java.lang.String r3 = r2.getTotalTitleName()
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r6 = "preDownloadNextTask, try start, name = "
            r4.append(r6)
            r4.append(r3)
            java.lang.String r3 = r4.toString()
            java.lang.String[] r3 = new java.lang.String[]{r3}
            java.lang.String r4 = "download"
            r1.p(r4, r3, r5)
            r11.B0(r2)
        L_0x00ba:
            boolean r1 = r0.isEmpty()
            if (r1 != 0) goto L_0x00d6
            java.util.Iterator r0 = r0.iterator()
        L_0x00c4:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L_0x00d6
            java.lang.Object r1 = r0.next()
            java.lang.String r1 = (java.lang.String) r1
            java.util.concurrent.ConcurrentHashMap r2 = r11.f2218i
            r2.remove(r1)
            goto L_0x00c4
        L_0x00d6:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsnet.downloader.manager.DownloadManagerImpl.C0():void");
    }

    private final void D0(DownloadBean downloadBean) {
        if (ThreadUtils.j()) {
            E0(downloadBean);
        } else {
            t1 unused = k.d(this.f2230u, (CoroutineContext) null, (CoroutineStart) null, new DownloadManagerImpl$prepareDownload$1(this, downloadBean, (Continuation<? super DownloadManagerImpl$prepareDownload$1>) null), 3, (Object) null);
        }
    }

    /* access modifiers changed from: private */
    public final void E0(DownloadBean downloadBean) {
        com.transsnet.downloader.core.c cVar;
        a.C0299a aVar = lg.a.f27369a;
        String n02 = n0();
        String totalTitleName = downloadBean.getTotalTitleName();
        String resourceId = downloadBean.getResourceId();
        String subjectId = downloadBean.getSubjectId();
        int status = downloadBean.getStatus();
        aVar.c("download", n02 + " --> prepareDownloadNext() --> 2- prepareDownload,name = " + totalTitleName + ",resourceId = " + resourceId + "，subjectId = " + subjectId + ", status = " + status, true);
        if (downloadBean.getStatus() == 2 || downloadBean.getStatus() == 1) {
            String n03 = n0();
            String name = downloadBean.getName();
            a.C0299a.f(aVar, "download", n03 + " --> prepareDownloadNext() --> prepareDownload, status-- name = " + name + " ", false, 4, (Object) null);
            if (downloadBean.isPreDownload()) {
                downloadBean.setPreDownload(false);
                String n04 = n0();
                String name2 = downloadBean.getName();
                int epse = downloadBean.getEpse();
                a.C0299a.f(aVar, "download", n04 + " --> prepareDownloadNext() --> preDownload 预下载转正变成当前下载 = " + name2 + " , epse = " + epse, false, 4, (Object) null);
                ConcurrentHashMap concurrentHashMap = this.f2217h;
                String resourceId2 = downloadBean.getResourceId();
                if (resourceId2 == null) {
                    resourceId2 = downloadBean.getUrl();
                }
                com.transsnet.downloader.core.task.b bVar = (com.transsnet.downloader.core.task.b) concurrentHashMap.get(resourceId2);
                Set set = this.f2220k;
                String resourceId3 = downloadBean.getResourceId();
                if (resourceId3 == null) {
                    resourceId3 = downloadBean.getUrl();
                }
                set.remove(resourceId3);
                Set set2 = this.f2222m;
                String resourceId4 = downloadBean.getResourceId();
                if (resourceId4 == null) {
                    resourceId4 = downloadBean.getUrl();
                }
                set2.remove(resourceId4);
                Set set3 = this.f2221l;
                String resourceId5 = downloadBean.getResourceId();
                if (resourceId5 == null) {
                    resourceId5 = downloadBean.getUrl();
                }
                set3.add(resourceId5);
                downloadBean.setStatus(2);
                com.transsnet.downloader.core.c cVar2 = this.f2213d;
                if (cVar2 != null) {
                    cVar2.a(downloadBean);
                }
                S0();
                if (bVar != null) {
                    R0();
                    ConcurrentHashMap concurrentHashMap2 = this.f2211b;
                    String resourceId6 = downloadBean.getResourceId();
                    if (resourceId6 == null) {
                        resourceId6 = downloadBean.getUrl();
                    }
                    concurrentHashMap2.put(resourceId6, bVar);
                    ConcurrentHashMap concurrentHashMap3 = this.f2217h;
                    String resourceId7 = downloadBean.getResourceId();
                    if (resourceId7 == null) {
                        resourceId7 = downloadBean.getUrl();
                    }
                    concurrentHashMap3.remove(resourceId7);
                }
            }
            if (!m.f34545a.e()) {
                String n05 = n0();
                aVar.p("download", new String[]{n05 + " --> prepareDownloadNext() --> not net， 2 error"}, true);
                downloadBean.setStatus(6);
                downloadBean.setException(new DownloadException(9, DownloadException.EXCEPTION_MESSAGE_NO_NET));
                v(downloadBean);
                return;
            }
            return;
        }
        downloadBean.setPreDownload(false);
        ConcurrentHashMap concurrentHashMap4 = this.f2211b;
        String resourceId8 = downloadBean.getResourceId();
        if (resourceId8 == null) {
            resourceId8 = downloadBean.getUrl();
        }
        if (concurrentHashMap4.containsKey(resourceId8)) {
            if (!downloadBean.isDownloading()) {
                ConcurrentHashMap concurrentHashMap5 = this.f2211b;
                String resourceId9 = downloadBean.getResourceId();
                if (resourceId9 == null) {
                    resourceId9 = downloadBean.getUrl();
                }
                concurrentHashMap5.remove(resourceId9);
                String n06 = n0();
                String name3 = downloadBean.getName();
                a.C0299a.f(aVar, "download", n06 + " --> prepareDownloadNext() --> prepareDownload, isDownloading, error status , remove  name = " + name3, false, 4, (Object) null);
            } else {
                String n07 = n0();
                String name4 = downloadBean.getName();
                aVar.p("download", new String[]{n07 + " --> prepareDownloadNext() --> prepareDownload, isDownloading name = " + name4}, true);
                return;
            }
        }
        if (u0()) {
            if (!B0(downloadBean)) {
                downloadBean.setStatus(3);
                com.transsnet.downloader.core.c cVar3 = this.f2213d;
                if (cVar3 != null) {
                    cVar3.a(downloadBean);
                }
            }
            Set set4 = this.f2220k;
            String resourceId10 = downloadBean.getResourceId();
            if (resourceId10 == null) {
                resourceId10 = downloadBean.getUrl();
            }
            set4.add(resourceId10);
            String n08 = n0();
            String name5 = downloadBean.getName();
            int status2 = downloadBean.getStatus();
            int size = this.f2221l.size();
            int size2 = this.f2222m.size();
            int size3 = this.f2220k.size();
            aVar.c("download", n08 + " --> prepareDownloadNext() --> 1--prepareDownload, name = " + name5 + ", add wait, status = " + status2 + ",loading  = " + size + ", error  = " + size2 + " , wait  = " + size3 + " ", true);
            S0();
            return;
        }
        ConcurrentHashMap concurrentHashMap6 = this.f2218i;
        String resourceId11 = downloadBean.getResourceId();
        if (resourceId11 == null) {
            resourceId11 = downloadBean.getUrl();
        }
        concurrentHashMap6.remove(resourceId11);
        ConcurrentHashMap concurrentHashMap7 = this.f2217h;
        String resourceId12 = downloadBean.getResourceId();
        if (resourceId12 == null) {
            resourceId12 = downloadBean.getUrl();
        }
        concurrentHashMap7.remove(resourceId12);
        if (this.f2217h.isEmpty() && !this.f2218i.isEmpty()) {
            C0();
        }
        oy.c cVar4 = this.f2214e;
        com.transsnet.downloader.core.task.b bVar2 = null;
        if (!(cVar4 == null || (cVar = this.f2213d) == null)) {
            bVar2 = k0(cVar4, cVar, downloadBean);
        }
        com.transsnet.downloader.core.task.b bVar3 = bVar2;
        if (bVar3 != null) {
            ConcurrentHashMap concurrentHashMap8 = this.f2211b;
            String resourceId13 = downloadBean.getResourceId();
            if (resourceId13 == null) {
                resourceId13 = downloadBean.getUrl();
            }
            concurrentHashMap8.put(resourceId13, bVar3);
        }
        downloadBean.setStatus(1);
        com.transsnet.downloader.core.c cVar5 = this.f2213d;
        if (cVar5 != null) {
            cVar5.a(downloadBean);
        }
        j0(downloadBean);
        Set set5 = this.f2220k;
        String resourceId14 = downloadBean.getResourceId();
        if (resourceId14 == null) {
            resourceId14 = downloadBean.getUrl();
        }
        set5.remove(resourceId14);
        Set set6 = this.f2222m;
        String resourceId15 = downloadBean.getResourceId();
        if (resourceId15 == null) {
            resourceId15 = downloadBean.getUrl();
        }
        set6.remove(resourceId15);
        Set set7 = this.f2221l;
        String resourceId16 = downloadBean.getResourceId();
        if (resourceId16 == null) {
            resourceId16 = downloadBean.getUrl();
        }
        set7.add(resourceId16);
        String n09 = n0();
        String name6 = downloadBean.getName();
        int size4 = this.f2221l.size();
        int size5 = this.f2222m.size();
        int size6 = this.f2220k.size();
        a.C0299a.v(aVar, "download", n09 + " --> prepareDownloadNext() --> 1--prepareDownload, name = " + name6 + ", add loading, loading  = " + size4 + ", error  = " + size5 + " , wait  = " + size6 + " ", false, 4, (Object) null);
        S0();
        if (bVar3 != null) {
            bVar3.start();
        }
    }

    private final void F0() {
        for (DownloadBean downloadBean : this.f2212c) {
            if (downloadBean.getStatus() == 3 || downloadBean.getStatus() == 6 || (downloadBean.isDownloading() && downloadBean.isPreDownload())) {
                if (downloadBean.getStatus() == 6) {
                    if (!m.f34545a.e() || downloadBean.isNoNetError()) {
                        a.C0299a aVar = lg.a.f27369a;
                        String str = this.f2210a;
                        String name = downloadBean.getName();
                        a.C0299a.f(aVar, str, "prepareDownloadNextTask, no net，continue, name = " + name, false, 4, (Object) null);
                    } else if (downloadBean.getErrorCount() >= 3) {
                        a.C0299a aVar2 = lg.a.f27369a;
                        String name2 = downloadBean.getName();
                        aVar2.c("download", "prepareDownloadNextTask, 失败超限~不再执行，name = " + name2, true);
                    } else {
                        downloadBean.setErrorCount(downloadBean.getErrorCount() + 1);
                    }
                }
                a.C0299a aVar3 = lg.a.f27369a;
                String name3 = downloadBean.getName();
                int status = downloadBean.getStatus();
                boolean isPreDownload = downloadBean.isPreDownload();
                long progress = downloadBean.getProgress();
                Long size = downloadBean.getSize();
                aVar3.c("download", "prepareDownloadNextTask, name = " + name3 + ", from next, status: " + status + ",isPreDownload:" + isPreDownload + ", progress: " + progress + ",size:" + size, true);
                Set set = this.f2220k;
                String resourceId = downloadBean.getResourceId();
                if (resourceId == null) {
                    resourceId = downloadBean.getUrl();
                }
                set.remove(resourceId);
                Set set2 = this.f2222m;
                String resourceId2 = downloadBean.getResourceId();
                if (resourceId2 == null) {
                    resourceId2 = downloadBean.getUrl();
                }
                set2.remove(resourceId2);
                D0(downloadBean);
                return;
            }
        }
    }

    /* access modifiers changed from: private */
    public static final lj.n0 G0() {
        AppDatabase.g1 g1Var = AppDatabase.f1616p;
        Application a11 = Utils.a();
        Intrinsics.g(a11, "getApp(...)");
        return g1Var.b(a11).q1();
    }

    private final void H0() {
        DownloadManagerImpl$registerNetwork$1 downloadManagerImpl$registerNetwork$1 = new DownloadManagerImpl$registerNetwork$1(this);
        this.f2216g = downloadManagerImpl$registerNetwork$1;
        m.f34545a.l(downloadManagerImpl$registerNetwork$1);
    }

    /* access modifiers changed from: private */
    public static final Unit I0(DownloadManagerImpl downloadManagerImpl, DownloadBean downloadBean, Function1 function1, String str, boolean z10) {
        downloadManagerImpl.K0(downloadBean);
        ConcurrentHashMap concurrentHashMap = downloadManagerImpl.f2211b;
        String resourceId = downloadBean.getResourceId();
        if (resourceId == null) {
            resourceId = downloadBean.getUrl();
        }
        concurrentHashMap.remove(resourceId);
        ConcurrentHashMap concurrentHashMap2 = downloadManagerImpl.f2218i;
        String resourceId2 = downloadBean.getResourceId();
        if (resourceId2 == null) {
            resourceId2 = downloadBean.getUrl();
        }
        concurrentHashMap2.remove(resourceId2);
        ConcurrentHashMap concurrentHashMap3 = downloadManagerImpl.f2217h;
        String resourceId3 = downloadBean.getResourceId();
        if (resourceId3 == null) {
            resourceId3 = downloadBean.getUrl();
        }
        concurrentHashMap3.remove(resourceId3);
        Iterator it = downloadManagerImpl.f2212c.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            DownloadBean downloadBean2 = (DownloadBean) it.next();
            if (Intrinsics.c(downloadBean2.getResourceId(), downloadBean.getResourceId())) {
                downloadManagerImpl.f2212c.remove(downloadBean2);
                a.C0299a.f(lg.a.f27369a, downloadManagerImpl.f2210a, "remove ~~", false, 4, (Object) null);
                break;
            }
        }
        com.transsnet.downloader.core.c cVar = downloadManagerImpl.f2213d;
        if (cVar != null) {
            cVar.a(downloadBean);
        }
        t1 unused = k.d(downloadManagerImpl.f2231v, (CoroutineContext) null, (CoroutineStart) null, new DownloadManagerImpl$remove$1$1(str, downloadBean, (Continuation<? super DownloadManagerImpl$remove$1$1>) null), 3, (Object) null);
        downloadManagerImpl.F0();
        e eVar = new e(true, false);
        AppScopeVMlProvider appScopeVMlProvider = AppScopeVMlProvider.INSTANCE;
        Class cls = FlowEventBus.class;
        String name = e.class.getName();
        Intrinsics.g(name, "getName(...)");
        ((FlowEventBus) appScopeVMlProvider.getApplicationScopeViewModel(cls)).postEvent(name, eVar, 0);
        my.a aVar = new my.a();
        String name2 = my.a.class.getName();
        Intrinsics.g(name2, "getName(...)");
        ((FlowEventBus) appScopeVMlProvider.getApplicationScopeViewModel(cls)).postEvent(name2, aVar, 0);
        if (z10) {
            String subjectId = downloadBean.getSubjectId();
            int se2 = downloadBean.getSe();
            int ep2 = downloadBean.getEp();
            downloadManagerImpl.t0(subjectId + se2 + ep2);
        }
        if (function1 != null) {
            function1.invoke(Boolean.valueOf(z10));
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit J0(Function1 function1, DownloadManagerImpl downloadManagerImpl, boolean z10) {
        if (function1 != null) {
            function1.invoke(Boolean.valueOf(z10));
        }
        a.C0299a.f(lg.a.f27369a, downloadManagerImpl.f2210a, "remove success ,prepareDownloadNextTask", false, 4, (Object) null);
        downloadManagerImpl.S0();
        downloadManagerImpl.F0();
        return Unit.f74408a;
    }

    private final void K0(DownloadBean downloadBean) {
        Set set = this.f2221l;
        String resourceId = downloadBean.getResourceId();
        if (resourceId == null) {
            resourceId = downloadBean.getUrl();
        }
        set.remove(resourceId);
        Set set2 = this.f2222m;
        String resourceId2 = downloadBean.getResourceId();
        if (resourceId2 == null) {
            resourceId2 = downloadBean.getUrl();
        }
        set2.remove(resourceId2);
        Set set3 = this.f2220k;
        String resourceId3 = downloadBean.getResourceId();
        if (resourceId3 == null) {
            resourceId3 = downloadBean.getUrl();
        }
        set3.remove(resourceId3);
        Set set4 = this.f2223n;
        String resourceId4 = downloadBean.getResourceId();
        if (resourceId4 == null) {
            resourceId4 = downloadBean.getUrl();
        }
        set4.remove(resourceId4);
        S0();
    }

    private final void L0(List list, int i11, Function1 function1) {
        DownloadBean downloadBean = (DownloadBean) list.get(i11);
        l0(downloadBean, false, new o(downloadBean, this, i11, list, function1, downloadBean.getPath()));
    }

    /* access modifiers changed from: private */
    public static final Unit M0(DownloadBean downloadBean, DownloadManagerImpl downloadManagerImpl, int i11, List list, Function1 function1, String str, boolean z10) {
        a.C0299a aVar = lg.a.f27369a;
        String name = downloadBean.getName();
        String resourceId = downloadBean.getResourceId();
        aVar.u("download", "removeDownload ,db success, remove file, name = " + name + ", resourceId：" + resourceId, true);
        downloadManagerImpl.K0(downloadBean);
        ConcurrentHashMap concurrentHashMap = downloadManagerImpl.f2211b;
        String resourceId2 = downloadBean.getResourceId();
        if (resourceId2 == null) {
            resourceId2 = downloadBean.getUrl();
        }
        concurrentHashMap.remove(resourceId2);
        ConcurrentHashMap concurrentHashMap2 = downloadManagerImpl.f2218i;
        String resourceId3 = downloadBean.getResourceId();
        if (resourceId3 == null) {
            resourceId3 = downloadBean.getUrl();
        }
        concurrentHashMap2.remove(resourceId3);
        ConcurrentHashMap concurrentHashMap3 = downloadManagerImpl.f2217h;
        String resourceId4 = downloadBean.getResourceId();
        if (resourceId4 == null) {
            resourceId4 = downloadBean.getUrl();
        }
        concurrentHashMap3.remove(resourceId4);
        downloadManagerImpl.f2212c.remove(downloadBean);
        com.transsnet.downloader.core.c cVar = downloadManagerImpl.f2213d;
        if (cVar != null) {
            cVar.a(downloadBean);
        }
        t1 unused = k.d(downloadManagerImpl.f2231v, (CoroutineContext) null, (CoroutineStart) null, new DownloadManagerImpl$removeDownload$1$1(str, downloadBean, (Continuation<? super DownloadManagerImpl$removeDownload$1$1>) null), 3, (Object) null);
        if (i11 >= list.size() - 1) {
            e eVar = new e(true, false);
            AppScopeVMlProvider appScopeVMlProvider = AppScopeVMlProvider.INSTANCE;
            Class cls = FlowEventBus.class;
            String name2 = e.class.getName();
            Intrinsics.g(name2, "getName(...)");
            ((FlowEventBus) appScopeVMlProvider.getApplicationScopeViewModel(cls)).postEvent(name2, eVar, 0);
            my.a aVar2 = new my.a();
            String name3 = my.a.class.getName();
            Intrinsics.g(name3, "getName(...)");
            ((FlowEventBus) appScopeVMlProvider.getApplicationScopeViewModel(cls)).postEvent(name3, aVar2, 0);
            if (function1 != null) {
                function1.invoke(Boolean.TRUE);
            }
        } else {
            downloadManagerImpl.L0(list, i11 + 1, function1);
        }
        return Unit.f74408a;
    }

    private final void N0(DownloadBean downloadBean) {
        t1 unused = k.d(o0.a(y0.b()), (CoroutineContext) null, (CoroutineStart) null, new DownloadManagerImpl$requestNewSource$1(this, downloadBean, (Continuation<? super DownloadManagerImpl$requestNewSource$1>) null), 3, (Object) null);
    }

    private final void O0(boolean z10) {
        if (v0()) {
            a.C0299a aVar = lg.a.f27369a;
            aVar.c("download", "resumeAll, " + z10, true);
            for (DownloadBean downloadBean : this.f2212c) {
                a.C0299a aVar2 = lg.a.f27369a;
                String totalTitleName = downloadBean.getTotalTitleName();
                boolean isAutoPause = downloadBean.isAutoPause();
                aVar2.c("download", "resumeAll, " + z10 + ", pauseInner:" + totalTitleName + ", isAutoPause:" + isAutoPause, true);
                if (!z10) {
                    D0(downloadBean);
                } else if (downloadBean.isAutoPause() && !downloadBean.isDownloading()) {
                    if (!this.f2211b.isEmpty()) {
                        downloadBean.setStatus(3);
                        com.transsnet.downloader.core.c cVar = this.f2213d;
                        if (cVar != null) {
                            cVar.a(downloadBean);
                        }
                    } else {
                        D0(downloadBean);
                    }
                }
            }
        }
    }

    private final void P0(List list) {
        Integer num;
        DownloadBean downloadBean;
        DownloadBean downloadBean2;
        boolean z10;
        boolean z11;
        Iterator it;
        a.C0299a aVar = lg.a.f27369a;
        String str = this.f2210a;
        if (list != null) {
            num = Integer.valueOf(list.size());
        } else {
            num = null;
        }
        a.C0299a.f(aVar, str, "resumeAllDownloading , uncomplete size = " + num, false, 4, (Object) null);
        int i11 = 4;
        int i12 = 2;
        int i13 = 3;
        int i14 = 1;
        if (list != null) {
            Iterator it2 = list.iterator();
            z10 = false;
            downloadBean2 = null;
            downloadBean = null;
            while (it2.hasNext()) {
                DownloadBean downloadBean3 = (DownloadBean) it2.next();
                int status = downloadBean3.getStatus();
                if (status == i14 || status == i12) {
                    it = it2;
                    boolean z12 = false;
                    for (DownloadBean resourceId : this.f2212c) {
                        if (Intrinsics.c(downloadBean3.getResourceId(), resourceId.getResourceId())) {
                            z12 = true;
                        }
                    }
                    ConcurrentHashMap concurrentHashMap = this.f2211b;
                    String resourceId2 = downloadBean3.getResourceId();
                    if (resourceId2 == null) {
                        resourceId2 = downloadBean3.getUrl();
                    }
                    if (!concurrentHashMap.containsKey(resourceId2)) {
                        z12 = false;
                    }
                    if (downloadBean3.isPreDownload()) {
                        z12 = false;
                    }
                    if (!z12) {
                        a.C0299a aVar2 = lg.a.f27369a;
                        String resourceId3 = downloadBean3.getResourceId();
                        if (resourceId3 == null) {
                            resourceId3 = downloadBean3.getUrl();
                        }
                        a.C0299a.f(aVar2, "DownloadStatus", "init resume , resId = " + resourceId3, false, 4, (Object) null);
                        String str2 = this.f2210a;
                        String resourceId4 = downloadBean3.getResourceId();
                        if (resourceId4 == null) {
                            resourceId4 = downloadBean3.getUrl();
                        }
                        String name = downloadBean3.getName();
                        aVar2.c(str2, "resumeAllDownloading init resume  , resId = " + resourceId4 + ", name = " + name, true);
                        downloadBean3.setStatus(3);
                        t(downloadBean3, true);
                    }
                    z10 = true;
                } else if (status == i13 || status == i11) {
                    if (downloadBean2 == null) {
                        downloadBean2 = downloadBean3;
                    }
                    if (downloadBean3.getStatus() == i13 && downloadBean3.getProgress() < 5242880) {
                        a.C0299a aVar3 = lg.a.f27369a;
                        String str3 = this.f2210a;
                        String name2 = downloadBean3.getName();
                        int epse = downloadBean3.getEpse();
                        a.C0299a.f(aVar3, str3, "init-----preDownload ，add to pool, name = " + name2 + ", epse = " + epse, false, 4, (Object) null);
                        ConcurrentHashMap concurrentHashMap2 = this.f2218i;
                        String resourceId5 = downloadBean3.getResourceId();
                        if (resourceId5 == null) {
                            resourceId5 = downloadBean3.getUrl();
                        }
                        concurrentHashMap2.put(resourceId5, downloadBean3);
                    }
                    a.C0299a aVar4 = lg.a.f27369a;
                    String resourceId6 = downloadBean3.getResourceId();
                    String name3 = downloadBean3.getName();
                    a.C0299a.f(aVar4, "DownloadStatus", "init add waitSet , resId = " + resourceId6 + ", name = " + name3, false, 4, (Object) null);
                    String str4 = this.f2210a;
                    String resourceId7 = downloadBean3.getResourceId();
                    int epse2 = downloadBean3.getEpse();
                    String name4 = downloadBean3.getName();
                    int status2 = downloadBean3.getStatus();
                    long progress = downloadBean3.getProgress();
                    it = it2;
                    a.C0299a.f(aVar4, str4, "init add waitSet , resId = " + resourceId7 + ", epse = " + epse2 + ", name = " + name4 + ", status = " + status2 + ",progress = " + progress, false, 4, (Object) null);
                    Set set = this.f2220k;
                    String resourceId8 = downloadBean3.getResourceId();
                    if (resourceId8 == null) {
                        resourceId8 = downloadBean3.getUrl();
                    }
                    set.add(resourceId8);
                } else {
                    if (status == 6) {
                        if (downloadBean == null) {
                            downloadBean = downloadBean3;
                        }
                        a.C0299a aVar5 = lg.a.f27369a;
                        String resourceId9 = downloadBean3.getResourceId();
                        String name5 = downloadBean3.getName();
                        String name6 = downloadBean3.getName();
                        a.C0299a aVar6 = aVar5;
                        a.C0299a.f(aVar6, "DownloadStatus", "init add errorSet , resId = " + resourceId9 + ", name = " + name5 + ", name = " + name6, false, 4, (Object) null);
                        String str5 = this.f2210a;
                        String resourceId10 = downloadBean3.getResourceId();
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append("init add errorSet , resId = ");
                        sb2.append(resourceId10);
                        a.C0299a.f(aVar6, str5, sb2.toString(), false, 4, (Object) null);
                        Set set2 = this.f2222m;
                        String resourceId11 = downloadBean3.getResourceId();
                        if (resourceId11 == null) {
                            resourceId11 = downloadBean3.getUrl();
                        }
                        set2.add(resourceId11);
                    }
                    it = it2;
                }
                S0();
                if (!this.f2212c.contains(downloadBean3)) {
                    a.C0299a aVar7 = lg.a.f27369a;
                    String str6 = this.f2210a;
                    String name7 = downloadBean3.getName();
                    aVar7.c(str6, "resumeAllDownloading， add 2 cache, name = " + name7, true);
                    this.f2212c.add(downloadBean3);
                }
                it2 = it;
                i11 = 4;
                i12 = 2;
                i13 = 3;
                i14 = 1;
            }
        } else {
            z10 = false;
            downloadBean2 = null;
            downloadBean = null;
        }
        if (!z10) {
            if (downloadBean2 != null) {
                if (downloadBean2.getStatus() == 4) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (!z11) {
                    a.C0299a aVar8 = lg.a.f27369a;
                    String str7 = this.f2210a;
                    String name8 = downloadBean2.getName();
                    aVar8.c(str7, "------ has no loading, use wait, name = " + name8, true);
                    Set set3 = this.f2220k;
                    String resourceId12 = downloadBean2.getResourceId();
                    if (resourceId12 == null) {
                        resourceId12 = downloadBean2.getUrl();
                    }
                    set3.remove(resourceId12);
                    downloadBean2.setStatus(3);
                    g.a.a(this, downloadBean2, false, 2, (Object) null);
                    S0();
                    return;
                }
            }
            if (downloadBean != null) {
                a.C0299a aVar9 = lg.a.f27369a;
                String str8 = this.f2210a;
                String name9 = downloadBean.getName();
                aVar9.c(str8, "------ has no loading, use error, name = " + name9, true);
                Set set4 = this.f2222m;
                String resourceId13 = downloadBean.getResourceId();
                if (resourceId13 == null) {
                    resourceId13 = downloadBean.getUrl();
                }
                set4.remove(resourceId13);
                downloadBean.setStatus(3);
                g.a.a(this, downloadBean, false, 2, (Object) null);
                S0();
            }
        }
    }

    /* access modifiers changed from: private */
    public static final qy.a Q0() {
        return (qy.a) zg.c.f2522e.a().h(qy.a.class);
    }

    private final void R0() {
        int i11;
        String str;
        int size = this.f2211b.size();
        oy.c cVar = this.f2214e;
        if (cVar != null) {
            i11 = cVar.e();
        } else {
            i11 = 2;
        }
        if (size >= i11) {
            Iterator it = this.f2211b.entrySet().iterator();
            if (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                str = (String) entry.getKey();
                DownloadBean b11 = ((com.transsnet.downloader.core.task.b) entry.getValue()).b();
                b11.setStatus(3);
                com.transsnet.downloader.core.c cVar2 = this.f2213d;
                if (cVar2 != null) {
                    cVar2.a(b11);
                }
                Set set = this.f2221l;
                String resourceId = b11.getResourceId();
                if (resourceId == null) {
                    resourceId = b11.getUrl();
                }
                set.remove(resourceId);
                Set set2 = this.f2220k;
                String resourceId2 = b11.getResourceId();
                if (resourceId2 == null) {
                    resourceId2 = b11.getUrl();
                }
                set2.add(resourceId2);
                a.C0299a aVar = lg.a.f27369a;
                String resourceId3 = b11.getResourceId();
                String totalTitleName = b11.getTotalTitleName();
                aVar.c("download", "有其他资源进入边下边播 当前资源转换为waiting setCurDownloadingToWait() --> 2--downloading2wait,resourceId=" + resourceId3 + ",name = " + totalTitleName + " ", true);
                S0();
            } else {
                str = null;
            }
            if (str != null) {
                com.transsnet.downloader.core.task.b bVar = (com.transsnet.downloader.core.task.b) this.f2211b.remove(str);
            }
        }
    }

    private final void S0() {
        b bVar = this.f2219j;
        if (bVar != null) {
            this.f2225p.setWaitCount(this.f2220k.size());
            this.f2225p.setLoadingCount(this.f2221l.size());
            this.f2225p.setErrorCount(this.f2222m.size());
            this.f2225p.setDoneCount(this.f2223n.size());
            a.C0299a aVar = lg.a.f27369a;
            String str = this.f2210a;
            DownloadTaskStat downloadTaskStat = this.f2225p;
            a.C0299a.f(aVar, str, "-------- statChange, downloadStat = " + downloadTaskStat + " ", false, 4, (Object) null);
            bVar.a(this.f2225p);
        }
    }

    private final void T0(DownloadBean downloadBean) {
        if (downloadBean.getRootPathType() == 1) {
            downloadBean.setTransferFailed(false);
        } else if (downloadBean.getType() != 1) {
            t1 unused = k.d(this.f2231v, (CoroutineContext) null, (CoroutineStart) null, new DownloadManagerImpl$transferFile$1(downloadBean, (Continuation<? super DownloadManagerImpl$transferFile$1>) null), 3, (Object) null);
        }
    }

    /* access modifiers changed from: private */
    public final void U0(DownloadBean downloadBean) {
        Set set = this.f2222m;
        String resourceId = downloadBean.getResourceId();
        if (resourceId == null) {
            resourceId = downloadBean.getUrl();
        }
        set.add(resourceId);
        Set set2 = this.f2221l;
        String resourceId2 = downloadBean.getResourceId();
        if (resourceId2 == null) {
            resourceId2 = downloadBean.getUrl();
        }
        set2.remove(resourceId2);
        S0();
        F0();
    }

    /* access modifiers changed from: private */
    public final void V0(DownloadBean downloadBean) {
        Set set = this.f2220k;
        String resourceId = downloadBean.getResourceId();
        if (resourceId == null) {
            resourceId = downloadBean.getUrl();
        }
        set.remove(resourceId);
        Set set2 = this.f2222m;
        String resourceId2 = downloadBean.getResourceId();
        if (resourceId2 == null) {
            resourceId2 = downloadBean.getUrl();
        }
        set2.remove(resourceId2);
        D0(downloadBean);
    }

    /* access modifiers changed from: private */
    public final void W0(DownloadBean downloadBean) {
        DownloadBean downloadBean2;
        com.transsnet.downloader.core.c cVar;
        if (!downloadBean.isCompleted() && !downloadBean.isRemoved()) {
            a.C0299a aVar = lg.a.f27369a;
            a.C0299a.v(aVar, this.f2210a, "1- waitDownloadingAndStartNewTask,进入边下边播 subjectId=" + downloadBean.getSubjectId() + ",resourceId=" + downloadBean.getResourceId() + ",name = " + downloadBean.getTotalTitleName() + ",status = " + downloadBean.getStatus(), false, 4, (Object) null);
            downloadBean.setDownloadingPlay(true);
            boolean z10 = false;
            if (downloadBean.getStatus() == 2 || downloadBean.getStatus() == 1) {
                aVar.p("download", new String[]{"下载中的 变成当前边下边播的 waitDownloadingAndStartNewTask, subjectId=" + downloadBean.getSubjectId() + ",resourceId=" + downloadBean.getResourceId() + ",status-- name = " + downloadBean.getName() + " "}, true);
                if (downloadBean.isPreDownload()) {
                    downloadBean.setPreDownload(false);
                    aVar.p("download", new String[]{"preDownload 预下载的 转正变成当前边下边播的 subjectId=" + downloadBean.getSubjectId() + ",resourceId=" + downloadBean.getResourceId() + ",name= " + downloadBean.getName() + " , epse = " + downloadBean.getEpse()}, true);
                    Set set = this.f2220k;
                    String resourceId = downloadBean.getResourceId();
                    if (resourceId == null) {
                        resourceId = downloadBean.getUrl();
                    }
                    set.remove(resourceId);
                    Set set2 = this.f2222m;
                    String resourceId2 = downloadBean.getResourceId();
                    if (resourceId2 == null) {
                        resourceId2 = downloadBean.getUrl();
                    }
                    set2.remove(resourceId2);
                    Set set3 = this.f2221l;
                    String resourceId3 = downloadBean.getResourceId();
                    if (resourceId3 == null) {
                        resourceId3 = downloadBean.getUrl();
                    }
                    set3.add(resourceId3);
                    downloadBean.setStatus(2);
                    com.transsnet.downloader.core.c cVar2 = this.f2213d;
                    if (cVar2 != null) {
                        cVar2.a(downloadBean);
                    }
                    S0();
                    ConcurrentHashMap concurrentHashMap = this.f2217h;
                    String resourceId4 = downloadBean.getResourceId();
                    if (resourceId4 == null) {
                        resourceId4 = downloadBean.getUrl();
                    }
                    com.transsnet.downloader.core.task.b bVar = (com.transsnet.downloader.core.task.b) concurrentHashMap.get(resourceId4);
                    if (bVar != null) {
                        R0();
                        ConcurrentHashMap concurrentHashMap2 = this.f2211b;
                        String resourceId5 = downloadBean.getResourceId();
                        if (resourceId5 == null) {
                            resourceId5 = downloadBean.getUrl();
                        }
                        concurrentHashMap2.put(resourceId5, bVar);
                        ConcurrentHashMap concurrentHashMap3 = this.f2217h;
                        String resourceId6 = downloadBean.getResourceId();
                        if (resourceId6 == null) {
                            resourceId6 = downloadBean.getUrl();
                        }
                        concurrentHashMap3.remove(resourceId6);
                        return;
                    }
                    return;
                }
                return;
            }
            ConcurrentHashMap concurrentHashMap4 = this.f2218i;
            String resourceId7 = downloadBean.getResourceId();
            if (resourceId7 == null) {
                resourceId7 = downloadBean.getUrl();
            }
            concurrentHashMap4.remove(resourceId7);
            ConcurrentHashMap concurrentHashMap5 = this.f2217h;
            String resourceId8 = downloadBean.getResourceId();
            if (resourceId8 == null) {
                resourceId8 = downloadBean.getUrl();
            }
            concurrentHashMap5.remove(resourceId8);
            downloadBean.setPreDownload(false);
            ConcurrentHashMap concurrentHashMap6 = this.f2211b;
            String resourceId9 = downloadBean.getResourceId();
            if (resourceId9 == null) {
                resourceId9 = downloadBean.getUrl();
            }
            if (concurrentHashMap6.containsKey(resourceId9)) {
                if (!downloadBean.isDownloading()) {
                    ConcurrentHashMap concurrentHashMap7 = this.f2211b;
                    String resourceId10 = downloadBean.getResourceId();
                    if (resourceId10 == null) {
                        resourceId10 = downloadBean.getUrl();
                    }
                    concurrentHashMap7.remove(resourceId10);
                    a.C0299a.f(aVar, this.f2210a, "waitDownloadingAndStartNewTask, isDownloading,error status , remove  name = " + downloadBean.getName(), false, 4, (Object) null);
                } else {
                    aVar.p("download", new String[]{"waitDownloadingAndStartNewTask, isDownloading name = " + downloadBean.getName() + " "}, true);
                    return;
                }
            }
            R0();
            Iterator it = this.f2212c.iterator();
            while (true) {
                if (!it.hasNext()) {
                    downloadBean2 = downloadBean;
                    break;
                }
                downloadBean2 = (DownloadBean) it.next();
                if (Intrinsics.c(downloadBean2.getResourceId(), downloadBean.getResourceId())) {
                    z10 = true;
                    break;
                }
            }
            if (!z10) {
                this.f2212c.add(downloadBean2);
            }
            oy.c cVar3 = this.f2214e;
            com.transsnet.downloader.core.task.b bVar2 = null;
            if (!(cVar3 == null || (cVar = this.f2213d) == null)) {
                bVar2 = k0(cVar3, cVar, downloadBean);
            }
            if (bVar2 != null) {
                ConcurrentHashMap concurrentHashMap8 = this.f2211b;
                String resourceId11 = downloadBean2.getResourceId();
                if (resourceId11 == null) {
                    resourceId11 = downloadBean2.getUrl();
                }
                concurrentHashMap8.put(resourceId11, bVar2);
            }
            downloadBean2.setStatus(1);
            com.transsnet.downloader.core.c cVar4 = this.f2213d;
            if (cVar4 != null) {
                cVar4.a(downloadBean2);
            }
            j0(downloadBean2);
            Set set4 = this.f2220k;
            String resourceId12 = downloadBean2.getResourceId();
            if (resourceId12 == null) {
                resourceId12 = downloadBean2.getUrl();
            }
            set4.remove(resourceId12);
            Set set5 = this.f2222m;
            String resourceId13 = downloadBean2.getResourceId();
            if (resourceId13 == null) {
                resourceId13 = downloadBean2.getUrl();
            }
            set5.remove(resourceId13);
            Set set6 = this.f2221l;
            String resourceId14 = downloadBean2.getResourceId();
            if (resourceId14 == null) {
                resourceId14 = downloadBean2.getUrl();
            }
            set6.add(resourceId14);
            lg.a.f27369a.p("download", new String[]{"由边下边播触发的下载要开始了 2--prepareDownload, name = " + downloadBean2.getName() + ", add loading, loading  = " + this.f2221l.size() + ", error  = " + this.f2222m.size() + " , wait  = " + this.f2220k.size() + " "}, true);
            S0();
            if (bVar2 != null) {
                bVar2.start();
            }
        }
    }

    /* access modifiers changed from: private */
    public static final jj.a i0() {
        Application a11 = Utils.a();
        if (a11 != null) {
            return AppDatabase.f1616p.b(a11).o1();
        }
        return null;
    }

    private final void j0(DownloadBean downloadBean) {
        DownloadNotificationUtils.f2257a.n(downloadBean);
    }

    private final com.transsnet.downloader.core.task.b k0(oy.c cVar, com.transsnet.downloader.core.c cVar2, DownloadBean downloadBean) {
        if (DownloadTaskUtil.f70712a.j()) {
            return new DownloadTaskImpl2(cVar2, this.f2229t, downloadBean, cVar, this);
        }
        return new DownloadTaskImpl(cVar2, this.f2229t, downloadBean, cVar, this);
    }

    private final void l0(DownloadBean downloadBean, boolean z10, Function1 function1) {
        t1 unused = k.d(this.f2231v, (CoroutineContext) null, (CoroutineStart) null, new DownloadManagerImpl$deleteItem$1(downloadBean, this, function1, (Continuation<? super DownloadManagerImpl$deleteItem$1>) null), 3, (Object) null);
    }

    /* access modifiers changed from: private */
    public final jj.a m0() {
        return (jj.a) this.f2224o.getValue();
    }

    private final String n0() {
        return DownloadManagerImpl.class.getSimpleName();
    }

    /* access modifiers changed from: private */
    public static final DownloadManagerImpl p0() {
        return new DownloadManagerImpl((oy.c) null);
    }

    private final IPostDetailApi q0() {
        return (IPostDetailApi) this.f2233x.getValue();
    }

    /* access modifiers changed from: private */
    public final lj.n0 r0() {
        return (lj.n0) this.f2232w.getValue();
    }

    /* access modifiers changed from: private */
    public final qy.a s0() {
        return (qy.a) this.f2228s.getValue();
    }

    private final void t0(String str) {
        IPostDetailApi q02 = q0();
        if (q02 != null) {
            q02.m(str);
        }
    }

    private final boolean u0() {
        int i11;
        String str;
        int size = this.f2211b.size();
        oy.c cVar = this.f2214e;
        if (cVar != null) {
            i11 = cVar.e();
        } else {
            i11 = 2;
        }
        boolean z10 = false;
        if (size >= i11) {
            Iterator it = this.f2211b.entrySet().iterator();
            if (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                str = (String) entry.getKey();
                DownloadBean b11 = ((com.transsnet.downloader.core.task.b) entry.getValue()).b();
                a.C0299a aVar = lg.a.f27369a;
                String str2 = this.f2210a;
                String totalTitleName = b11.getTotalTitleName();
                int status = b11.getStatus();
                a.C0299a.f(aVar, str2, "curTask, name = " + totalTitleName + ",status = " + status, false, 4, (Object) null);
                z10 = b11.isDownloading();
            } else {
                str = "";
            }
            if (!z10 && str.length() > 0) {
                this.f2211b.remove(str);
            }
        }
        return z10;
    }

    private final boolean v0() {
        if (SystemClock.elapsedRealtime() - this.f2215f <= 500) {
            return false;
        }
        this.f2215f = SystemClock.elapsedRealtime();
        return true;
    }

    private final void w0(boolean z10) {
        a.C0299a aVar = lg.a.f27369a;
        String str = this.f2210a;
        aVar.c(str, "isAutoPause, isAutoPause:" + z10, true);
        if (v0()) {
            aVar.c("download", "pauseAll, " + z10, true);
            for (DownloadBean downloadBean : this.f2212c) {
                if (!z10) {
                    x0(downloadBean, false);
                } else if (downloadBean.getStatus() != 4) {
                    a.C0299a aVar2 = lg.a.f27369a;
                    String totalTitleName = downloadBean.getTotalTitleName();
                    aVar2.c("download", "pauseAll, pauseInner:" + totalTitleName, true);
                    downloadBean.setAutoPause(true);
                    x0(downloadBean, false);
                }
            }
        }
    }

    private final void x0(DownloadBean downloadBean, boolean z10) {
        DownloadBean downloadBean2;
        downloadBean.setPreDownload(false);
        Iterator it = this.f2212c.iterator();
        while (true) {
            if (!it.hasNext()) {
                downloadBean2 = null;
                break;
            }
            downloadBean2 = (DownloadBean) it.next();
            if (Intrinsics.c(downloadBean2.getResourceId(), downloadBean.getResourceId())) {
                break;
            }
        }
        if (downloadBean2 == null) {
            this.f2212c.add(downloadBean);
            downloadBean2 = downloadBean;
        }
        com.transsnet.downloader.core.task.b bVar = (com.transsnet.downloader.core.task.b) this.f2211b.get(downloadBean.getResourceId());
        if (bVar != null && !Intrinsics.c(bVar.b(), downloadBean2)) {
            a.C0299a aVar = lg.a.f27369a;
            String str = this.f2210a;
            String totalTitleName = downloadBean2.getTotalTitleName();
            DownloadBean b11 = bVar.b();
            aVar.c(str, "------pause, name: " + totalTitleName + ", info:" + b11, true);
            bVar.b().setStatus(4);
        }
        Set set = this.f2221l;
        String resourceId = downloadBean2.getResourceId();
        if (resourceId == null) {
            resourceId = downloadBean2.getUrl();
        }
        set.remove(resourceId);
        Set set2 = this.f2222m;
        String resourceId2 = downloadBean2.getResourceId();
        if (resourceId2 == null) {
            resourceId2 = downloadBean2.getUrl();
        }
        set2.remove(resourceId2);
        Set set3 = this.f2220k;
        String resourceId3 = downloadBean2.getResourceId();
        if (resourceId3 == null) {
            resourceId3 = downloadBean2.getUrl();
        }
        set3.add(resourceId3);
        a.C0299a aVar2 = lg.a.f27369a;
        String str2 = this.f2210a;
        String totalTitleName2 = downloadBean2.getTotalTitleName();
        aVar2.c(str2, "pause, name: " + totalTitleName2 + ", downloadNext:" + z10 + "， info:" + downloadBean2, true);
        S0();
        downloadBean2.setStatus(4);
        ConcurrentHashMap concurrentHashMap = this.f2211b;
        String resourceId4 = downloadBean2.getResourceId();
        if (resourceId4 == null) {
            resourceId4 = downloadBean2.getUrl();
        }
        concurrentHashMap.remove(resourceId4);
        ConcurrentHashMap concurrentHashMap2 = this.f2217h;
        String resourceId5 = downloadBean2.getResourceId();
        if (resourceId5 == null) {
            resourceId5 = downloadBean2.getUrl();
        }
        concurrentHashMap2.remove(resourceId5);
        ConcurrentHashMap concurrentHashMap3 = this.f2218i;
        String resourceId6 = downloadBean2.getResourceId();
        if (resourceId6 == null) {
            resourceId6 = downloadBean2.getUrl();
        }
        concurrentHashMap3.remove(resourceId6);
        com.transsnet.downloader.core.c cVar = this.f2213d;
        if (cVar != null) {
            cVar.a(downloadBean2);
        }
        if (z10) {
            F0();
        }
    }

    static /* synthetic */ void y0(DownloadManagerImpl downloadManagerImpl, DownloadBean downloadBean, boolean z10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z10 = true;
        }
        downloadManagerImpl.x0(downloadBean, z10);
    }

    private final void z0(DownloadBean downloadBean) {
        String str;
        if (!this.f2217h.isEmpty()) {
            for (Map.Entry entry : this.f2217h.entrySet()) {
                String str2 = (String) entry.getKey();
                DownloadBean b11 = ((com.transsnet.downloader.core.task.b) entry.getValue()).b();
                a.C0299a aVar = lg.a.f27369a;
                String totalTitleName = b11.getTotalTitleName();
                int identityHashCode = System.identityHashCode(downloadBean);
                aVar.c("download", "pause current preDownload, add to pool, name = " + totalTitleName + "，HashCode = " + identityHashCode + " ", true);
                this.f2218i.put(str2, b11);
                String resourceId = b11.getResourceId();
                if (downloadBean != null) {
                    str = downloadBean.getResourceId();
                } else {
                    str = null;
                }
                if (!Intrinsics.c(resourceId, str)) {
                    b11.setStatus(3);
                }
                this.f2217h.remove(str2);
            }
        }
    }

    public boolean A(DownloadBean downloadBean) {
        Intrinsics.h(downloadBean, "downloadInfo");
        ConcurrentHashMap concurrentHashMap = this.f2211b;
        String resourceId = downloadBean.getResourceId();
        if (resourceId == null) {
            resourceId = downloadBean.getUrl();
        }
        return concurrentHashMap.containsKey(resourceId);
    }

    public void B() {
        z0((DownloadBean) null);
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x0038  */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x005f A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x0064  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0024  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.Object C(kotlin.coroutines.Continuation r12) {
        /*
            r11 = this;
            boolean r0 = r12 instanceof com.transsnet.downloader.manager.DownloadManagerImpl$scheduleDownloadTask$1
            if (r0 == 0) goto L_0x0013
            r0 = r12
            com.transsnet.downloader.manager.DownloadManagerImpl$scheduleDownloadTask$1 r0 = (com.transsnet.downloader.manager.DownloadManagerImpl$scheduleDownloadTask$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            com.transsnet.downloader.manager.DownloadManagerImpl$scheduleDownloadTask$1 r0 = new com.transsnet.downloader.manager.DownloadManagerImpl$scheduleDownloadTask$1
            r0.<init>(r11, r12)
        L_0x0018:
            java.lang.Object r12 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L_0x0038
            if (r2 == r4) goto L_0x0034
            if (r2 != r3) goto L_0x002c
            kotlin.ResultKt.b(r12)
            goto L_0x0060
        L_0x002c:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r0)
            throw r12
        L_0x0034:
            kotlin.ResultKt.b(r12)
            goto L_0x004a
        L_0x0038:
            kotlin.ResultKt.b(r12)
            com.transsnet.downloader.manager.DownloadEsHelper$a r12 = com.transsnet.downloader.manager.DownloadEsHelper.f2194m
            com.transsnet.downloader.manager.DownloadEsHelper r12 = r12.a()
            r0.label = r4
            java.lang.Object r12 = r12.C(r0)
            if (r12 != r1) goto L_0x004a
            return r1
        L_0x004a:
            java.util.List r12 = (java.util.List) r12
            r11.P0(r12)
            com.transsnet.downloader.manager.DownloadEsHelper$a r12 = com.transsnet.downloader.manager.DownloadEsHelper.f2194m
            com.transsnet.downloader.manager.DownloadEsHelper r12 = r12.a()
            r0.label = r3
            r2 = 0
            r3 = 0
            java.lang.Object r12 = com.transsnet.downloader.manager.DownloadEsHelper.B(r12, r2, r0, r4, r3)
            if (r12 != r1) goto L_0x0060
            return r1
        L_0x0060:
            java.util.List r12 = (java.util.List) r12
            if (r12 == 0) goto L_0x00bb
            java.lang.Iterable r12 = (java.lang.Iterable) r12
            java.util.Iterator r12 = r12.iterator()
        L_0x006a:
            boolean r0 = r12.hasNext()
            if (r0 == 0) goto L_0x00bb
            java.lang.Object r0 = r12.next()
            com.transsion.baselib.db.download.DownloadBean r0 = (com.transsion.baselib.db.download.DownloadBean) r0
            int r1 = r0.isRead()
            if (r1 == r4) goto L_0x008f
            java.util.Set r1 = r11.f2223n
            java.lang.String r2 = r0.getResourceId()
            if (r2 != 0) goto L_0x0088
            java.lang.String r2 = r0.getUrl()
        L_0x0088:
            boolean r1 = r1.remove(r2)
            kotlin.coroutines.jvm.internal.Boxing.a(r1)
        L_0x008f:
            lg.a$a r5 = lg.a.f27369a
            java.lang.String r1 = r0.getResourceId()
            int r0 = r0.isRead()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "init add doneSet, resId = "
            r2.append(r3)
            r2.append(r1)
            java.lang.String r1 = "， it.isRead = "
            r2.append(r1)
            r2.append(r0)
            java.lang.String r7 = r2.toString()
            r9 = 4
            r10 = 0
            java.lang.String r6 = "DownloadStatus"
            r8 = 0
            lg.a.C0299a.f(r5, r6, r7, r8, r9, r10)
            goto L_0x006a
        L_0x00bb:
            kotlin.Unit r12 = kotlin.Unit.f74408a
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsnet.downloader.manager.DownloadManagerImpl.C(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public void D(List list) {
        int i11;
        Intrinsics.h(list, "list");
        if (!list.isEmpty()) {
            if (list.size() == 1) {
                p((DownloadBean) list.get(0));
                return;
            }
            oy.c cVar = this.f2214e;
            if (cVar != null) {
                i11 = cVar.e();
            } else {
                i11 = 1;
            }
            for (int i12 = 0; i12 < i11; i12++) {
                if (i12 < list.size()) {
                    p((DownloadBean) list.get(i12));
                }
            }
            int i13 = 0;
            for (Object next : list) {
                int i14 = i13 + 1;
                if (i13 < 0) {
                    CollectionsKt.u();
                }
                DownloadBean downloadBean = (DownloadBean) next;
                long j11 = (long) i13;
                downloadBean.setUpdateTimeStamp(Long.valueOf(System.currentTimeMillis() + j11));
                downloadBean.setCreateAt(System.currentTimeMillis() + j11);
                if (i13 >= i11 && i13 != list.size() - 1) {
                    ConcurrentHashMap concurrentHashMap = this.f2218i;
                    String resourceId = downloadBean.getResourceId();
                    if (resourceId == null) {
                        resourceId = downloadBean.getUrl();
                    }
                    concurrentHashMap.put(resourceId, downloadBean);
                    ConcurrentHashMap concurrentHashMap2 = this.f2217h;
                    String resourceId2 = downloadBean.getResourceId();
                    if (resourceId2 == null) {
                        resourceId2 = downloadBean.getUrl();
                    }
                    concurrentHashMap2.remove(resourceId2);
                    if (!this.f2212c.contains(downloadBean)) {
                        this.f2212c.add(downloadBean);
                    }
                    downloadBean.setPreDownload(false);
                    downloadBean.setStatus(3);
                    com.transsnet.downloader.core.c cVar2 = this.f2213d;
                    if (cVar2 != null) {
                        cVar2.a(downloadBean);
                    }
                    Set set = this.f2220k;
                    String resourceId3 = downloadBean.getResourceId();
                    if (resourceId3 == null) {
                        resourceId3 = downloadBean.getUrl();
                    }
                    set.add(resourceId3);
                    S0();
                }
                i13 = i14;
            }
            int size = list.size() - 1;
            if (size >= i11 - 1) {
                DownloadBean downloadBean2 = (DownloadBean) list.get(size);
                if (!this.f2212c.contains(downloadBean2)) {
                    this.f2212c.add(downloadBean2);
                }
                if (!B0(downloadBean2)) {
                    downloadBean2.setStatus(3);
                    com.transsnet.downloader.core.c cVar3 = this.f2213d;
                    if (cVar3 != null) {
                        cVar3.a(downloadBean2);
                    }
                }
                Set set2 = this.f2220k;
                String resourceId4 = downloadBean2.getResourceId();
                if (resourceId4 == null) {
                    resourceId4 = downloadBean2.getUrl();
                }
                set2.add(resourceId4);
            }
            S0();
        }
    }

    public void E() {
        S0();
    }

    public void F(s0 s0Var) {
        Intrinsics.h(s0Var, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f2227r.add(s0Var);
    }

    public void G(DownloadBean downloadBean) {
        Intrinsics.h(downloadBean, "downloadInfo");
        if (v0()) {
            y0(this, downloadBean, false, 2, (Object) null);
        }
    }

    public void H() {
        this.f2229t.c();
    }

    public void I(DownloadBean downloadBean) {
        Intrinsics.h(downloadBean, "downloadInfo");
        t1 unused = k.d(this.f2230u, (CoroutineContext) null, (CoroutineStart) null, new DownloadManagerImpl$onPreDownloadSuccess$1(this, downloadBean, (Continuation<? super DownloadManagerImpl$onPreDownloadSuccess$1>) null), 3, (Object) null);
    }

    public Object a(String str, int i11, String str2, Continuation continuation) {
        return i.g(y0.b(), new DownloadManagerImpl$transformDownloadPlayUrl$3(str, i11, str2, this, (Continuation<? super DownloadManagerImpl$transformDownloadPlayUrl$3>) null), continuation);
    }

    public void b(DownloadBean downloadBean) {
        Intrinsics.h(downloadBean, "downloadInfo");
        T0(downloadBean);
        ConcurrentHashMap concurrentHashMap = this.f2218i;
        String resourceId = downloadBean.getResourceId();
        if (resourceId == null) {
            resourceId = downloadBean.getUrl();
        }
        concurrentHashMap.remove(resourceId);
        ConcurrentHashMap concurrentHashMap2 = this.f2211b;
        String resourceId2 = downloadBean.getResourceId();
        if (resourceId2 == null) {
            resourceId2 = downloadBean.getUrl();
        }
        concurrentHashMap2.remove(resourceId2);
        ConcurrentHashMap concurrentHashMap3 = this.f2217h;
        String resourceId3 = downloadBean.getResourceId();
        if (resourceId3 == null) {
            resourceId3 = downloadBean.getUrl();
        }
        concurrentHashMap3.remove(resourceId3);
        boolean remove = this.f2212c.remove(downloadBean);
        a.C0299a aVar = lg.a.f27369a;
        String str = this.f2210a;
        a.C0299a.f(aVar, str, "remove index " + remove, false, 4, (Object) null);
        Set set = this.f2223n;
        String resourceId4 = downloadBean.getResourceId();
        if (resourceId4 == null) {
            resourceId4 = downloadBean.getUrl();
        }
        set.add(resourceId4);
        Set set2 = this.f2220k;
        String resourceId5 = downloadBean.getResourceId();
        if (resourceId5 == null) {
            resourceId5 = downloadBean.getUrl();
        }
        set2.remove(resourceId5);
        DownloadStatusIconManager.f2235h.a().w(false);
        Set set3 = this.f2221l;
        String resourceId6 = downloadBean.getResourceId();
        if (resourceId6 == null) {
            resourceId6 = downloadBean.getUrl();
        }
        set3.remove(resourceId6);
        String name = downloadBean.getName();
        String subjectId = downloadBean.getSubjectId();
        String resourceId7 = downloadBean.getResourceId();
        int status = downloadBean.getStatus();
        aVar.p("download", new String[]{"onDownloadSuccess, name = " + name + " subjectId=" + subjectId + " resourceId=" + resourceId7 + ", status = " + status + " "}, true);
        for (s0 b11 : this.f2227r) {
            b11.b(downloadBean);
        }
        S0();
        F0();
    }

    public void c(DownloadBean downloadBean, boolean z10) {
        Intrinsics.h(downloadBean, "downloadInfo");
        for (s0 c11 : this.f2227r) {
            c11.c(downloadBean, z10);
        }
    }

    public void d() {
        C0();
    }

    public void e(m0 m0Var) {
        Intrinsics.h(m0Var, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f2226q.add(m0Var);
    }

    public Object f(String str, Continuation continuation) {
        return DownloadEsHelper.f2194m.a().o(str, continuation);
    }

    public void g(DownloadBean downloadBean) {
        Intrinsics.h(downloadBean, "downloadInfo");
        Set set = this.f2220k;
        String resourceId = downloadBean.getResourceId();
        if (resourceId == null) {
            resourceId = downloadBean.getUrl();
        }
        set.remove(resourceId);
        Set set2 = this.f2222m;
        String resourceId2 = downloadBean.getResourceId();
        if (resourceId2 == null) {
            resourceId2 = downloadBean.getUrl();
        }
        set2.remove(resourceId2);
        D0(downloadBean);
    }

    public String h(DownloadBean downloadBean) {
        Intrinsics.h(downloadBean, "bean");
        return this.f2229t.f(downloadBean);
    }

    public boolean i() {
        return !this.f2211b.isEmpty();
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0031  */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x0065 A[ORIG_RETURN, RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:26:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.Object j(java.lang.String r5, kotlin.coroutines.Continuation r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.transsnet.downloader.manager.DownloadManagerImpl$getDownloadedPlayBean$2
            if (r0 == 0) goto L_0x0013
            r0 = r6
            com.transsnet.downloader.manager.DownloadManagerImpl$getDownloadedPlayBean$2 r0 = (com.transsnet.downloader.manager.DownloadManagerImpl$getDownloadedPlayBean$2) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            com.transsnet.downloader.manager.DownloadManagerImpl$getDownloadedPlayBean$2 r0 = new com.transsnet.downloader.manager.DownloadManagerImpl$getDownloadedPlayBean$2
            r0.<init>(r4, r6)
        L_0x0018:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x0031
            if (r2 != r3) goto L_0x0029
            kotlin.ResultKt.b(r6)
            goto L_0x004d
        L_0x0029:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L_0x0031:
            kotlin.ResultKt.b(r6)
            com.transsnet.downloader.manager.DownloadEsHelper$a r6 = com.transsnet.downloader.manager.DownloadEsHelper.f2194m
            com.transsnet.downloader.manager.DownloadEsHelper r2 = r6.a()
            com.transsion.baselib.db.download.DownloadBean r2 = r2.S(r5)
            if (r2 != 0) goto L_0x0050
            com.transsnet.downloader.manager.DownloadEsHelper r6 = r6.a()
            r0.label = r3
            java.lang.Object r6 = r6.R(r5, r0)
            if (r6 != r1) goto L_0x004d
            return r1
        L_0x004d:
            r2 = r6
            com.transsion.baselib.db.download.DownloadBean r2 = (com.transsion.baselib.db.download.DownloadBean) r2
        L_0x0050:
            if (r2 == 0) goto L_0x0065
            boolean r5 = r2.isCompleted()
            if (r5 != r3) goto L_0x0065
            java.lang.String r5 = r2.getPath()
            if (r5 == 0) goto L_0x0065
            int r5 = r5.length()
            if (r5 <= 0) goto L_0x0065
            goto L_0x0066
        L_0x0065:
            r2 = 0
        L_0x0066:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsnet.downloader.manager.DownloadManagerImpl.j(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public void k(DownloadBean downloadBean) {
        Intrinsics.h(downloadBean, "downloadInfo");
        if (ThreadUtils.j()) {
            W0(downloadBean);
        } else {
            t1 unused = k.d(this.f2230u, (CoroutineContext) null, (CoroutineStart) null, new DownloadManagerImpl$waitDownloadingAndStartNewTask$1(this, downloadBean, (Continuation<? super DownloadManagerImpl$waitDownloadingAndStartNewTask$1>) null), 3, (Object) null);
        }
    }

    public void l(DownloadBean downloadBean, Function1 function1) {
        Intrinsics.h(downloadBean, "downloadInfo");
        l0(downloadBean, true, new n(this, downloadBean, function1, downloadBean.getPath()));
    }

    public void m() {
        w0(false);
    }

    public void n(b bVar) {
        Intrinsics.h(bVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f2225p.setWaitCount(this.f2220k.size());
        this.f2225p.setLoadingCount(this.f2221l.size());
        this.f2225p.setErrorCount(this.f2222m.size());
        this.f2225p.setDoneCount(this.f2223n.size());
        bVar.a(this.f2225p);
        this.f2219j = bVar;
    }

    public void o() {
        this.f2229t.h();
    }

    public Object o0(Continuation continuation) {
        return DownloadEsHelper.f2194m.a().y(continuation);
    }

    public void p(DownloadBean downloadBean) {
        Intrinsics.h(downloadBean, "downloadInfo");
        a.C0299a aVar = lg.a.f27369a;
        String n02 = n0();
        aVar.c("download", n02 + " --> download() --> downloadInfo = " + downloadBean, false);
        if (A(downloadBean)) {
            String n03 = n0();
            a.C0299a.f(aVar, "download", n03 + " --> download() --> 任务已存在", false, 4, (Object) null);
            return;
        }
        DownloadEsHelper.f2194m.a().h();
        if (!this.f2212c.contains(downloadBean)) {
            this.f2212c.add(downloadBean);
        }
        String n04 = n0();
        String name = downloadBean.getName();
        aVar.p("download", new String[]{n04 + " --> download() -->, 添加新的任务 -- name = " + name + " "}, true);
        D0(downloadBean);
    }

    public void q() {
        this.f2229t.b();
    }

    public void r(oy.c cVar) {
        Intrinsics.h(cVar, XLogUtil.TAG);
        oy.c cVar2 = this.f2214e;
        if (cVar2 == null || cVar2 == null || cVar2.e() != cVar.e()) {
            if (cVar.e() > 1 && this.f2211b.size() < cVar.e()) {
                for (DownloadBean downloadBean : this.f2212c) {
                    if (!downloadBean.isDownloading() && downloadBean.getStatus() != 4 && cVar.e() - this.f2211b.size() > 0) {
                        lg.a.f27369a.p("download", new String[]{n0() + " --> set new config, start other task, task:" + cVar.e() + ", cur:" + this.f2211b.size() + " "}, true);
                        p(downloadBean);
                    }
                }
            } else if (this.f2211b.size() > 1 && this.f2211b.size() > cVar.e()) {
                for (int size = this.f2212c.size() - 1; size > 0; size--) {
                    DownloadBean downloadBean2 = (DownloadBean) this.f2212c.get(size);
                    if (downloadBean2.isDownloading() && cVar.e() <= this.f2211b.size()) {
                        x0(downloadBean2, false);
                        lg.a.f27369a.p("download", new String[]{n0() + " --> set new config, pause task, task:" + cVar.e() + ", cur:" + this.f2211b.size() + " "}, true);
                    }
                }
            }
        }
        this.f2214e = cVar;
    }

    public void s(String str, Function1 function1) {
        Intrinsics.h(function1, "callback");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        Iterator it = this.f2212c.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            T t11 = (DownloadBean) it.next();
            if (TextUtils.equals(t11.getResourceId(), str)) {
                objectRef.element = t11;
                function1.invoke(t11);
                break;
            }
        }
        if (objectRef.element == null) {
            t1 unused = k.d(this.f2230u, (CoroutineContext) null, (CoroutineStart) null, new DownloadManagerImpl$getDownloadByResId$2(objectRef, str, function1, this, (Continuation<? super DownloadManagerImpl$getDownloadByResId$2>) null), 3, (Object) null);
        }
    }

    public void t(DownloadBean downloadBean, boolean z10) {
        Intrinsics.h(downloadBean, "downloadInfo");
        if (v0() || z10) {
            if (!this.f2212c.contains(downloadBean)) {
                this.f2212c.add(downloadBean);
            }
            a.C0299a aVar = lg.a.f27369a;
            String str = this.f2210a;
            String totalTitleName = downloadBean.getTotalTitleName();
            int status = downloadBean.getStatus();
            aVar.c(str, "resume, name = " + totalTitleName + ", cur status = " + status + ", " + downloadBean, true);
            Set set = this.f2220k;
            String resourceId = downloadBean.getResourceId();
            if (resourceId == null) {
                resourceId = downloadBean.getUrl();
            }
            set.remove(resourceId);
            Set set2 = this.f2222m;
            String resourceId2 = downloadBean.getResourceId();
            if (resourceId2 == null) {
                resourceId2 = downloadBean.getUrl();
            }
            set2.remove(resourceId2);
            D0(downloadBean);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0031  */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x0065 A[ORIG_RETURN, RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:26:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.Object u(java.lang.String r5, int r6, int r7, kotlin.coroutines.Continuation r8) {
        /*
            r4 = this;
            boolean r0 = r8 instanceof com.transsnet.downloader.manager.DownloadManagerImpl$getDownloadedPlayBean$1
            if (r0 == 0) goto L_0x0013
            r0 = r8
            com.transsnet.downloader.manager.DownloadManagerImpl$getDownloadedPlayBean$1 r0 = (com.transsnet.downloader.manager.DownloadManagerImpl$getDownloadedPlayBean$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            com.transsnet.downloader.manager.DownloadManagerImpl$getDownloadedPlayBean$1 r0 = new com.transsnet.downloader.manager.DownloadManagerImpl$getDownloadedPlayBean$1
            r0.<init>(r4, r8)
        L_0x0018:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x0031
            if (r2 != r3) goto L_0x0029
            kotlin.ResultKt.b(r8)
            goto L_0x004d
        L_0x0029:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L_0x0031:
            kotlin.ResultKt.b(r8)
            com.transsnet.downloader.manager.DownloadEsHelper$a r8 = com.transsnet.downloader.manager.DownloadEsHelper.f2194m
            com.transsnet.downloader.manager.DownloadEsHelper r2 = r8.a()
            com.transsion.baselib.db.download.DownloadBean r2 = r2.K(r5, r6, r7)
            if (r2 != 0) goto L_0x0050
            com.transsnet.downloader.manager.DownloadEsHelper r8 = r8.a()
            r0.label = r3
            java.lang.Object r8 = r8.J(r5, r6, r7, r0)
            if (r8 != r1) goto L_0x004d
            return r1
        L_0x004d:
            r2 = r8
            com.transsion.baselib.db.download.DownloadBean r2 = (com.transsion.baselib.db.download.DownloadBean) r2
        L_0x0050:
            if (r2 == 0) goto L_0x0065
            boolean r5 = r2.isCompleted()
            if (r5 != r3) goto L_0x0065
            java.lang.String r5 = r2.getPath()
            if (r5 == 0) goto L_0x0065
            int r5 = r5.length()
            if (r5 <= 0) goto L_0x0065
            goto L_0x0066
        L_0x0065:
            r2 = 0
        L_0x0066:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsnet.downloader.manager.DownloadManagerImpl.u(java.lang.String, int, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public void v(DownloadBean downloadBean) {
        Intrinsics.h(downloadBean, "downloadInfo");
        downloadBean.setPreDownload(false);
        ConcurrentHashMap concurrentHashMap = this.f2211b;
        String resourceId = downloadBean.getResourceId();
        if (resourceId == null) {
            resourceId = downloadBean.getUrl();
        }
        concurrentHashMap.remove(resourceId);
        com.transsnet.downloader.core.c cVar = this.f2213d;
        if (cVar != null) {
            cVar.a(downloadBean);
        }
        ConcurrentHashMap concurrentHashMap2 = this.f2218i;
        String resourceId2 = downloadBean.getResourceId();
        if (resourceId2 == null) {
            resourceId2 = downloadBean.getUrl();
        }
        concurrentHashMap2.remove(resourceId2);
        ConcurrentHashMap concurrentHashMap3 = this.f2217h;
        String resourceId3 = downloadBean.getResourceId();
        if (resourceId3 == null) {
            resourceId3 = downloadBean.getUrl();
        }
        concurrentHashMap3.remove(resourceId3);
        if (DownloadUtil.f2283a.E(downloadBean)) {
            N0(downloadBean);
            return;
        }
        Set set = this.f2222m;
        String resourceId4 = downloadBean.getResourceId();
        if (resourceId4 == null) {
            resourceId4 = downloadBean.getUrl();
        }
        set.add(resourceId4);
        Set set2 = this.f2221l;
        String resourceId5 = downloadBean.getResourceId();
        if (resourceId5 == null) {
            resourceId5 = downloadBean.getUrl();
        }
        set2.remove(resourceId5);
        a.C0299a aVar = lg.a.f27369a;
        String name = downloadBean.getName();
        String resourceId6 = downloadBean.getResourceId();
        String subjectId = downloadBean.getSubjectId();
        int size = this.f2221l.size();
        int size2 = this.f2222m.size();
        int size3 = this.f2220k.size();
        aVar.i("download", "Download Failed, name = " + name + ", resourceId = " + resourceId6 + "，subjectId = " + subjectId + "，remove from loading, add to error， loading  = " + size + ", error  = " + size2 + " , wait  = " + size3 + " ", true);
        S0();
        F0();
    }

    public void w() {
        O0(false);
    }

    public void x(m0 m0Var) {
        Intrinsics.h(m0Var, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        if (this.f2226q.contains(m0Var)) {
            this.f2226q.remove(m0Var);
        }
    }

    public Long y() {
        long j11 = 0;
        for (DownloadBean progress : this.f2212c) {
            j11 += progress.getProgress();
        }
        return Long.valueOf(j11);
    }

    public void z(List list, Function1 function1) {
        Integer num;
        a.C0299a aVar = lg.a.f27369a;
        String str = this.f2210a;
        if (list != null) {
            num = Integer.valueOf(list.size());
        } else {
            num = null;
        }
        a.C0299a.f(aVar, str, "remove list ,size = " + num, false, 4, (Object) null);
        if (list != null) {
            L0(list, 0, new m(function1, this));
        }
    }
}
