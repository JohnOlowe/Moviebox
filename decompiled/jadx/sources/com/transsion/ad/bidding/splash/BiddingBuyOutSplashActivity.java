package com.transsion.ad.bidding.splash;

import android.annotation.SuppressLint;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatTextView;
import com.gyf.immersionbar.ImmersionBar;
import com.transsion.ad.R$id;
import com.transsion.ad.R$string;
import com.transsion.ad.bidding.base.AbsBiddingActivity;
import com.transsion.ad.view.SwipeUpOrTapForDetailsView;
import com.transsion.player.p008enum.ScaleMode;
import gi.a;
import gi.b;
import gi.c;
import java.util.Arrays;
import ji.g;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;

@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0011\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0011\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0011\u0010\u0012\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0011J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001d\u0010\u000bJ\u0017\u0010\u001f\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\tH\u0017¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0004H\u0016¢\u0006\u0004\b!\u0010\u0003J\u0011\u0010\"\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\"\u0010\u000eJ\u0011\u0010#\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b#\u0010\u000eJ\u0011\u0010$\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b$\u0010\u000eJ\u0011\u0010%\u001a\u0004\u0018\u00010\fH\u0014¢\u0006\u0004\b%\u0010\u000eJ\u000f\u0010&\u001a\u00020\u0004H\u0016¢\u0006\u0004\b&\u0010\u0003R\u0018\u0010*\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b(\u0010)¨\u0006+"}, d2 = {"Lcom/transsion/ad/bidding/splash/BiddingBuyOutSplashActivity;", "Lcom/transsion/ad/bidding/base/AbsBiddingActivity;", "<init>", "()V", "", "a1", "", "getLogTag", "()Ljava/lang/String;", "", "h0", "()I", "Landroid/view/View;", "u0", "()Landroid/view/View;", "Landroid/widget/FrameLayout;", "o0", "()Landroid/widget/FrameLayout;", "w0", "Landroid/widget/ImageView$ScaleType;", "l0", "()Landroid/widget/ImageView$ScaleType;", "Lcom/transsion/player/enum/ScaleMode;", "v0", "()Lcom/transsion/player/enum/ScaleMode;", "Lcom/gyf/immersionbar/ImmersionBar;", "with", "W0", "(Lcom/gyf/immersionbar/ImmersionBar;)V", "j0", "i", "H0", "(I)V", "z0", "e0", "p0", "q0", "t0", "O0", "Lji/g;", "r", "Lji/g;", "binding", "lib_ad_gpRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SuppressLint({"CustomSplashScreen"})
/* compiled from: source */
public final class BiddingBuyOutSplashActivity extends AbsBiddingActivity {

    /* renamed from: r  reason: collision with root package name */
    private g f51385r;

    private final void a1() {
        SwipeUpOrTapForDetailsView swipeUpOrTapForDetailsView;
        g gVar = this.f51385r;
        if (gVar != null && (swipeUpOrTapForDetailsView = gVar.f62112c) != null) {
            swipeUpOrTapForDetailsView.post(new b(this));
        }
    }

    /* access modifiers changed from: private */
    public static final void b1(BiddingBuyOutSplashActivity biddingBuyOutSplashActivity) {
        SwipeUpOrTapForDetailsView swipeUpOrTapForDetailsView;
        SwipeUpOrTapForDetailsView swipeUpOrTapForDetailsView2;
        SwipeUpOrTapForDetailsView swipeUpOrTapForDetailsView3;
        if (biddingBuyOutSplashActivity.y0().get()) {
            g gVar = biddingBuyOutSplashActivity.f51385r;
            if (!(gVar == null || (swipeUpOrTapForDetailsView3 = gVar.f62112c) == null)) {
                swipeUpOrTapForDetailsView3.setSceneID(biddingBuyOutSplashActivity.getSceneId());
            }
            g gVar2 = biddingBuyOutSplashActivity.f51385r;
            if (gVar2 != null && (swipeUpOrTapForDetailsView2 = gVar2.f62112c) != null) {
                swipeUpOrTapForDetailsView2.open();
                return;
            }
            return;
        }
        g gVar3 = biddingBuyOutSplashActivity.f51385r;
        if (gVar3 != null && (swipeUpOrTapForDetailsView = gVar3.f62112c) != null) {
            swipeUpOrTapForDetailsView.postDelayed(new c(biddingBuyOutSplashActivity), 100);
        }
    }

    /* access modifiers changed from: private */
    public static final void c1(BiddingBuyOutSplashActivity biddingBuyOutSplashActivity) {
        biddingBuyOutSplashActivity.a1();
    }

    /* access modifiers changed from: private */
    public static final void d1(BiddingBuyOutSplashActivity biddingBuyOutSplashActivity, View view) {
        biddingBuyOutSplashActivity.d0();
    }

    public void H0(int i11) {
        AppCompatTextView appCompatTextView;
        g gVar = this.f51385r;
        if (gVar != null && (appCompatTextView = gVar.f62118i) != null) {
            appCompatTextView.setVisibility(0);
            StringCompanionObject stringCompanionObject = StringCompanionObject.f74635a;
            String string = getString(R$string.ad_skip_ad, new Object[]{Integer.valueOf(i11)});
            Intrinsics.g(string, "getString(...)");
            String format = String.format(string, Arrays.copyOf(new Object[0], 0));
            Intrinsics.g(format, "format(...)");
            appCompatTextView.setText(format);
        }
    }

    public void O0() {
        AppCompatTextView appCompatTextView;
        try {
            Result.Companion companion = Result.Companion;
            FrameLayout frameLayout = (FrameLayout) findViewById(R$id.movieBoxLayout);
            if (frameLayout != null) {
                frameLayout.removeAllViews();
                frameLayout.addView(LayoutInflater.from(this).inflate(i0(), frameLayout, false));
            } else {
                frameLayout = null;
            }
            Result.m1constructorimpl(frameLayout);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            Result.m1constructorimpl(ResultKt.a(th2));
        }
        g gVar = this.f51385r;
        if (!(gVar == null || (appCompatTextView = gVar.f62118i) == null)) {
            appCompatTextView.setOnClickListener(new a(this));
        }
        a1();
    }

    public void W0(ImmersionBar immersionBar) {
        Intrinsics.h(immersionBar, "with");
        super.W0(immersionBar);
        immersionBar.transparentStatusBar();
        immersionBar.transparentNavigationBar();
        immersionBar.navigationBarDarkIcon(true);
    }

    public View e0() {
        return findViewById(R$id.adIcon);
    }

    public String getLogTag() {
        return "ad_s";
    }

    public int h0() {
        return 5;
    }

    public int j0() {
        return com.transsion.ad.scene.a.f51559a.s(getSceneId());
    }

    public ImageView.ScaleType l0() {
        return ImageView.ScaleType.CENTER_CROP;
    }

    public FrameLayout o0() {
        g gVar = this.f51385r;
        if (gVar != null) {
            return gVar.f62114e;
        }
        return null;
    }

    public View p0() {
        return null;
    }

    public View q0() {
        return null;
    }

    /* access modifiers changed from: protected */
    public View t0() {
        g gVar = this.f51385r;
        if (gVar != null) {
            return gVar.f62116g;
        }
        return null;
    }

    public View u0() {
        g c11 = g.c(getLayoutInflater());
        this.f51385r = c11;
        if (c11 != null) {
            return c11.getRoot();
        }
        return null;
    }

    public ScaleMode v0() {
        return ScaleMode.SCALE_ASPECT_FILL;
    }

    public FrameLayout w0() {
        g gVar = this.f51385r;
        if (gVar != null) {
            return gVar.f62115f;
        }
        return null;
    }

    public void z0() {
        d0();
    }
}
