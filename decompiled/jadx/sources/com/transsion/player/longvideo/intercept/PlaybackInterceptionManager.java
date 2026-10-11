package com.transsion.player.longvideo.intercept;

import ak.g;
import ak.o;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.v;
import com.therouter.TheRouter;
import com.transsion.ad.bidding.interstitial.BiddingInterstitialManager;
import com.transsion.memberapi.IPremiumApi;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.player.longvideo.intercept.d;
import com.transsion.player.longvideo.ui.LongVodUiType;
import ho.j;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;
import lg.a;

/* compiled from: source */
public final class PlaybackInterceptionManager {

    /* renamed from: a  reason: collision with root package name */
    private LongVodUiType f56939a = LongVodUiType.PORTRAIT;

    /* renamed from: b  reason: collision with root package name */
    private boolean f56940b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public j f56941c;

    /* renamed from: d  reason: collision with root package name */
    private go.a f56942d;

    /* renamed from: e  reason: collision with root package name */
    private FrameLayout f56943e;
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public d f56944f;

    /* renamed from: g  reason: collision with root package name */
    private int f56945g = 5000;

    /* renamed from: h  reason: collision with root package name */
    private String f56946h;
    /* access modifiers changed from: private */

    /* renamed from: i  reason: collision with root package name */
    public boolean f56947i = true;
    /* access modifiers changed from: private */

    /* renamed from: j  reason: collision with root package name */
    public boolean f56948j;

    /* renamed from: k  reason: collision with root package name */
    private boolean f56949k;
    /* access modifiers changed from: private */

    /* renamed from: l  reason: collision with root package name */
    public String f56950l;

    /* renamed from: m  reason: collision with root package name */
    private String f56951m;

    /* renamed from: n  reason: collision with root package name */
    private String f56952n;

    /* renamed from: o  reason: collision with root package name */
    private Function0 f56953o;
    /* access modifiers changed from: private */

    /* renamed from: p  reason: collision with root package name */
    public BiddingInterstitialManager f56954p;

    /* compiled from: source */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f56955a;

        /* JADX WARNING: Can't wrap try/catch for region: R(9:0|1|2|3|4|5|6|7|9) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x0019 */
        static {
            /*
                com.transsion.player.longvideo.ui.LongVodUiType[] r0 = com.transsion.player.longvideo.ui.LongVodUiType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.transsion.player.longvideo.ui.LongVodUiType r1 = com.transsion.player.longvideo.ui.LongVodUiType.LAND     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                com.transsion.player.longvideo.ui.LongVodUiType r1 = com.transsion.player.longvideo.ui.LongVodUiType.PORTRAIT     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                com.transsion.player.longvideo.ui.LongVodUiType r1 = com.transsion.player.longvideo.ui.LongVodUiType.MIDDLE     // Catch:{ NoSuchFieldError -> 0x0022 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0022 }
            L_0x0022:
                f56955a = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.transsion.player.longvideo.intercept.PlaybackInterceptionManager.a.<clinit>():void");
        }
    }

    /* compiled from: source */
    public static final class b implements d {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ PlaybackInterceptionManager f56956a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ PlaybackInterceptAdView f56957b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ d f56958c;

        b(PlaybackInterceptionManager playbackInterceptionManager, PlaybackInterceptAdView playbackInterceptAdView, d dVar) {
            this.f56956a = playbackInterceptionManager;
            this.f56957b = playbackInterceptAdView;
            this.f56958c = dVar;
        }

        /* access modifiers changed from: private */
        public static final void h(PlaybackInterceptAdView playbackInterceptAdView, d dVar) {
            playbackInterceptAdView.destroy();
            if (dVar != null) {
                dVar.onComplete();
            }
        }

        public void a() {
            d.a.d(this);
        }

        public void b() {
            d.a.b(this);
        }

        public go.b c() {
            return d.a.a(this);
        }

        public void d() {
            d.a.e(this);
        }

        public void e() {
            d.a.g(this);
        }

        public void f() {
            d.a.f(this);
            d o11 = this.f56956a.f56944f;
            if (o11 != null) {
                o11.f();
            }
        }

        public void onComplete() {
            a.C0299a aVar = lg.a.f27369a;
            String p11 = this.f56956a.x();
            a.C0299a.f(aVar, "premium_p", p11 + " --> handlePause() --> 暂停广告展示结束", false, 4, (Object) null);
            PlaybackInterceptAdView playbackInterceptAdView = this.f56957b;
            playbackInterceptAdView.postDelayed(new z(playbackInterceptAdView, this.f56958c), 200);
        }
    }

    /* compiled from: source */
    public static final class c implements d {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ PlaybackInterceptionManager f56959a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ PlaybackInterceptAdView f56960b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ d f56961c;

        c(PlaybackInterceptionManager playbackInterceptionManager, PlaybackInterceptAdView playbackInterceptAdView, d dVar) {
            this.f56959a = playbackInterceptionManager;
            this.f56960b = playbackInterceptAdView;
            this.f56961c = dVar;
        }

        /* access modifiers changed from: private */
        public static final void h(PlaybackInterceptAdView playbackInterceptAdView, d dVar) {
            playbackInterceptAdView.destroy();
            if (dVar != null) {
                dVar.onComplete();
            }
        }

        public void a() {
            d.a.d(this);
        }

        public void b() {
            d.a.b(this);
        }

        public go.b c() {
            return d.a.a(this);
        }

        public void d() {
            d.a.e(this);
        }

        public void e() {
            d.a.g(this);
        }

        public void f() {
            d.a.f(this);
        }

        public void onComplete() {
            a.C0299a aVar = lg.a.f27369a;
            String p11 = this.f56959a.x();
            a.C0299a.f(aVar, "premium_p", p11 + " --> onCompletion() --> 结束广告展示完成", false, 4, (Object) null);
            PlaybackInterceptAdView playbackInterceptAdView = this.f56960b;
            playbackInterceptAdView.postDelayed(new a0(playbackInterceptAdView, this.f56961c), 200);
        }
    }

    /* compiled from: source */
    public static final class d implements d {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ PlaybackInterceptionManager f56962a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ j f56963b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ go.a f56964c;

        d(PlaybackInterceptionManager playbackInterceptionManager, j jVar, go.a aVar) {
            this.f56962a = playbackInterceptionManager;
            this.f56963b = jVar;
            this.f56964c = aVar;
        }

        public void a() {
            d.a.d(this);
        }

        public void b() {
            d.a.b(this);
        }

        public go.b c() {
            return d.a.a(this);
        }

        public void d() {
            d.a.e(this);
            this.f56962a.f56948j = true;
        }

        public void e() {
            d.a.g(this);
            a.C0299a aVar = lg.a.f27369a;
            String p11 = this.f56962a.x();
            a.C0299a.f(aVar, "premium_p", p11 + " --> onProgress() --> 开启分辨率降级 --> 需要判断是否有低分辨率", false, 4, (Object) null);
            this.f56963b.f61792o.setPreviewingEnded(this.f56964c, this.f56962a.f56950l, this.f56962a, this.f56963b.f61787j.f61774g);
            d o11 = this.f56962a.f56944f;
            if (o11 != null) {
                o11.e();
            }
        }

        public void f() {
            d.a.f(this);
        }

        public void onComplete() {
            d.a.c(this);
        }
    }

    /* compiled from: source */
    public static final class e implements d {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ PlaybackInterceptionManager f56965a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ go.a f56966b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ PlaybackInterceptAdView f56967c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ VideoContentInterceptView f56968d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ d f56969e;

        e(PlaybackInterceptionManager playbackInterceptionManager, go.a aVar, PlaybackInterceptAdView playbackInterceptAdView, VideoContentInterceptView videoContentInterceptView, d dVar) {
            this.f56965a = playbackInterceptionManager;
            this.f56966b = aVar;
            this.f56967c = playbackInterceptAdView;
            this.f56968d = videoContentInterceptView;
            this.f56969e = dVar;
        }

        /* access modifiers changed from: private */
        public static final void h(VideoContentInterceptView videoContentInterceptView, PlaybackInterceptAdView playbackInterceptAdView, d dVar, PlaybackInterceptionManager playbackInterceptionManager) {
            if (videoContentInterceptView != null) {
                videoContentInterceptView.setVisibility(8);
            }
            playbackInterceptAdView.setVisibility(8);
            if (dVar != null) {
                dVar.onComplete();
            }
            playbackInterceptionManager.f56947i = false;
        }

        public void a() {
            d.a.d(this);
        }

        public void b() {
            d.a.b(this);
        }

        public go.b c() {
            return d.a.a(this);
        }

        public void d() {
            d.a.e(this);
        }

        public void e() {
            d.a.g(this);
        }

        public void f() {
            d.a.f(this);
            d o11 = this.f56965a.f56944f;
            if (o11 != null) {
                o11.f();
            }
        }

        public void onComplete() {
            PlaybackPremiumTipView playbackPremiumTipView;
            a.C0299a aVar = lg.a.f27369a;
            String p11 = this.f56965a.x();
            a.C0299a.f(aVar, "premium_p", p11 + " --> onRenderFirstFrame() --> 启播广告展示结束", false, 4, (Object) null);
            j s11 = this.f56965a.f56941c;
            if (!(s11 == null || (playbackPremiumTipView = s11.f61792o) == null)) {
                playbackPremiumTipView.setPreviewing(this.f56966b, this.f56965a);
            }
            this.f56967c.destroy();
            PlaybackInterceptAdView playbackInterceptAdView = this.f56967c;
            playbackInterceptAdView.postDelayed(new b0(this.f56968d, playbackInterceptAdView, this.f56969e, this.f56965a), 200);
        }
    }

    /* access modifiers changed from: private */
    public static final void A(d dVar) {
        if (dVar != null) {
            dVar.onComplete();
        }
    }

    private final void B(go.a aVar, PlaybackInterceptAdView playbackInterceptAdView, LongVodUiType longVodUiType, d dVar) {
        Context context;
        AppCompatActivity appCompatActivity = null;
        if (playbackInterceptAdView != null) {
            context = playbackInterceptAdView.getContext();
        } else {
            context = null;
        }
        if (context instanceof AppCompatActivity) {
            appCompatActivity = (AppCompatActivity) context;
        }
        AppCompatActivity appCompatActivity2 = appCompatActivity;
        if (appCompatActivity2 != null) {
            t1 unused = k.d(v.a(appCompatActivity2), (CoroutineContext) null, (CoroutineStart) null, new PlaybackInterceptionManager$loadLandPauseAd$1$1(appCompatActivity2, this, aVar, playbackInterceptAdView, (Continuation<? super PlaybackInterceptionManager$loadLandPauseAd$1$1>) null), 3, (Object) null);
        }
    }

    /* access modifiers changed from: private */
    public static final void E(d dVar) {
        if (dVar != null) {
            dVar.onComplete();
        }
    }

    /* access modifiers changed from: private */
    public static final void F(d dVar) {
        if (dVar != null) {
            dVar.onComplete();
        }
    }

    /* access modifiers changed from: private */
    public static final void I(d dVar, PlaybackInterceptionManager playbackInterceptionManager) {
        if (dVar != null) {
            dVar.onComplete();
        }
        playbackInterceptionManager.f56947i = false;
    }

    /* access modifiers changed from: private */
    public static final void J(d dVar, PlaybackInterceptionManager playbackInterceptionManager) {
        if (dVar != null) {
            dVar.onComplete();
        }
        playbackInterceptionManager.f56947i = false;
    }

    /* access modifiers changed from: private */
    public static final void K(d dVar, PlaybackInterceptionManager playbackInterceptionManager) {
        if (dVar != null) {
            dVar.onComplete();
        }
        playbackInterceptionManager.f56947i = false;
    }

    /* access modifiers changed from: private */
    public static final void L(d dVar, PlaybackInterceptionManager playbackInterceptionManager) {
        if (dVar != null) {
            dVar.onComplete();
        }
        playbackInterceptionManager.f56947i = false;
    }

    public static /* synthetic */ void X(PlaybackInterceptionManager playbackInterceptionManager, boolean z10, String str, String str2, boolean z11, int i11, Object obj) {
        if ((i11 & 8) != 0) {
            z11 = false;
        }
        playbackInterceptionManager.W(z10, str, str2, z11);
    }

    /* access modifiers changed from: private */
    public static final Unit Y(PlaybackInterceptionManager playbackInterceptionManager) {
        FrameLayout frameLayout;
        j jVar = playbackInterceptionManager.f56941c;
        if (!(jVar == null || (frameLayout = jVar.f61780c) == null)) {
            frameLayout.setVisibility(8);
        }
        playbackInterceptionManager.f56940b = false;
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit Z() {
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit a0(PlaybackInterceptionManager playbackInterceptionManager) {
        FrameLayout frameLayout = playbackInterceptionManager.f56943e;
        if (frameLayout != null) {
            frameLayout.setVisibility(8);
        }
        playbackInterceptionManager.f56940b = false;
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit b0() {
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public final String x() {
        String simpleName = PlaybackInterceptionManager.class.getSimpleName();
        Intrinsics.g(simpleName, "getSimpleName(...)");
        return simpleName;
    }

    /* access modifiers changed from: private */
    public static final void z(d dVar) {
        if (dVar != null) {
            dVar.onComplete();
        }
    }

    public final void C() {
        d dVar = this.f56944f;
        if (dVar != null) {
            dVar.b();
        }
    }

    public final void D(ao.e eVar, go.a aVar, PlaybackInterceptAdView playbackInterceptAdView, d dVar) {
        Subject m11;
        Integer subjectType;
        Subject m12;
        Integer subjectType2;
        a.C0299a aVar2 = lg.a.f27369a;
        String x10 = x();
        a.C0299a.f(aVar2, "premium_p", x10 + " --> onCompletion()", false, 4, (Object) null);
        if ((aVar != null && (m12 = aVar.m()) != null && (subjectType2 = m12.getSubjectType()) != null && subjectType2.intValue() == 5) || (aVar != null && (m11 = aVar.m()) != null && (subjectType = m11.getSubjectType()) != null && subjectType.intValue() == 6)) {
            a.C0299a.f(aVar2, "premium_p", "PlaybackInterceptionManager --> onRenderFirstFrame() --> 教育、音乐不展示 -- 结束广告", false, 4, (Object) null);
        } else if (aVar == null) {
            String x11 = x();
            a.C0299a.f(aVar2, "premium_p", x11 + " --> onCompletion() --> bean ==null", false, 4, (Object) null);
            if (playbackInterceptAdView != null) {
                playbackInterceptAdView.postDelayed(new v(dVar), 200);
            }
        } else if (playbackInterceptAdView != null && playbackInterceptAdView.getVisibility() == 0) {
            playbackInterceptAdView.postDelayed(new w(dVar), 200);
        } else if (!o.f50104a.g() && !g.f50097a.b() && playbackInterceptAdView != null) {
            playbackInterceptAdView.loadNativeAd("VideoEndBidScene", this, aVar, new c(this, playbackInterceptAdView, dVar));
        }
    }

    public final void G(long j11, go.a aVar, com.transsion.player.ui.longvideo.a aVar2, j jVar) {
        Subject subject;
        long j12 = j11;
        go.a aVar3 = aVar;
        j jVar2 = jVar;
        Intrinsics.h(jVar2, "viewBinding");
        h0 h0Var = h0.f57028a;
        if (aVar3 != null) {
            subject = aVar.m();
        } else {
            subject = null;
        }
        if (h0Var.d(subject)) {
            if (this.f56947i) {
                a.C0299a aVar4 = lg.a.f27369a;
                String x10 = x();
                a.C0299a.f(aVar4, "premium_p", x10 + " --> onProgress() --> 当前不处理，isStartInterceptWorking = true", false, 4, (Object) null);
            } else if (!this.f56948j) {
                boolean z10 = false;
                IPremiumApi iPremiumApi = (IPremiumApi) TheRouter.d(IPremiumApi.class, new Object[0]);
                if (iPremiumApi != null) {
                    z10 = iPremiumApi.c();
                }
                if (!z10 && this.f56949k) {
                    long j13 = ((long) this.f56945g) * 1000;
                    if (j12 > j13) {
                        a.C0299a aVar5 = lg.a.f27369a;
                        String x11 = x();
                        a.C0299a.f(aVar5, "premium_p", x11 + " --> onProgress() --> 免费观看时长用完，激励拦截 --> preview = " + j13 + " -- progress = " + j12 + " ", false, 4, (Object) null);
                        if (aVar2 != null) {
                            aVar2.pause();
                        }
                        new VideoContentInterceptManager().n(aVar, jVar, aVar2, this, new d(this, jVar2, aVar3));
                    }
                }
            }
        }
    }

    public final void H(PlaybackInterceptAdView playbackInterceptAdView, VideoContentInterceptView videoContentInterceptView, go.a aVar, d dVar) {
        Subject subject;
        PlaybackPremiumTipView playbackPremiumTipView;
        h0 h0Var = h0.f57028a;
        if (aVar != null) {
            subject = aVar.m();
        } else {
            subject = null;
        }
        if (!h0Var.d(subject)) {
            a.C0299a.f(lg.a.f27369a, "premium_p", "PlaybackInterceptionManager --> onRenderFirstFrame() --> 非电影电视剧 -- 启播广告", false, 4, (Object) null);
            if (playbackInterceptAdView != null) {
                playbackInterceptAdView.postDelayed(new m(dVar, this), 200);
                return;
            }
            return;
        }
        boolean z10 = false;
        IPremiumApi iPremiumApi = (IPremiumApi) TheRouter.d(IPremiumApi.class, new Object[0]);
        if (iPremiumApi != null) {
            z10 = iPremiumApi.c();
        }
        if (z10) {
            a.C0299a.f(lg.a.f27369a, "premium_p", "PlaybackInterceptionManager --> onRenderFirstFrame() --> 当前是会员，不进行拦截", false, 4, (Object) null);
            j jVar = this.f56941c;
            if (!(jVar == null || (playbackPremiumTipView = jVar.f61792o) == null)) {
                playbackPremiumTipView.setPremiumTip();
            }
            if (playbackInterceptAdView != null) {
                playbackInterceptAdView.postDelayed(new n(dVar, this), 200);
            }
        } else if (aVar == null) {
            a.C0299a aVar2 = lg.a.f27369a;
            String x10 = x();
            a.C0299a.f(aVar2, "premium_p", x10 + " --> onRenderFirstFrame() --> bean ==null", false, 4, (Object) null);
            if (playbackInterceptAdView != null) {
                playbackInterceptAdView.postDelayed(new o(dVar, this), 200);
            }
        } else if (o.f50104a.i() || g.f50097a.b()) {
            a.C0299a aVar3 = lg.a.f27369a;
            String x11 = x();
            a.C0299a.f(aVar3, "premium_p", x11 + " --> onRenderFirstFrame() --> 特殊模式", false, 4, (Object) null);
            if (playbackInterceptAdView != null) {
                playbackInterceptAdView.postDelayed(new p(dVar, this), 200);
            }
        } else if (playbackInterceptAdView != null) {
            playbackInterceptAdView.loadNativeAd("VideoStartBidScene", this, aVar, new e(this, aVar, playbackInterceptAdView, videoContentInterceptView, dVar));
        }
    }

    public final void M(LongVodUiType longVodUiType, j jVar) {
        Intrinsics.h(longVodUiType, "uiType");
        Intrinsics.h(jVar, "viewBinding");
        a.C0299a aVar = lg.a.f27369a;
        String x10 = x();
        a.C0299a.f(aVar, "premium_p", x10 + " --> onUiTypeChanged()", false, 4, (Object) null);
        this.f56939a = longVodUiType;
        boolean z10 = this.f56940b;
        String str = this.f56951m;
        String str2 = "";
        if (str == null) {
            str = str2;
        }
        String str3 = this.f56952n;
        if (str3 != null) {
            str2 = str3;
        }
        W(z10, str, str2, true);
        jVar.f61793p.onUiTypeChanged(longVodUiType, jVar);
    }

    public final void N(VideoContentInterceptView videoContentInterceptView) {
        a.C0299a aVar = lg.a.f27369a;
        String x10 = x();
        a.C0299a.f(aVar, "premium_p", x10 + " --> onVideoPause()", false, 4, (Object) null);
    }

    public final void O(ao.e eVar, VideoContentInterceptView videoContentInterceptView, com.transsion.player.ui.longvideo.a aVar) {
        PlaybackInterceptAdView playbackInterceptAdView;
        Intrinsics.h(videoContentInterceptView, "playbackInterceptView");
        Intrinsics.h(aVar, "playerControl");
        a.C0299a aVar2 = lg.a.f27369a;
        String x10 = x();
        a.C0299a.f(aVar2, "premium_p", x10 + " --> onVideoStart()", false, 4, (Object) null);
        BiddingInterstitialManager biddingInterstitialManager = this.f56954p;
        if (biddingInterstitialManager != null) {
            biddingInterstitialManager.V();
        }
        this.f56954p = null;
        j jVar = this.f56941c;
        if (jVar != null && (playbackInterceptAdView = jVar.f61793p) != null) {
            playbackInterceptAdView.cannelPauseAd();
        }
    }

    public final void P() {
        a.C0299a aVar = lg.a.f27369a;
        String x10 = x();
        a.C0299a.f(aVar, "premium_p", x10 + " --> onViewPause()", false, 4, (Object) null);
    }

    public final void Q() {
        a.C0299a aVar = lg.a.f27369a;
        String x10 = x();
        a.C0299a.f(aVar, "premium_p", x10 + " --> onViewResume()", false, 4, (Object) null);
    }

    public final void R(Function0 function0) {
        this.f56953o = function0;
    }

    public final void S(String str, String str2) {
        Subject subject;
        this.f56946h = str;
        h0 h0Var = h0.f57028a;
        go.a aVar = this.f56942d;
        if (aVar != null) {
            subject = aVar.m();
        } else {
            subject = null;
        }
        this.f56949k = h0Var.e(subject, str);
        a.C0299a aVar2 = lg.a.f27369a;
        String x10 = x();
        boolean z10 = this.f56949k;
        a.C0299a.f(aVar2, "premium_p", x10 + " --> setCurPlayStream() --> isVipResolutionRatio = " + z10 + " --> resolutions = " + str + " --> msg = " + str2, false, 4, (Object) null);
    }

    public final void T(go.a aVar, j jVar, FrameLayout frameLayout, String str, d dVar) {
        Intrinsics.h(aVar, "bean");
        Intrinsics.h(jVar, "viewBinding");
        this.f56942d = aVar;
        this.f56941c = jVar;
        this.f56943e = frameLayout;
        this.f56944f = dVar;
        this.f56950l = str;
        if (frameLayout != null) {
            frameLayout.setOnClickListener(new x());
        }
        jVar.f61792o.setOnClickListener(new y());
        h0 h0Var = h0.f57028a;
        this.f56945g = h0Var.b(aVar.m());
        boolean f11 = h0Var.f(aVar.m());
        a.C0299a aVar2 = lg.a.f27369a;
        String x10 = x();
        int i11 = this.f56945g;
        a.C0299a.f(aVar2, "premium_p", x10 + " --> setDataSource(设置播放资源) --> previewSeconds = " + i11 + " --> isVipSource = " + f11 + " --> playBean = " + aVar + " ", false, 4, (Object) null);
        this.f56951m = "";
        this.f56952n = "";
        this.f56948j = false;
        this.f56947i = true;
        this.f56949k = false;
        jVar.f61787j.f61774g.setVisibility(8);
        jVar.f61791n.setVisibility(8);
        jVar.f61793p.setVisibility(8);
        jVar.f61793p.destroy();
    }

    /* JADX WARNING: type inference failed for: r2v13, types: [android.view.ViewParent] */
    /* JADX WARNING: type inference failed for: r2v21, types: [android.view.ViewParent] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Unknown variable types count: 2 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void W(boolean r19, java.lang.String r20, java.lang.String r21, boolean r22) {
        /*
            r18 = this;
            r0 = r18
            r1 = r19
            r10 = r20
            r9 = r21
            java.lang.String r2 = "sceneId"
            kotlin.jvm.internal.Intrinsics.h(r10, r2)
            java.lang.String r2 = "traceId"
            kotlin.jvm.internal.Intrinsics.h(r9, r2)
            r0.f56940b = r1
            r0.f56951m = r10
            r0.f56952n = r9
            lg.a$a r3 = lg.a.f27369a
            java.lang.String r2 = r18.x()
            boolean r4 = r0.f56940b
            com.transsion.player.longvideo.ui.LongVodUiType r5 = r0.f56939a
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            r6.append(r2)
            java.lang.String r2 = " --> setPremiumViewShowState() --> isShowPremiumView = "
            r6.append(r2)
            r6.append(r4)
            java.lang.String r2 = " -- uiType = "
            r6.append(r2)
            r6.append(r5)
            java.lang.String r5 = r6.toString()
            r7 = 4
            r8 = 0
            java.lang.String r4 = "premium_p"
            r6 = 0
            lg.a.C0299a.f(r3, r4, r5, r6, r7, r8)
            r14 = 8
            if (r1 == 0) goto L_0x0187
            kotlin.jvm.functions.Function0 r1 = r0.f56953o
            if (r1 == 0) goto L_0x0051
            r1.invoke()
        L_0x0051:
            com.transsion.player.longvideo.ui.LongVodUiType r1 = r0.f56939a
            int[] r2 = com.transsion.player.longvideo.intercept.PlaybackInterceptionManager.a.f56955a
            int r1 = r1.ordinal()
            r1 = r2[r1]
            r2 = 1
            r15 = -1
            java.lang.Class<com.transsion.memberapi.IPremiumApi> r3 = com.transsion.memberapi.IPremiumApi.class
            r13 = 0
            r16 = 0
            if (r1 == r2) goto L_0x00f4
            r2 = 2
            if (r1 == r2) goto L_0x0071
            r2 = 3
            if (r1 != r2) goto L_0x006b
            goto L_0x0071
        L_0x006b:
            kotlin.NoWhenBranchMatchedException r1 = new kotlin.NoWhenBranchMatchedException
            r1.<init>()
            throw r1
        L_0x0071:
            android.widget.FrameLayout r1 = r0.f56943e
            if (r1 == 0) goto L_0x00df
            android.content.Context r2 = r1.getContext()
            if (r2 == 0) goto L_0x00df
            java.lang.Object[] r1 = new java.lang.Object[r13]
            java.lang.Object r1 = com.therouter.TheRouter.d(r3, r1)
            com.transsion.memberapi.IPremiumApi r1 = (com.transsion.memberapi.IPremiumApi) r1
            if (r1 == 0) goto L_0x00b6
            com.transsion.player.longvideo.intercept.t r4 = new com.transsion.player.longvideo.intercept.t
            r4.<init>(r0)
            com.transsion.player.longvideo.intercept.u r5 = new com.transsion.player.longvideo.intercept.u
            r5.<init>()
            com.transsion.memberapi.MemberSource r6 = com.transsion.memberapi.MemberSource.SOURCE_LANDSCAPE_PLAY
            java.lang.String r8 = r0.f56950l
            go.a r3 = r0.f56942d
            if (r3 == 0) goto L_0x00a3
            com.transsion.moviedetailapi.bean.Subject r3 = r3.m()
            if (r3 == 0) goto L_0x00a3
            java.lang.String r3 = r3.getSubjectId()
            r11 = r3
            goto L_0x00a5
        L_0x00a3:
            r11 = r16
        L_0x00a5:
            r12 = 32
            r17 = 0
            r3 = 0
            r7 = 0
            r9 = r21
            r10 = r20
            r13 = r17
            android.view.View r1 = com.transsion.memberapi.IPremiumApi.a.a(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            goto L_0x00b8
        L_0x00b6:
            r1 = r16
        L_0x00b8:
            if (r1 == 0) goto L_0x00df
            android.widget.FrameLayout r2 = r0.f56943e
            if (r2 == 0) goto L_0x00df
            int r2 = r2.indexOfChild(r1)
            if (r2 == r15) goto L_0x00c5
            goto L_0x00df
        L_0x00c5:
            android.view.ViewParent r2 = r1.getParent()
            boolean r3 = r2 instanceof android.view.ViewGroup
            if (r3 == 0) goto L_0x00d1
            r16 = r2
            android.view.ViewGroup r16 = (android.view.ViewGroup) r16
        L_0x00d1:
            r2 = r16
            if (r2 == 0) goto L_0x00d8
            r2.removeView(r1)
        L_0x00d8:
            android.widget.FrameLayout r2 = r0.f56943e
            if (r2 == 0) goto L_0x00df
            r2.addView(r1)
        L_0x00df:
            ho.j r1 = r0.f56941c
            if (r1 == 0) goto L_0x00ea
            android.widget.FrameLayout r1 = r1.f61780c
            if (r1 == 0) goto L_0x00ea
            r1.setVisibility(r14)
        L_0x00ea:
            android.widget.FrameLayout r1 = r0.f56943e
            if (r1 == 0) goto L_0x019a
            r13 = 0
            r1.setVisibility(r13)
            goto L_0x019a
        L_0x00f4:
            ho.j r1 = r0.f56941c
            if (r1 == 0) goto L_0x0171
            android.widget.FrameLayout r1 = r1.f61780c
            if (r1 == 0) goto L_0x0171
            android.content.Context r2 = r1.getContext()
            if (r2 == 0) goto L_0x0171
            java.lang.Object[] r1 = new java.lang.Object[r13]
            java.lang.Object r1 = com.therouter.TheRouter.d(r3, r1)
            com.transsion.memberapi.IPremiumApi r1 = (com.transsion.memberapi.IPremiumApi) r1
            if (r1 == 0) goto L_0x013e
            com.transsion.player.longvideo.intercept.r r4 = new com.transsion.player.longvideo.intercept.r
            r4.<init>(r0)
            com.transsion.player.longvideo.intercept.s r5 = new com.transsion.player.longvideo.intercept.s
            r5.<init>()
            com.transsion.memberapi.MemberSource r6 = com.transsion.memberapi.MemberSource.SOURCE_LANDSCAPE_PLAY
            java.lang.String r8 = r0.f56950l
            go.a r3 = r0.f56942d
            if (r3 == 0) goto L_0x012a
            com.transsion.moviedetailapi.bean.Subject r3 = r3.m()
            if (r3 == 0) goto L_0x012a
            java.lang.String r3 = r3.getSubjectId()
            r11 = r3
            goto L_0x012c
        L_0x012a:
            r11 = r16
        L_0x012c:
            r12 = 32
            r17 = 0
            r3 = 1
            r7 = 0
            r9 = r21
            r10 = r20
            r14 = r13
            r13 = r17
            android.view.View r1 = com.transsion.memberapi.IPremiumApi.a.a(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            goto L_0x0141
        L_0x013e:
            r14 = r13
            r1 = r16
        L_0x0141:
            if (r1 == 0) goto L_0x0172
            ho.j r2 = r0.f56941c
            if (r2 == 0) goto L_0x0172
            android.widget.FrameLayout r2 = r2.f61780c
            if (r2 == 0) goto L_0x0172
            int r2 = r2.indexOfChild(r1)
            if (r2 == r15) goto L_0x0152
            goto L_0x0172
        L_0x0152:
            android.view.ViewParent r2 = r1.getParent()
            boolean r3 = r2 instanceof android.view.ViewGroup
            if (r3 == 0) goto L_0x015e
            r16 = r2
            android.view.ViewGroup r16 = (android.view.ViewGroup) r16
        L_0x015e:
            r2 = r16
            if (r2 == 0) goto L_0x0165
            r2.removeView(r1)
        L_0x0165:
            ho.j r2 = r0.f56941c
            if (r2 == 0) goto L_0x0172
            android.widget.FrameLayout r2 = r2.f61780c
            if (r2 == 0) goto L_0x0172
            r2.addView(r1)
            goto L_0x0172
        L_0x0171:
            r14 = r13
        L_0x0172:
            ho.j r1 = r0.f56941c
            if (r1 == 0) goto L_0x017d
            android.widget.FrameLayout r1 = r1.f61780c
            if (r1 == 0) goto L_0x017d
            r1.setVisibility(r14)
        L_0x017d:
            android.widget.FrameLayout r1 = r0.f56943e
            if (r1 == 0) goto L_0x019a
            r2 = 8
            r1.setVisibility(r2)
            goto L_0x019a
        L_0x0187:
            r2 = r14
            ho.j r1 = r0.f56941c
            if (r1 == 0) goto L_0x0193
            android.widget.FrameLayout r1 = r1.f61780c
            if (r1 == 0) goto L_0x0193
            r1.setVisibility(r2)
        L_0x0193:
            android.widget.FrameLayout r1 = r0.f56943e
            if (r1 == 0) goto L_0x019a
            r1.setVisibility(r2)
        L_0x019a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.player.longvideo.intercept.PlaybackInterceptionManager.W(boolean, java.lang.String, java.lang.String, boolean):void");
    }

    public final void w() {
        PlaybackPremiumTipView playbackPremiumTipView;
        PlaybackInterceptAdView playbackInterceptAdView;
        a.C0299a aVar = lg.a.f27369a;
        String x10 = x();
        a.C0299a.f(aVar, "premium_p", x10 + " --> destroy()", false, 4, (Object) null);
        j jVar = this.f56941c;
        if (!(jVar == null || (playbackInterceptAdView = jVar.f61793p) == null)) {
            playbackInterceptAdView.destroy();
        }
        j jVar2 = this.f56941c;
        if (!(jVar2 == null || (playbackPremiumTipView = jVar2.f61792o) == null)) {
            playbackPremiumTipView.destroy();
        }
        this.f56953o = null;
    }

    public final void y(go.a aVar, PlaybackInterceptAdView playbackInterceptAdView, LongVodUiType longVodUiType, d dVar) {
        Subject subject;
        Intrinsics.h(longVodUiType, "uiType");
        a.C0299a aVar2 = lg.a.f27369a;
        String x10 = x();
        a.C0299a.f(aVar2, "premium_p", x10 + " --> handlePause(加载暂停广告)", false, 4, (Object) null);
        h0 h0Var = h0.f57028a;
        if (aVar != null) {
            subject = aVar.m();
        } else {
            subject = null;
        }
        if (!h0Var.d(subject)) {
            a.C0299a.f(aVar2, "premium_p", "PlaybackInterceptionManager --> onRenderFirstFrame() --> 非电影电视剧 -- 暂停广告", false, 4, (Object) null);
        } else if (aVar == null) {
            String x11 = x();
            a.C0299a.f(aVar2, "premium_p", x11 + " --> handlePause() --> bean ==null", false, 4, (Object) null);
            if (playbackInterceptAdView != null) {
                playbackInterceptAdView.postDelayed(new l(dVar), 200);
            }
        } else if (playbackInterceptAdView != null && playbackInterceptAdView.getVisibility() == 0) {
            playbackInterceptAdView.postDelayed(new q(dVar), 200);
        } else if (!o.f50104a.g() && !g.f50097a.b()) {
            if (longVodUiType == LongVodUiType.LAND) {
                B(aVar, playbackInterceptAdView, longVodUiType, dVar);
            } else if (playbackInterceptAdView != null) {
                playbackInterceptAdView.loadNativeAd("VerticalPauseScene", this, aVar, new b(this, playbackInterceptAdView, dVar));
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void U(View view) {
    }

    /* access modifiers changed from: private */
    public static final void V(View view) {
    }
}
