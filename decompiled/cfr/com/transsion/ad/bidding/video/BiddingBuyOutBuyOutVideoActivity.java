/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.bidding.video;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.RequestManager;
import com.gyf.immersionbar.ImmersionBar;
import com.transsion.ad.R$id;
import com.transsion.ad.R$mipmap;
import com.transsion.ad.bidding.base.AbsBiddingActivity;
import com.transsion.ad.bidding.video.BiddingCloseAdDialog;
import com.transsion.ad.bidding.video.a;
import com.transsion.ad.bidding.video.b;
import com.transsion.ad.bidding.video.c;
import com.transsion.ad.bidding.video.d;
import com.transsion.ad.bidding.video.e;
import com.transsion.ad.bidding.video.f;
import com.transsion.ad.bidding.video.g;
import com.transsion.ad.monopoly.model.AdMaterialList;
import com.transsion.ad.monopoly.model.AdPlans;
import ji.h;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import oi.b$a;

public final class BiddingBuyOutBuyOutVideoActivity
extends AbsBiddingActivity {
    private boolean r;
    private h s;

    public static /* synthetic */ Unit X0(BiddingBuyOutBuyOutVideoActivity biddingBuyOutBuyOutVideoActivity) {
        return BiddingBuyOutBuyOutVideoActivity.l1(biddingBuyOutBuyOutVideoActivity);
    }

    public static /* synthetic */ Unit Y0(BiddingBuyOutBuyOutVideoActivity biddingBuyOutBuyOutVideoActivity, View view) {
        return BiddingBuyOutBuyOutVideoActivity.g1(biddingBuyOutBuyOutVideoActivity, view);
    }

    public static /* synthetic */ void Z0(BiddingBuyOutBuyOutVideoActivity biddingBuyOutBuyOutVideoActivity, View view) {
        BiddingBuyOutBuyOutVideoActivity.j1(biddingBuyOutBuyOutVideoActivity, view);
    }

    public static /* synthetic */ Unit a1(BiddingBuyOutBuyOutVideoActivity biddingBuyOutBuyOutVideoActivity) {
        return BiddingBuyOutBuyOutVideoActivity.m1(biddingBuyOutBuyOutVideoActivity);
    }

    public static /* synthetic */ void b1(BiddingBuyOutBuyOutVideoActivity biddingBuyOutBuyOutVideoActivity, View view) {
        BiddingBuyOutBuyOutVideoActivity.i1(biddingBuyOutBuyOutVideoActivity, view);
    }

    public static /* synthetic */ void c1(ConstraintLayout constraintLayout, BiddingBuyOutBuyOutVideoActivity biddingBuyOutBuyOutVideoActivity) {
        BiddingBuyOutBuyOutVideoActivity.e1(constraintLayout, biddingBuyOutBuyOutVideoActivity);
    }

    public static /* synthetic */ void d1(BiddingBuyOutBuyOutVideoActivity biddingBuyOutBuyOutVideoActivity, View view) {
        BiddingBuyOutBuyOutVideoActivity.h1(biddingBuyOutBuyOutVideoActivity, view);
    }

    private static final void e1(ConstraintLayout constraintLayout, BiddingBuyOutBuyOutVideoActivity biddingBuyOutBuyOutVideoActivity) {
        int n8 = constraintLayout.getPaddingLeft();
        int n9 = ImmersionBar.getStatusBarHeight(biddingBuyOutBuyOutVideoActivity);
        int n10 = constraintLayout.getPaddingRight();
        int n11 = constraintLayout.getPaddingBottom();
        constraintLayout.setPadding(n8, n9, n10, n11);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final void f1() {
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
                                                if (object == null || (object = ((h)object).o) == null) break block25;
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
                                if ((object = this.s) != null && (object = ((h)object).s) != null) {
                                    object2 = this.f0();
                                    if (object2 != null) {
                                        object2 = ((AdMaterialList)object2).getTitle();
                                    } else {
                                        bl = false;
                                        object2 = null;
                                    }
                                    ((TextView)object).setText((CharSequence)object2);
                                }
                                if ((object = this.s) != null && (object = ((h)object).r) != null) {
                                    object2 = this.f0();
                                    if (object2 != null) {
                                        object2 = ((AdMaterialList)object2).getDesc();
                                    } else {
                                        bl = false;
                                        object2 = null;
                                    }
                                    ((TextView)object).setText((CharSequence)object2);
                                }
                                if ((object = this.s) != null && (object = ((h)object).p) != null) {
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
                            if (object == null || (object = ((h)object).k) == null) break block29;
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
            if ((object = this.s) != null && (object = ((h)object).n) != null) {
                object2 = this.f0();
                if (object2 != null) {
                    object2 = ((AdMaterialList)object2).getTitle();
                } else {
                    bl = false;
                    object2 = null;
                }
                ((TextView)object).setText((CharSequence)object2);
            }
            if ((object = this.s) != null && (object = ((h)object).m) != null) {
                object2 = this.f0();
                if (object2 != null) {
                    object2 = ((AdMaterialList)object2).getDesc();
                } else {
                    bl = false;
                    object2 = null;
                }
                ((TextView)object).setText((CharSequence)object2);
            }
            if ((object = this.s) != null && (object = ((h)object).l) != null) {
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

    private static final Unit g1(BiddingBuyOutBuyOutVideoActivity biddingBuyOutBuyOutVideoActivity, View view) {
        Intrinsics.h(view, "it");
        biddingBuyOutBuyOutVideoActivity.W();
        return Unit.a;
    }

    private static final void h1(BiddingBuyOutBuyOutVideoActivity biddingBuyOutBuyOutVideoActivity, View view) {
        boolean bl = biddingBuyOutBuyOutVideoActivity.r;
        if (!bl) {
            b$a.c(biddingBuyOutBuyOutVideoActivity, 3, "showAdInformation() --> setOnClickListener() --> \u53ea\u6709\u5728\u6700\u540e10\u79d2\u7684\u65f6\u5019\u624d\u80fd\u70b9\u51fb", null, false, 4, null);
            return;
        }
        biddingBuyOutBuyOutVideoActivity.k1();
    }

    private static final void i1(BiddingBuyOutBuyOutVideoActivity biddingBuyOutBuyOutVideoActivity, View view) {
        biddingBuyOutBuyOutVideoActivity.d0();
    }

    private static final void j1(BiddingBuyOutBuyOutVideoActivity biddingBuyOutBuyOutVideoActivity, View view) {
        biddingBuyOutBuyOutVideoActivity.V0();
    }

    private static final Unit l1(BiddingBuyOutBuyOutVideoActivity biddingBuyOutBuyOutVideoActivity) {
        biddingBuyOutBuyOutVideoActivity.d0();
        return Unit.a;
    }

    private static final Unit m1(BiddingBuyOutBuyOutVideoActivity biddingBuyOutBuyOutVideoActivity) {
        biddingBuyOutBuyOutVideoActivity.N0(false);
        return Unit.a;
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
            if (object2 != null && (object2 = ((h)object2).i) != null) {
                n9 = R$mipmap.ad_video_01;
                ((AppCompatImageView)object2).setImageResource(n9);
            }
        } else {
            object2 = this.s;
            if (object2 != null && (object2 = ((h)object2).i) != null) {
                n9 = R$mipmap.ad_video_03;
                ((AppCompatImageView)object2).setImageResource(n9);
            }
        }
        if (n8 == (n10 = this.j0()) && (object2 = this.s) != null && (object2 = ((h)object2).j) != null) {
            n9 = 0;
            object = null;
            ((View)object2).setVisibility(0);
        }
        object2 = new StringBuilder();
        ((StringBuilder)object2).append(n8);
        ((StringBuilder)object2).append("s");
        object2 = ((StringBuilder)object2).toString();
        object = this.s;
        if (object != null && (object = ((h)object).q) != null) {
            ((TextView)object).setText((CharSequence)object2);
        }
        if (n8 == 0) {
            Object object3 = this.s;
            if (object3 != null && (object3 = ((h)object3).j) != null) {
                n10 = 8;
                ((View)object3).setVisibility(n10);
            }
            this.Z();
        }
    }

    public void O0() {
        View.OnClickListener onClickListener;
        this.f1();
        int n8 = R$id.clAdEndLayout;
        Object object = (ConstraintLayout)this.findViewById(n8);
        if (object != null) {
            ti.g g9;
            a a9 = new a(this);
            int n9 = 1;
            long l8 = 0L;
            onClickListener = g9;
            g9 = new ti.g(l8, a9, n9, null);
            ((View)object).setOnClickListener(g9);
        }
        if ((object = this.s) != null && (object = ((h)object).i) != null) {
            onClickListener = new b(this);
            ((View)object).setOnClickListener(onClickListener);
        }
        if ((object = this.s) != null && (object = ((h)object).h) != null) {
            onClickListener = new c(this);
            ((View)object).setOnClickListener(onClickListener);
        }
        if ((object = this.s) != null && (object = ((h)object).u) != null) {
            onClickListener = new d(this);
            ((View)object).setOnClickListener(onClickListener);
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

    public void k1() {
        boolean bl = this.r;
        if (!bl) {
            BiddingBuyOutBuyOutVideoActivity biddingBuyOutBuyOutVideoActivity = this;
            b$a.c(this, 3, "showCloseAdDialog() --> \u53ea\u6709\u5728\u6700\u540e10\u79d2\u7684\u65f6\u5019\u624d\u80fd\u5c55\u793a", null, false, 4, null);
            return;
        }
        this.N0(true);
        BiddingCloseAdDialog biddingCloseAdDialog = new BiddingCloseAdDialog();
        f f9 = new f(this);
        g g9 = new g(this);
        biddingCloseAdDialog.b0(f9, g9).c0(this, "CloseAdDialog");
    }

    public FrameLayout o0() {
        Object object = this.s;
        object = object != null ? ((h)object).f : null;
        return object;
    }

    protected void onCreate(Bundle object) {
        super.onCreate((Bundle)object);
        object = this.s;
        if (object != null && (object = ((h)object).e) != null) {
            e e9 = new e((ConstraintLayout)object, this);
            ((View)object).post(e9);
        }
    }

    public View p0() {
        Object object = this.s;
        object = object != null ? ((h)object).u : null;
        return object;
    }

    public View q0() {
        Object object = this.s;
        object = object != null ? ((h)object).v : null;
        return object;
    }

    public View u0() {
        Object object = h.c(this.getLayoutInflater());
        this.s = object;
        object = object != null ? ((h)object).b() : null;
        return object;
    }

    public FrameLayout w0() {
        Object object = this.s;
        object = object != null ? ((h)object).g : null;
        return object;
    }

    public void z0() {
        Object object = this.s;
        if (object != null && (object = ((h)object).c) != null) {
            ((View)object).setVisibility(0);
        }
    }
}

