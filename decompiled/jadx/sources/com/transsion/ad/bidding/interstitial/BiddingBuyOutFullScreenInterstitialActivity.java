package com.transsion.ad.bidding.interstitial;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.gyf.immersionbar.ImmersionBar;
import com.transsion.ad.R$id;
import com.transsion.ad.bidding.base.AbsBiddingActivity;
import com.transsion.ad.view.AdCountdownView;
import com.transsion.ad.view.MemberTagView;
import com.transsion.ad.view.SwipeUpOrTapForDetailsView;
import com.transsion.player.p008enum.ScaleMode;
import ji.d;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0011\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0011\u0010\u0010\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0010\u0010\u000fJ\u0011\u0010\u0011\u001a\u0004\u0018\u00010\nH\u0014¢\u0006\u0004\b\u0011\u0010\fJ\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001d\u0010\u0003J\u0017\u0010\u001f\u001a\u00020\u001a2\u0006\u0010\u001e\u001a\u00020\u0004H\u0017¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u001aH\u0016¢\u0006\u0004\b!\u0010\u0003J\u0011\u0010\"\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\"\u0010\fJ\u0011\u0010#\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b#\u0010\fJ\u0011\u0010$\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b$\u0010\fR\u0018\u0010(\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b&\u0010'¨\u0006)"}, d2 = {"Lcom/transsion/ad/bidding/interstitial/BiddingBuyOutFullScreenInterstitialActivity;", "Lcom/transsion/ad/bidding/base/AbsBiddingActivity;", "<init>", "()V", "", "h0", "()I", "", "getLogTag", "()Ljava/lang/String;", "Landroid/view/View;", "u0", "()Landroid/view/View;", "Landroid/widget/FrameLayout;", "o0", "()Landroid/widget/FrameLayout;", "w0", "t0", "Landroid/widget/ImageView$ScaleType;", "l0", "()Landroid/widget/ImageView$ScaleType;", "Lcom/transsion/player/enum/ScaleMode;", "v0", "()Lcom/transsion/player/enum/ScaleMode;", "Lcom/gyf/immersionbar/ImmersionBar;", "with", "", "W0", "(Lcom/gyf/immersionbar/ImmersionBar;)V", "O0", "i", "H0", "(I)V", "z0", "e0", "p0", "q0", "Lji/d;", "r", "Lji/d;", "binding", "lib_ad_gpRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class BiddingBuyOutFullScreenInterstitialActivity extends AbsBiddingActivity {

    /* renamed from: r  reason: collision with root package name */
    private d f51319r;

    /* access modifiers changed from: private */
    public static final void a1(BiddingBuyOutFullScreenInterstitialActivity biddingBuyOutFullScreenInterstitialActivity, View view) {
        biddingBuyOutFullScreenInterstitialActivity.d0();
    }

    /* access modifiers changed from: private */
    public static final void b1(BiddingBuyOutFullScreenInterstitialActivity biddingBuyOutFullScreenInterstitialActivity, View view) {
        biddingBuyOutFullScreenInterstitialActivity.V0();
    }

    /* access modifiers changed from: private */
    public static final void c1(BiddingBuyOutFullScreenInterstitialActivity biddingBuyOutFullScreenInterstitialActivity) {
        SwipeUpOrTapForDetailsView swipeUpOrTapForDetailsView;
        SwipeUpOrTapForDetailsView swipeUpOrTapForDetailsView2;
        d dVar = biddingBuyOutFullScreenInterstitialActivity.f51319r;
        if (!(dVar == null || (swipeUpOrTapForDetailsView2 = dVar.f62065d) == null)) {
            swipeUpOrTapForDetailsView2.setSceneID(biddingBuyOutFullScreenInterstitialActivity.getSceneId());
        }
        d dVar2 = biddingBuyOutFullScreenInterstitialActivity.f51319r;
        if (dVar2 != null && (swipeUpOrTapForDetailsView = dVar2.f62065d) != null) {
            swipeUpOrTapForDetailsView.open();
        }
    }

    public void H0(int i11) {
        AdCountdownView adCountdownView;
        d dVar = this.f51319r;
        if (dVar != null && (adCountdownView = dVar.f62063b) != null) {
            adCountdownView.onRefresh(i11);
        }
    }

    public void O0() {
        SwipeUpOrTapForDetailsView swipeUpOrTapForDetailsView;
        MemberTagView memberTagView;
        d dVar = this.f51319r;
        if (!(dVar == null || (memberTagView = dVar.f62070i) == null)) {
            memberTagView.setOnClickListener(new c(this));
        }
        d dVar2 = this.f51319r;
        if (dVar2 != null && (swipeUpOrTapForDetailsView = dVar2.f62065d) != null) {
            swipeUpOrTapForDetailsView.post(new d(this));
        }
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
        return "ad_int";
    }

    public int h0() {
        return 4;
    }

    public ImageView.ScaleType l0() {
        return ImageView.ScaleType.CENTER_CROP;
    }

    public FrameLayout o0() {
        d dVar = this.f51319r;
        if (dVar != null) {
            return dVar.f62066e;
        }
        return null;
    }

    public View p0() {
        d dVar = this.f51319r;
        if (dVar != null) {
            return dVar.f62070i;
        }
        return null;
    }

    public View q0() {
        return null;
    }

    /* access modifiers changed from: protected */
    public View t0() {
        d dVar = this.f51319r;
        if (dVar != null) {
            return dVar.f62068g;
        }
        return null;
    }

    public View u0() {
        d c11 = d.c(getLayoutInflater());
        this.f51319r = c11;
        if (c11 != null) {
            return c11.getRoot();
        }
        return null;
    }

    public ScaleMode v0() {
        return ScaleMode.SCALE_ASPECT_FILL;
    }

    public FrameLayout w0() {
        d dVar = this.f51319r;
        if (dVar != null) {
            return dVar.f62067f;
        }
        return null;
    }

    public void z0() {
        AdCountdownView adCountdownView;
        AdCountdownView adCountdownView2;
        d dVar = this.f51319r;
        if (!(dVar == null || (adCountdownView2 = dVar.f62063b) == null)) {
            adCountdownView2.onCountdown();
        }
        d dVar2 = this.f51319r;
        if (dVar2 != null && (adCountdownView = dVar2.f62063b) != null) {
            adCountdownView.setSkipListener(new e(this));
        }
    }
}
