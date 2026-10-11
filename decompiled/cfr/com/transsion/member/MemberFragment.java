/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.activity.ComponentActivity;
import androidx.activity.OnBackPressedDispatcher;
import androidx.activity.result.ActivityResult;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout$b;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.c0;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$l;
import androidx.recyclerview.widget.RecyclerView$m;
import com.blankj.utilcode.util.a0;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.gyf.immersionbar.ImmersionBar;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.tn.lib.view.layoutmanager.NpaGridLayoutManager;
import com.tn.lib.widget.R$color;
import com.tn.lib.widget.R$mipmap;
import com.tn.lib.widget.toast.core.h;
import com.transsion.baselib.report.g;
import com.transsion.baseui.activity.BaseNewActivity;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.baseui.dialog.BaseMemberLoadingDialog;
import com.transsion.baseui.fragment.PageStatusFragment;
import com.transsion.member.MemberActivity;
import com.transsion.member.MemberFragment$a;
import com.transsion.member.MemberFragment$b;
import com.transsion.member.MemberFragment$c;
import com.transsion.member.MemberFragment$d;
import com.transsion.member.MemberFragment$handlePurchaseSucceed$1;
import com.transsion.member.MemberFragment$special$$inlined$viewModels$default$1;
import com.transsion.member.MemberFragment$special$$inlined$viewModels$default$2;
import com.transsion.member.MemberFragment$special$$inlined$viewModels$default$3;
import com.transsion.member.MemberFragment$startPay$1$1;
import com.transsion.member.MemberViewModel;
import com.transsion.member.ObserveLoginAction;
import com.transsion.member.R$id;
import com.transsion.member.R$layout;
import com.transsion.member.R$string;
import com.transsion.member.adapter.a;
import com.transsion.member.adapter.i;
import com.transsion.member.adapter.k;
import com.transsion.member.adapter.l;
import com.transsion.member.bean.RedeemResult;
import com.transsion.member.dialog.MemberPromoCodeDialog;
import com.transsion.member.dialog.MemberPromoCodeDialog$a;
import com.transsion.member.j;
import com.transsion.member.m;
import com.transsion.member.n;
import com.transsion.member.o;
import com.transsion.member.p;
import com.transsion.member.q;
import com.transsion.member.r;
import com.transsion.member.s;
import com.transsion.member.t;
import com.transsion.member.u;
import com.transsion.member.v;
import com.transsion.member.w;
import com.transsion.member.x;
import com.transsion.member.y;
import com.transsion.memberapi.IMemberApi;
import com.transsion.memberapi.IMemberApi$a;
import com.transsion.memberapi.MemberAgreement;
import com.transsion.memberapi.MemberDetail;
import com.transsion.memberapi.MemberInfo;
import com.transsion.memberapi.MemberTaskItem;
import com.transsion.memberapi.MemberTaskItemCheckInInfo;
import com.transsion.memberapi.MemberTaskItemInvite;
import com.transsion.memberapi.MemberTaskRewardInfo;
import com.transsion.memberapi.MemberTaskSubmitCheckInRes;
import com.transsion.memberapi.MembershipDetailType;
import com.transsion.memberapi.MembershipDetailType$a;
import com.transsion.memberapi.PointInfo;
import com.transsion.memberapi.SkuCategory;
import com.transsion.memberapi.SkuData;
import com.transsion.memberapi.SkuItem;
import com.transsion.rewardscenterapi.IRewardsCenterApi;
import com.transsion.rewardscenterapi.Lottery;
import com.transsion.rewardscenterapi.RewardsCenterData;
import com.transsnet.loginapi.ILoginApi;
import com.transsnet.loginapi.bean.UserInfo;
import ej.f;
import ej.f$a;
import ej.f$b;
import hj.b;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import jg.c;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Result$Companion;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KClass;
import lg.a$a;
import uh.b$a;
import zm.d;

public final class MemberFragment
extends PageStatusFragment
implements View.OnClickListener,
dz.a,
g {
    public static final MemberFragment$a v;
    public static final int w;
    private String a;
    private String b;
    private String c;
    private String d;
    private String e;
    private UserInfo f;
    private MemberDetail g;
    private final Lazy h;
    private androidx.activity.result.b i;
    private l j;
    private k k;
    private i l;
    private final Lazy m;
    private final Lazy n;
    private boolean o;
    private SkuItem p;
    private int q;
    private String r;
    private boolean s;
    private boolean t;
    private boolean u;

    static {
        MemberFragment$a memberFragment$a;
        v = memberFragment$a = new MemberFragment$a(null);
        w = 8;
    }

    public MemberFragment() {
        Object object = "";
        this.b = object;
        this.c = object;
        this.e = object;
        object = new com.transsion.member.k();
        this.h = object = LazyKt.b((Function0)object);
        object = new com.transsion.member.l();
        this.m = object = LazyKt.b((Function0)object);
        object = new MemberFragment$special$$inlined$viewModels$default$1(this);
        KClass kClass = Reflection.b(MemberViewModel.class);
        MemberFragment$special$$inlined$viewModels$default$2 memberFragment$special$$inlined$viewModels$default$2 = new MemberFragment$special$$inlined$viewModels$default$2((Function0)object);
        MemberFragment$special$$inlined$viewModels$default$3 memberFragment$special$$inlined$viewModels$default$3 = new MemberFragment$special$$inlined$viewModels$default$3((Function0)object, this);
        this.n = object = FragmentViewModelLazyKt.a(this, kClass, memberFragment$special$$inlined$viewModels$default$2, memberFragment$special$$inlined$viewModels$default$3);
        this.o = true;
        this.q = -1;
    }

    public static final /* synthetic */ MemberDetail A0(MemberFragment memberFragment) {
        return memberFragment.g;
    }

    public static final /* synthetic */ SkuItem B0(MemberFragment memberFragment) {
        return memberFragment.p;
    }

    public static final /* synthetic */ void C0(MemberFragment memberFragment) {
        memberFragment.c1();
    }

    public static final /* synthetic */ void D0(MemberFragment memberFragment) {
        memberFragment.f1();
    }

    public static final /* synthetic */ void E0(MemberFragment memberFragment, String string2, Integer n8, String string3) {
        memberFragment.j1(string2, n8, string3);
    }

    public static final /* synthetic */ void F0(MemberFragment memberFragment, String string2) {
        memberFragment.k1(string2);
    }

    public static final /* synthetic */ void G0(MemberFragment memberFragment, boolean bl) {
        memberFragment.s = bl;
    }

    public static final /* synthetic */ void H0(MemberFragment memberFragment, String string2, boolean bl) {
        memberFragment.q1(string2, bl);
    }

    private final int I0(int n8, float f9) {
        int n9 = Color.red(n8);
        int n10 = Color.green(n8);
        int n11 = Color.blue(n8);
        return Color.argb((int)((float)Color.alpha(n8) * f9), n9, n10, n11);
    }

    private final void J0() {
        ImmersionBar.with(this).statusBarDarkFont(false).init();
    }

    private final void K0() {
        boolean bl;
        String string2;
        boolean bl2;
        Object object = this.getActivity();
        if (object != null && (object = ((Activity)object).getIntent()) != null && (bl2 = ((Intent)object).getBooleanExtra(string2 = "extra_member_scroll_bottom", false)) == (bl = true) && (object = this.getActivity()) != null && (object = ((Activity)object).getIntent()) != null) {
            ((Intent)object).removeExtra(string2);
        }
    }

    private final void M0() {
        boolean bl;
        Object object = (wm.n)this.getMViewBinding();
        if (object != null && (object = ((wm.n)object).n) != null) {
            jg.c.e((View)object);
        }
        if ((object = (bl = (object = this.getActivity()) instanceof MemberActivity) ? (MemberActivity)object : null) != null) {
            ((BaseNewActivity)object).w0();
        }
    }

    private final BaseMemberLoadingDialog N0() {
        return (BaseMemberLoadingDialog)this.h.getValue();
    }

    private final MemberViewModel O0() {
        return (MemberViewModel)this.n.getValue();
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private final void Q0() {
        block14: {
            block16: {
                block15: {
                    block13: {
                        var1_1 = this.t;
                        if (!var1_1) ** GOTO lbl12
                        var2_2 = this.getContext();
                        if (var2_2 != null) {
                            var3_3 = R$string.member_successfully_renewed;
                            var2_2 = var2_2.getString(var3_3);
                        } else {
                            while (true) {
                                var1_1 = false;
                                var2_2 = null;
                                break block13;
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
                    if (var4_4 /* !! */  == null) break block15;
                    var5_5 = var4_4 /* !! */ .hashCode();
                    switch (var5_5) {
                        default: {
                            break block15;
                        }
                        case 1758712121: {
                            var6_6 = "Multi_DL_DIALOG";
                            var3_3 = (int)var4_4 /* !! */ .equals(var6_6);
                            if (var3_3 != 0) break;
                            break block15;
                        }
                        case 1456277732: {
                            var6_6 = "AD_DIALOG";
                            var3_3 = (int)var4_4 /* !! */ .equals(var6_6);
                            if (var3_3 != 0) break;
                            break block15;
                        }
                        case 684919184: {
                            var6_6 = "OTHER_DOWNLOAD_DIALOG";
                            var3_3 = (int)var4_4 /* !! */ .equals(var6_6);
                            if (var3_3 != 0) break;
                            break block15;
                        }
                        case 2212484: {
                            var6_6 = "HDDL";
                            var3_3 = (int)var4_4 /* !! */ .equals(var6_6);
                            if (var3_3 == 0) break block15;
                            var4_4 /* !! */  = this.getContext();
                            if (var4_4 /* !! */  == null) ** GOTO lbl46
                            var5_5 = R$string.member_back;
                            var4_4 /* !! */  = var4_4 /* !! */ .getString(var5_5);
                            break block14;
lbl46:
                            // 5 sources

                            while (true) {
                                var3_3 = 0;
                                var4_4 /* !! */  = null;
                                break block14;
                                break;
                            }
                        }
                        case -420306344: {
                            var6_6 = "LANDSCAPE_PLAY";
                            var3_3 = (int)var4_4 /* !! */ .equals(var6_6);
                            if (var3_3 == 0) break block15;
                            var4_4 /* !! */  = this.getContext();
                            if (var4_4 /* !! */  == null) ** GOTO lbl46
                            var5_5 = R$string.member_back_to_watch;
                            var4_4 /* !! */  = var4_4 /* !! */ .getString(var5_5);
                            break block14;
                        }
                        case -440595233: {
                            var6_6 = "DOWNLOAD_DIALOG";
                            var3_3 = (int)var4_4 /* !! */ .equals(var6_6);
                            if (var3_3 == 0) break block15;
                        }
                    }
                    if ((var4_4 /* !! */  = this.getContext()) == null) ** GOTO lbl46
                    var5_5 = R$string.member_back_to_download;
                    var4_4 /* !! */  = var4_4 /* !! */ .getString(var5_5);
                    break block14;
                }
                if ((var3_3 = (var4_4 /* !! */  = this.getActivity()) instanceof MemberActivity) != 0) break block16;
                var4_4 /* !! */  = this.getContext();
                if (var4_4 /* !! */  == null) ** GOTO lbl46
                var5_5 = R$string.member_explore_now;
                var4_4 /* !! */  = var4_4 /* !! */ .getString(var5_5);
                break block14;
            }
            ** while ((var4_4 /* !! */  = this.getContext()) == null)
lbl76:
            // 1 sources

            var5_5 = R$string.member_back;
            var4_4 /* !! */  = var4_4 /* !! */ .getString(var5_5);
        }
        var6_6 = lg.a.a;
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
        a$a.g((a$a)var6_6, var7_7, false, var9_9, null);
        var10_10 = androidx.lifecycle.v.a(this);
        var11_11 = new MemberFragment$handlePurchaseSucceed$1(this, (String)var2_2, (String)var4_4 /* !! */ , null);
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

    private static final void R0(MemberFragment object, View view) {
        if ((object = ((Fragment)object).getActivity()) != null && (object = ((ComponentActivity)object).getOnBackPressedDispatcher()) != null) {
            ((OnBackPressedDispatcher)object).l();
        }
    }

    private static final Unit S0(MemberFragment object, View object2) {
        boolean bl;
        Intrinsics.h(object2, "it");
        boolean bl2 = false;
        object2 = null;
        Object object3 = new Object[]{};
        Object object4 = IMemberApi.class;
        object3 = (IMemberApi)TheRouter.d(object4, (Object[])object3);
        if (object3 != null) {
            bl = object3.f();
        }
        if (bl) {
            object2 = ((MemberFragment)object).p;
            if (object2 != null) {
                object3 = ((SkuItem)object2).getSkuId();
                object2 = ((SkuItem)object2).getCategory();
                object4 = SkuCategory.AUTO_RENEW.getValue();
                boolean bl3 = Intrinsics.c(object2, object4);
                super.q1((String)object3, bl3);
            }
        } else {
            object = TheRouter.c("/rewards/center");
            object2 = "source";
            object = ((Navigator)object).K((String)object2, "memberdetail");
            int n8 = 3;
            object3 = null;
            Navigator.x((Navigator)object, null, null, n8, null);
        }
        return Unit.a;
    }

    private static final Unit T0(MemberFragment memberFragment, View view) {
        Intrinsics.h(view, "it");
        memberFragment.c1();
        return Unit.a;
    }

    private static final void U0(ActivityResult activityResult) {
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

    private static final void V0(MemberFragment object, View object2) {
        object2 = MemberPromoCodeDialog.f;
        MemberFragment$c memberFragment$c = new MemberFragment$c((MemberFragment)object);
        object2 = ((MemberPromoCodeDialog$a)object2).a(memberFragment$c);
        object = ((Fragment)object).getChildFragmentManager();
        Intrinsics.g(object, "getChildFragmentManager(...)");
        ((BaseDialog)object2).show((FragmentManager)object, "MemberPromoCodeDialog");
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private static final Unit W0(MemberFragment var0, RedeemResult var1_1) {
        var2_2 = 0;
        var3_3 = null;
        var4_4 = 1;
        if (var1_1 != null) {
            block8: {
                var5_5 = var1_1.getVipDurationDays();
                if (var5_5 == var4_4) {
                    var1_1 = var0.getContext();
                    if (var1_1 != null) {
                        var6_6 = R$string.member_claimed_succeed_1_day;
                        var1_1 = var1_1.getString(var6_6);
lbl11:
                        // 2 sources

                        while (true) {
                            var7_7 = var1_1;
                            break block8;
                            break;
                        }
                    }
                    while (true) {
                        var7_7 = null;
                        break block8;
                        break;
                    }
                }
                if ((var8_8 = var0.getContext()) == null) ** continue;
                var9_9 = R$string.member_claimed_succeed_days;
                var1_1 = var5_5;
                var7_7 = new Object[var4_4];
                var7_7[0] = var1_1;
                var1_1 = var8_8.getString(var9_9, var7_7);
                ** continue;
            }
            if (var7_7 != null) {
                var8_8 = uh.b.a;
                var9_9 = R$layout.claim_succeed_layout;
                var5_5 = 1115947008;
                var10_10 = 66.0f;
                var11_11 = a0.a(var10_10);
                var12_12 = 8;
                var13_13 = 80;
                b$a.h((b$a)var8_8, var9_9, (CharSequence)var7_7, var13_13, 0, var11_11, var12_12, null);
            }
            var0.f1();
            var1_1 = new Object[]{};
            var3_3 = IMemberApi.class;
            var1_1 = (IMemberApi)TheRouter.d(var3_3, var1_1);
            if (var1_1 != null) {
                IMemberApi$a.a((IMemberApi)var1_1, null, var4_4, null);
            }
        } else {
            var1_1 = com.tn.lib.widget.toast.core.h.a;
            var2_2 = com.tn.lib.widget.R$string.failed_toast;
            var1_1.k(var2_2);
        }
        var0.L0();
        return Unit.a;
    }

    private static final Unit X0(MemberFragment object, d object2) {
        block6: {
            block8: {
                Object object3;
                block10: {
                    int n8;
                    Object object4;
                    boolean bl;
                    int n9;
                    int n10;
                    Object object5;
                    block9: {
                        Object object6;
                        block7: {
                            boolean bl2;
                            block5: {
                                ((MemberFragment)object).f1();
                                object5 = ((MemberFragment)object).j;
                                if (object5 == null || (object5 = ((BaseQuickAdapter)object5).getData()) == null) break block6;
                                object5 = ((Iterable)object5).iterator();
                                do {
                                    bl2 = object5.hasNext();
                                    bl = false;
                                    object4 = null;
                                    n9 = 2;
                                    if (!bl2) break block5;
                                    object6 = object3 = object5.next();
                                } while ((object6 = ((MemberTaskItem)object3).getTaskSubType()) == null || (n10 = ((Integer)object6).intValue()) != n9);
                                break block7;
                            }
                            bl2 = false;
                            object3 = null;
                        }
                        object3 = (MemberTaskItem)object3;
                        if (object3 == null) break block6;
                        int n11 = ((d)object2).a();
                        object6 = ((d)object2).d();
                        if ((object2 = ((d)object2).b()) == null) break block8;
                        String string2 = "0";
                        n8 = Intrinsics.c(object6, string2);
                        if (n8 != 0) break block9;
                        if (n11 < 0 || (object5 = ((MemberTaskItem)object3).getInviteList()) == null) break block10;
                        object5 = ((Iterable)object5).iterator();
                        while ((n8 = object5.hasNext()) != 0) {
                            String string3 = string2 = object5.next();
                            string3 = ((MemberTaskItemInvite)((Object)string2)).getRewardId();
                            boolean bl3 = Intrinsics.c(object6, string3);
                            if (!bl3) continue;
                            object4 = string2;
                            break;
                        }
                        if ((object4 = (MemberTaskItemInvite)object4) == null) break block10;
                        ((MemberTaskItemInvite)object4).setStatus(n9);
                        break block10;
                    }
                    object5 = ((MemberTaskItem)object3).getInviteList();
                    if (object5 != null) {
                        object5 = ((Iterable)object5).iterator();
                        while (bl = object5.hasNext()) {
                            object4 = (MemberTaskItemInvite)object5.next();
                            n10 = ((MemberTaskItemInvite)object4).getStatus();
                            if (n10 != (n8 = 1)) continue;
                            ((MemberTaskItemInvite)object4).setStatus(n9);
                        }
                    }
                }
                ((MemberTaskItem)object3).setRewardInfo((MemberTaskRewardInfo)object2);
            }
            if ((object = ((MemberFragment)object).j) != null) {
                ((RecyclerView$Adapter)object).notifyDataSetChanged();
            }
        }
        return Unit.a;
    }

    private static final Unit Y0(MemberFragment object, Pair object2) {
        super.f1();
        Object object3 = ((MemberFragment)object).j;
        if (object3 != null && (object3 = ((BaseQuickAdapter)object3).getData()) != null) {
            Object object4;
            block5: {
                boolean bl;
                object3 = ((Iterable)object3).iterator();
                while (bl = object3.hasNext()) {
                    int n8;
                    int n9;
                    Object object5 = object4 = object3.next();
                    object5 = ((MemberTaskItem)object4).getTaskSubType();
                    if (object5 == null || (n9 = ((Integer)object5).intValue()) != (n8 = 8)) continue;
                    break block5;
                }
                bl = false;
                object4 = null;
            }
            object4 = (MemberTaskItem)object4;
            if (object4 != null) {
                object3 = (Number)((Pair)object2).getFirst();
                int bl = ((Number)object3).intValue();
                if ((object2 = (MemberTaskSubmitCheckInRes)((Pair)object2).getSecond()) != null && (object2 = ((MemberTaskItem)object4).getCheckInList()) != null && (object2 = (MemberTaskItemCheckInInfo)object2.get(bl)) != null) {
                    boolean bl2 = true;
                    ((MemberTaskItemCheckInInfo)object2).setHasCheckIn(bl2);
                }
                if ((object = ((MemberFragment)object).j) != null) {
                    ((RecyclerView$Adapter)object).notifyDataSetChanged();
                }
            }
        }
        return Unit.a;
    }

    private static final Unit Z0(MemberFragment memberFragment, MemberDetail object) {
        if (object != null) {
            memberFragment.g = object;
            Object object2 = memberFragment.getLogViewConfig();
            if (object2 != null) {
                boolean bl = true;
                ((b)object2).k(bl);
            }
            memberFragment.l1((MemberDetail)object);
            object2 = ((MemberDetail)object).getUserInfo();
            memberFragment.t1((UserInfo)object2);
        }
        if (object == null) {
            object = nh.m.a;
            boolean bl = ((nh.m)object).e();
            if (!bl) {
                object = uh.b.a;
                int n8 = com.tn.lib.widget.R$string.no_network_toast;
                ((b$a)object).d(n8);
            } else {
                object = com.tn.lib.widget.toast.core.h.a;
                int n9 = com.tn.lib.widget.R$string.failed_toast;
                ((h)object).k(n9);
            }
        }
        memberFragment.L0();
        return Unit.a;
    }

    private static final Unit a1(MemberFragment memberFragment, SkuData skuData) {
        if (skuData != null) {
            memberFragment.m1(skuData);
        }
        memberFragment.L0();
        return Unit.a;
    }

    private final boolean b1() {
        return this.u;
    }

    private final void c1() {
        ak.k.h("oneroom://com.community.oneroom/profile/user_center_labels_feedback", null, 1, null);
    }

    private static final BaseMemberLoadingDialog d1() {
        BaseMemberLoadingDialog baseMemberLoadingDialog = new BaseMemberLoadingDialog();
        return baseMemberLoadingDialog;
    }

    private final void e1(SkuItem skuItem) {
        this.showLoading();
        this.O0().T(skuItem);
    }

    private final void f1() {
        this.O0().w();
        this.O0().z();
        l l8 = this.j;
        if (l8 != null) {
            l8.notifyDataSetChanged();
        }
        this.K0();
    }

    private final void g1() {
        boolean bl = this.s;
        if (!bl) {
            return;
        }
        this.Q0();
        this.s = false;
    }

    private final ILoginApi getMLoginApi() {
        return (ILoginApi)this.m.getValue();
    }

    private final void h1(List list2) {
    }

    private final void i1(String object, String object2) {
        HashMap<Object, String> hashMap = new HashMap<Object, String>();
        String string2 = "opt_type";
        hashMap.put(string2, (String)object);
        if (object2 != null) {
            object = "skuId";
            hashMap.put(object, (String)object2);
        }
        object = hj.i.a;
        object2 = this.getLogViewConfig();
        if (object2 == null || (object2 = ((b)object2).f()) == null) {
            object2 = "";
        }
        ((hj.i)object).p((String)object2, hashMap);
    }

    public static /* synthetic */ Unit j0(MemberFragment memberFragment, View view) {
        return MemberFragment.T0(memberFragment, view);
    }

    private final void j1(String object, Integer object2, String object3) {
        HashMap<Object, Object> hashMap = new HashMap<Object, Object>();
        String string2 = "pay_result";
        hashMap.put("opt_type", string2);
        String string3 = "sku_id";
        hashMap.put(string3, object);
        object = String.valueOf(object2);
        object2 = "fail_code";
        hashMap.put(object2, object);
        object = "";
        if (object3 == null) {
            object3 = object;
        }
        hashMap.put("fail_message", object3);
        object3 = this.e;
        hashMap.put("order_id", object3);
        object2 = this.c;
        if (object2 == null) {
            object2 = object;
        }
        hashMap.put("trace_id", object2);
        hashMap.put("result_type", "result_fail");
        object2 = hj.i.a;
        object3 = this.getLogViewConfig();
        if (object3 != null && (object3 = ((b)object3).f()) != null) {
            object = object3;
        }
        ((hj.i)object2).s((String)object, "purchase", hashMap);
    }

    public static /* synthetic */ Unit k0(MemberFragment memberFragment, MemberDetail memberDetail) {
        return MemberFragment.Z0(memberFragment, memberDetail);
    }

    private final void k1(String object) {
        HashMap<String, String> hashMap = new HashMap<String, String>();
        Object object2 = "pay_result";
        hashMap.put("opt_type", (String)object2);
        hashMap.put("sku_id", (String)object);
        Object object3 = this.e;
        hashMap.put("order_id", (String)object3);
        object = this.c;
        object3 = "";
        if (object == null) {
            object = object3;
        }
        hashMap.put("trace_id", (String)object);
        hashMap.put("result_type", "result_success");
        object = hj.i.a;
        object2 = this.getLogViewConfig();
        if (object2 != null && (object2 = ((b)object2).f()) != null) {
            object3 = object2;
        }
        ((hj.i)object).s((String)object3, "purchase", hashMap);
    }

    public static /* synthetic */ Unit l0(MemberFragment memberFragment, SkuData skuData) {
        return MemberFragment.a1(memberFragment, skuData);
    }

    private final void l1(MemberDetail object) {
        Object object2;
        int n8;
        int n9 = 1;
        Object object3 = lg.a.a;
        Object object4 = new StringBuilder();
        ((StringBuilder)object4).append("member detail is ");
        ((StringBuilder)object4).append(object);
        object4 = ((StringBuilder)object4).toString();
        int n10 = 2;
        Object object5 = null;
        a$a.g((a$a)object3, (String)object4, false, n10, null);
        if (object != null && (object3 = ((MemberDetail)object).getPointInfo()) != null) {
            n8 = ((PointInfo)object3).getPoint();
        } else {
            n8 = 0;
            object3 = null;
        }
        if (object != null) {
            object4 = MembershipDetailType.Companion;
            object2 = ((MemberDetail)object).getMemberInfo();
            object4 = ((MembershipDetailType$a)object4).a((MemberInfo)object2);
        } else {
            object4 = MembershipDetailType.GUEST;
        }
        object2 = MemberFragment$b.a;
        int n11 = ((Enum)object4).ordinal();
        n11 = object2[n11];
        int n12 = 8;
        if (n11 != n9 && n11 != n10 && n11 != (n10 = 3)) {
            Object object6;
            n10 = 4;
            if (n11 != n10 && n11 != (n10 = 5)) {
                object = new NoWhenBranchMatchedException();
                throw object;
            }
            object4 = (wm.n)this.getMViewBinding();
            if (object4 != null && (object4 = ((wm.n)object4).s) != null) {
                n10 = R$string.member_free_plan;
                object6 = this.getString(n10);
                ((TextView)object4).setText((CharSequence)object6);
            }
            if ((object4 = this.getContext()) != null) {
                float f9;
                object6 = (wm.n)this.getMViewBinding();
                if (object6 != null && (object6 = ((wm.n)object6).s) != null) {
                    int n13 = R$color.white_80;
                    n11 = ((Context)object4).getColor(n13);
                    ((TextView)object6).setTextColor(n11);
                }
                if ((object4 = (wm.n)this.getMViewBinding()) != null && (object4 = ((wm.n)object4).j) != null) {
                    ((View)object4).setVisibility(n12);
                }
                if ((object4 = (wm.n)this.getMViewBinding()) != null && (object4 = ((wm.n)object4).q) != null) {
                    ((View)object4).setVisibility(n12);
                }
                if ((object4 = (wm.n)this.getMViewBinding()) != null && (object4 = ((wm.n)object4).s) != null) {
                    object4 = ((View)object4).getLayoutParams();
                } else {
                    n11 = 0;
                    object4 = null;
                    f9 = 0.0f;
                }
                n10 = object4 instanceof LinearLayout.LayoutParams;
                if (n10 != 0) {
                    object5 = object4;
                    object5 = (LinearLayout.LayoutParams)object4;
                }
                if (object5 != null) {
                    f9 = 12.0f;
                    n11 = a0.a(f9);
                    ((ViewGroup.MarginLayoutParams)object5).setMarginStart(n11);
                }
                if ((object4 = (wm.n)this.getMViewBinding()) != null && (object4 = ((wm.n)object4).s) != null) {
                    ((View)object4).requestLayout();
                }
            }
        } else {
            object4 = this.getContext();
            if (object4 != null) {
                float f10;
                int n14;
                Object object7;
                if (object != null) {
                    object7 = ((MemberDetail)object).getMemberInfo();
                } else {
                    n10 = 0;
                    object7 = null;
                }
                Object[] objectArray = new Object[]{};
                Object object8 = (IMemberApi)TheRouter.d(IMemberApi.class, objectArray);
                if (object8 != null) {
                    n14 = object8.f();
                } else {
                    n14 = 0;
                    object8 = null;
                }
                if (n14 != 0) {
                    object8 = (wm.n)this.getMViewBinding();
                    if (object8 != null && (object8 = ((wm.n)object8).s) != null) {
                        int n15 = R$color.yellow_dark_90;
                        n11 = ((Context)object4).getColor(n15);
                        ((TextView)object8).setTextColor(n11);
                    }
                    if ((object4 = (wm.n)this.getMViewBinding()) != null && (object4 = ((wm.n)object4).s) != null) {
                        n14 = R$string.member_premium;
                        object8 = this.getString(n14);
                        ((TextView)object4).setText((CharSequence)object8);
                    }
                    if ((object4 = (wm.n)this.getMViewBinding()) != null && (object4 = ((wm.n)object4).j) != null) {
                        ((View)object4).setVisibility(0);
                    }
                } else {
                    object8 = (wm.n)this.getMViewBinding();
                    if (object8 != null && (object8 = ((wm.n)object8).s) != null) {
                        int n16 = R$color.white_80;
                        n11 = ((Context)object4).getColor(n16);
                        ((TextView)object8).setTextColor(n11);
                    }
                    if ((object4 = (wm.n)this.getMViewBinding()) != null && (object4 = ((wm.n)object4).s) != null) {
                        n14 = R$string.member_free_plan;
                        object8 = this.getString(n14);
                        ((TextView)object4).setText((CharSequence)object8);
                    }
                    if ((object4 = (wm.n)this.getMViewBinding()) != null && (object4 = ((wm.n)object4).j) != null) {
                        ((View)object4).setVisibility(n12);
                    }
                }
                if ((object4 = (wm.n)this.getMViewBinding()) != null && (object4 = ((wm.n)object4).q) != null) {
                    n14 = R$string.member_date_left;
                    if (object7 != null) {
                        object7 = ((MemberInfo)object7).getExpiryDate();
                    } else {
                        n10 = 0;
                        object7 = null;
                    }
                    objectArray = new Object[n9];
                    objectArray[0] = object7;
                    object7 = this.getString(n14, objectArray);
                    ((TextView)object4).setText((CharSequence)object7);
                }
                if ((object4 = (wm.n)this.getMViewBinding()) != null && (object4 = ((wm.n)object4).q) != null) {
                    ((View)object4).setVisibility(0);
                }
                if ((object4 = (wm.n)this.getMViewBinding()) != null && (object4 = ((wm.n)object4).s) != null) {
                    object4 = ((View)object4).getLayoutParams();
                } else {
                    n11 = 0;
                    object4 = null;
                    f10 = 0.0f;
                }
                n10 = object4 instanceof LinearLayout.LayoutParams;
                if (n10 != 0) {
                    object5 = object4;
                    object5 = (LinearLayout.LayoutParams)object4;
                }
                if (object5 != null) {
                    f10 = 4.0f;
                    n11 = a0.a(f10);
                    ((ViewGroup.MarginLayoutParams)object5).setMarginStart(n11);
                }
                if ((object4 = (wm.n)this.getMViewBinding()) != null && (object4 = ((wm.n)object4).s) != null) {
                    ((View)object4).requestLayout();
                }
            }
        }
        if (object != null) {
            Object object9;
            object4 = ((MemberDetail)object).getMemberAgreements();
            if (object4 != null && (n11 = (int)(object4.isEmpty() ? 1 : 0)) == 0) {
                n9 = 0;
                object9 = null;
            }
            if (n9 == 0) {
                object9 = (wm.n)this.getMViewBinding();
                if (object9 != null && (object9 = ((wm.n)object9).p) != null) {
                    ((View)object9).setVisibility(0);
                }
                if ((object9 = (wm.n)this.getMViewBinding()) != null && (object9 = ((wm.n)object9).o) != null) {
                    ((View)object9).setVisibility(0);
                }
                if ((object9 = (wm.n)this.getMViewBinding()) != null && (object9 = ((wm.n)object9).p) != null) {
                    object4 = ((MemberDetail)object).getMemberAgreements();
                    Intrinsics.e(object4);
                    object4 = ((MemberAgreement)object4.get(0)).getTitle();
                    ((TextView)object9).setText((CharSequence)object4);
                }
                if ((object9 = (wm.n)this.getMViewBinding()) != null && (object9 = ((wm.n)object9).o) != null) {
                    object = ((MemberDetail)object).getMemberAgreements();
                    Intrinsics.e(object);
                    object = ((MemberAgreement)object.get(0)).getContent();
                    ((TextView)object9).setText((CharSequence)object);
                }
            } else {
                object = (wm.n)this.getMViewBinding();
                if (object != null && (object = ((wm.n)object).p) != null) {
                    ((View)object).setVisibility(n12);
                }
                if ((object = (wm.n)this.getMViewBinding()) != null && (object = ((wm.n)object).o) != null) {
                    ((View)object).setVisibility(n12);
                }
            }
        }
        this.v1();
        this.p1(n8);
        this.g1();
    }

    public static /* synthetic */ Unit m0(MemberFragment memberFragment, View view) {
        return MemberFragment.S0(memberFragment, view);
    }

    private final void m1(SkuData object) {
        Object object2;
        Serializable serializable;
        SkuItem skuItem;
        boolean bl;
        int n8;
        Object object3 = ((SkuData)object).getSkuList();
        int n9 = 0;
        float f9 = 0.0f;
        Object object4 = null;
        int n10 = 3;
        if (object3 != null) {
            object3 = CollectionsKt.K0((Iterable)object3, n10);
        } else {
            n8 = 0;
            object3 = null;
        }
        if (object3 == null) {
            object3 = CollectionsKt.l();
        }
        if ((object = ((SkuData)object).getSkuPointList()) != null) {
            object = CollectionsKt.K0((Iterable)object, n10);
        } else {
            bl = false;
            object = null;
        }
        if (object == null) {
            object = CollectionsKt.l();
        }
        object3 = (Iterable)object3;
        int n11 = 10;
        int n12 = CollectionsKt.v((Iterable)object3, n11);
        ArrayList<SkuItem> arrayList = new ArrayList<SkuItem>(n12);
        object3 = object3.iterator();
        while ((n12 = (int)(object3.hasNext() ? 1 : 0)) != 0) {
            skuItem = (SkuItem)object3.next();
            serializable = this.g;
            skuItem.setMemberDetail((MemberDetail)serializable);
            arrayList.add(skuItem);
        }
        object3 = this.g;
        n12 = 0;
        skuItem = null;
        if (object3 != null && (object3 = ((MemberDetail)object3).getPointInfo()) != null) {
            n8 = ((PointInfo)object3).getPoint();
        } else {
            n8 = 0;
            object3 = null;
        }
        object = (Iterable)object;
        n11 = CollectionsKt.v((Iterable)object, n11);
        serializable = new ArrayList(n11);
        object = object.iterator();
        while ((n11 = (int)(object.hasNext() ? 1 : 0)) != 0) {
            object2 = (SkuItem)object.next();
            Integer n13 = n8;
            ((SkuItem)object2).setUserPoints(n13);
            serializable.add(object2);
        }
        object = this.k;
        if (object != null) {
            object = ((BaseQuickAdapter)object).getData();
        } else {
            bl = false;
            object = null;
        }
        object3 = CollectionsKt.U0(arrayList);
        bl = Intrinsics.c(object, object3);
        if (bl) {
            object = this.l;
            if (object != null) {
                object4 = ((BaseQuickAdapter)object).getData();
            }
            if (bl = Intrinsics.c(object4, object = CollectionsKt.U0((Collection)((Object)serializable)))) {
                return;
            }
        }
        object = arrayList.iterator();
        while ((n8 = (int)(object.hasNext() ? 1 : 0)) != 0) {
            object3 = object.next();
            n9 = n12 + 1;
            if (n12 < 0) {
                CollectionsKt.u();
            }
            if ((object2 = ((SkuItem)(object3 = (SkuItem)object3)).getHotIcon()) != null && (n11 = object2.length()) != 0) {
                this.p = object3;
                this.q = n12;
            }
            n12 = n9;
        }
        object3 = CollectionsKt.U0(arrayList);
        object = new k((List)object3);
        n8 = R$id.item_root;
        object3 = new int[]{n8};
        ((BaseQuickAdapter)object).l((int[])object3);
        n8 = this.q;
        ((k)object).G1(n8);
        object3 = new m(this);
        ((k)object).F1((Function2)object3);
        this.k = object;
        object = (wm.n)this.getMViewBinding();
        if (object != null && (object = ((wm.n)object).k) != null) {
            object4 = ((View)object).getContext();
            object3 = new NpaGridLayoutManager((Context)object4, n10);
            ((RecyclerView)object).setLayoutManager((RecyclerView$m)object3);
            n8 = ((RecyclerView)object).getItemDecorationCount();
            if (n8 <= 0) {
                f9 = 12.0f;
                n9 = a0.a(f9);
                object3 = new a(n10, n9);
                ((RecyclerView)object).addItemDecoration((RecyclerView$l)object3);
            }
            object3 = this.k;
            ((RecyclerView)object).setAdapter((RecyclerView$Adapter)object3);
        }
        object3 = CollectionsKt.U0((Collection)((Object)serializable));
        object = new i((List)object3);
        n8 = R$id.item_root;
        object3 = new int[]{n8};
        ((BaseQuickAdapter)object).l((int[])object3);
        object3 = new n(this);
        ((i)object).F1((Function2)object3);
        this.l = object;
    }

    private static final ILoginApi mLoginApi_delegate$lambda$1() {
        Object[] objectArray = new Object[]{};
        return (ILoginApi)TheRouter.d(ILoginApi.class, objectArray);
    }

    public static /* synthetic */ Unit n0(MemberFragment memberFragment, SkuItem skuItem, View view) {
        return MemberFragment.o1(memberFragment, skuItem, view);
    }

    private static final Unit n1(MemberFragment memberFragment, SkuItem skuItem, View view) {
        Intrinsics.h(skuItem, "item");
        Intrinsics.h(view, "view");
        memberFragment.p = skuItem;
        return Unit.a;
    }

    public static /* synthetic */ void o0(ActivityResult activityResult) {
        MemberFragment.U0(activityResult);
    }

    private static final Unit o1(MemberFragment memberFragment, SkuItem skuItem, View object) {
        Intrinsics.h(skuItem, "item");
        Intrinsics.h(object, "view");
        Object object2 = com.transsion.baseui.util.c.a;
        int n8 = ((View)object).getId();
        long l8 = 2000L;
        n8 = ((com.transsion.baseui.util.c)object2).a(n8, l8) ? 1 : 0;
        if (n8 != 0) {
            return Unit.a;
        }
        object = lg.a.a;
        object2 = skuItem.getSkuId();
        String string2 = skuItem.getCoin();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("The productId and coins: ");
        stringBuilder.append((String)object2);
        stringBuilder.append(", ");
        stringBuilder.append(string2);
        object2 = stringBuilder.toString();
        a$a.g((a$a)object, (String)object2, false, 2, null);
        object = skuItem.getDuration();
        object2 = new StringBuilder();
        ((StringBuilder)object2).append((String)object);
        ((StringBuilder)object2).append("_reward");
        object = ((StringBuilder)object2).toString();
        object2 = skuItem.getSkuId();
        memberFragment.i1((String)object, (String)object2);
        memberFragment.e1(skuItem);
        return Unit.a;
    }

    public static /* synthetic */ Unit p0(MemberFragment memberFragment, Pair pair) {
        return MemberFragment.Y0(memberFragment, pair);
    }

    public static /* synthetic */ void q0(MemberFragment memberFragment, View view) {
        MemberFragment.V0(memberFragment, view);
    }

    /*
     * WARNING - void declaration
     */
    private final void q1(String string2, boolean bl) {
        Object object;
        boolean bl2;
        int n8;
        FragmentActivity fragmentActivity;
        Object object2;
        block9: {
            block8: {
                void var5_11;
                int n9;
                void var5_7;
                object2 = this.g;
                fragmentActivity = null;
                if (object2 != null && (object2 = ((MemberDetail)object2).getMemberInfo()) != null) {
                    boolean n92 = ((MemberInfo)object2).isActive();
                } else {
                    boolean bl3 = false;
                    object2 = null;
                }
                n8 = 2;
                if (var5_7 == false) break block8;
                object2 = this.g;
                bl2 = true;
                if (object2 != null && (object2 = ((MemberDetail)object2).getMemberInfo()) != null && (n9 = ((MemberInfo)object2).getMemberType()) == n8) {
                    boolean bl4 = bl2;
                } else {
                    boolean bl5 = false;
                    object2 = null;
                }
                if (var5_11 != false) break block9;
            }
            bl2 = false;
            object = null;
        }
        this.t = bl2;
        object2 = lg.a.a;
        StringBuilder stringBuilder = new StringBuilder();
        String string3 = "before pay isPremium: ";
        stringBuilder.append(string3);
        stringBuilder.append(bl2);
        object = stringBuilder.toString();
        stringBuilder = null;
        a$a.g((a$a)object2, (String)object, false, n8, null);
        object2 = new Ref$BooleanRef();
        fragmentActivity = this.getActivity();
        n8 = fragmentActivity instanceof AppCompatActivity;
        fragmentActivity = n8 != 0 ? (AppCompatActivity)fragmentActivity : null;
        if (fragmentActivity != null) {
            Object object3 = com.transsion.payment.lib.f.b.a();
            double d9 = 0.0;
            object = d9;
            MemberFragment$startPay$1$1 memberFragment$startPay$1$1 = new MemberFragment$startPay$1$1(this, string2, (Ref$BooleanRef)object2);
            o o8 = new o(this, string2);
            stringBuilder = null;
            string3 = null;
            object2 = object3;
            object3 = object;
            bl2 = false;
            object = null;
            ((com.transsion.payment.lib.f)object2).e((AppCompatActivity)fragmentActivity, string2, (Double)object3, null, bl, null, memberFragment$startPay$1$1, o8);
        }
    }

    public static /* synthetic */ Unit r0(MemberFragment memberFragment, SkuItem skuItem, View view) {
        return MemberFragment.n1(memberFragment, skuItem, view);
    }

    private static final Unit r1(MemberFragment object, String string2, String string3) {
        String string4 = "orderId";
        Intrinsics.h(string3, string4);
        ((MemberFragment)object).e = string3;
        com.transsion.baselib.helper.f f9 = com.transsion.baselib.helper.f.a;
        String string5 = ((MemberFragment)object).b;
        object = ((MemberFragment)object).c;
        if (object == null) {
            object = "";
        }
        com.transsion.baselib.helper.f.b(f9, "memberdetail", string5, string3, (String)object, string2, null, 32, null);
        return Unit.a;
    }

    public static /* synthetic */ Unit s0(MemberFragment memberFragment, View view) {
        return MemberFragment.u1(memberFragment, view);
    }

    private final void s1(float f9) {
        boolean bl = this.isAdded();
        if (!bl) {
            return;
        }
        Object object = (wm.n)this.getMViewBinding();
        if (object != null && (object = ((wm.n)object).n) != null) {
            Context context = this.requireContext();
            int n8 = R$color.gray_dark_00;
            int n9 = androidx.core.content.b.getColor(context, n8);
            n8 = 1065353216;
            float f10 = 1.0f;
            f9 = RangesKt.h(f9, f10);
            int n10 = this.I0(n9, f9);
            ((View)object).setBackgroundColor(n10);
        }
    }

    public static /* synthetic */ Unit t0(MemberFragment memberFragment, String string2, String string3) {
        return MemberFragment.r1(memberFragment, string2, string3);
    }

    private final void t1(UserInfo object) {
        if (object == null) {
            return;
        }
        wm.n n8 = (wm.n)this.getMViewBinding();
        if (n8 != null) {
            int n9 = ((UserInfo)object).getUserType();
            int n10 = 1;
            String string2 = "avatarBg";
            String string3 = "ivAvatarPremium";
            int n11 = 8;
            Object object2 = null;
            if (n9 == n10) {
                int n12;
                Object object3 = n8.b;
                Intrinsics.g(object3, string2);
                ((View)object3).setVisibility(0);
                object3 = n8.e;
                Intrinsics.g(object3, string3);
                ((View)object3).setVisibility(0);
                object3 = ej.f.a;
                Object object4 = n8.e.getContext();
                string2 = "getContext(...)";
                Intrinsics.g(object4, string2);
                object3 = ((f$a)object3).m((Context)object4);
                object4 = ((UserInfo)object).getAvatar();
                object3 = ((f$b)object3).g((String)object4);
                n10 = R$mipmap.profile_default_avatar;
                object3 = ((f$b)object3).i(n10);
                object4 = n8.e;
                Intrinsics.g(object4, string3);
                ((f$b)object3).d((ImageView)object4);
                object3 = androidx.core.text.a.c();
                object = ((UserInfo)object).getNickname();
                object4 = androidx.core.text.u.a;
                object = ((androidx.core.text.a)object3).m((String)object, (androidx.core.text.t)object4);
                object3 = n8.h;
                ((TextView)object3).setText((CharSequence)object);
                n8.h.setOnClickListener(null);
                n8.h.setCompoundDrawablesRelative(null, null, null, null);
                object = n8.h.getLayoutParams();
                n9 = object instanceof ConstraintLayout$b;
                if (n9 != 0) {
                    object = (ConstraintLayout$b)object;
                } else {
                    n12 = 0;
                    object = null;
                }
                if (object != null) {
                    n9 = gk.b.a(n11);
                    ((ViewGroup.MarginLayoutParams)object).setMarginStart(n9);
                }
                n8.h.requestLayout();
                object = n8.q.getLayoutParams();
                n9 = object instanceof ConstraintLayout$b;
                if (n9 != 0) {
                    object2 = object;
                    object2 = (ConstraintLayout$b)object;
                }
                if (object2 != null) {
                    n12 = gk.b.a(n11);
                    ((ViewGroup.MarginLayoutParams)object2).setMarginStart(n12);
                }
                object = n8.q;
                ((View)object).requestLayout();
            } else {
                int n13;
                object = n8.b;
                Intrinsics.g(object, string2);
                ((View)object).setVisibility(n11);
                object = n8.e;
                Intrinsics.g(object, string3);
                ((View)object).setVisibility(n11);
                object = n8.h;
                Object object5 = this.getContext();
                if (object5 != null) {
                    n10 = R$string.member_login;
                    object5 = ((Context)object5).getString(n10);
                } else {
                    n9 = 0;
                    object5 = null;
                }
                ((TextView)object).setText((CharSequence)object5);
                object = n8.h;
                object5 = this.getContext();
                if (object5 != null) {
                    n10 = R$mipmap.ic_arrow_right_for_member;
                    object5 = ((Context)object5).getDrawable(n10);
                } else {
                    n9 = 0;
                    object5 = null;
                }
                ((AppCompatTextView)object).setCompoundDrawablesRelativeWithIntrinsicBounds(null, null, (Drawable)object5, null);
                n8.h.setCompoundDrawablePadding(0);
                AppCompatTextView appCompatTextView = n8.h;
                Intrinsics.g(appCompatTextView, "ivName");
                p p8 = new p(this);
                int n14 = 1;
                long l8 = 0L;
                jg.c.c(appCompatTextView, l8, p8, n14, null);
                object = n8.h.getLayoutParams();
                n9 = object instanceof ConstraintLayout$b;
                if (n9 != 0) {
                    object = (ConstraintLayout$b)object;
                } else {
                    n13 = 0;
                    object = null;
                }
                n9 = 12;
                if (object != null) {
                    n10 = gk.b.a(n9);
                    ((ViewGroup.MarginLayoutParams)object).setMarginStart(n10);
                }
                n8.h.requestLayout();
                object = n8.q.getLayoutParams();
                n10 = object instanceof ConstraintLayout$b;
                if (n10 != 0) {
                    object2 = object;
                    object2 = (ConstraintLayout$b)object;
                }
                if (object2 != null) {
                    n13 = gk.b.a(n9);
                    ((ViewGroup.MarginLayoutParams)object2).setMarginStart(n13);
                }
                object = n8.q;
                ((View)object).requestLayout();
            }
        }
    }

    public static /* synthetic */ ILoginApi u0() {
        return MemberFragment.mLoginApi_delegate$lambda$1();
    }

    private static final Unit u1(MemberFragment object, View object2) {
        String string2 = "it";
        Intrinsics.h(object2, string2);
        object2 = ((MemberFragment)object).getMLoginApi();
        if (object2 != null) {
            object2.g((dz.a)object);
        }
        if ((object2 = ((MemberFragment)object).getMLoginApi()) != null) {
            object = ((Fragment)object).requireContext();
            string2 = "requireContext(...)";
            Intrinsics.g(object, string2);
            object2.j((Context)object);
        }
        return Unit.a;
    }

    public static /* synthetic */ Unit v0(MemberFragment memberFragment, d d9) {
        return MemberFragment.X0(memberFragment, d9);
    }

    private final void v1() {
        int n8;
        Object object;
        int n9;
        int n10 = 0;
        Object object2 = null;
        Object object3 = new Object[]{};
        object3 = (IRewardsCenterApi)TheRouter.d(IRewardsCenterApi.class, (Object[])object3);
        Object object4 = null;
        if (object3 != null) {
            object3 = object3.a();
        } else {
            n9 = 0;
            object3 = null;
        }
        if (object3 == null || (object = ((RewardsCenterData)object3).getLottery()) == null || (object = ((Lottery)object).getActivityId()) == null) {
            object = "0";
        }
        if ((n8 = Integer.parseInt((String)object)) > 0) {
            n8 = 1;
        } else {
            n8 = 0;
            object = null;
        }
        if (object3 != null && (object3 = ((RewardsCenterData)object3).getLottery()) != null) {
            object3 = ((Lottery)object3).getBgImage();
        } else {
            n9 = 0;
            object3 = null;
        }
        if (n8 != 0) {
            object = (wm.n)this.getMViewBinding();
            if (object != null && (object = ((wm.n)object).l) != null) {
                ((View)object).setVisibility(0);
            }
            if ((object2 = (wm.n)this.getMViewBinding()) != null && (object2 = ((wm.n)object2).r) != null) {
                object2 = ((View)object2).getLayoutParams();
            } else {
                n10 = 0;
                object2 = null;
            }
            n8 = object2 instanceof LinearLayout.LayoutParams;
            if (n8 != 0) {
                object2 = (LinearLayout.LayoutParams)object2;
            } else {
                n10 = 0;
                object2 = null;
            }
            if (object2 != null) {
                ((LinearLayout.LayoutParams)object2).topMargin = n8 = gk.b.a(-20);
            }
            if ((object2 = (wm.n)this.getMViewBinding()) != null) {
                object4 = ((wm.n)object2).l;
            }
            if ((object2 = this.getContext()) != null && object4 != null) {
                object2 = Glide.with(this.requireContext()).load((String)object3);
                ((RequestBuilder)object2).into((ImageView)object4);
            }
        } else {
            object2 = (wm.n)this.getMViewBinding();
            if (object2 != null && (object2 = ((wm.n)object2).l) != null) {
                n9 = 8;
                ((View)object2).setVisibility(n9);
            }
            if ((object2 = (wm.n)this.getMViewBinding()) != null && (object2 = ((wm.n)object2).r) != null) {
                object2 = ((View)object2).getLayoutParams();
            } else {
                n10 = 0;
                object2 = null;
            }
            n9 = object2 instanceof LinearLayout.LayoutParams;
            if (n9 != 0) {
                object4 = object2;
                object4 = (LinearLayout.LayoutParams)object2;
            }
            if (object4 != null) {
                ((LinearLayout.LayoutParams)object4).topMargin = n10 = gk.b.a(16);
            }
        }
        if ((object2 = (wm.n)this.getMViewBinding()) != null && (object2 = ((wm.n)object2).r) != null) {
            ((View)object2).requestLayout();
        }
    }

    public static /* synthetic */ void w0(MemberFragment memberFragment, View view) {
        MemberFragment.R0(memberFragment, view);
    }

    public static /* synthetic */ BaseMemberLoadingDialog x0() {
        return MemberFragment.d1();
    }

    public static /* synthetic */ Unit y0(MemberFragment memberFragment, RedeemResult redeemResult) {
        return MemberFragment.W0(memberFragment, redeemResult);
    }

    public static final /* synthetic */ ILoginApi z0(MemberFragment memberFragment) {
        return memberFragment.getMLoginApi();
    }

    public final void L0() {
        Object object = this.N0();
        boolean bl = ((Fragment)object).isAdded();
        if (bl) {
            object = this.N0();
            ((DialogFragment)object).dismissAllowingStateLoss();
        } else {
            object = lg.a.a;
            int n8 = 2;
            String string2 = "Dialog not is added";
            a$a.g((a$a)object, string2, false, n8, null);
        }
    }

    public wm.n P0(LayoutInflater object) {
        Intrinsics.h(object, "inflater");
        object = wm.n.c((LayoutInflater)object);
        Intrinsics.g(object, "inflate(...)");
        return object;
    }

    public String getPageStateLayoutTitle() {
        return "";
    }

    public void initListener() {
        long l8;
        int n8;
        Function1 function1;
        Object object;
        Object object2 = (wm.n)this.getMViewBinding();
        if (object2 != null && (object2 = ((wm.n)object2).f) != null) {
            object = new j(this);
            ((View)object2).setOnClickListener((View.OnClickListener)object);
        }
        if ((object2 = (wm.n)this.getMViewBinding()) != null && (object = ((wm.n)object2).r) != null) {
            function1 = new q(this);
            n8 = 1;
            l8 = 0L;
            jg.c.c((View)object, l8, function1, n8, null);
        }
        if ((object2 = (wm.n)this.getMViewBinding()) != null && (object = ((wm.n)object2).d) != null) {
            function1 = new r(this);
            n8 = 1;
            l8 = 0L;
            jg.c.c((View)object, l8, function1, n8, null);
        }
    }

    public void initViewData() {
        Object object;
        this.M0();
        boolean bl = this.b1();
        if (bl && (object = this.getMLoginApi()) != null) {
            object.g(this);
        }
        object = new f.j();
        Object object2 = new s();
        this.i = object = this.registerForActivityResult((f.a)object, (androidx.activity.result.a)object2);
        object = (wm.n)this.getMViewBinding();
        if (object != null) {
            object2 = this.getActivity();
            boolean bl2 = object2 instanceof MemberActivity;
            if (bl2) {
                object2 = ((wm.n)object).f;
                boolean bl3 = false;
                ((View)object2).setVisibility(0);
            } else {
                object2 = ((wm.n)object).f;
                int n8 = 8;
                ((View)object2).setVisibility(n8);
            }
            object = ((wm.n)object).t;
            object2 = new t(this);
            ((View)object).setOnClickListener((View.OnClickListener)object2);
            this.J0();
            bl = false;
            object = null;
            this.s1(0.0f);
        }
    }

    public void initViewModel() {
        Object object = this.O0();
        Object object2 = ((MemberViewModel)object).D();
        Object object3 = this.getViewLifecycleOwner();
        Object object4 = new u(this);
        MemberFragment$d memberFragment$d = new MemberFragment$d((Function1)object4);
        ((LiveData)object2).j((androidx.lifecycle.u)object3, memberFragment$d);
        object2 = ((MemberViewModel)object).K();
        object3 = this.getViewLifecycleOwner();
        object4 = new v(this);
        memberFragment$d = new MemberFragment$d((Function1)object4);
        ((LiveData)object2).j((androidx.lifecycle.u)object3, memberFragment$d);
        object2 = ((MemberViewModel)object).H();
        object3 = this.getViewLifecycleOwner();
        object4 = new w(this);
        memberFragment$d = new MemberFragment$d((Function1)object4);
        ((LiveData)object2).j((androidx.lifecycle.u)object3, memberFragment$d);
        object2 = ((MemberViewModel)object).M();
        object3 = this.getViewLifecycleOwner();
        object4 = new x(this);
        memberFragment$d = new MemberFragment$d((Function1)object4);
        ((LiveData)object2).j((androidx.lifecycle.u)object3, memberFragment$d);
        object = ((MemberViewModel)object).L();
        object2 = this.getViewLifecycleOwner();
        object3 = new y(this);
        object4 = new MemberFragment$d((Function1)object3);
        ((LiveData)object).j((androidx.lifecycle.u)object2, (c0)object4);
        this.O0().O();
        object = this.f;
        this.t1((UserInfo)object);
    }

    public boolean isShowPageStateLayoutTitle() {
        return false;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void loadDefaultData() {
        Throwable throwable2;
        block12: {
            int n8;
            boolean bl;
            Object object;
            int n9;
            Object object2;
            Object object3;
            block11: {
                block10: {
                    object3 = IMemberApi.class;
                    super.loadDefaultData();
                    try {
                        object2 = Result.Companion;
                        n9 = 0;
                        object2 = null;
                        object = new Object[]{};
                        object = TheRouter.d(object3, (Object[])object);
                        object = (IMemberApi)object;
                        if (object == null) break block10;
                        bl = object.f();
                        break block11;
                    }
                    catch (Throwable throwable2) {
                        break block12;
                    }
                }
                bl = false;
                object = null;
            }
            Object[] objectArray = new Object[]{};
            object3 = TheRouter.d(object3, objectArray);
            object3 = (IMemberApi)object3;
            if (object3 != null) {
                n8 = object3.c();
            } else {
                n8 = 0;
                object3 = null;
            }
            if (bl) {
                object = this.getMViewBinding();
                if ((object = (wm.n)object) != null && (object = ((wm.n)object).k) != null) {
                    ((View)object).setVisibility(0);
                }
                object2 = this.getMViewBinding();
                if ((object2 = (wm.n)object2) != null && (object2 = ((wm.n)object2).r) != null) {
                    n8 = n8 != 0 ? R$string.member_renew_now : R$string.member_pay_now;
                    object3 = this.getString(n8);
                    ((TextView)object2).setText((CharSequence)object3);
                }
            } else {
                object3 = this.getMViewBinding();
                if ((object3 = (wm.n)object3) != null && (object3 = ((wm.n)object3).k) != null) {
                    n9 = 8;
                    ((View)object3).setVisibility(n9);
                }
                object3 = this.getMViewBinding();
                if ((object3 = (wm.n)object3) != null && (object3 = ((wm.n)object3).r) != null) {
                    n9 = R$string.member_redeem;
                    object2 = this.getString(n9);
                    ((TextView)object3).setText((CharSequence)object2);
                }
            }
            object3 = Unit.a;
            Result.constructor-impl(object3);
            return;
        }
        Result$Companion result$Companion = Result.Companion;
        Object object = ResultKt.a(throwable2);
        Result.constructor-impl(object);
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
        this.r = var1_1;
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
        this.u = var3_3;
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
                this.f1();
                this.logResume();
            }
        }
        com.transsion.baseui.activity.k.h(null, this, bl, null, 9, null);
    }

    public void onLogin(UserInfo userInfo) {
        Intrinsics.h(userInfo, "user");
        dz.a$a.a(this, userInfo);
        this.f1();
        this.O0().y();
    }

    public void onLogout() {
        dz.a$a.b(this);
        this.f1();
        this.O0().y();
    }

    public void onPause() {
        super.onPause();
        com.transsion.baseui.activity.k.l(null, this, null, 5, null);
    }

    public void onResume() {
        super.onResume();
        this.f1();
        int n8 = this.isVisible();
        Object object = new StringBuilder();
        ((StringBuilder)object).append("visible=");
        ((StringBuilder)object).append(n8 != 0);
        Object object2 = ((StringBuilder)object).toString();
        int n9 = 1;
        String string2 = null;
        com.transsion.baseui.activity.k.p(null, this, (String)object2, n9, null);
        object2 = (wm.n)this.getMViewBinding();
        if (object2 != null && (object2 = ((wm.n)object2).k) != null && (n8 = ((View)object2).getVisibility()) == 0) {
            object = com.transsion.baselib.helper.f.a;
            object2 = this.b;
            string2 = "";
            Object object3 = object2 == null ? string2 : object2;
            object2 = this.c;
            Object object4 = object2 == null ? string2 : object2;
            String string3 = "";
            String string4 = this.d;
            string2 = "memberdetail";
            ((com.transsion.baselib.helper.f)object).d(string2, (String)object3, (String)object4, string3, string4);
        }
        if ((n8 = this.o) != 0) {
            n8 = 0;
            object2 = null;
            this.o = false;
        } else {
            object2 = this.O0();
            ((MemberViewModel)object2).y();
        }
    }

    public void onUpdateUserInfo(UserInfo userInfo) {
        String string2 = "user";
        Intrinsics.h(userInfo, string2);
        boolean bl = this.b1();
        if (bl) {
            this.t1(userInfo);
        }
    }

    public final void p1(int n8) {
        Object object;
        Serializable serializable = this.g;
        if (serializable != null && (serializable = ((MemberDetail)serializable).getPointInfo()) != null) {
            ((PointInfo)serializable).setPoint(n8);
        }
        if ((object = this.O0().J()) != null && (object = ((SkuData)object).getSkuPointList()) != null) {
            this.h1((List)object);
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

    public final void showLoading() {
        this.N0().l0(this, "LoadingDialog");
    }
}

