/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.longvideo.intercept;

import ak.g;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import ao.e;
import com.therouter.TheRouter;
import com.transsion.ad.bidding.base.AbsAdBidding;
import com.transsion.ad.bidding.interstitial.BiddingInterstitialManager;
import com.transsion.memberapi.IPremiumApi;
import com.transsion.memberapi.IPremiumApi$a;
import com.transsion.memberapi.MemberSource;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.player.longvideo.intercept.PlaybackInterceptAdView;
import com.transsion.player.longvideo.intercept.PlaybackInterceptionManager$a;
import com.transsion.player.longvideo.intercept.PlaybackInterceptionManager$b;
import com.transsion.player.longvideo.intercept.PlaybackInterceptionManager$c;
import com.transsion.player.longvideo.intercept.PlaybackInterceptionManager$d;
import com.transsion.player.longvideo.intercept.PlaybackInterceptionManager$e;
import com.transsion.player.longvideo.intercept.PlaybackInterceptionManager$loadLandPauseAd$1$1;
import com.transsion.player.longvideo.intercept.PlaybackPremiumTipView;
import com.transsion.player.longvideo.intercept.VideoContentInterceptManager;
import com.transsion.player.longvideo.intercept.VideoContentInterceptView;
import com.transsion.player.longvideo.intercept.d;
import com.transsion.player.longvideo.intercept.h0;
import com.transsion.player.longvideo.intercept.l;
import com.transsion.player.longvideo.intercept.m;
import com.transsion.player.longvideo.intercept.n;
import com.transsion.player.longvideo.intercept.o;
import com.transsion.player.longvideo.intercept.p;
import com.transsion.player.longvideo.intercept.q;
import com.transsion.player.longvideo.intercept.r;
import com.transsion.player.longvideo.intercept.s;
import com.transsion.player.longvideo.intercept.t;
import com.transsion.player.longvideo.intercept.u;
import com.transsion.player.longvideo.intercept.v;
import com.transsion.player.longvideo.intercept.w;
import com.transsion.player.longvideo.intercept.x;
import com.transsion.player.longvideo.intercept.y;
import com.transsion.player.longvideo.ui.LongVodUiType;
import com.transsion.player.ui.longvideo.a;
import ho.j;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import lg.a$a;

public final class PlaybackInterceptionManager {
    private LongVodUiType a;
    private boolean b;
    private j c;
    private go.a d;
    private FrameLayout e;
    private d f;
    private int g;
    private String h;
    private boolean i;
    private boolean j;
    private boolean k;
    private String l;
    private String m;
    private String n;
    private Function0 o;
    private BiddingInterstitialManager p;

    public PlaybackInterceptionManager() {
        LongVodUiType longVodUiType;
        this.a = longVodUiType = LongVodUiType.PORTRAIT;
        this.g = 5000;
        this.i = true;
    }

    private static final void A(d d9) {
        if (d9 != null) {
            d9.onComplete();
        }
    }

    private final void B(go.a a9, PlaybackInterceptAdView playbackInterceptAdView, LongVodUiType object, d object2) {
        object = null;
        object2 = playbackInterceptAdView != null ? playbackInterceptAdView.getContext() : null;
        boolean bl = object2 instanceof AppCompatActivity;
        if (bl) {
            object = object2;
            object = (AppCompatActivity)object2;
        }
        LongVodUiType longVodUiType = object;
        if (object != null) {
            object = androidx.lifecycle.v.a((androidx.lifecycle.u)object);
            object2 = new PlaybackInterceptionManager$loadLandPauseAd$1$1((AppCompatActivity)((Object)longVodUiType), this, a9, playbackInterceptAdView, null);
            int n8 = 3;
            kotlinx.coroutines.i.d((n0)object, null, null, (Function2)object2, n8, null);
        }
    }

    private static final void E(d d9) {
        if (d9 != null) {
            d9.onComplete();
        }
    }

    private static final void F(d d9) {
        if (d9 != null) {
            d9.onComplete();
        }
    }

    private static final void I(d d9, PlaybackInterceptionManager playbackInterceptionManager) {
        if (d9 != null) {
            d9.onComplete();
        }
        playbackInterceptionManager.i = false;
    }

    private static final void J(d d9, PlaybackInterceptionManager playbackInterceptionManager) {
        if (d9 != null) {
            d9.onComplete();
        }
        playbackInterceptionManager.i = false;
    }

    private static final void K(d d9, PlaybackInterceptionManager playbackInterceptionManager) {
        if (d9 != null) {
            d9.onComplete();
        }
        playbackInterceptionManager.i = false;
    }

    private static final void L(d d9, PlaybackInterceptionManager playbackInterceptionManager) {
        if (d9 != null) {
            d9.onComplete();
        }
        playbackInterceptionManager.i = false;
    }

    private static final void U(View view) {
    }

    private static final void V(View view) {
    }

    public static /* synthetic */ void X(PlaybackInterceptionManager playbackInterceptionManager, boolean bl, String string2, String string3, boolean bl2, int n8, Object object) {
        if ((n8 &= 8) != 0) {
            bl2 = false;
        }
        playbackInterceptionManager.W(bl, string2, string3, bl2);
    }

    private static final Unit Y(PlaybackInterceptionManager playbackInterceptionManager) {
        Object object = playbackInterceptionManager.c;
        if (object != null && (object = ((j)object).c) != null) {
            int n8 = 8;
            ((View)object).setVisibility(n8);
        }
        playbackInterceptionManager.b = false;
        return Unit.a;
    }

    private static final Unit Z() {
        return Unit.a;
    }

    public static /* synthetic */ Unit a() {
        return PlaybackInterceptionManager.b0();
    }

    private static final Unit a0(PlaybackInterceptionManager playbackInterceptionManager) {
        FrameLayout frameLayout = playbackInterceptionManager.e;
        if (frameLayout != null) {
            int n8 = 8;
            frameLayout.setVisibility(n8);
        }
        playbackInterceptionManager.b = false;
        return Unit.a;
    }

    public static /* synthetic */ void b(d d9, PlaybackInterceptionManager playbackInterceptionManager) {
        PlaybackInterceptionManager.L(d9, playbackInterceptionManager);
    }

    private static final Unit b0() {
        return Unit.a;
    }

    public static /* synthetic */ void c(d d9, PlaybackInterceptionManager playbackInterceptionManager) {
        PlaybackInterceptionManager.J(d9, playbackInterceptionManager);
    }

    public static /* synthetic */ Unit d() {
        return PlaybackInterceptionManager.Z();
    }

    public static /* synthetic */ Unit e(PlaybackInterceptionManager playbackInterceptionManager) {
        return PlaybackInterceptionManager.a0(playbackInterceptionManager);
    }

    public static /* synthetic */ Unit f(PlaybackInterceptionManager playbackInterceptionManager) {
        return PlaybackInterceptionManager.Y(playbackInterceptionManager);
    }

    public static /* synthetic */ void g(View view) {
        PlaybackInterceptionManager.U(view);
    }

    public static /* synthetic */ void h(d d9, PlaybackInterceptionManager playbackInterceptionManager) {
        PlaybackInterceptionManager.K(d9, playbackInterceptionManager);
    }

    public static /* synthetic */ void i(d d9, PlaybackInterceptionManager playbackInterceptionManager) {
        PlaybackInterceptionManager.I(d9, playbackInterceptionManager);
    }

    public static /* synthetic */ void j(View view) {
        PlaybackInterceptionManager.V(view);
    }

    public static /* synthetic */ void k(d d9) {
        PlaybackInterceptionManager.F(d9);
    }

    public static /* synthetic */ void l(d d9) {
        PlaybackInterceptionManager.A(d9);
    }

    public static /* synthetic */ void m(d d9) {
        PlaybackInterceptionManager.z(d9);
    }

    public static /* synthetic */ void n(d d9) {
        PlaybackInterceptionManager.E(d9);
    }

    public static final /* synthetic */ d o(PlaybackInterceptionManager playbackInterceptionManager) {
        return playbackInterceptionManager.f;
    }

    public static final /* synthetic */ String p(PlaybackInterceptionManager playbackInterceptionManager) {
        return playbackInterceptionManager.x();
    }

    public static final /* synthetic */ BiddingInterstitialManager q(PlaybackInterceptionManager playbackInterceptionManager) {
        return playbackInterceptionManager.p;
    }

    public static final /* synthetic */ String r(PlaybackInterceptionManager playbackInterceptionManager) {
        return playbackInterceptionManager.l;
    }

    public static final /* synthetic */ j s(PlaybackInterceptionManager playbackInterceptionManager) {
        return playbackInterceptionManager.c;
    }

    public static final /* synthetic */ void t(PlaybackInterceptionManager playbackInterceptionManager, boolean bl) {
        playbackInterceptionManager.j = bl;
    }

    public static final /* synthetic */ void u(PlaybackInterceptionManager playbackInterceptionManager, BiddingInterstitialManager biddingInterstitialManager) {
        playbackInterceptionManager.p = biddingInterstitialManager;
    }

    public static final /* synthetic */ void v(PlaybackInterceptionManager playbackInterceptionManager, boolean bl) {
        playbackInterceptionManager.i = bl;
    }

    private final String x() {
        String string2 = PlaybackInterceptionManager.class.getSimpleName();
        Intrinsics.g(string2, "getSimpleName(...)");
        return string2;
    }

    private static final void z(d d9) {
        if (d9 != null) {
            d9.onComplete();
        }
    }

    public final void C() {
        d d9 = this.f;
        if (d9 != null) {
            d9.b();
        }
    }

    public final void D(e object, go.a object2, PlaybackInterceptAdView playbackInterceptAdView, d object3) {
        int n8;
        int n9;
        int n10;
        object = lg.a.a;
        Object object4 = this.x();
        CharSequence charSequence = new StringBuilder();
        charSequence.append((String)object4);
        charSequence.append(" --> onCompletion()");
        String string2 = charSequence.toString();
        int n11 = 4;
        charSequence = "premium_p";
        object4 = object;
        a$a.f((a$a)object, (String)charSequence, string2, false, n11, null);
        if (object2 != null && (object4 = ((go.a)object2).m()) != null && (object4 = ((Subject)object4).getSubjectType()) != null && (n10 = ((Integer)object4).intValue()) == (n9 = 5) || object2 != null && (object4 = ((go.a)object2).m()) != null && (object4 = ((Subject)object4).getSubjectType()) != null && (n10 = ((Integer)object4).intValue()) == (n9 = 6)) {
            object4 = object;
            a$a.f((a$a)object, "premium_p", "PlaybackInterceptionManager --> onRenderFirstFrame() --> \u6559\u80b2\u3001\u97f3\u4e50\u4e0d\u5c55\u793a -- \u7ed3\u675f\u5e7f\u544a", false, 4, null);
            return;
        }
        long l8 = 200L;
        if (object2 == null) {
            object2 = this.x();
            object4 = new StringBuilder();
            ((StringBuilder)object4).append((String)object2);
            object2 = " --> onCompletion() --> bean ==null";
            ((StringBuilder)object4).append((String)object2);
            string2 = ((StringBuilder)object4).toString();
            n11 = 4;
            charSequence = "premium_p";
            object4 = object;
            a$a.f((a$a)object, (String)charSequence, string2, false, n11, null);
            if (playbackInterceptAdView != null) {
                object = new v((d)object3);
                playbackInterceptAdView.postDelayed((Runnable)object, l8);
            }
            return;
        }
        if (playbackInterceptAdView != null && (n8 = playbackInterceptAdView.getVisibility()) == 0) {
            object = new w((d)object3);
            playbackInterceptAdView.postDelayed((Runnable)object, l8);
            return;
        }
        object = ak.o.a;
        n8 = ((ak.o)object).g() ? 1 : 0;
        if (n8 == 0 && (n8 = (int)(((g)(object = ak.g.a)).b() ? 1 : 0)) == 0 && playbackInterceptAdView != null) {
            object = new PlaybackInterceptionManager$c(this, playbackInterceptAdView, (d)object3);
            object3 = "VideoEndBidScene";
            playbackInterceptAdView.loadNativeAd((String)object3, this, (go.a)object2, (d)object);
        }
    }

    public final void G(long l8, go.a a9, a a10, j j8) {
        boolean bl;
        Object object;
        PlaybackInterceptionManager playbackInterceptionManager = this;
        long l9 = l8;
        Object object2 = a9;
        Object object3 = j8;
        Intrinsics.h(j8, "viewBinding");
        Object object4 = h0.a;
        if (a9 != null) {
            object = a9.m();
        } else {
            bl = false;
            object = null;
        }
        boolean n8 = ((h0)object4).d((Subject)object);
        if (!n8) {
            return;
        }
        boolean bl2 = playbackInterceptionManager.i;
        if (bl2) {
            a$a a$a = lg.a.a;
            String string2 = this.x();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(string2);
            stringBuilder.append(" --> onProgress() --> \u5f53\u524d\u4e0d\u5904\u7406\uff0cisStartInterceptWorking = true");
            String string3 = stringBuilder.toString();
            a$a.f(a$a, "premium_p", string3, false, 4, null);
            return;
        }
        boolean bl3 = playbackInterceptionManager.j;
        if (bl3) {
            return;
        }
        bl = false;
        object = null;
        Object object5 = new Object[0];
        object4 = (IPremiumApi)TheRouter.d(IPremiumApi.class, object5);
        if (object4 != null) {
            bl = object4.c();
        }
        if (bl) {
            return;
        }
        boolean bl4 = playbackInterceptionManager.k;
        if (!bl4) {
            return;
        }
        int n9 = playbackInterceptionManager.g;
        long l10 = n9;
        long l11 = 1000L;
        long l12 = l9 - (l10 *= l11);
        long l13 = l12 == 0L ? 0 : (l12 < 0L ? -1 : 1);
        if (l13 > 0) {
            a$a a$a = lg.a.a;
            object5 = this.x();
            CharSequence charSequence = new StringBuilder();
            charSequence.append((String)object5);
            object5 = " --> onProgress() --> \u514d\u8d39\u89c2\u770b\u65f6\u957f\u7528\u5b8c\uff0c\u6fc0\u52b1\u62e6\u622a --> preview = ";
            charSequence.append((String)object5);
            charSequence.append(l10);
            object4 = " -- progress = ";
            charSequence.append((String)object4);
            charSequence.append(l9);
            Object object6 = " ";
            charSequence.append((String)object6);
            String string4 = charSequence.toString();
            int n10 = 4;
            charSequence = "premium_p";
            a$a.f(a$a, (String)charSequence, string4, false, n10, null);
            if (a10 != null) {
                a10.pause();
            }
            object6 = new VideoContentInterceptManager();
            object = new PlaybackInterceptionManager$d(this, (j)object3, (go.a)object2);
            go.a a11 = a9;
            object2 = j8;
            object3 = a10;
            object4 = this;
            ((VideoContentInterceptManager)object6).n(a9, j8, a10, this, (d)object);
        }
    }

    public final void H(PlaybackInterceptAdView playbackInterceptAdView, VideoContentInterceptView object, go.a object2, d d9) {
        Object object3 = h0.a;
        Subject subject = object2 != null ? ((go.a)object2).m() : null;
        boolean bl = ((h0)object3).d(subject);
        long l8 = 200L;
        if (!bl) {
            a$a a$a = lg.a.a;
            int n8 = 4;
            boolean bl2 = false;
            String string2 = "premium_p";
            String string3 = "PlaybackInterceptionManager --> onRenderFirstFrame() --> \u975e\u7535\u5f71\u7535\u89c6\u5267 -- \u542f\u64ad\u5e7f\u544a";
            Object var15_26 = null;
            a$a.f(a$a, string2, string3, false, n8, null);
            if (playbackInterceptAdView != null) {
                object = new m(d9, this);
                playbackInterceptAdView.postDelayed((Runnable)object, l8);
            }
            return;
        }
        boolean bl3 = false;
        Object object4 = null;
        Object object5 = new Object[0];
        object3 = (IPremiumApi)TheRouter.d(IPremiumApi.class, object5);
        if (object3 != null) {
            bl3 = object3.c();
        }
        if (bl3) {
            object5 = lg.a.a;
            int n9 = 4;
            String string4 = "premium_p";
            String string5 = "PlaybackInterceptionManager --> onRenderFirstFrame() --> \u5f53\u524d\u662f\u4f1a\u5458\uff0c\u4e0d\u8fdb\u884c\u62e6\u622a";
            boolean bl4 = false;
            a$a.f((a$a)object5, string4, string5, false, n9, null);
            object = this.c;
            if (object != null && (object = ((j)object).o) != null) {
                ((PlaybackPremiumTipView)object).setPremiumTip();
            }
            if (playbackInterceptAdView != null) {
                object = new n(d9, this);
                playbackInterceptAdView.postDelayed((Runnable)object, l8);
            }
            return;
        }
        if (object2 == null) {
            object4 = lg.a.a;
            object = this.x();
            object2 = new StringBuilder();
            ((StringBuilder)object2).append((String)object);
            object = " --> onRenderFirstFrame() --> bean ==null";
            ((StringBuilder)object2).append((String)object);
            String string6 = ((StringBuilder)object2).toString();
            int n10 = 4;
            boolean bl5 = false;
            object5 = "premium_p";
            Object var15_28 = null;
            a$a.f((a$a)object4, (String)object5, string6, false, n10, null);
            if (playbackInterceptAdView != null) {
                object = new o(d9, this);
                playbackInterceptAdView.postDelayed((Runnable)object, l8);
            }
            return;
        }
        object3 = ak.o.a;
        bl = ((ak.o)object3).i();
        if (!bl && !(bl = ((g)(object3 = ak.g.a)).b())) {
            if (playbackInterceptAdView != null) {
                object4 = object3;
                object5 = this;
                Object object6 = object2;
                PlaybackInterceptAdView playbackInterceptAdView2 = playbackInterceptAdView;
                object3 = new PlaybackInterceptionManager$e(this, (go.a)object2, playbackInterceptAdView, (VideoContentInterceptView)object, d9);
                object = "VideoStartBidScene";
                playbackInterceptAdView.loadNativeAd((String)object, this, (go.a)object2, (d)object3);
            }
            return;
        }
        object4 = lg.a.a;
        object = this.x();
        object2 = new StringBuilder();
        ((StringBuilder)object2).append((String)object);
        object = " --> onRenderFirstFrame() --> \u7279\u6b8a\u6a21\u5f0f";
        ((StringBuilder)object2).append((String)object);
        String string7 = ((StringBuilder)object2).toString();
        int n11 = 4;
        boolean bl6 = false;
        object5 = "premium_p";
        Object var15_30 = null;
        a$a.f((a$a)object4, (String)object5, string7, false, n11, null);
        if (playbackInterceptAdView != null) {
            object = new p(d9, this);
            playbackInterceptAdView.postDelayed((Runnable)object, l8);
        }
    }

    public final void M(LongVodUiType longVodUiType, j j8) {
        Intrinsics.h((Object)longVodUiType, "uiType");
        Intrinsics.h(j8, "viewBinding");
        Object object = lg.a.a;
        String string2 = this.x();
        CharSequence charSequence = new StringBuilder();
        charSequence.append(string2);
        string2 = " --> onUiTypeChanged()";
        charSequence.append(string2);
        String string3 = charSequence.toString();
        int n8 = 4;
        a$a.f((a$a)object, "premium_p", string3, false, n8, null);
        this.a = longVodUiType;
        boolean bl = this.b;
        object = this.m;
        charSequence = "";
        if (object == null) {
            object = charSequence;
        }
        if ((string3 = this.n) != null) {
            charSequence = string3;
        }
        this.W(bl, (String)object, (String)charSequence, true);
        j8.p.onUiTypeChanged(longVodUiType, j8);
    }

    public final void N(VideoContentInterceptView object) {
        a$a a$a = lg.a.a;
        object = this.x();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append((String)object);
        stringBuilder.append(" --> onVideoPause()");
        String string2 = stringBuilder.toString();
        a$a.f(a$a, "premium_p", string2, false, 4, null);
    }

    public final void O(e object, VideoContentInterceptView object2, a a9) {
        Intrinsics.h(object2, "playbackInterceptView");
        Intrinsics.h(a9, "playerControl");
        a$a a$a = lg.a.a;
        object = this.x();
        object2 = new StringBuilder();
        ((StringBuilder)object2).append((String)object);
        ((StringBuilder)object2).append(" --> onVideoStart()");
        String string2 = ((StringBuilder)object2).toString();
        int n8 = 4;
        String string3 = "premium_p";
        a$a.f(a$a, string3, string2, false, n8, null);
        object = this.p;
        if (object != null) {
            ((AbsAdBidding)object).V();
        }
        this.p = null;
        object = this.c;
        if (object != null && (object = ((j)object).p) != null) {
            ((PlaybackInterceptAdView)object).cannelPauseAd();
        }
    }

    public final void P() {
        a$a a$a = lg.a.a;
        String string2 = this.x();
        CharSequence charSequence = new StringBuilder();
        charSequence.append(string2);
        charSequence.append(" --> onViewPause()");
        charSequence = charSequence.toString();
        a$a.f(a$a, "premium_p", (String)charSequence, false, 4, null);
    }

    public final void Q() {
        a$a a$a = lg.a.a;
        String string2 = this.x();
        CharSequence charSequence = new StringBuilder();
        charSequence.append(string2);
        charSequence.append(" --> onViewResume()");
        charSequence = charSequence.toString();
        a$a.f(a$a, "premium_p", (String)charSequence, false, 4, null);
    }

    public final void R(Function0 function0) {
        this.o = function0;
    }

    public final void S(String string2, String string3) {
        boolean bl;
        this.h = string2;
        Object object = h0.a;
        Object object2 = this.d;
        object2 = object2 != null ? ((go.a)object2).m() : null;
        this.k = bl = ((h0)object).e((Subject)object2, string2);
        object2 = lg.a.a;
        object = this.x();
        boolean bl2 = this.k;
        CharSequence charSequence = new StringBuilder();
        charSequence.append((String)object);
        charSequence.append(" --> setCurPlayStream() --> isVipResolutionRatio = ");
        charSequence.append(bl2);
        charSequence.append(" --> resolutions = ");
        charSequence.append(string2);
        charSequence.append(" --> msg = ");
        charSequence.append(string3);
        charSequence = charSequence.toString();
        a$a.f((a$a)object2, "premium_p", (String)charSequence, false, 4, null);
    }

    public final void T(go.a object, j j8, FrameLayout object2, String object3, d d9) {
        int n8;
        Intrinsics.h(object, "bean");
        Object object4 = "viewBinding";
        Intrinsics.h(j8, (String)object4);
        this.d = object;
        this.c = j8;
        this.e = object2;
        this.f = d9;
        this.l = object3;
        if (object2 != null) {
            object3 = new x();
            ((View)object2).setOnClickListener((View.OnClickListener)object3);
        }
        object2 = j8.o;
        object3 = new y();
        ((View)object2).setOnClickListener((View.OnClickListener)object3);
        object2 = h0.a;
        object3 = ((go.a)object).m();
        this.g = n8 = ((h0)object2).b((Subject)object3);
        object3 = ((go.a)object).m();
        boolean n9 = ((h0)object2).f((Subject)object3);
        object4 = lg.a.a;
        object3 = this.x();
        int n10 = this.g;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append((String)object3);
        stringBuilder.append(" --> setDataSource(\u8bbe\u7f6e\u64ad\u653e\u8d44\u6e90) --> previewSeconds = ");
        stringBuilder.append(n10);
        stringBuilder.append(" --> isVipSource = ");
        stringBuilder.append(n9);
        stringBuilder.append(" --> playBean = ");
        stringBuilder.append(object);
        stringBuilder.append(" ");
        String string2 = stringBuilder.toString();
        a$a.f((a$a)object4, "premium_p", string2, false, 4, null);
        this.m = object = "";
        this.n = object;
        this.j = false;
        this.i = true;
        this.k = false;
        object = j8.j.g;
        int n11 = 8;
        ((View)object).setVisibility(n11);
        j8.n.setVisibility(n11);
        j8.p.setVisibility(n11);
        j8.p.destroy();
    }

    public final void W(boolean n8, String string2, String string3, boolean bl) {
        PlaybackInterceptionManager playbackInterceptionManager = this;
        Object object = n8;
        Intrinsics.h(string2, "sceneId");
        Intrinsics.h(string3, "traceId");
        this.b = n8;
        this.m = string2;
        this.n = string3;
        Object object2 = lg.a.a;
        Object object3 = this.x();
        boolean bl2 = this.b;
        Object object4 = this.a;
        Object object5 = new StringBuilder();
        ((StringBuilder)object5).append((String)object3);
        ((StringBuilder)object5).append(" --> setPremiumViewShowState() --> isShowPremiumView = ");
        ((StringBuilder)object5).append(bl2);
        object3 = " -- uiType = ";
        ((StringBuilder)object5).append((String)object3);
        ((StringBuilder)object5).append(object4);
        object4 = ((StringBuilder)object5).toString();
        int n9 = 4;
        String string4 = null;
        Object object6 = "premium_p";
        object5 = null;
        a$a.f((a$a)object2, (String)object6, (String)object4, false, n9, null);
        int n10 = 8;
        if (n8 != 0) {
            Object object7 = this.o;
            if (object7 != null) {
                object7.invoke();
            }
            object7 = playbackInterceptionManager.a;
            object3 = PlaybackInterceptionManager$a.a;
            object = ((Enum)object7).ordinal();
            object = object3[object];
            Object object8 = 1;
            Object object9 = -1;
            object2 = IPremiumApi.class;
            Object object10 = null;
            if (object != object8) {
                object8 = 2;
                if (object != object8 && object != (object8 = 3)) {
                    object7 = new NoWhenBranchMatchedException();
                    throw object7;
                }
                object7 = playbackInterceptionManager.e;
                if (object7 != null && (object3 = ((View)object7).getContext()) != null) {
                    boolean bl3;
                    object7 = new Object[]{};
                    if ((object7 = (IPremiumApi)TheRouter.d((Class)object2, (Object[])object7)) != null) {
                        object6 = new t(playbackInterceptionManager);
                        object4 = new u();
                        object5 = MemberSource.SOURCE_LANDSCAPE_PLAY;
                        string4 = playbackInterceptionManager.l;
                        object2 = playbackInterceptionManager.d;
                        Object object11 = object2 != null && (object2 = ((go.a)object2).m()) != null ? (object2 = ((Subject)object2).getSubjectId()) : null;
                        int n11 = 32;
                        bl3 = false;
                        object2 = null;
                        n9 = 0;
                        object7 = IPremiumApi$a.a((IPremiumApi)object7, (Context)object3, 0, (Function0)object6, (Function0)object4, (MemberSource)object5, null, string4, string3, string2, (String)object11, n11, null);
                    } else {
                        object = 0;
                        object7 = null;
                    }
                    if (object7 != null && (object3 = playbackInterceptionManager.e) != null && (object8 = ((ViewGroup)object3).indexOfChild((View)object7)) == object9) {
                        object3 = ((View)object7).getParent();
                        bl3 = object3 instanceof ViewGroup;
                        if (bl3) {
                            object10 = object3;
                            object10 = (ViewGroup)object3;
                        }
                        object3 = object10;
                        if (object10 != null) {
                            ((ViewGroup)object10).removeView((View)object7);
                        }
                        if ((object3 = playbackInterceptionManager.e) != null) {
                            ((ViewGroup)object3).addView((View)object7);
                        }
                    }
                }
                if ((object7 = playbackInterceptionManager.c) != null && (object7 = ((j)object7).c) != null) {
                    ((View)object7).setVisibility(n10);
                }
                if ((object7 = playbackInterceptionManager.e) != null) {
                    ((View)object7).setVisibility(0);
                }
            } else {
                object7 = playbackInterceptionManager.c;
                if (object7 != null && (object7 = ((j)object7).c) != null && (object3 = ((View)object7).getContext()) != null) {
                    int n12;
                    object7 = new Object[]{};
                    if ((object7 = (IPremiumApi)TheRouter.d((Class)object2, (Object[])object7)) != null) {
                        object6 = new r(playbackInterceptionManager);
                        object4 = new s();
                        object5 = MemberSource.SOURCE_LANDSCAPE_PLAY;
                        string4 = playbackInterceptionManager.l;
                        object2 = playbackInterceptionManager.d;
                        Object object12 = object2 != null && (object2 = ((go.a)object2).m()) != null ? (object2 = ((Subject)object2).getSubjectId()) : null;
                        int n13 = 32;
                        n12 = 1;
                        n9 = 0;
                        n10 = 0;
                        object7 = IPremiumApi$a.a((IPremiumApi)object7, (Context)object3, n12, (Function0)object6, (Function0)object4, (MemberSource)object5, null, string4, string3, string2, (String)object12, n13, null);
                    } else {
                        n10 = 0;
                        object = 0;
                        object7 = null;
                    }
                    if (object7 != null && (object3 = playbackInterceptionManager.c) != null && (object3 = ((j)object3).c) != null && (object8 = ((ViewGroup)object3).indexOfChild((View)object7)) == object9) {
                        object3 = ((View)object7).getParent();
                        n12 = object3 instanceof ViewGroup;
                        if (n12 != 0) {
                            object10 = object3;
                            object10 = (ViewGroup)object3;
                        }
                        object3 = object10;
                        if (object10 != null) {
                            ((ViewGroup)object10).removeView((View)object7);
                        }
                        if ((object3 = playbackInterceptionManager.c) != null && (object3 = ((j)object3).c) != null) {
                            ((ViewGroup)object3).addView((View)object7);
                        }
                    }
                } else {
                    n10 = 0;
                }
                if ((object7 = playbackInterceptionManager.c) != null && (object7 = ((j)object7).c) != null) {
                    ((View)object7).setVisibility(0);
                }
                if ((object7 = playbackInterceptionManager.e) != null) {
                    object8 = 8;
                    ((View)object7).setVisibility((int)object8);
                }
            }
        } else {
            int n14 = n10;
            Object object13 = this.c;
            if (object13 != null && (object13 = ((j)object13).c) != null) {
                ((View)object13).setVisibility(n10);
            }
            if ((object13 = playbackInterceptionManager.e) != null) {
                ((View)object13).setVisibility(n14);
            }
        }
    }

    public final void w() {
        Object object = lg.a.a;
        String string2 = this.x();
        CharSequence charSequence = new StringBuilder();
        charSequence.append(string2);
        charSequence.append(" --> destroy()");
        charSequence = charSequence.toString();
        int n8 = 4;
        string2 = "premium_p";
        a$a.f((a$a)object, string2, (String)charSequence, false, n8, null);
        object = this.c;
        if (object != null && (object = ((j)object).p) != null) {
            ((PlaybackInterceptAdView)object).destroy();
        }
        if ((object = this.c) != null && (object = ((j)object).o) != null) {
            ((PlaybackPremiumTipView)object).destroy();
        }
        this.o = null;
    }

    public final void y(go.a object, PlaybackInterceptAdView playbackInterceptAdView, LongVodUiType object2, d object3) {
        int n8;
        Intrinsics.h(object2, "uiType");
        Object object4 = lg.a.a;
        Object object5 = this.x();
        Object object6 = new StringBuilder();
        ((StringBuilder)object6).append((String)object5);
        ((StringBuilder)object6).append(" --> handlePause(\u52a0\u8f7d\u6682\u505c\u5e7f\u544a)");
        String string2 = ((StringBuilder)object6).toString();
        int n9 = 4;
        object6 = "premium_p";
        object5 = object4;
        a$a.f((a$a)object4, (String)object6, string2, false, n9, null);
        object5 = h0.a;
        object6 = object != null ? ((go.a)object).m() : null;
        boolean bl = ((h0)object5).d((Subject)object6);
        if (!bl) {
            object5 = object4;
            a$a.f((a$a)object4, "premium_p", "PlaybackInterceptionManager --> onRenderFirstFrame() --> \u975e\u7535\u5f71\u7535\u89c6\u5267 -- \u6682\u505c\u5e7f\u544a", false, 4, null);
            return;
        }
        long l8 = 200L;
        if (object == null) {
            object = this.x();
            object2 = new StringBuilder();
            ((StringBuilder)object2).append((String)object);
            object = " --> handlePause() --> bean ==null";
            ((StringBuilder)object2).append((String)object);
            string2 = ((StringBuilder)object2).toString();
            n9 = 4;
            object6 = "premium_p";
            object5 = object4;
            a$a.f((a$a)object4, (String)object6, string2, false, n9, null);
            if (playbackInterceptAdView != null) {
                object = new l((d)object3);
                playbackInterceptAdView.postDelayed((Runnable)object, l8);
            }
            return;
        }
        if (playbackInterceptAdView != null && (n8 = playbackInterceptAdView.getVisibility()) == 0) {
            object = new q((d)object3);
            playbackInterceptAdView.postDelayed((Runnable)object, l8);
            return;
        }
        object4 = ak.o.a;
        n8 = ((ak.o)object4).g() ? 1 : 0;
        if (n8 == 0 && (n8 = (int)(((g)(object4 = ak.g.a)).b() ? 1 : 0)) == 0) {
            object4 = LongVodUiType.LAND;
            if (object2 == object4) {
                this.B((go.a)object, playbackInterceptAdView, (LongVodUiType)((Object)object2), (d)object3);
            } else if (playbackInterceptAdView != null) {
                object2 = new PlaybackInterceptionManager$b(this, playbackInterceptAdView, (d)object3);
                object3 = "VerticalPauseScene";
                playbackInterceptAdView.loadNativeAd((String)object3, this, (go.a)object, (d)object2);
            }
        }
    }
}

