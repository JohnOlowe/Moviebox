package com.transsion.shorttv.ui.widget;

import android.os.Environment;
import android.os.Handler;
import android.os.Looper;
import android.os.StatFs;
import android.view.View;
import com.transsion.shorttv.bean.DownloadItem;
import com.transsion.shorttv.utils.h;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import lg.a;
import qs.d;

/* compiled from: source */
public final class c {

    /* renamed from: f  reason: collision with root package name */
    public static final a f65770f = new a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private final View f65771a;

    /* renamed from: b  reason: collision with root package name */
    private final b f65772b;

    /* renamed from: c  reason: collision with root package name */
    private final Handler f65773c = new Handler(Looper.getMainLooper());

    /* renamed from: d  reason: collision with root package name */
    private final Runnable f65774d = new a(this);

    /* renamed from: e  reason: collision with root package name */
    private final Runnable f65775e = new b(this);

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* compiled from: source */
    public interface b {
        d a();

        String b();

        boolean c();

        void d();
    }

    public c(View view, b bVar) {
        Intrinsics.h(view, "bubbleView");
        Intrinsics.h(bVar, "conditionProvider");
        this.f65771a = view;
        this.f65772b = bVar;
    }

    private final long e() {
        try {
            StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
            return statFs.getAvailableBlocksLong() * statFs.getBlockSizeLong();
        } catch (Exception e11) {
            a.C0299a aVar = lg.a.f27369a;
            String message = e11.getMessage();
            a.C0299a.l(aVar, "DownloadGuideBubble", "getAvailableStorageBytes error: " + message, false, 4, (Object) null);
            return 0;
        }
    }

    /* access modifiers changed from: private */
    public static final void g(c cVar) {
        cVar.f();
    }

    private final void j() {
        this.f65772b.d();
        a.C0299a.f(lg.a.f27369a, "DownloadGuideBubble", "showBubble: UI restored, showing bubble", false, 4, (Object) null);
        yr.b.e(this.f65771a);
        this.f65773c.removeCallbacks(this.f65775e);
        this.f65773c.postDelayed(this.f65775e, 6000);
    }

    /* access modifiers changed from: private */
    public static final void k(c cVar) {
        cVar.l();
    }

    private final void l() {
        DownloadItem downloadItem;
        a.C0299a aVar = lg.a.f27369a;
        a.C0299a.f(aVar, "DownloadGuideBubble", "tryShowBubble: checking conditions...", false, 4, (Object) null);
        if (!this.f65772b.c()) {
            a.C0299a.f(aVar, "DownloadGuideBubble", "tryShowBubble: SKIP - not buffering", false, 4, (Object) null);
            return;
        }
        h hVar = h.f65860a;
        if (!hVar.c()) {
            a.C0299a.f(aVar, "DownloadGuideBubble", "tryShowBubble: SKIP - fatigue control (shown within 3 days)", false, 4, (Object) null);
            return;
        }
        long e11 = e();
        if (e11 < 524288000) {
            long j11 = (long) 1024;
            long j12 = (e11 / j11) / j11;
            a.C0299a.f(aVar, "DownloadGuideBubble", "tryShowBubble: SKIP - storage insufficient (" + j12 + "MB < 500MB)", false, 4, (Object) null);
            return;
        }
        String b11 = this.f65772b.b();
        d a11 = this.f65772b.a();
        if (a11 != null) {
            downloadItem = a11.g(b11);
        } else {
            downloadItem = null;
        }
        if (downloadItem != null) {
            a.C0299a.f(aVar, "DownloadGuideBubble", "tryShowBubble: SKIP - video already in download list (resourceId=" + b11 + ")", false, 4, (Object) null);
            return;
        }
        a.C0299a.f(aVar, "DownloadGuideBubble", "tryShowBubble: ALL conditions met, showing bubble!", false, 4, (Object) null);
        hVar.f();
        j();
    }

    public final void c() {
        this.f65773c.removeCallbacksAndMessages((Object) null);
        a.C0299a.f(lg.a.f27369a, "DownloadGuideBubble", "destroy: all callbacks cleared", false, 4, (Object) null);
    }

    public final void d() {
        this.f65773c.removeCallbacks(this.f65774d);
        f();
        a.C0299a.f(lg.a.f27369a, "DownloadGuideBubble", "dismiss: timer cancelled + bubble hidden", false, 4, (Object) null);
    }

    public final void f() {
        this.f65773c.removeCallbacks(this.f65775e);
        if (this.f65771a.getVisibility() == 0) {
            a.C0299a.f(lg.a.f27369a, "DownloadGuideBubble", "hide: bubble hidden", false, 4, (Object) null);
        }
        yr.b.b(this.f65771a);
    }

    public final void h() {
        this.f65773c.removeCallbacks(this.f65774d);
        a.C0299a.f(lg.a.f27369a, "DownloadGuideBubble", "onBufferingEnd: timer cancelled", false, 4, (Object) null);
    }

    public final void i() {
        this.f65773c.removeCallbacks(this.f65774d);
        this.f65773c.postDelayed(this.f65774d, 5000);
        a.C0299a.f(lg.a.f27369a, "DownloadGuideBubble", "onBufferingStart: timer started (5000ms)", false, 4, (Object) null);
    }
}
