/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.bidding.interstitial;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageView;
import com.gyf.immersionbar.ImmersionBar;
import com.transsion.ad.bidding.base.AbsBiddingActivity;
import com.transsion.ad.bidding.interstitial.f;
import com.transsion.ad.bidding.interstitial.g;
import com.transsion.ad.bidding.interstitial.h;
import com.transsion.ad.view.RoundedCornerLayout;
import ji.c;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

public final class BiddingBuyOutInterstitialActionActivity
extends AbsBiddingActivity {
    private c r;

    public static /* synthetic */ void X0(BiddingBuyOutInterstitialActionActivity biddingBuyOutInterstitialActionActivity) {
        BiddingBuyOutInterstitialActionActivity.d1(biddingBuyOutInterstitialActionActivity);
    }

    public static /* synthetic */ void Y0(BiddingBuyOutInterstitialActionActivity biddingBuyOutInterstitialActionActivity, View view) {
        BiddingBuyOutInterstitialActionActivity.c1(biddingBuyOutInterstitialActionActivity, view);
    }

    public static /* synthetic */ void Z0(BiddingBuyOutInterstitialActionActivity biddingBuyOutInterstitialActionActivity, RoundedCornerLayout roundedCornerLayout, int n8, int n9) {
        BiddingBuyOutInterstitialActionActivity.b1(biddingBuyOutInterstitialActionActivity, roundedCornerLayout, n8, n9);
    }

    private final void a1(int n8, int n9) {
        Object object = this.r;
        if (object != null && (object = ((c)object).c) != null) {
            h h9 = new h(this, (RoundedCornerLayout)object, n9, n8);
            ((View)object).post(h9);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static final void b1(BiddingBuyOutInterstitialActionActivity object, RoundedCornerLayout object2, int n8, int n9) {
        Throwable throwable2;
        block4: {
            block3: {
                try {
                    object = Result.Companion;
                    object = ((View)object2).getLayoutParams();
                    if (object == null) break block3;
                    int n10 = ((View)object2).getWidth() * n8;
                }
                catch (Throwable throwable2) {
                    break block4;
                }
                ((ViewGroup.LayoutParams)object).height = n10 /= n9;
                ((View)object2).setLayoutParams((ViewGroup.LayoutParams)object);
                object = Unit.a;
                Result.constructor-impl(object);
                return;
            }
            object2 = "null cannot be cast to non-null type android.view.ViewGroup.LayoutParams";
            object = new NullPointerException((String)object2);
            throw object;
        }
        object2 = Result.Companion;
        Object object3 = ResultKt.a(throwable2);
        Result.constructor-impl(object3);
    }

    private static final void c1(BiddingBuyOutInterstitialActionActivity biddingBuyOutInterstitialActionActivity, View view) {
        biddingBuyOutInterstitialActionActivity.d0();
    }

    private static final void d1(BiddingBuyOutInterstitialActionActivity object) {
        object = ((BiddingBuyOutInterstitialActionActivity)object).r;
        if (object != null && (object = ((c)object).b) != null) {
            ((View)object).setVisibility(0);
        }
    }

    public void B0(AppCompatImageView appCompatImageView, Integer n8, Integer n9) {
        super.B0(appCompatImageView, n8, n9);
        if (n8 != null && n9 != null) {
            int n10 = n8;
            int n11 = n9;
            this.a1(n10, n11);
        }
    }

    public void H0(int n8) {
    }

    public void O0() {
        Object object;
        Object object2 = this.r;
        if (object2 != null && (object2 = ((c)object2).b) != null) {
            object = new f(this);
            ((View)object2).setOnClickListener((View.OnClickListener)object);
        }
        if ((object2 = this.r) != null && (object2 = ((c)object2).b) != null) {
            int n8 = 8;
            ((View)object2).setVisibility(n8);
        }
        if ((object2 = this.r) != null && (object2 = ((c)object2).b()) != null) {
            object = new g(this);
            int n9 = this.k0();
            long l8 = n9;
            long l9 = 1000L;
            ((View)object2).postDelayed((Runnable)object, l8 *= l9);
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
        return null;
    }

    public String getLogTag() {
        return "ad_int";
    }

    public int h0() {
        return 4;
    }

    public int j0() {
        return 0;
    }

    public FrameLayout o0() {
        Object object = this.r;
        object = object != null ? ((c)object).c : null;
        return object;
    }

    public void onVideoSizeChanged(int n8, int n9) {
        super.onVideoSizeChanged(n8, n9);
        this.a1(n8, n9);
    }

    public View p0() {
        return null;
    }

    public View q0() {
        return null;
    }

    public View u0() {
        Object object = c.c(this.getLayoutInflater());
        this.r = object;
        object = object != null ? ((c)object).b() : null;
        return object;
    }

    public FrameLayout w0() {
        return null;
    }

    public void z0() {
    }
}

