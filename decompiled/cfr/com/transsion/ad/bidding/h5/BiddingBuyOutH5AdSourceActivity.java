/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.bidding.h5;

import android.content.Intent;
import android.content.res.Resources;
import android.os.BaseBundle;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.view.WindowCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.gyf.immersionbar.ImmersionBar;
import com.transsion.ad.R$id;
import com.transsion.ad.R$string;
import com.transsion.ad.bidding.base.AbsBiddingActivity;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.ad.monopoly.model.AdMaterialList;
import com.transsion.ad.monopoly.model.AdPlans;
import com.transsion.ad.monopoly.plan.AdPlanUtil;
import com.transsion.ad.view.AdCountdownView;
import com.transsion.ad.web.AdWebFragment;
import com.transsion.ad.web.d;
import fi.c;
import ji.b;
import kotlin.jvm.internal.Intrinsics;
import oi.a;
import ti.i;

public final class BiddingBuyOutH5AdSourceActivity
extends AbsBiddingActivity
implements d {
    private b r;
    private AdWebFragment s;

    public static /* synthetic */ void X0(BiddingBuyOutH5AdSourceActivity biddingBuyOutH5AdSourceActivity, View view) {
        BiddingBuyOutH5AdSourceActivity.a1(biddingBuyOutH5AdSourceActivity, view);
    }

    public static /* synthetic */ void Y0(BiddingBuyOutH5AdSourceActivity biddingBuyOutH5AdSourceActivity, View view) {
        BiddingBuyOutH5AdSourceActivity.c1(biddingBuyOutH5AdSourceActivity, view);
    }

    public static /* synthetic */ void Z0(BiddingBuyOutH5AdSourceActivity biddingBuyOutH5AdSourceActivity) {
        BiddingBuyOutH5AdSourceActivity.b1(biddingBuyOutH5AdSourceActivity);
    }

    private static final void a1(BiddingBuyOutH5AdSourceActivity biddingBuyOutH5AdSourceActivity, View view) {
        biddingBuyOutH5AdSourceActivity.d0();
    }

    private static final void b1(BiddingBuyOutH5AdSourceActivity biddingBuyOutH5AdSourceActivity) {
        biddingBuyOutH5AdSourceActivity.J0();
    }

    private static final void c1(BiddingBuyOutH5AdSourceActivity biddingBuyOutH5AdSourceActivity, View view) {
        biddingBuyOutH5AdSourceActivity.V0();
    }

    public void H0(int n8) {
        Object object = this.r;
        if (object != null && (object = ((b)object).f) != null) {
            ((View)object).setVisibility(0);
        }
        if ((object = this.r) != null && (object = ((b)object).f) != null) {
            ((AdCountdownView)object).onRefresh(n8);
        }
        this.J0();
    }

    public void O0() {
        AdWebFragment adWebFragment;
        int n8;
        Object object;
        Object object2 = this.r;
        if (object2 != null && (object2 = ((b)object2).e) != null) {
            object = ((View)object2).getLayoutParams();
            if (object != null) {
                int n9;
                object = (FrameLayout.LayoutParams)object;
                int bl = ((FrameLayout.LayoutParams)object).topMargin;
                n8 = ImmersionBar.getStatusBarHeight(this);
                ((FrameLayout.LayoutParams)object).topMargin = n9 = bl + n8;
                ((View)object2).setLayoutParams((ViewGroup.LayoutParams)object);
            } else {
                object2 = new NullPointerException("null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                throw object2;
            }
        }
        this.s = object2 = new AdWebFragment();
        object2 = new Bundle();
        object = AdPlanUtil.a;
        Object object3 = this.n0();
        n8 = 0;
        Object object4 = null;
        if (object3 != null) {
            object3 = ((BiddingIntermediateMaterialBean)object3).getPlans();
        } else {
            boolean bl = false;
            object3 = null;
        }
        object = ((AdPlanUtil)object).a((AdPlans)object3);
        object = object != null ? ((AdMaterialList)object).getH5Link() : null;
        ((BaseBundle)object2).putString("url", (String)object);
        boolean bl = true;
        ((BaseBundle)object2).putBoolean("tool_bar_hidden", bl);
        ((BaseBundle)object2).putBoolean("tool_status_bar_hidden", bl);
        ((BaseBundle)object2).putBoolean("isAd", bl);
        object = this.getIntent();
        object3 = "web_activity_extra_log_tag_key";
        if (object != null) {
            object4 = ((Intent)object).getStringExtra((String)object3);
        }
        ((BaseBundle)object2).putString((String)object3, (String)object4);
        object = this.s;
        if (object != null) {
            ((Fragment)object).setArguments((Bundle)object2);
        }
        if ((adWebFragment = this.s) != null) {
            object3 = i.a;
            object4 = this.getSupportFragmentManager();
            object2 = "getSupportFragmentManager(...)";
            Intrinsics.g(object4, (String)object2);
            int n10 = R$id.flAdContainer;
            int n11 = 24;
            i.b((i)object3, (FragmentManager)object4, n10, adWebFragment, false, null, n11, null);
        }
        if ((object2 = this.r) != null && (object2 = ((b)object2).g) != null) {
            object = new fi.a(this);
            ((View)object2).setOnClickListener((View.OnClickListener)object);
        }
        this.I0();
    }

    public void W0(ImmersionBar immersionBar) {
        Intrinsics.h(immersionBar, "with");
        super.W0(immersionBar);
        immersionBar.transparentStatusBar();
        immersionBar.transparentNavigationBar();
        immersionBar.navigationBarDarkIcon(true);
        WindowCompat.setDecorFitsSystemWindows(this.getWindow(), false);
    }

    public View e0() {
        Object object = this.r;
        object = object != null ? ((b)object).b : null;
        return object;
    }

    public void f() {
        a.c(a.a, "H5 onPageAdShown", 0, false, 6, null);
        fi.b b9 = new fi.b(this);
        this.runOnUiThread(b9);
    }

    public String getLogTag() {
        return "ad_int";
    }

    public void h() {
        a.c(a.a, "H5 onPageAdClick", 0, false, 6, null);
        this.W();
    }

    public int h0() {
        return 4;
    }

    public void n() {
        Object object = a.a;
        int n8 = 6;
        int n9 = 0;
        Object object2 = "H5 onPageAdError";
        String string2 = null;
        a.c((a)object, (String)object2, 0, false, n8, null);
        object = this.getResources();
        int n10 = R$string.ad_load_err_skip;
        object = ((Resources)object).getString(n10);
        try {
            this.C0((String)object);
        }
        catch (Exception exception) {
            object2 = a.a;
            n9 = 6;
            string2 = "onPageAdError callback failed";
            n8 = 0;
            a.c((a)object2, string2, 0, false, n9, null);
        }
    }

    public FrameLayout o0() {
        Object object = this.r;
        object = object != null ? ((b)object).d : null;
        return object;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    protected void onDestroy() {
        super.onDestroy();
        try {
            AdWebFragment adWebFragment = this.s;
            if (adWebFragment == null) return;
            adWebFragment.onDestroy();
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    public void onVisibilityChanged(boolean bl) {
    }

    public View p0() {
        Object object = this.r;
        object = object != null ? ((b)object).g : null;
        return object;
    }

    public View q0() {
        return null;
    }

    public View u0() {
        Object object = b.c(this.getLayoutInflater());
        this.r = object;
        object = object != null ? ((b)object).b() : null;
        return object;
    }

    public FrameLayout w0() {
        return null;
    }

    public void z0() {
        Object object = this.r;
        if (object != null && (object = ((b)object).f) != null) {
            ((AdCountdownView)object).onCountdown();
        }
        if ((object = this.r) != null && (object = ((b)object).f) != null) {
            c c9 = new c(this);
            ((AdCountdownView)object).setSkipListener(c9);
        }
    }
}

