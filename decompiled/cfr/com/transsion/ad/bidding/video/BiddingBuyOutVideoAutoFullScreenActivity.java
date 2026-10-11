/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.bidding.video;

import android.content.res.Configuration;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintLayout$b;
import com.blankj.utilcode.util.a0;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.RequestManager;
import com.gyf.immersionbar.BarHide;
import com.gyf.immersionbar.ImmersionBar;
import com.transsion.ad.R$id;
import com.transsion.ad.R$mipmap;
import com.transsion.ad.bidding.base.AbsBiddingActivity;
import com.transsion.ad.bidding.video.BiddingCloseAdDialog;
import com.transsion.ad.bidding.video.h;
import com.transsion.ad.bidding.video.i;
import com.transsion.ad.bidding.video.j;
import com.transsion.ad.bidding.video.k;
import com.transsion.ad.bidding.video.l;
import com.transsion.ad.bidding.video.m;
import com.transsion.ad.monopoly.model.AdMaterialList;
import com.transsion.ad.monopoly.model.AdPlans;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import oi.b$a;
import ti.g;

public final class BiddingBuyOutVideoAutoFullScreenActivity
extends AbsBiddingActivity {
    private boolean r;
    private ji.h s;

    public static /* synthetic */ void X0(BiddingBuyOutVideoAutoFullScreenActivity biddingBuyOutVideoAutoFullScreenActivity, View view) {
        BiddingBuyOutVideoAutoFullScreenActivity.g1(biddingBuyOutVideoAutoFullScreenActivity, view);
    }

    public static /* synthetic */ Unit Y0(BiddingBuyOutVideoAutoFullScreenActivity biddingBuyOutVideoAutoFullScreenActivity, View view) {
        return BiddingBuyOutVideoAutoFullScreenActivity.e1(biddingBuyOutVideoAutoFullScreenActivity, view);
    }

    public static /* synthetic */ void Z0(BiddingBuyOutVideoAutoFullScreenActivity biddingBuyOutVideoAutoFullScreenActivity, View view) {
        BiddingBuyOutVideoAutoFullScreenActivity.h1(biddingBuyOutVideoAutoFullScreenActivity, view);
    }

    public static /* synthetic */ void a1(BiddingBuyOutVideoAutoFullScreenActivity biddingBuyOutVideoAutoFullScreenActivity, View view) {
        BiddingBuyOutVideoAutoFullScreenActivity.f1(biddingBuyOutVideoAutoFullScreenActivity, view);
    }

    public static /* synthetic */ Unit b1(BiddingBuyOutVideoAutoFullScreenActivity biddingBuyOutVideoAutoFullScreenActivity) {
        return BiddingBuyOutVideoAutoFullScreenActivity.j1(biddingBuyOutVideoAutoFullScreenActivity);
    }

    public static /* synthetic */ Unit c1(BiddingBuyOutVideoAutoFullScreenActivity biddingBuyOutVideoAutoFullScreenActivity) {
        return BiddingBuyOutVideoAutoFullScreenActivity.k1(biddingBuyOutVideoAutoFullScreenActivity);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final void d1() {
        Throwable throwable3;
        Object object;
        block32: {
            boolean bl;
            Object object2;
            Object object3;
            block29: {
                Object object4;
                block31: {
                    block30: {
                        block33: {
                            Throwable throwable22;
                            block28: {
                                block25: {
                                    block27: {
                                        block26: {
                                            object3 = null;
                                            try {
                                                object = Result.Companion;
                                                object = this.s;
                                                if (object == null || (object = ((ji.h)object).o) == null) break block25;
                                                object2 = this.g0();
                                                if (object2 == null) break block26;
                                                object2 = ((AdPlans)object2).getAdvertiserAvatarPath();
                                                break block27;
                                            }
                                            catch (Throwable throwable22) {
                                                break block28;
                                            }
                                        }
                                        bl = false;
                                        object2 = null;
                                    }
                                    bl = TextUtils.isEmpty((CharSequence)object2);
                                    if (bl) {
                                        object2 = Glide.with(this);
                                        object4 = this.g0();
                                        object4 = object4 != null ? ((AdPlans)object4).getAdvertiserAvatar() : null;
                                        object2 = ((RequestManager)object2).load((String)object4);
                                        ((RequestBuilder)object2).into((ImageView)object);
                                    } else {
                                        object2 = Glide.with(this);
                                        object4 = this.g0();
                                        object4 = object4 != null ? ((AdPlans)object4).getAdvertiserAvatarPath() : null;
                                        object2 = ((RequestManager)object2).load((String)object4);
                                        ((RequestBuilder)object2).into((ImageView)object);
                                    }
                                }
                                if ((object = this.s) != null && (object = ((ji.h)object).s) != null) {
                                    object2 = this.f0();
                                    if (object2 != null) {
                                        object2 = ((AdMaterialList)object2).getTitle();
                                    } else {
                                        bl = false;
                                        object2 = null;
                                    }
                                    ((TextView)object).setText((CharSequence)object2);
                                }
                                if ((object = this.s) != null && (object = ((ji.h)object).r) != null) {
                                    object2 = this.f0();
                                    if (object2 != null) {
                                        object2 = ((AdMaterialList)object2).getDesc();
                                    } else {
                                        bl = false;
                                        object2 = null;
                                    }
                                    ((TextView)object).setText((CharSequence)object2);
                                }
                                if ((object = this.s) != null && (object = ((ji.h)object).p) != null) {
                                    object2 = this.f0();
                                    if (object2 != null) {
                                        object2 = ((AdMaterialList)object2).getButtonText();
                                    } else {
                                        bl = false;
                                        object2 = null;
                                    }
                                    ((TextView)object).setText((CharSequence)object2);
                                }
                                object = Unit.a;
                                Result.constructor-impl(object);
                                break block33;
                            }
                            object2 = Result.Companion;
                            object = ResultKt.a(throwable22);
                            Result.constructor-impl(object);
                        }
                        try {
                            object = this.s;
                            if (object == null || (object = ((ji.h)object).k) == null) break block29;
                            object2 = this.g0();
                            if (object2 == null) break block30;
                            object2 = ((AdPlans)object2).getAdvertiserAvatarPath();
                            break block31;
                        }
                        catch (Throwable throwable3) {
                            break block32;
                        }
                    }
                    bl = false;
                    object2 = null;
                }
                bl = TextUtils.isEmpty((CharSequence)object2);
                if (bl) {
                    object2 = Glide.with(this);
                    object4 = this.g0();
                    object4 = object4 != null ? ((AdPlans)object4).getAdvertiserAvatar() : null;
                    object2 = ((RequestManager)object2).load((String)object4);
                    ((RequestBuilder)object2).into((ImageView)object);
                } else {
                    object2 = Glide.with(this);
                    object4 = this.g0();
                    object4 = object4 != null ? ((AdPlans)object4).getAdvertiserAvatarPath() : null;
                    object2 = ((RequestManager)object2).load((String)object4);
                    ((RequestBuilder)object2).into((ImageView)object);
                }
            }
            if ((object = this.s) != null && (object = ((ji.h)object).n) != null) {
                object2 = this.f0();
                if (object2 != null) {
                    object2 = ((AdMaterialList)object2).getTitle();
                } else {
                    bl = false;
                    object2 = null;
                }
                ((TextView)object).setText((CharSequence)object2);
            }
            if ((object = this.s) != null && (object = ((ji.h)object).m) != null) {
                object2 = this.f0();
                if (object2 != null) {
                    object2 = ((AdMaterialList)object2).getDesc();
                } else {
                    bl = false;
                    object2 = null;
                }
                ((TextView)object).setText((CharSequence)object2);
            }
            if ((object = this.s) != null && (object = ((ji.h)object).l) != null) {
                object2 = this.f0();
                if (object2 != null) {
                    object3 = ((AdMaterialList)object2).getButtonText();
                }
                ((TextView)object).setText((CharSequence)object3);
            }
            object3 = Unit.a;
            Result.constructor-impl(object3);
            return;
        }
        object = Result.Companion;
        Object object5 = ResultKt.a(throwable3);
        Result.constructor-impl(object5);
    }

    private static final Unit e1(BiddingBuyOutVideoAutoFullScreenActivity biddingBuyOutVideoAutoFullScreenActivity, View view) {
        Intrinsics.h(view, "it");
        biddingBuyOutVideoAutoFullScreenActivity.W();
        return Unit.a;
    }

    private static final void f1(BiddingBuyOutVideoAutoFullScreenActivity biddingBuyOutVideoAutoFullScreenActivity, View view) {
        biddingBuyOutVideoAutoFullScreenActivity.V0();
    }

    private static final void g1(BiddingBuyOutVideoAutoFullScreenActivity biddingBuyOutVideoAutoFullScreenActivity, View view) {
        boolean bl = biddingBuyOutVideoAutoFullScreenActivity.r;
        if (!bl) {
            b$a.c(biddingBuyOutVideoAutoFullScreenActivity, 3, "showAdInformation() --> setOnClickListener() --> \u53ea\u6709\u5728\u6700\u540e10\u79d2\u7684\u65f6\u5019\u624d\u80fd\u70b9\u51fb", null, false, 4, null);
            return;
        }
        biddingBuyOutVideoAutoFullScreenActivity.i1();
    }

    private static final void h1(BiddingBuyOutVideoAutoFullScreenActivity biddingBuyOutVideoAutoFullScreenActivity, View view) {
        biddingBuyOutVideoAutoFullScreenActivity.d0();
    }

    private static final Unit j1(BiddingBuyOutVideoAutoFullScreenActivity biddingBuyOutVideoAutoFullScreenActivity) {
        biddingBuyOutVideoAutoFullScreenActivity.N0(false);
        return Unit.a;
    }

    private static final Unit k1(BiddingBuyOutVideoAutoFullScreenActivity biddingBuyOutVideoAutoFullScreenActivity) {
        biddingBuyOutVideoAutoFullScreenActivity.d0();
        return Unit.a;
    }

    private final void m1(int n8) {
        int n9 = 2;
        n8 = n8 == n9 ? 1 : 0;
        this.l1(n8 != 0);
    }

    public void H0(int n8) {
        Object object;
        int n9;
        Object object2;
        int n10 = 10;
        if (n8 <= n10) {
            n10 = 1;
            this.r = n10;
            object2 = this.s;
            if (object2 != null && (object2 = ((ji.h)object2).i) != null) {
                n9 = R$mipmap.ad_video_01;
                ((AppCompatImageView)object2).setImageResource(n9);
            }
        } else {
            object2 = this.s;
            if (object2 != null && (object2 = ((ji.h)object2).i) != null) {
                n9 = R$mipmap.ad_video_03;
                ((AppCompatImageView)object2).setImageResource(n9);
            }
        }
        if (n8 == (n10 = this.j0()) && (object2 = this.s) != null && (object2 = ((ji.h)object2).j) != null) {
            n9 = 0;
            object = null;
            ((View)object2).setVisibility(0);
        }
        object2 = new StringBuilder();
        ((StringBuilder)object2).append(n8);
        ((StringBuilder)object2).append("s ");
        object2 = ((StringBuilder)object2).toString();
        object = this.s;
        if (object != null && (object = ((ji.h)object).q) != null) {
            ((TextView)object).setText((CharSequence)object2);
        }
        if (n8 == 0) {
            Object object3 = this.s;
            if (object3 != null && (object3 = ((ji.h)object3).j) != null) {
                n10 = 8;
                ((View)object3).setVisibility(n10);
            }
            this.Z();
        }
    }

    public void M0() {
        this.setRequestedOrientation(-1);
    }

    public void O0() {
        View.OnClickListener onClickListener;
        this.d1();
        int n8 = R$id.clAdEndLayout;
        Object object = (ConstraintLayout)this.findViewById(n8);
        if (object != null) {
            g g9;
            h h9 = new h(this);
            int n9 = 1;
            long l8 = 0L;
            onClickListener = g9;
            g9 = new g(l8, h9, n9, null);
            ((View)object).setOnClickListener(g9);
        }
        if ((object = this.s) != null && (object = ((ji.h)object).j) != null) {
            onClickListener = new i(this);
            ((View)object).setOnClickListener(onClickListener);
        }
        if ((object = this.s) != null && (object = ((ji.h)object).i) != null) {
            onClickListener = new j(this);
            ((View)object).setOnClickListener(onClickListener);
        }
        if ((object = this.s) != null && (object = ((ji.h)object).h) != null) {
            onClickListener = new k(this);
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

    public View e0() {
        int n8 = R$id.adIcon;
        return this.findViewById(n8);
    }

    public String getLogTag() {
        return "ad_v";
    }

    public int h0() {
        return 3;
    }

    public void i1() {
        boolean bl = this.r;
        if (!bl) {
            BiddingBuyOutVideoAutoFullScreenActivity biddingBuyOutVideoAutoFullScreenActivity = this;
            b$a.c(this, 3, "showCloseAdDialog() --> \u53ea\u6709\u5728\u6700\u540e10\u79d2\u7684\u65f6\u5019\u624d\u80fd\u5c55\u793a", null, false, 4, null);
            return;
        }
        this.N0(true);
        BiddingCloseAdDialog biddingCloseAdDialog = new BiddingCloseAdDialog();
        l l8 = new l(this);
        m m8 = new m(this);
        biddingCloseAdDialog.b0(l8, m8).c0(this, "CloseAdDialog");
    }

    public final void l1(boolean bl) {
        float f9;
        int n8;
        Object object = this.s;
        if (object != null && (object = ((ji.h)object).t) != null) {
            object = ((View)object).getLayoutParams();
            String string2 = "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams";
            Intrinsics.f(object, string2);
            object = (ConstraintLayout$b)object;
            if (bl) {
                n8 = 0x41400000;
                f9 = 12.0f;
            } else {
                n8 = 1110441984;
                f9 = 44.0f;
            }
            ((ViewGroup.MarginLayoutParams)object).topMargin = n8 = a0.a(f9);
        }
        if ((object = this.s) != null && (object = ((ji.h)object).d) != null) {
            object = ((View)object).getLayoutParams();
            if (bl) {
                n8 = 1135869952;
                f9 = 360.0f;
            } else {
                n8 = 1135083520;
                f9 = 336.0f;
            }
            ((ViewGroup.LayoutParams)object).width = n8 = a0.a(f9);
        }
        object = this.s;
        n8 = 2;
        f9 = 2.8E-45f;
        if (object != null && (object = ((ji.h)object).n) != null) {
            int n9 = bl ? 1 : n8;
            ((TextView)object).setMaxLines(n9);
        }
        if ((object = this.s) != null && (object = ((ji.h)object).m) != null) {
            if (!bl) {
                n8 = 3;
                f9 = 4.2E-45f;
            }
            ((TextView)object).setMaxLines(n8);
        }
    }

    public FrameLayout o0() {
        Object object = this.s;
        object = object != null ? ((ji.h)object).f : null;
        return object;
    }

    public void onConfigurationChanged(Configuration object) {
        Intrinsics.h(object, "newConfig");
        super.onConfigurationChanged((Configuration)object);
        int n8 = object.orientation;
        this.m1(n8);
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

    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        int n8 = this.getResources().getConfiguration().orientation;
        this.m1(n8);
    }

    public View p0() {
        Object object = this.s;
        object = object != null ? ((ji.h)object).u : null;
        return object;
    }

    public View q0() {
        Object object = this.s;
        object = object != null ? ((ji.h)object).v : null;
        return object;
    }

    public View u0() {
        Object object = ji.h.c(this.getLayoutInflater());
        this.s = object;
        object = object != null ? ((ji.h)object).b() : null;
        return object;
    }

    public FrameLayout w0() {
        Object object = this.s;
        object = object != null ? ((ji.h)object).g : null;
        return object;
    }

    public void z0() {
        Object object = this.s;
        if (object != null && (object = ((ji.h)object).c) != null) {
            ((View)object).setVisibility(0);
        }
    }
}

