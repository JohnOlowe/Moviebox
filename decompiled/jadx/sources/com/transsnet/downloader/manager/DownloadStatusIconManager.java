package com.transsnet.downloader.manager;

import com.blankj.utilcode.util.Utils;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.transsnet.downloader.callback.DownloadTaskStat;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import ny.b;
import ny.e;

/* compiled from: source */
public final class DownloadStatusIconManager implements b {

    /* renamed from: h  reason: collision with root package name */
    public static final a f2235h = new a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */

    /* renamed from: i  reason: collision with root package name */
    public static final Lazy f2236i = LazyKt.b(new q());

    /* renamed from: a  reason: collision with root package name */
    private final Lazy f2237a = LazyKt.b(new r());

    /* renamed from: b  reason: collision with root package name */
    private final List f2238b = new ArrayList();
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public int f2239c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public int f2240d;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public int f2241e;
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public int f2242f;
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public boolean f2243g = com.transsion.baselib.report.launch.b.f1681a.b().getBoolean("k_download_done_status", true);

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final DownloadStatusIconManager a() {
            return (DownloadStatusIconManager) DownloadStatusIconManager.f2236i.getValue();
        }

        private a() {
        }
    }

    public DownloadStatusIconManager() {
        q().n(this);
    }

    /* access modifiers changed from: private */
    public static final g p() {
        return p.f71502a.a(Utils.a());
    }

    private final g q() {
        return (g) this.f2237a.getValue();
    }

    /* access modifiers changed from: private */
    public static final DownloadStatusIconManager s() {
        return new DownloadStatusIconManager();
    }

    /* access modifiers changed from: private */
    public final void t(int i11, int i12) {
        for (e a11 : this.f2238b) {
            a11.a(i11, i12);
        }
    }

    static /* synthetic */ void u(DownloadStatusIconManager downloadStatusIconManager, int i11, int i12, int i13, Object obj) {
        if ((i13 & 2) != 0) {
            i12 = -1;
        }
        downloadStatusIconManager.t(i11, i12);
    }

    public void a(DownloadTaskStat downloadTaskStat) {
        Intrinsics.h(downloadTaskStat, "downloadTaskStat");
        t1 unused = k.d(o0.a(y0.c()), (CoroutineContext) null, (CoroutineStart) null, new DownloadStatusIconManager$onChange$1(this, downloadTaskStat, (Continuation<? super DownloadStatusIconManager$onChange$1>) null), 3, (Object) null);
    }

    public final void o(e eVar) {
        Intrinsics.h(eVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        if (!this.f2238b.contains(eVar)) {
            this.f2238b.add(eVar);
        }
        q().E();
    }

    public final void r() {
        t1 unused = k.d(o0.a(y0.c()), (CoroutineContext) null, (CoroutineStart) null, new DownloadStatusIconManager$initDownloadUnreadList$1(this, (Continuation<? super DownloadStatusIconManager$initDownloadUnreadList$1>) null), 3, (Object) null);
    }

    public final void v(e eVar) {
        Intrinsics.h(eVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f2238b.remove(eVar);
    }

    public final void w(boolean z10) {
        com.transsion.baselib.report.launch.b.f1681a.b().putBoolean("k_download_done_status", z10);
        this.f2243g = z10;
    }
}
