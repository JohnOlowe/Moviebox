/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.bidding.interstitial;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.transsion.ad.R$id;
import com.transsion.ad.bidding.base.AbsBiddingActivity;
import com.transsion.ad.bidding.interstitial.a;
import com.transsion.ad.bidding.interstitial.b;
import ji.e;

public final class BiddingBuyOutBuyOutInterstitialHalfScreenActivity
extends AbsBiddingActivity {
    private e r;

    public static /* synthetic */ void X0(BiddingBuyOutBuyOutInterstitialHalfScreenActivity biddingBuyOutBuyOutInterstitialHalfScreenActivity, View view) {
        BiddingBuyOutBuyOutInterstitialHalfScreenActivity.Z0(biddingBuyOutBuyOutInterstitialHalfScreenActivity, view);
    }

    public static /* synthetic */ void Y0(BiddingBuyOutBuyOutInterstitialHalfScreenActivity biddingBuyOutBuyOutInterstitialHalfScreenActivity, View view) {
        BiddingBuyOutBuyOutInterstitialHalfScreenActivity.a1(biddingBuyOutBuyOutInterstitialHalfScreenActivity, view);
    }

    private static final void Z0(BiddingBuyOutBuyOutInterstitialHalfScreenActivity biddingBuyOutBuyOutInterstitialHalfScreenActivity, View view) {
        biddingBuyOutBuyOutInterstitialHalfScreenActivity.d0();
    }

    private static final void a1(BiddingBuyOutBuyOutInterstitialHalfScreenActivity biddingBuyOutBuyOutInterstitialHalfScreenActivity, View view) {
        biddingBuyOutBuyOutInterstitialHalfScreenActivity.V0();
    }

    public void H0(int n8) {
        Object object = this.r;
        if (object != null && (object = ((e)object).h) != null) {
            ((View)object).setVisibility(0);
            String string2 = String.valueOf(n8);
            ((TextView)object).setText(string2);
        }
    }

    public void O0() {
        View.OnClickListener onClickListener;
        Object object = this.r;
        if (object != null && (object = ((e)object).d) != null) {
            onClickListener = new a(this);
            ((View)object).setOnClickListener(onClickListener);
        }
        if ((object = this.r) != null && (object = ((e)object).j) != null) {
            onClickListener = new b(this);
            ((View)object).setOnClickListener(onClickListener);
        }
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

    public FrameLayout o0() {
        Object object = this.r;
        object = object != null ? ((e)object).c : null;
        return object;
    }

    public View p0() {
        Object object = this.r;
        object = object != null ? ((e)object).j : null;
        return object;
    }

    public View q0() {
        return null;
    }

    public View u0() {
        Object object = e.c(this.getLayoutInflater());
        this.r = object;
        object = object != null ? ((e)object).b() : null;
        return object;
    }

    public FrameLayout w0() {
        Object object = this.r;
        object = object != null ? ((e)object).e : null;
        return object;
    }

    public void z0() {
        int n8;
        Object object = this.r;
        if (object != null && (object = ((e)object).d) != null) {
            n8 = 0;
            ((View)object).setVisibility(0);
        }
        if ((object = this.r) != null && (object = ((e)object).h) != null) {
            n8 = 8;
            ((View)object).setVisibility(n8);
        }
    }
}

