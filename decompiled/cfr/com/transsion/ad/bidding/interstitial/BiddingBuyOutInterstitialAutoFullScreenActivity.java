/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.bidding.interstitial;

import android.content.res.Configuration;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout$b;
import com.blankj.utilcode.util.a0;
import com.gyf.immersionbar.BarHide;
import com.gyf.immersionbar.ImmersionBar;
import com.transsion.ad.R$id;
import com.transsion.ad.bidding.base.AbsBiddingActivity;
import com.transsion.ad.bidding.interstitial.i;
import com.transsion.ad.bidding.interstitial.j;
import ji.f;
import kotlin.jvm.internal.Intrinsics;

public final class BiddingBuyOutInterstitialAutoFullScreenActivity
extends AbsBiddingActivity {
    private f r;

    public static /* synthetic */ void X0(BiddingBuyOutInterstitialAutoFullScreenActivity biddingBuyOutInterstitialAutoFullScreenActivity, View view) {
        BiddingBuyOutInterstitialAutoFullScreenActivity.Z0(biddingBuyOutInterstitialAutoFullScreenActivity, view);
    }

    public static /* synthetic */ void Y0(BiddingBuyOutInterstitialAutoFullScreenActivity biddingBuyOutInterstitialAutoFullScreenActivity, View view) {
        BiddingBuyOutInterstitialAutoFullScreenActivity.a1(biddingBuyOutInterstitialAutoFullScreenActivity, view);
    }

    private static final void Z0(BiddingBuyOutInterstitialAutoFullScreenActivity biddingBuyOutInterstitialAutoFullScreenActivity, View view) {
        biddingBuyOutInterstitialAutoFullScreenActivity.d0();
    }

    private static final void a1(BiddingBuyOutInterstitialAutoFullScreenActivity biddingBuyOutInterstitialAutoFullScreenActivity, View view) {
        biddingBuyOutInterstitialAutoFullScreenActivity.V0();
    }

    private final void c1(int n8) {
        int n9 = 2;
        n8 = n8 == n9 ? 1 : 0;
        this.b1(n8 != 0);
    }

    public void H0(int n8) {
        Object object = this.r;
        if (object != null && (object = ((f)object).i) != null) {
            ((View)object).setVisibility(0);
            String string2 = String.valueOf(n8);
            ((TextView)object).setText(string2);
        }
    }

    public void M0() {
        this.setRequestedOrientation(-1);
    }

    public void O0() {
        View.OnClickListener onClickListener;
        Object object = this.r;
        if (object != null && (object = ((f)object).d) != null) {
            onClickListener = new i(this);
            ((View)object).setOnClickListener(onClickListener);
        }
        if ((object = this.r) != null && (object = ((f)object).k) != null) {
            onClickListener = new j(this);
            ((View)object).setOnClickListener(onClickListener);
        }
    }

    public void W0(ImmersionBar immersionBar) {
        Intrinsics.h(immersionBar, "with");
        Object object = this.getResources().getConfiguration();
        int n8 = object.orientation;
        int n9 = 2;
        if (n8 == n9) {
            object = BarHide.FLAG_HIDE_STATUS_BAR;
            immersionBar.hideBar((BarHide)((Object)object));
        } else {
            object = BarHide.FLAG_SHOW_BAR;
            immersionBar.hideBar((BarHide)((Object)object));
        }
    }

    public final void b1(boolean bl) {
        int n8;
        Object object = this.r;
        if (object != null && (object = ((f)object).c) != null && (object = (n8 = (object = ((View)object).getLayoutParams()) instanceof ConstraintLayout$b) != 0 ? (ConstraintLayout$b)object : null) != null) {
            int n9;
            float f9;
            int n10;
            n8 = -1;
            float f10 = 0.0f / 0.0f;
            if (bl) {
                float f11 = 426.0f;
                n10 = a0.a(f11);
            } else {
                n10 = n8;
                float f12 = f10;
            }
            ((ViewGroup.MarginLayoutParams)object).width = n10;
            if (bl) {
                f10 = 240.0f;
                n8 = a0.a(f10);
            }
            ((ViewGroup.MarginLayoutParams)object).height = n8;
            if (bl) {
                boolean bl2 = false;
                f9 = 0.0f;
            } else {
                int n11 = 1110441984;
                f9 = 44.0f;
            }
            ((ViewGroup.MarginLayoutParams)object).topMargin = n9 = a0.a(f9);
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
        object = object != null ? ((f)object).c : null;
        return object;
    }

    public void onConfigurationChanged(Configuration object) {
        Intrinsics.h(object, "newConfig");
        super.onConfigurationChanged((Configuration)object);
        int n8 = object.orientation;
        this.c1(n8);
        ImmersionBar immersionBar = ImmersionBar.with(this);
        int n9 = object.orientation;
        int n10 = 2;
        if (n9 == n10) {
            object = BarHide.FLAG_HIDE_STATUS_BAR;
            immersionBar.hideBar((BarHide)((Object)object));
        } else {
            object = BarHide.FLAG_SHOW_BAR;
            immersionBar.hideBar((BarHide)((Object)object));
        }
        immersionBar.init();
    }

    protected void onCreate(Bundle object) {
        super.onCreate((Bundle)object);
        object = this.getWindow();
        WindowManager.LayoutParams layoutParams = this.getWindow().getAttributes();
        layoutParams.dimAmount = 0.8f;
        ((Window)object).setAttributes(layoutParams);
        int n8 = this.getResources().getConfiguration().orientation;
        this.c1(n8);
    }

    public View p0() {
        Object object = this.r;
        object = object != null ? ((f)object).k : null;
        return object;
    }

    public View q0() {
        return null;
    }

    public View u0() {
        Object object = f.c(this.getLayoutInflater());
        this.r = object;
        object = object != null ? ((f)object).b() : null;
        return object;
    }

    public FrameLayout w0() {
        Object object = this.r;
        object = object != null ? ((f)object).e : null;
        return object;
    }

    public void z0() {
        int n8;
        Object object = this.r;
        if (object != null && (object = ((f)object).d) != null) {
            n8 = 0;
            ((View)object).setVisibility(0);
        }
        if ((object = this.r) != null && (object = ((f)object).i) != null) {
            n8 = 8;
            ((View)object).setVisibility(n8);
        }
    }
}

