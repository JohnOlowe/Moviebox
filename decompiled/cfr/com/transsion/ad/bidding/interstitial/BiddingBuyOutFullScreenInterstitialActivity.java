/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.bidding.interstitial;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.gyf.immersionbar.ImmersionBar;
import com.transsion.ad.R$id;
import com.transsion.ad.bidding.base.AbsBiddingActivity;
import com.transsion.ad.bidding.interstitial.c;
import com.transsion.ad.bidding.interstitial.d;
import com.transsion.ad.bidding.interstitial.e;
import com.transsion.ad.view.AdCountdownView;
import com.transsion.ad.view.SwipeUpOrTapForDetailsView;
import com.transsion.player.enum.ScaleMode;
import kotlin.jvm.internal.Intrinsics;

public final class BiddingBuyOutFullScreenInterstitialActivity
extends AbsBiddingActivity {
    private ji.d r;

    public static /* synthetic */ void X0(BiddingBuyOutFullScreenInterstitialActivity biddingBuyOutFullScreenInterstitialActivity) {
        BiddingBuyOutFullScreenInterstitialActivity.c1(biddingBuyOutFullScreenInterstitialActivity);
    }

    public static /* synthetic */ void Y0(BiddingBuyOutFullScreenInterstitialActivity biddingBuyOutFullScreenInterstitialActivity, View view) {
        BiddingBuyOutFullScreenInterstitialActivity.b1(biddingBuyOutFullScreenInterstitialActivity, view);
    }

    public static /* synthetic */ void Z0(BiddingBuyOutFullScreenInterstitialActivity biddingBuyOutFullScreenInterstitialActivity, View view) {
        BiddingBuyOutFullScreenInterstitialActivity.a1(biddingBuyOutFullScreenInterstitialActivity, view);
    }

    private static final void a1(BiddingBuyOutFullScreenInterstitialActivity biddingBuyOutFullScreenInterstitialActivity, View view) {
        biddingBuyOutFullScreenInterstitialActivity.d0();
    }

    private static final void b1(BiddingBuyOutFullScreenInterstitialActivity biddingBuyOutFullScreenInterstitialActivity, View view) {
        biddingBuyOutFullScreenInterstitialActivity.V0();
    }

    private static final void c1(BiddingBuyOutFullScreenInterstitialActivity object) {
        Object object2 = ((BiddingBuyOutFullScreenInterstitialActivity)object).r;
        if (object2 != null && (object2 = ((ji.d)object2).d) != null) {
            String string2 = ((AbsBiddingActivity)object).getSceneId();
            ((SwipeUpOrTapForDetailsView)object2).setSceneID(string2);
        }
        if ((object = ((BiddingBuyOutFullScreenInterstitialActivity)object).r) != null && (object = ((ji.d)object).d) != null) {
            ((SwipeUpOrTapForDetailsView)object).open();
        }
    }

    public void H0(int n8) {
        Object object = this.r;
        if (object != null && (object = ((ji.d)object).b) != null) {
            ((AdCountdownView)object).onRefresh(n8);
        }
    }

    public void O0() {
        Object object;
        Object object2 = this.r;
        if (object2 != null && (object2 = ((ji.d)object2).i) != null) {
            object = new c(this);
            ((View)object2).setOnClickListener((View.OnClickListener)object);
        }
        if ((object2 = this.r) != null && (object2 = ((ji.d)object2).d) != null) {
            object = new d(this);
            ((View)object2).post((Runnable)object);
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
        int n8 = R$id.adIcon;
        return this.findViewById(n8);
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
        Object object = this.r;
        object = object != null ? ((ji.d)object).e : null;
        return object;
    }

    public View p0() {
        Object object = this.r;
        object = object != null ? ((ji.d)object).i : null;
        return object;
    }

    public View q0() {
        return null;
    }

    protected View t0() {
        Object object = this.r;
        object = object != null ? ((ji.d)object).g : null;
        return object;
    }

    public View u0() {
        Object object = ji.d.c(this.getLayoutInflater());
        this.r = object;
        object = object != null ? ((ji.d)object).b() : null;
        return object;
    }

    public ScaleMode v0() {
        return ScaleMode.SCALE_ASPECT_FILL;
    }

    public FrameLayout w0() {
        Object object = this.r;
        object = object != null ? ((ji.d)object).f : null;
        return object;
    }

    public void z0() {
        Object object = this.r;
        if (object != null && (object = ((ji.d)object).b) != null) {
            ((AdCountdownView)object).onCountdown();
        }
        if ((object = this.r) != null && (object = ((ji.d)object).b) != null) {
            e e9 = new e(this);
            ((AdCountdownView)object).setSkipListener(e9);
        }
    }
}

