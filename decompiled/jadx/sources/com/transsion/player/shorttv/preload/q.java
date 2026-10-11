package com.transsion.player.shorttv.preload;

import android.app.Application;
import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import androidx.core.app.NotificationCompat;
import androidx.media3.exoplayer.offline.DownloadManager;
import androidx.media3.exoplayer.offline.DownloadRequest;
import androidx.media3.exoplayer.offline.DownloadService;
import androidx.media3.exoplayer.offline.c;
import androidx.media3.exoplayer.scheduler.Requirements;
import com.blankj.utilcode.util.Utils;
import com.cloud.tmc.kernel.utils.UrlUtils;
import com.transsion.player.exo.DemoDownloadService;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import oo.d;
import oo.e;

/* compiled from: source */
public final class q {

    /* renamed from: a  reason: collision with root package name */
    public static final q f57428a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public static final ConcurrentHashMap f57429b = new ConcurrentHashMap();

    /* renamed from: c  reason: collision with root package name */
    private static final Lazy f57430c = LazyKt.b(new h());

    /* renamed from: d  reason: collision with root package name */
    private static final HandlerThread f57431d;

    /* renamed from: e  reason: collision with root package name */
    private static final Handler f57432e;

    /* renamed from: f  reason: collision with root package name */
    private static final long f57433f = 100;

    /* renamed from: g  reason: collision with root package name */
    private static final Function0 f57434g = new i();

    /* renamed from: h  reason: collision with root package name */
    private static final b f57435h;

    /* renamed from: i  reason: collision with root package name */
    private static boolean f57436i;

    /* compiled from: source */
    public static final class a extends Handler {
        a(Looper looper) {
            super(looper);
        }

        public void dispatchMessage(Message message) {
            Intrinsics.h(message, NotificationCompat.CATEGORY_MESSAGE);
            try {
                super.dispatchMessage(message);
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    /* compiled from: source */
    public static final class b implements DownloadManager.d {
        b() {
        }

        public void a(DownloadManager downloadManager, boolean z10) {
            Intrinsics.h(downloadManager, "downloadManager");
            Log.e("VideoPreloadUtil", "onWaitingForRequirementsChanged:");
        }

        public void b(DownloadManager downloadManager, c cVar) {
            Intrinsics.h(downloadManager, "downloadManager");
            Intrinsics.h(cVar, "download");
            Log.e("VideoPreloadUtil", "onDownloadRemoved:");
        }

        public void c(DownloadManager downloadManager, boolean z10) {
            Intrinsics.h(downloadManager, "downloadManager");
            Log.e("VideoPreloadUtil", "onDownloadsPausedChanged:");
        }

        public void d(DownloadManager downloadManager) {
            Intrinsics.h(downloadManager, "downloadManager");
            Log.e("VideoPreloadUtil", "onIdle:");
            q.f57428a.B();
        }

        public void e(DownloadManager downloadManager, Requirements requirements, int i11) {
            Intrinsics.h(downloadManager, "downloadManager");
            Intrinsics.h(requirements, "requirements");
            Log.e("VideoPreloadUtil", "onRequirementsStateChanged:");
        }

        public void f(DownloadManager downloadManager, c cVar, Exception exc) {
            Intrinsics.h(downloadManager, "downloadManager");
            Intrinsics.h(cVar, "download");
            String str = cVar.f13762a.f13692id;
            long a11 = cVar.a();
            long j11 = cVar.f13766e;
            float b11 = cVar.b();
            Log.e("VideoPreloadUtil", "onDownloadChanged:  download.requestId:" + str + "     bytesDownloaded:" + a11 + "  contentLength:" + j11 + "  percentDownloaded:" + b11);
            a aVar = (a) q.f57429b.get(cVar.f13762a.f13692id);
            if (aVar != null) {
                aVar.h(cVar.a());
                aVar.g(cVar.f13766e);
                int i11 = cVar.f13763b;
                if (i11 == 2) {
                    long b12 = aVar.b();
                    long d11 = aVar.d();
                    if (1 <= d11 && d11 < b12) {
                        q qVar = q.f57428a;
                        String str2 = aVar.e().f13692id;
                        Intrinsics.g(str2, "id");
                        qVar.D(str2);
                    }
                } else if (i11 == 1 || i11 == 3) {
                    q qVar2 = q.f57428a;
                    String str3 = aVar.e().f13692id;
                    Intrinsics.g(str3, "id");
                    qVar2.x(str3);
                }
            }
            q.f57428a.A();
        }

        public void g(DownloadManager downloadManager) {
            Intrinsics.h(downloadManager, "downloadManager");
        }
    }

    static {
        q qVar = new q();
        f57428a = qVar;
        HandlerThread handlerThread = new HandlerThread("VideoPreloadUtil");
        f57431d = handlerThread;
        b bVar = new b();
        f57435h = bVar;
        handlerThread.start();
        f57432e = new a(handlerThread.getLooper());
        co.a.h(qVar.o()).d(bVar);
    }

    private q() {
    }

    /* access modifiers changed from: private */
    public final void A() {
        if (!f57436i) {
            f57436i = true;
            p();
        }
    }

    /* access modifiers changed from: private */
    public final void B() {
        f57436i = false;
        f57432e.removeCallbacks(new k(f57434g));
    }

    /* access modifiers changed from: private */
    public static final void C(Function0 function0) {
        function0.invoke();
    }

    /* access modifiers changed from: private */
    public static final void E(String str) {
        e eVar = e.f62915a;
        e.d(eVar, "VideoPreloadUtil", "stopPreload   key:" + str, false, 4, (Object) null);
        DownloadService.z(f57428a.o(), DemoDownloadService.class, str, 10086, false);
    }

    /* access modifiers changed from: private */
    public static final Unit F() {
        for (Object next : co.a.h(f57428a.o()).e()) {
            Intrinsics.g(next, "next(...)");
            c cVar = (c) next;
            if (cVar.f13763b == 2) {
                String str = cVar.f13762a.f13692id;
                long a11 = cVar.a();
                long j11 = cVar.f13766e;
                float b11 = cVar.b();
                StringBuilder sb2 = new StringBuilder();
                sb2.append("progress 111:  download.requestId:");
                sb2.append(str);
                sb2.append("     bytesDownloaded:");
                sb2.append(a11);
                sb2.append("  contentLength:");
                sb2.append(j11);
                sb2.append("  percentDownloaded:");
                sb2.append(b11);
                a aVar = (a) f57429b.get(cVar.f13762a.f13692id);
                if (aVar != null) {
                    aVar.h(cVar.a());
                    aVar.g(cVar.f13766e);
                    long b12 = aVar.b();
                    long d11 = aVar.d();
                    if (1 <= d11 && d11 < b12) {
                        q qVar = f57428a;
                        String str2 = aVar.e().f13692id;
                        Intrinsics.g(str2, "id");
                        qVar.x(str2);
                    }
                }
            }
        }
        if (f57436i) {
            f57428a.p();
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Application m() {
        return Utils.a();
    }

    private final Context o() {
        Object value = f57430c.getValue();
        Intrinsics.g(value, "getValue(...)");
        return (Context) value;
    }

    private final void p() {
        Handler handler = f57432e;
        Function0 function0 = f57434g;
        handler.removeCallbacks(new n(function0));
        handler.postDelayed(new o(function0), f57433f);
    }

    /* access modifiers changed from: private */
    public static final void q(Function0 function0) {
        function0.invoke();
    }

    /* access modifiers changed from: private */
    public static final void r(Function0 function0) {
        function0.invoke();
    }

    /* access modifiers changed from: private */
    public static final void u(ao.e eVar) {
        q qVar = f57428a;
        qVar.s(qVar.n(eVar));
    }

    /* access modifiers changed from: private */
    public static final void v(a aVar) {
        String c11 = aVar.c();
        long b11 = aVar.b();
        long d11 = aVar.d();
        long a11 = aVar.a();
        Log.e("VideoPreloadUtil", "preloadVideo id:" + c11 + " downloadLength:" + b11 + "  maxLength:" + d11 + " contentLength:" + a11);
        if (aVar.d() == -1 || aVar.b() < aVar.d()) {
            Class<DemoDownloadService> cls = DemoDownloadService.class;
            if (aVar.f()) {
                DownloadService.z(f57428a.o(), cls, aVar.c(), 0, false);
                Log.e("VideoPreloadUtil", "checkToStart restart  shortTVItem:" + aVar);
                return;
            }
            DownloadService.x(f57428a.o(), cls, aVar.e(), false);
            Log.e("VideoPreloadUtil", "checkToStart add    shortTVItem:" + aVar);
        }
    }

    /* access modifiers changed from: private */
    public static final void y(String str) {
        e eVar = e.f62915a;
        e.d(eVar, "VideoPreloadUtil", "removePreload   key:" + str, false, 4, (Object) null);
        DownloadService.y(f57428a.o(), DemoDownloadService.class, str, false);
    }

    public final void D(String str) {
        Intrinsics.h(str, "key");
        z(new m(str));
    }

    public final String G(String str) {
        int i11;
        if (str != null) {
            i11 = StringsKt.o0(str, UrlUtils.QUESTION_MARK, 0, false, 6, (Object) null);
        } else {
            i11 = -1;
        }
        if (str == null || i11 < 0) {
            d.a aVar = d.f62913a;
            if (str == null) {
                str = "";
            }
            return aVar.a(str);
        }
        return d.f62913a.a((String) StringsKt.S0(str, new String[]{UrlUtils.QUESTION_MARK}, false, 0, 6, (Object) null).get(0));
    }

    public final a n(ao.e eVar) {
        String str;
        DownloadRequest downloadRequest;
        ao.e eVar2 = eVar;
        Intrinsics.h(eVar2, "shortTVItem");
        ConcurrentHashMap concurrentHashMap = f57429b;
        a aVar = (a) concurrentHashMap.get(eVar.g());
        if (aVar != null) {
            e eVar3 = e.f62915a;
            e.b(eVar3, "VideoPreloadUtil", "createDownloadRequest [from map]  shortTVItem:" + eVar2, false, 4, (Object) null);
            return aVar;
        }
        c h11 = co.a.h(Utils.a()).f().h(eVar.g());
        if (h11 == null || (downloadRequest = h11.f13762a) == null) {
            str = null;
        } else {
            str = downloadRequest.f13692id;
        }
        if (Intrinsics.c(str, eVar.g())) {
            e eVar4 = e.f62915a;
            e.b(eVar4, "VideoPreloadUtil", "createDownloadRequest [from currentDownloads]   shortTVItem:" + eVar2, false, 4, (Object) null);
            String g11 = eVar.g();
            String k11 = eVar.k();
            DownloadRequest downloadRequest2 = h11.f13762a;
            Intrinsics.g(downloadRequest2, "request");
            return new a(g11, k11, downloadRequest2, h11.f13766e, h11.a(), 307200, true);
        }
        String g12 = eVar.g();
        String k12 = eVar.k();
        DownloadRequest a11 = new DownloadRequest.b(g12, Uri.parse(k12)).b(g12).a();
        Intrinsics.g(a11, "build(...)");
        a aVar2 = new a(g12, k12, a11, -1, 0, 307200, false);
        concurrentHashMap.put(g12, aVar2);
        e eVar5 = e.f62915a;
        e.b(eVar5, "VideoPreloadUtil", "createDownloadRequest [from new]  shortTVItem:" + eVar2, false, 4, (Object) null);
        return aVar2;
    }

    public final a s(a aVar) {
        Intrinsics.h(aVar, "shortTVDownloadBean");
        z(new p(aVar));
        return aVar;
    }

    public final void t(ao.e eVar) {
        Intrinsics.h(eVar, "shortTVItem");
        z(new j(eVar));
    }

    public final a w(ao.e eVar) {
        Intrinsics.h(eVar, "shortTVItem");
        a n11 = n(eVar);
        s(n11);
        return n11;
    }

    public final void x(String str) {
        Intrinsics.h(str, "key");
        f57429b.remove(str);
        z(new l(str));
    }

    public final void z(Runnable runnable) {
        Intrinsics.h(runnable, "runnable");
        f57432e.post(runnable);
    }
}
