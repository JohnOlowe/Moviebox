/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.bidding.splash;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.gyf.immersionbar.ImmersionBar;
import com.transsion.ad.R$id;
import com.transsion.ad.R$string;
import com.transsion.ad.bidding.base.AbsBiddingActivity;
import com.transsion.ad.view.SwipeUpOrTapForDetailsView;
import com.transsion.player.enum.ScaleMode;
import gi.a;
import gi.b;
import gi.c;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;
import ji.g;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;

public final class BiddingBuyOutSplashActivity
extends AbsBiddingActivity {
    private g r;

    public static /* synthetic */ void X0(BiddingBuyOutSplashActivity biddingBuyOutSplashActivity, View view) {
        BiddingBuyOutSplashActivity.d1(biddingBuyOutSplashActivity, view);
    }

    public static /* synthetic */ void Y0(BiddingBuyOutSplashActivity biddingBuyOutSplashActivity) {
        BiddingBuyOutSplashActivity.c1(biddingBuyOutSplashActivity);
    }

    public static /* synthetic */ void Z0(BiddingBuyOutSplashActivity biddingBuyOutSplashActivity) {
        BiddingBuyOutSplashActivity.b1(biddingBuyOutSplashActivity);
    }

    private final void a1() {
        Object object = this.r;
        if (object != null && (object = ((g)object).c) != null) {
            b b9 = new b(this);
            ((View)object).post(b9);
        }
    }

    private static final void b1(BiddingBuyOutSplashActivity object) {
        Object object2 = ((AbsBiddingActivity)object).y0();
        boolean bl = ((AtomicBoolean)object2).get();
        if (bl) {
            object2 = ((BiddingBuyOutSplashActivity)object).r;
            if (object2 != null && (object2 = ((g)object2).c) != null) {
                String string2 = ((AbsBiddingActivity)object).getSceneId();
                ((SwipeUpOrTapForDetailsView)object2).setSceneID(string2);
            }
            if ((object = ((BiddingBuyOutSplashActivity)object).r) != null && (object = ((g)object).c) != null) {
                ((SwipeUpOrTapForDetailsView)object).open();
            }
        } else {
            object2 = ((BiddingBuyOutSplashActivity)object).r;
            if (object2 != null && (object2 = ((g)object2).c) != null) {
                c c9 = new c((BiddingBuyOutSplashActivity)object);
                long l8 = 100;
                ((View)object2).postDelayed(c9, l8);
            }
        }
    }

    private static final void c1(BiddingBuyOutSplashActivity biddingBuyOutSplashActivity) {
        biddingBuyOutSplashActivity.a1();
    }

    private static final void d1(BiddingBuyOutSplashActivity biddingBuyOutSplashActivity, View view) {
        biddingBuyOutSplashActivity.d0();
    }

    public void H0(int n8) {
        Object object = null;
        Object object2 = this.r;
        if (object2 != null && (object2 = ((g)object2).i) != null) {
            ((View)object2).setVisibility(0);
            Object[] objectArray = StringCompanionObject.a;
            int n9 = R$string.ad_skip_ad;
            Object object3 = n8;
            int n10 = 1;
            Object[] objectArray2 = new Object[n10];
            objectArray2[0] = object3;
            object3 = this.getString(n9, objectArray2);
            Intrinsics.g(object3, "getString(...)");
            objectArray = new Object[]{};
            object = Arrays.copyOf(objectArray, 0);
            object3 = String.format((String)object3, object);
            object = "format(...)";
            Intrinsics.g(object3, (String)object);
            ((TextView)object2).setText((CharSequence)object3);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void O0() {
        Object object;
        Object object2;
        block6: {
            Throwable throwable2;
            block5: {
                block4: {
                    int n8;
                    block3: {
                        try {
                            object2 = Result.Companion;
                            n8 = R$id.movieBoxLayout;
                            object2 = this.findViewById(n8);
                            object2 = (FrameLayout)object2;
                            if (object2 == null) break block3;
                            ((ViewGroup)object2).removeAllViews();
                            object = LayoutInflater.from(this);
                            int n9 = this.i0();
                            object = ((LayoutInflater)object).inflate(n9, (ViewGroup)object2, false);
                            ((ViewGroup)object2).addView((View)object);
                            break block4;
                        }
                        catch (Throwable throwable2) {
                            break block5;
                        }
                    }
                    n8 = 0;
                    object2 = null;
                }
                Result.constructor-impl(object2);
                break block6;
            }
            object = Result.Companion;
            object2 = ResultKt.a(throwable2);
            Result.constructor-impl(object2);
        }
        object2 = this.r;
        if (object2 != null && (object2 = ((g)object2).i) != null) {
            object = new a(this);
            ((View)object2).setOnClickListener((View.OnClickListener)object);
        }
        this.a1();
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
        return "ad_s";
    }

    public int h0() {
        return 5;
    }

    public int j0() {
        com.transsion.ad.scene.a a9 = com.transsion.ad.scene.a.a;
        String string2 = this.getSceneId();
        return a9.s(string2);
    }

    public ImageView.ScaleType l0() {
        return ImageView.ScaleType.CENTER_CROP;
    }

    public FrameLayout o0() {
        Object object = this.r;
        object = object != null ? ((g)object).e : null;
        return object;
    }

    public View p0() {
        return null;
    }

    public View q0() {
        return null;
    }

    protected View t0() {
        Object object = this.r;
        object = object != null ? ((g)object).g : null;
        return object;
    }

    public View u0() {
        Object object = g.c(this.getLayoutInflater());
        this.r = object;
        object = object != null ? ((g)object).b() : null;
        return object;
    }

    public ScaleMode v0() {
        return ScaleMode.SCALE_ASPECT_FILL;
    }

    public FrameLayout w0() {
        Object object = this.r;
        object = object != null ? ((g)object).f : null;
        return object;
    }

    public void z0() {
        this.d0();
    }
}

