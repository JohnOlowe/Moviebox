/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.TouchDelegate;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.activity.ComponentActivity;
import androidx.activity.OnBackPressedDispatcher;
import androidx.activity.result.ActivityResult;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout$b;
import androidx.core.text.t;
import androidx.core.text.u;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.v;
import com.gyf.immersionbar.ImmersionBar;
import com.therouter.TheRouter;
import com.transsion.baselib.report.g;
import com.transsion.baseui.activity.BaseNewActivity;
import com.transsion.baseui.activity.k;
import com.transsion.baseui.dialog.BaseMemberLoadingDialog;
import com.transsion.baseui.fragment.PageStatusFragment;
import com.transsion.member.MemberActivity;
import com.transsion.member.MemberPremiumFragment$a;
import com.transsion.member.MemberPremiumFragment$b;
import com.transsion.member.MemberPremiumFragment$handlePurchaseSucceed$1;
import com.transsion.member.ObserveLoginAction;
import com.transsion.member.R$mipmap;
import com.transsion.member.R$string;
import com.transsion.member.d0;
import com.transsion.member.e0;
import com.transsion.member.f0;
import com.transsion.member.g0;
import com.transsion.member.h0;
import com.transsion.member.i0;
import com.transsion.member.j0;
import com.transsion.member.k0;
import com.transsion.member.l0;
import com.transsion.member.premium.PremiumContentController;
import com.transsion.member.premium.PremiumContentController$a;
import com.transsion.member.view.PremiumContentView;
import com.transsion.memberapi.IMemberApi;
import com.transsion.memberapi.IMemberApi$a;
import com.transsion.memberapi.MemberDetail;
import com.transsion.memberapi.MemberInfo;
import com.transsion.memberapi.MemberSource;
import com.transsion.memberapi.MembershipDetailType;
import com.transsion.memberapi.MembershipDetailType$a;
import com.transsion.memberapi.PointInfo;
import com.transsion.rewardscenterapi.IRewardsCenterApi;
import com.transsion.rewardscenterapi.Lottery;
import com.transsion.rewardscenterapi.RewardsCenterData;
import com.transsnet.loginapi.ILoginApi;
import com.transsnet.loginapi.bean.UserInfo;
import dz.a;
import ej.f;
import ej.f$a;
import ej.f$b;
import f.j;
import hj.b;
import java.io.Serializable;
import jg.c;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.i;
import lg.a$a;
import wm.o;

public final class MemberPremiumFragment
extends PageStatusFragment
implements View.OnClickListener,
a,
g {
    public static final MemberPremiumFragment$a q;
    public static final int r;
    private String a;
    private String b;
    private String c;
    private String d;
    private String e;
    private UserInfo f;
    private MemberDetail g;
    private final Lazy h;
    private androidx.activity.result.b i;
    private final Lazy j;
    private PremiumContentController k;
    private boolean l;
    private String m;
    private boolean n;
    private boolean o;
    private boolean p;

    static {
        MemberPremiumFragment$a memberPremiumFragment$a;
        q = memberPremiumFragment$a = new MemberPremiumFragment$a(null);
        r = 8;
    }

    public MemberPremiumFragment() {
        Object object = "";
        this.b = object;
        this.c = object;
        this.e = object;
        object = new g0();
        this.h = object = LazyKt.b((Function0)object);
        object = new h0();
        this.j = object = LazyKt.b((Function0)object);
        this.l = true;
    }

    private static final void A0(ActivityResult activityResult) {
        String string2 = "it";
        Intrinsics.h(activityResult, string2);
        int n8 = activityResult.getResultCode();
        int n9 = -1;
        if (n8 == n9) {
            a$a a$a = lg.a.a;
            int n10 = 4;
            String string3 = "loginStatus";
            String string4 = "\u767b\u5f55\u6210\u529f";
            a$a.f(a$a, string3, string4, false, n10, null);
        } else {
            a$a a$a = lg.a.a;
            int n11 = 4;
            String string5 = "loginStatus";
            String string6 = "\u767b\u5f55\u5931\u8d25\u6216\u8005\u53d6\u6d88";
            a$a.f(a$a, string5, string6, false, n11, null);
        }
    }

    private static final void B0(o object, MemberPremiumFragment memberPremiumFragment, View view, int n8, int n9, int n10, int n11) {
        n8 = 28;
        int n12 = Color.rgb(18, 20, n8);
        float f9 = (float)n9 / 100.0f;
        n9 = 0;
        float f10 = 1.0f;
        f9 = RangesKt.l(f9, 0.0f, f10);
        object = ((o)object).j;
        n12 = memberPremiumFragment.s0(n12, f9);
        ((View)object).setBackgroundColor(n12);
        object = (o)memberPremiumFragment.getMViewBinding();
        if (object != null && (object = ((o)object).i) != null) {
            ((PremiumContentView)object).checkVisible();
        }
    }

    private static final Unit C0(MemberPremiumFragment memberPremiumFragment, MemberDetail serializable) {
        Intrinsics.h(serializable, "it");
        memberPremiumFragment.g = serializable;
        b b9 = memberPremiumFragment.getLogViewConfig();
        if (b9 != null) {
            boolean bl = true;
            b9.k(bl);
        }
        memberPremiumFragment.I0((MemberDetail)serializable);
        serializable = serializable.getUserInfo();
        memberPremiumFragment.Q0((UserInfo)serializable);
        return Unit.a;
    }

    private static final Unit D0(MemberPremiumFragment memberPremiumFragment) {
        memberPremiumFragment.u0();
        return Unit.a;
    }

    private final boolean E0() {
        return this.p;
    }

    private static final BaseMemberLoadingDialog F0() {
        BaseMemberLoadingDialog baseMemberLoadingDialog = new BaseMemberLoadingDialog();
        return baseMemberLoadingDialog;
    }

    private final void G0() {
        PremiumContentController premiumContentController = this.k;
        if (premiumContentController != null) {
            premiumContentController.I();
        }
    }

    private final void H0() {
        boolean bl = this.n;
        if (!bl) {
            return;
        }
        this.y0();
        this.n = false;
    }

    private final void I0(MemberDetail object) {
        int n8;
        Object object2;
        int n9;
        int n10 = 1;
        Object object3 = lg.a.a;
        Object object4 = new StringBuilder();
        ((StringBuilder)object4).append("member detail is ");
        ((StringBuilder)object4).append(object);
        object4 = ((StringBuilder)object4).toString();
        int n11 = 2;
        MemberInfo memberInfo = null;
        a$a.g((a$a)object3, (String)object4, false, n11, null);
        if (object != null && (object3 = ((MemberDetail)object).getPointInfo()) != null) {
            n9 = ((PointInfo)object3).getPoint();
        } else {
            n9 = 0;
            object3 = null;
        }
        if (object != null) {
            object4 = MembershipDetailType.Companion;
            object2 = ((MemberDetail)object).getMemberInfo();
            object4 = ((MembershipDetailType$a)object4).a((MemberInfo)object2);
        } else {
            object4 = MembershipDetailType.GUEST;
        }
        object2 = MemberPremiumFragment$b.a;
        int n12 = ((Enum)object4).ordinal();
        n12 = object2[n12];
        int n13 = 8;
        if (n12 != n10 && n12 != n11 && n12 != (n8 = 3)) {
            int n14 = 4;
            if (n12 != n14 && n12 != (n14 = 5)) {
                object = new NoWhenBranchMatchedException();
                throw object;
            }
            object = this.getContext();
            if (object != null) {
                object = (o)this.getMViewBinding();
                if (object != null && (object = ((o)object).f) != null) {
                    ((View)object).setVisibility(0);
                }
                if ((object = (o)this.getMViewBinding()) != null && (object = ((o)object).c) != null) {
                    ((View)object).setVisibility(n13);
                }
                if ((object = (o)this.getMViewBinding()) != null && (object = ((o)object).l) != null) {
                    ((View)object).setVisibility(n13);
                }
            }
        } else {
            object4 = this.getContext();
            if (object4 != null) {
                if (object != null) {
                    memberInfo = ((MemberDetail)object).getMemberInfo();
                }
                if ((object = (o)this.getMViewBinding()) != null && (object = ((o)object).f) != null) {
                    ((View)object).setVisibility(n13);
                }
                if ((object = (o)this.getMViewBinding()) != null && (object = ((o)object).c) != null) {
                    ((View)object).setVisibility(n13);
                }
                if ((object = (o)this.getMViewBinding()) != null && (object = ((o)object).l) != null) {
                    ((View)object).setVisibility(n13);
                }
                if (memberInfo != null) {
                    int n15 = memberInfo.getVipLevel();
                    if (n15 != 0) {
                        if (n15 != n10) {
                            if (n15 == n11) {
                                object = (o)this.getMViewBinding();
                                if (object != null && (object = ((o)object).c) != null) {
                                    n12 = R$mipmap.icon_premium_svip;
                                    ((AppCompatImageView)object).setImageResource(n12);
                                }
                                if ((object = (o)this.getMViewBinding()) != null && (object = ((o)object).c) != null) {
                                    ((View)object).setVisibility(0);
                                }
                                if ((object = (o)this.getMViewBinding()) != null && (object = ((o)object).l) != null) {
                                    n12 = R$string.member_date_left;
                                    String string2 = memberInfo.getExpiryDate();
                                    Object object5 = new Object[n10];
                                    object5[0] = string2;
                                    object5 = this.getString(n12, object5);
                                    ((TextView)object).setText((CharSequence)object5);
                                }
                                if ((object = (o)this.getMViewBinding()) != null && (object = ((o)object).l) != null) {
                                    ((View)object).setVisibility(0);
                                }
                            }
                        } else {
                            object = (o)this.getMViewBinding();
                            if (object != null && (object = ((o)object).c) != null) {
                                n12 = R$mipmap.icon_premium_vip;
                                ((AppCompatImageView)object).setImageResource(n12);
                            }
                            if ((object = (o)this.getMViewBinding()) != null && (object = ((o)object).c) != null) {
                                ((View)object).setVisibility(0);
                            }
                            if ((object = (o)this.getMViewBinding()) != null && (object = ((o)object).l) != null) {
                                n12 = R$string.member_date_left;
                                String string3 = memberInfo.getExpiryDate();
                                Object object6 = new Object[n10];
                                object6[0] = string3;
                                object6 = this.getString(n12, object6);
                                ((TextView)object).setText((CharSequence)object6);
                            }
                            if ((object = (o)this.getMViewBinding()) != null && (object = ((o)object).l) != null) {
                                ((View)object).setVisibility(0);
                            }
                        }
                    } else {
                        object = (o)this.getMViewBinding();
                        if (object != null && (object = ((o)object).f) != null) {
                            ((View)object).setVisibility(0);
                        }
                    }
                }
            }
        }
        this.S0();
        this.N0(n9);
        this.H0();
    }

    private final void O0(boolean bl) {
        Object object = (o)this.getMViewBinding();
        if (object != null && (object = ((o)object).h) != null) {
            Object object2 = ((View)object).getParent();
            boolean bl2 = object2 instanceof View;
            object2 = bl2 ? (View)object2 : null;
            if (object2 == null) {
                return;
            }
            if (!bl) {
                ((View)object2).setTouchDelegate(null);
                return;
            }
            l0 l02 = new l0((AppCompatTextView)object, (View)object2);
            ((View)object).post(l02);
        }
    }

    private static final void P0(AppCompatTextView appCompatTextView, View view) {
        boolean bl = appCompatTextView.hasOnClickListeners();
        if (!bl) {
            view.setTouchDelegate(null);
            return;
        }
        Rect rect = new Rect();
        appCompatTextView.getHitRect(rect);
        int n8 = rect.height();
        int n9 = gk.b.a(48);
        n8 = Math.max(n8, n9);
        n9 = view.getHeight();
        int n10 = rect.centerY();
        int n11 = n8 / 2;
        n10 -= n11;
        n11 = RangesKt.f(n9 - n8, 0);
        rect.top = n10 = RangesKt.m(n10, 0, n11);
        rect.bottom = n8 = RangesKt.i(n10 + n8, n9);
        TouchDelegate touchDelegate = new TouchDelegate(rect, appCompatTextView);
        view.setTouchDelegate(touchDelegate);
    }

    private final void Q0(UserInfo userInfo) {
        MemberPremiumFragment memberPremiumFragment = this;
        if (userInfo == null) {
            return;
        }
        Object object = (o)this.getMViewBinding();
        if (object != null) {
            int n8 = userInfo.getUserType();
            int n9 = 4;
            Object object2 = "avatarBg";
            int n10 = 1;
            String string2 = "ivAvatarPremium";
            int n11 = 8;
            Object object3 = null;
            if (n8 == n10) {
                Object object4 = ((o)object).b;
                Intrinsics.g(object4, (String)object2);
                ((View)object4).setVisibility(0);
                object4 = ((o)object).d;
                Intrinsics.g(object4, string2);
                ((View)object4).setVisibility(0);
                object4 = ej.f.a;
                object2 = ((o)object).d.getContext();
                Intrinsics.g(object2, "getContext(...)");
                object4 = ((f$a)object4).m((Context)object2);
                object2 = userInfo.getAvatar();
                object4 = ((f$b)object4).g((String)object2);
                int n12 = com.tn.lib.widget.R$mipmap.profile_default_avatar;
                object4 = ((f$b)object4).i(n12);
                object2 = ((o)object).d;
                Intrinsics.g(object2, string2);
                ((f$b)object4).d((ImageView)object2);
                object4 = androidx.core.text.a.c();
                object2 = userInfo.getNickname();
                t t8 = u.a;
                object4 = ((androidx.core.text.a)object4).m((String)object2, t8);
                object2 = ((o)object).h;
                ((TextView)object2).setText((CharSequence)object4);
                ((o)object).h.setOnClickListener(null);
                this.O0(false);
                ((o)object).h.setCompoundDrawablesRelative(null, null, null, null);
                object4 = ((o)object).h.getLayoutParams();
                n12 = object4 instanceof ConstraintLayout$b;
                if (n12 != 0) {
                    object4 = (ConstraintLayout$b)object4;
                } else {
                    n8 = 0;
                    object4 = null;
                }
                if (object4 != null) {
                    n12 = gk.b.a(n11);
                    ((ViewGroup.MarginLayoutParams)object4).setMarginStart(n12);
                }
                ((o)object).h.requestLayout();
                object4 = ((o)object).l.getLayoutParams();
                n12 = object4 instanceof ConstraintLayout$b;
                if (n12 != 0) {
                    object3 = object4;
                    object3 = (ConstraintLayout$b)object4;
                }
                if (object3 != null) {
                    n8 = gk.b.a(n9);
                    ((ViewGroup.MarginLayoutParams)object3).setMarginStart(n8);
                }
                object = ((o)object).l;
                ((View)object).requestLayout();
            } else {
                int n13;
                int n14;
                Object object5 = ((o)object).b;
                Intrinsics.g(object5, (String)object2);
                ((View)object5).setVisibility(n11);
                object5 = ((o)object).d;
                Intrinsics.g(object5, string2);
                ((View)object5).setVisibility(n11);
                object5 = ((o)object).h;
                object2 = this.getContext();
                if (object2 != null) {
                    n14 = R$string.member_login;
                    object2 = ((Context)object2).getString(n14);
                } else {
                    n13 = 0;
                    object2 = null;
                }
                ((TextView)object5).setText((CharSequence)object2);
                object5 = ((o)object).h;
                object2 = this.getContext();
                if (object2 != null) {
                    n14 = com.tn.lib.widget.R$mipmap.ic_arrow_right_for_member;
                    object2 = ((Context)object2).getDrawable(n14);
                } else {
                    n13 = 0;
                    object2 = null;
                }
                ((AppCompatTextView)object5).setCompoundDrawablesRelativeWithIntrinsicBounds(null, null, (Drawable)object2, null);
                ((o)object).h.setCompoundDrawablePadding(0);
                AppCompatTextView appCompatTextView = ((o)object).h;
                Intrinsics.g(appCompatTextView, "ivName");
                k0 k02 = new k0(memberPremiumFragment);
                int n15 = 1;
                long l8 = 0L;
                jg.c.c(appCompatTextView, l8, k02, n15, null);
                memberPremiumFragment.O0(n10 != 0);
                object5 = ((o)object).h.getLayoutParams();
                n13 = object5 instanceof ConstraintLayout$b;
                if (n13 != 0) {
                    object5 = (ConstraintLayout$b)object5;
                } else {
                    n8 = 0;
                    object5 = null;
                }
                if (object5 != null) {
                    n13 = gk.b.a(n11);
                    ((ViewGroup.MarginLayoutParams)object5).setMarginStart(n13);
                }
                ((o)object).h.requestLayout();
                object5 = ((o)object).l.getLayoutParams();
                n13 = object5 instanceof ConstraintLayout$b;
                if (n13 != 0) {
                    object3 = object5;
                    object3 = (ConstraintLayout$b)object5;
                }
                if (object3 != null) {
                    n8 = gk.b.a(n9);
                    ((ViewGroup.MarginLayoutParams)object3).setMarginStart(n8);
                }
                object = ((o)object).l;
                ((View)object).requestLayout();
            }
        }
    }

    private static final Unit R0(MemberPremiumFragment object, View object2) {
        String string2 = "it";
        Intrinsics.h(object2, string2);
        object2 = ((MemberPremiumFragment)object).getMLoginApi();
        if (object2 != null) {
            object2.g((a)object);
        }
        if ((object2 = ((MemberPremiumFragment)object).getMLoginApi()) != null) {
            object = ((Fragment)object).requireContext();
            string2 = "requireContext(...)";
            Intrinsics.g(object, string2);
            object2.j((Context)object);
        }
        return Unit.a;
    }

    private final void S0() {
        Object object = new Object[]{};
        Class<IRewardsCenterApi> clazz = IRewardsCenterApi.class;
        object = (object = (IRewardsCenterApi)TheRouter.d(clazz, (Object[])object)) != null ? object.a() : null;
        if (object != null && (object = ((RewardsCenterData)object).getLottery()) != null) {
            ((Lottery)object).getActivityId();
        }
    }

    private final ILoginApi getMLoginApi() {
        return (ILoginApi)this.j.getValue();
    }

    public static /* synthetic */ void j0(o o8, MemberPremiumFragment memberPremiumFragment, View view, int n8, int n9, int n10, int n11) {
        MemberPremiumFragment.B0(o8, memberPremiumFragment, view, n8, n9, n10, n11);
    }

    public static /* synthetic */ ILoginApi k0() {
        return MemberPremiumFragment.mLoginApi_delegate$lambda$1();
    }

    public static /* synthetic */ Unit l0(MemberPremiumFragment memberPremiumFragment) {
        return MemberPremiumFragment.D0(memberPremiumFragment);
    }

    public static /* synthetic */ Unit m0(MemberPremiumFragment memberPremiumFragment, View view) {
        return MemberPremiumFragment.R0(memberPremiumFragment, view);
    }

    private static final ILoginApi mLoginApi_delegate$lambda$1() {
        Object[] objectArray = new Object[]{};
        return (ILoginApi)TheRouter.d(ILoginApi.class, objectArray);
    }

    public static /* synthetic */ void n0(AppCompatTextView appCompatTextView, View view) {
        MemberPremiumFragment.P0(appCompatTextView, view);
    }

    public static /* synthetic */ void o0(MemberPremiumFragment memberPremiumFragment, View view) {
        MemberPremiumFragment.z0(memberPremiumFragment, view);
    }

    public static /* synthetic */ void p0(ActivityResult activityResult) {
        MemberPremiumFragment.A0(activityResult);
    }

    public static /* synthetic */ Unit q0(MemberPremiumFragment memberPremiumFragment, MemberDetail memberDetail) {
        return MemberPremiumFragment.C0(memberPremiumFragment, memberDetail);
    }

    public static /* synthetic */ BaseMemberLoadingDialog r0() {
        return MemberPremiumFragment.F0();
    }

    private final int s0(int n8, float f9) {
        int n9 = Color.red(n8);
        int n10 = Color.green(n8);
        int n11 = Color.blue(n8);
        return Color.argb((int)((float)Color.alpha(n8) * f9), n9, n10, n11);
    }

    private final void t0() {
        ImmersionBar.with(this).statusBarDarkFont(false).init();
    }

    private final void v0() {
        FragmentActivity fragmentActivity = this.getActivity();
        boolean bl = fragmentActivity instanceof MemberActivity;
        fragmentActivity = bl ? (MemberActivity)fragmentActivity : null;
        if (fragmentActivity != null) {
            ((BaseNewActivity)fragmentActivity).w0();
        }
    }

    private final BaseMemberLoadingDialog w0() {
        return (BaseMemberLoadingDialog)this.h.getValue();
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private final void y0() {
        block6: {
            block10: {
                block11: {
                    block9: {
                        block7: {
                            block8: {
                                block5: {
                                    var1_1 = this.o;
                                    if (!var1_1) ** GOTO lbl12
                                    var2_2 = this.getContext();
                                    if (var2_2 != null) {
                                        var3_3 = R$string.member_successfully_renewed;
                                        var2_2 = var2_2.getString(var3_3);
                                    } else {
                                        while (true) {
                                            var1_1 = false;
                                            var2_2 = null;
                                            break block5;
                                            break;
                                        }
lbl12:
                                        // 1 sources

                                        if ((var2_2 = this.getContext()) == null) ** continue;
                                        var3_3 = R$string.member_successfully_upgraded_to_premium;
                                        var2_2 = var2_2.getString(var3_3);
                                    }
                                }
                                var4_4 /* !! */  = this.a;
                                var5_5 = MemberSource.SOURCE_LANDSCAPE_PLAY.getValue();
                                var6_6 = Intrinsics.c(var4_4 /* !! */ , var5_5);
                                if (var6_6 == 0) break block7;
                                var4_4 /* !! */  = this.getContext();
                                if (var4_4 /* !! */  == null) break block8;
                                var6_6 = R$string.member_back_to_watch;
                                var4_4 /* !! */  = var4_4 /* !! */ .getString(var6_6);
                                break block6;
                            }
lbl26:
                            // 5 sources

                            while (true) {
                                var3_3 = 0;
                                var4_4 /* !! */  = null;
                                break block6;
                                break;
                            }
                        }
                        var5_5 = MemberSource.SOURCE_HDDL.getValue();
                        var6_6 = (int)Intrinsics.c(var4_4 /* !! */ , var5_5);
                        if (var6_6 == 0) break block9;
                        var4_4 /* !! */  = this.getContext();
                        if (var4_4 /* !! */  == null) ** GOTO lbl26
                        var6_6 = R$string.member_back;
                        var4_4 /* !! */  = var4_4 /* !! */ .getString(var6_6);
                        break block6;
                    }
                    var5_5 = MemberSource.SOURCE_AD_DIALOG.getValue();
                    var6_6 = (int)Intrinsics.c(var4_4 /* !! */ , var5_5);
                    if (var6_6 != 0 || (var6_6 = (int)Intrinsics.c(var4_4 /* !! */ , var5_5 = MemberSource.SOURCE_DOWNLOAD_DIALOG.getValue())) != 0 || (var6_6 = (int)Intrinsics.c(var4_4 /* !! */ , var5_5 = MemberSource.SOURCE_OTHER_DOWNLOAD_DIALOG.getValue())) != 0 || (var3_3 = (int)Intrinsics.c(var4_4 /* !! */ , var5_5 = MemberSource.SOURCE_MULTI_DL.getValue())) != 0) break block10;
                    var4_4 /* !! */  = this.getActivity();
                    var3_3 = var4_4 /* !! */  instanceof MemberActivity;
                    if (var3_3 != 0) break block11;
                    var4_4 /* !! */  = this.getContext();
                    if (var4_4 /* !! */  == null) ** GOTO lbl26
                    var6_6 = R$string.member_explore_now;
                    var4_4 /* !! */  = var4_4 /* !! */ .getString(var6_6);
                    break block6;
                }
                var4_4 /* !! */  = this.getContext();
                if (var4_4 /* !! */  == null) ** GOTO lbl26
                var6_6 = R$string.member_back;
                var4_4 /* !! */  = var4_4 /* !! */ .getString(var6_6);
                break block6;
            }
            ** while ((var4_4 /* !! */  = this.getContext()) == null)
lbl59:
            // 1 sources

            var6_6 = R$string.member_back_to_download;
            var4_4 /* !! */  = var4_4 /* !! */ .getString(var6_6);
        }
        var5_5 = lg.a.a;
        var7_7 = this.a;
        var8_8 = new StringBuilder();
        var8_8.append("The source is ");
        var8_8.append(var7_7);
        var8_8.append(", title: ");
        var8_8.append((String)var2_2);
        var8_8.append(", buttonTitle: ");
        var8_8.append((String)var4_4 /* !! */ );
        var7_7 = var8_8.toString();
        var9_9 = 2;
        a$a.g((a$a)var5_5, var7_7, false, var9_9, null);
        var10_10 = v.a(this);
        var11_11 = new MemberPremiumFragment$handlePurchaseSucceed$1(this, (String)var2_2, (String)var4_4 /* !! */ , null);
        var12_12 = 3;
        kotlinx.coroutines.i.d(var10_10, null, null, var11_11, var12_12, null);
        var4_4 /* !! */  = new Object[]{};
        var2_2 = (IMemberApi)TheRouter.d(IMemberApi.class, var4_4 /* !! */ );
        if (var2_2 != null) {
            var3_3 = 1;
            IMemberApi$a.a((IMemberApi)var2_2, null, var3_3, null);
        }
        ObserveLoginAction.c.a().i();
    }

    private static final void z0(MemberPremiumFragment object, View view) {
        if ((object = ((Fragment)object).getActivity()) != null && (object = ((ComponentActivity)object).getOnBackPressedDispatcher()) != null) {
            ((OnBackPressedDispatcher)object).l();
        }
    }

    public final void J0(String string2) {
        this.b = string2;
    }

    public final void K0(String string2) {
        this.a = string2;
    }

    public final void L0(String string2) {
        this.d = string2;
    }

    public final void M0(String string2) {
        this.c = string2;
    }

    public final void N0(int n8) {
        Serializable serializable = this.g;
        if (serializable != null && (serializable = ((MemberDetail)serializable).getPointInfo()) != null) {
            ((PointInfo)serializable).setPoint(n8);
        }
    }

    public String getPageStateLayoutTitle() {
        return "";
    }

    public void initListener() {
        Object object = (o)this.getMViewBinding();
        if (object != null && (object = ((o)object).e) != null) {
            d0 d02 = new d0(this);
            ((View)object).setOnClickListener(d02);
        }
    }

    public void initViewData() {
        Object object;
        this.v0();
        boolean bl = this.E0();
        if (bl && (object = this.getMLoginApi()) != null) {
            object.g(this);
        }
        object = new j();
        Object object2 = new i0();
        this.i = object = this.registerForActivityResult((f.a)object, (androidx.activity.result.a)object2);
        object = (o)this.getMViewBinding();
        if (object != null) {
            j0 j02;
            object2 = this.getActivity();
            boolean bl2 = object2 instanceof MemberActivity;
            if (bl2) {
                object2 = ((o)object).e;
                boolean bl3 = false;
                j02 = null;
                ((View)object2).setVisibility(0);
            } else {
                object2 = ((o)object).e;
                int n8 = 8;
                ((View)object2).setVisibility(n8);
            }
            this.t0();
            object2 = (o)this.getMViewBinding();
            if (object2 != null && (object2 = ((o)object2).k) != null) {
                j02 = new j0((o)object, this);
                ((View)object2).setOnScrollChangeListener(j02);
            }
        }
    }

    public void initViewModel() {
        Object object = (o)this.getMViewBinding();
        if (object != null && (object = ((o)object).i) != null) {
            Object object2;
            boolean bl = true;
            ((PremiumContentView)object).setActivity(bl);
            Object object3 = this.b;
            Object object4 = "";
            if (object3 == null) {
                object3 = object4;
            }
            if ((object2 = this.c) != null) {
                object4 = object2;
            }
            object2 = this.d;
            ((PremiumContentView)object).setTrackerInfo((String)object3, "memberdetail", (String)object4, (String)object2);
            object4 = this.getViewLifecycleOwner();
            Intrinsics.g(object4, "getViewLifecycleOwner(...)");
            e0 e02 = new e0(this);
            f0 f02 = new f0(this);
            int n8 = 2;
            object2 = new PremiumContentController$a(e02, null, f02, n8, null);
            object3 = new PremiumContentController(this, (androidx.lifecycle.u)object4, (PremiumContentView)object, (PremiumContentController$a)object2);
            object = this.requireActivity();
            object4 = "requireActivity(...)";
            Intrinsics.g(object, (String)object4);
            ((PremiumContentController)object3).t((Activity)object);
            this.k = object3;
            object = this.f;
            this.Q0((UserInfo)object);
        }
    }

    public boolean isShowPageStateLayoutTitle() {
        return false;
    }

    public void logResume() {
        super.logResume();
    }

    public b newLogViewConfig() {
        b b9 = new b("memberdetail", false, 2, null);
        return b9;
    }

    public void onClick(View view) {
    }

    /*
     * Unable to fully structure code
     */
    public void onCreate(Bundle var1_1) {
        super.onCreate((Bundle)var1_1);
        var1_1 = this.getMLoginApi();
        var2_2 = null;
        if (var1_1 != null) {
            var1_1 = var1_1.i();
        } else {
            var3_3 = 0;
            var1_1 = null;
        }
        this.f = var1_1;
        if (var1_1 != null) {
            var1_1 = var1_1.getUserId();
        } else {
            var3_3 = 0;
            var1_1 = null;
        }
        this.m = var1_1;
        var1_1 = this.f;
        if (var1_1 != null) {
            var1_1 = var1_1.getUserId();
        } else {
            var3_3 = 0;
            var1_1 = null;
        }
        if (var1_1 == null || (var3_3 = var1_1.length()) == 0) ** GOTO lbl-1000
        var1_1 = this.f;
        if (var1_1 != null) {
            var1_1 = var1_1.getUserId();
        } else {
            var3_3 = 0;
            var1_1 = null;
        }
        var4_4 = this.getMLoginApi();
        if (var4_4 != null && (var4_4 = var4_4.i()) != null) {
            var2_2 = var4_4.getUserId();
        }
        if ((var3_3 = (int)Intrinsics.c(var1_1, var2_2)) == 0) {
            var3_3 = 0;
            var1_1 = null;
        } else lbl-1000:
        // 2 sources

        {
            var3_3 = 1;
        }
        this.p = var3_3;
        var1_1 = this.getLogViewConfig();
        if (var1_1 != null && (var1_1 = var1_1.g()) != null) {
            var2_2 = "scene_id";
            var4_4 = this.b;
            var1_1 = (String)var1_1.put(var2_2, var4_4);
        }
        var1_1 = this.a;
        var2_2 = "source";
        if (var1_1 != null) {
            var1_1 = this.getLogViewConfig();
            if (var1_1 != null && (var1_1 = var1_1.g()) != null) {
                var4_4 = this.a;
                var1_1 = (String)var1_1.put(var2_2, var4_4);
            }
        } else {
            var1_1 = this.getActivity();
            var3_3 = var1_1 instanceof MemberActivity;
            if (var3_3 != 0) {
                var1_1 = this.getLogViewConfig();
                if (var1_1 != null && (var1_1 = var1_1.g()) != null) {
                    var4_4 = "OTHER";
                    var1_1 = (String)var1_1.put(var2_2, var4_4);
                }
            } else {
                var1_1 = this.getLogViewConfig();
                if (var1_1 != null && (var1_1 = var1_1.g()) != null) {
                    var4_4 = "TAB";
                    var1_1 = (String)var1_1.put(var2_2, var4_4);
                }
            }
        }
    }

    public void onDestroy() {
        super.onDestroy();
        ILoginApi iLoginApi = this.getMLoginApi();
        if (iLoginApi != null) {
            iLoginApi.p(this);
        }
    }

    public void onHiddenChanged(boolean bl) {
        super.onHiddenChanged(bl);
        boolean bl2 = this.isResumed();
        if (bl2) {
            if (bl) {
                this.logPause();
            } else {
                this.G0();
                this.logResume();
            }
        }
        com.transsion.baseui.activity.k.h(null, this, bl, null, 9, null);
    }

    public void onLogin(UserInfo userInfo) {
        Intrinsics.h(userInfo, "user");
        dz.a$a.a(this, userInfo);
        this.G0();
    }

    public void onLogout() {
        dz.a$a.b(this);
        this.G0();
    }

    public void onPause() {
        super.onPause();
        com.transsion.baseui.activity.k.l(null, this, null, 5, null);
    }

    public void onResume() {
        super.onResume();
        this.G0();
        boolean bl = this.isVisible();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("visible=");
        stringBuilder.append(bl);
        String string2 = stringBuilder.toString();
        int n8 = 1;
        com.transsion.baseui.activity.k.p(null, this, string2, n8, null);
        bl = this.l;
        if (bl) {
            bl = false;
            string2 = null;
            this.l = false;
        }
    }

    public void onUpdateUserInfo(UserInfo userInfo) {
        String string2 = "user";
        Intrinsics.h(userInfo, string2);
        boolean bl = this.E0();
        if (bl) {
            this.Q0(userInfo);
        }
    }

    public void retryLoadData() {
        Object object = new Object[]{};
        Class<IMemberApi> clazz = IMemberApi.class;
        if ((object = (IMemberApi)TheRouter.d(clazz, object)) != null) {
            int n8 = 1;
            IMemberApi$a.a((IMemberApi)object, null, n8, null);
        }
    }

    public final void u0() {
        Object object = this.w0();
        boolean bl = ((Fragment)object).isAdded();
        if (bl) {
            object = this.w0();
            ((DialogFragment)object).dismissAllowingStateLoss();
        } else {
            object = lg.a.a;
            int n8 = 2;
            String string2 = "Dialog not is added";
            a$a.g((a$a)object, string2, false, n8, null);
        }
    }

    public o x0(LayoutInflater object) {
        Intrinsics.h(object, "inflater");
        object = wm.o.c((LayoutInflater)object);
        Intrinsics.g(object, "inflate(...)");
        return object;
    }
}

