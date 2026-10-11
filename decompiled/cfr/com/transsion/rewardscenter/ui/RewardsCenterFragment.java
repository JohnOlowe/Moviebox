/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenter.ui;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.BaseBundle;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.activity.ComponentActivity;
import androidx.activity.OnBackPressedDispatcher;
import androidx.activity.result.ActivityResult;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.text.t;
import androidx.core.text.u;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.LiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$l;
import androidx.recyclerview.widget.RecyclerView$m;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.RequestManager;
import com.bumptech.glide.request.RequestListener;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.google.android.material.imageview.ShapeableImageView;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.tn.lib.widget.R$mipmap;
import com.transsion.baseui.dialog.BaseMemberLoadingDialog;
import com.transsion.baseui.fragment.PageStatusFragment;
import com.transsion.baseui.util.o;
import com.transsion.member.MemberViewModel;
import com.transsion.member.adapter.l;
import com.transsion.member.adapter.l$a;
import com.transsion.memberapi.MemberTaskItem;
import com.transsion.memberapi.MemberTaskItemCheckInInfo;
import com.transsion.memberapi.MemberTaskItemInvite;
import com.transsion.memberapi.MemberTaskRewardInfo;
import com.transsion.memberapi.MemberTaskSubmitCheckInRes;
import com.transsion.rewardscenter.R$string;
import com.transsion.rewardscenter.model.RewardsCenterModel;
import com.transsion.rewardscenter.prize.PrizeListView;
import com.transsion.rewardscenter.redeem.RedeemView;
import com.transsion.rewardscenter.ui.FitStatusBarFragment;
import com.transsion.rewardscenter.ui.PhoneBottomSheetFragment;
import com.transsion.rewardscenter.ui.RewardsCenterFragment$a;
import com.transsion.rewardscenter.ui.RewardsCenterFragment$b;
import com.transsion.rewardscenter.ui.RewardsCenterFragment$c;
import com.transsion.rewardscenter.ui.RewardsCenterFragment$special$$inlined$viewModels$default$1;
import com.transsion.rewardscenter.ui.RewardsCenterFragment$special$$inlined$viewModels$default$2;
import com.transsion.rewardscenter.ui.RewardsCenterFragment$special$$inlined$viewModels$default$3;
import com.transsion.rewardscenter.ui.RewardsCenterFragment$special$$inlined$viewModels$default$4;
import com.transsion.rewardscenter.ui.a0;
import com.transsion.rewardscenter.ui.b0;
import com.transsion.rewardscenter.ui.c0;
import com.transsion.rewardscenter.ui.d0;
import com.transsion.rewardscenter.ui.e0;
import com.transsion.rewardscenter.ui.f0;
import com.transsion.rewardscenter.ui.g0;
import com.transsion.rewardscenter.ui.h0;
import com.transsion.rewardscenter.ui.i0;
import com.transsion.rewardscenter.ui.j0;
import com.transsion.rewardscenter.ui.k0;
import com.transsion.rewardscenter.ui.l0;
import com.transsion.rewardscenter.ui.m0;
import com.transsion.rewardscenter.ui.n0;
import com.transsion.rewardscenter.ui.o0;
import com.transsion.rewardscenter.ui.p0;
import com.transsion.rewardscenter.ui.q0;
import com.transsion.rewardscenter.ui.r0;
import com.transsion.rewardscenter.ui.s0;
import com.transsion.rewardscenter.ui.t0;
import com.transsion.rewardscenter.ui.u0;
import com.transsion.rewardscenter.ui.v;
import com.transsion.rewardscenter.ui.w;
import com.transsion.rewardscenter.ui.x;
import com.transsion.rewardscenter.ui.y;
import com.transsion.rewardscenter.ui.z;
import com.transsion.rewardscenter.utils.AppInstallBroadcastHelper;
import com.transsion.rewardscenter.utils.b;
import com.transsion.rewardscenter.utils.p;
import com.transsion.rewardscenter.utils.q;
import com.transsion.rewardscenter.view.PrizeFlowView;
import com.transsion.rewardscenter.view.RewardsCenterTaskView;
import com.transsion.rewardscenterapi.Banner;
import com.transsion.rewardscenterapi.DrawResult;
import com.transsion.rewardscenterapi.IRewardsCenterApi;
import com.transsion.rewardscenterapi.Lottery;
import com.transsion.rewardscenterapi.Redeem;
import com.transsion.rewardscenterapi.Rule;
import com.transsion.rewardscenterapi.SkuPoint;
import com.transsion.rewardscenterapi.Task;
import com.transsion.rewardscenterapi.TopUpType;
import com.transsion.rewardscenterapi.User;
import com.transsion.rewardscenterapi.UserPrize;
import com.transsnet.loginapi.ILoginApi;
import com.transsnet.loginapi.bean.UserInfo;
import dz.a;
import ej.f;
import ej.f$a;
import ej.f$b;
import f.j;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import jg.c;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Result$Companion;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.text.StringsKt;
import lg.a$a;
import vp.d;
import vp.h;

public final class RewardsCenterFragment
extends FitStatusBarFragment
implements a {
    public static final RewardsCenterFragment$a m;
    public static final int n;
    private String b;
    private String c;
    private boolean d;
    private SkuPoint e;
    private final Lazy f;
    private final Lazy g;
    private final Lazy h;
    private final Lazy i;
    private l j;
    private boolean k;
    private final androidx.activity.result.b l;

    static {
        RewardsCenterFragment$a rewardsCenterFragment$a;
        m = rewardsCenterFragment$a = new RewardsCenterFragment$a(null);
        n = 8;
    }

    public RewardsCenterFragment() {
        Object object = new RewardsCenterFragment$special$$inlined$viewModels$default$1(this);
        Object object2 = Reflection.b(RewardsCenterModel.class);
        Lambda lambda = new RewardsCenterFragment$special$$inlined$viewModels$default$2((Function0)object);
        Lambda lambda2 = new RewardsCenterFragment$special$$inlined$viewModels$default$3((Function0)object, this);
        this.f = object = FragmentViewModelLazyKt.a(this, (KClass)object2, lambda, lambda2);
        object = new RewardsCenterFragment$special$$inlined$viewModels$default$4(this);
        object2 = Reflection.b(MemberViewModel.class);
        super((Function0)object);
        super((Function0)object, this);
        this.g = object = FragmentViewModelLazyKt.a(this, (KClass)object2, lambda, lambda2);
        object = new t0();
        this.h = object = LazyKt.b((Function0)object);
        object = new u0();
        this.i = object = LazyKt.b((Function0)object);
        this.k = true;
        object = new j();
        object2 = new w(this);
        object = this.registerForActivityResult((f.a)object, (androidx.activity.result.a)object2);
        Intrinsics.g(object, "registerForActivityResult(...)");
        this.l = object;
    }

    public static /* synthetic */ Unit A0(RewardsCenterFragment rewardsCenterFragment, Task task2) {
        return RewardsCenterFragment.j1(rewardsCenterFragment, task2);
    }

    public static /* synthetic */ Unit B0(RewardsCenterFragment rewardsCenterFragment, Lottery lottery) {
        return RewardsCenterFragment.s1(rewardsCenterFragment, lottery);
    }

    private static final Unit B1(RewardsCenterFragment rewardsCenterFragment) {
        rewardsCenterFragment.V0();
        return Unit.a;
    }

    public static /* synthetic */ Unit C0(RewardsCenterFragment rewardsCenterFragment, Rule rule) {
        return RewardsCenterFragment.l1(rewardsCenterFragment, rule);
    }

    private final void C1() {
        Object object = this.getActivity();
        if (object != null && (object = ((FragmentActivity)object).getSupportFragmentManager()) != null) {
            androidx.lifecycle.u u8 = this.getViewLifecycleOwner();
            k0 k02 = new k0(this);
            String string2 = "treasure_wheel_result_dismissed";
            ((FragmentManager)object).G1(string2, u8, k02);
        }
    }

    public static /* synthetic */ Unit D0(RewardsCenterFragment rewardsCenterFragment, Boolean bl) {
        return RewardsCenterFragment.m1(rewardsCenterFragment, bl);
    }

    private static final void D1(RewardsCenterFragment rewardsCenterFragment, String string2, Bundle bundle) {
        String string3 = "<unused var>";
        Intrinsics.h(string2, string3);
        Intrinsics.h(bundle, string3);
        a$a.f(lg.a.a, "RewardsCenter", "--> TreasureWheelStateDialog dismissed", false, 4, null);
        RewardsCenterModel.j(rewardsCenterFragment.a1(), null, 1, null);
    }

    public static /* synthetic */ Unit E0(RewardsCenterFragment rewardsCenterFragment, String string2) {
        return RewardsCenterFragment.y1(rewardsCenterFragment, string2);
    }

    private final void E1(Lottery object) {
        if (object != null) {
            Object object2;
            boolean bl;
            Object object3 = ((Lottery)object).getPrizeFlows();
            if (object3 != null && !(bl = object3.isEmpty())) {
                object2 = (d)this.getMViewBinding();
                if (object2 != null && (object2 = ((d)object2).g) != null) {
                    ((PrizeFlowView)object2).setPrizeFlows((List)object3);
                }
                if ((object3 = (d)this.getMViewBinding()) != null && (object3 = ((d)object3).g) != null) {
                    jg.c.k((View)object3);
                }
            }
            if ((object3 = ((Lottery)object).getBanner()) != null && (object2 = ((Banner)object3).getImageUrl()) != null && !(bl = StringsKt.q0((CharSequence)object2)) && (bl = ((Banner)object3).getEnable())) {
                Object object4;
                this.e = object2 = ((Banner)object3).getSku();
                object2 = (d)this.getMViewBinding();
                if (object2 != null && (object2 = ((d)object2).h) != null) {
                    jg.c.k((View)object2);
                    object4 = ((View)object2).getLayoutParams();
                    ((ViewGroup.LayoutParams)object4).height = 0;
                    ((View)object2).setLayoutParams((ViewGroup.LayoutParams)object4);
                }
                if ((object2 = (d)this.getMViewBinding()) != null && (object2 = ((d)object2).c) != null) {
                    object4 = Glide.with(this);
                    object3 = ((Banner)object3).getImageUrl();
                    object3 = ((RequestManager)object4).load((String)object3);
                    object4 = new RewardsCenterFragment$c(this);
                    object3 = ((RequestBuilder)object3).listener((RequestListener)object4);
                    ((RequestBuilder)object3).into((ImageView)object2);
                }
            }
            if ((object = ((Lottery)object).getUserPrize()) != null) {
                boolean bl2;
                object3 = (d)this.getMViewBinding();
                if (object3 != null && (object3 = ((d)object3).j) != null) {
                    ((PrizeListView)object3).setData((UserPrize)object);
                }
                if ((object3 = ((UserPrize)object).getDrawChance()) != null || (object = (Collection)((UserPrize)object).getPrizeItems()) != null && !(bl2 = object.isEmpty())) {
                    object = (d)this.getMViewBinding();
                    if (object != null && (object = ((d)object).k) != null) {
                        jg.c.k((View)object);
                    }
                    object = "prize_list";
                    int n8 = 2;
                    bl = false;
                    object2 = null;
                    q.c((String)object, null, n8, null);
                }
            }
        }
    }

    public static /* synthetic */ Unit F0(RewardsCenterFragment rewardsCenterFragment, View view) {
        return RewardsCenterFragment.c1(rewardsCenterFragment, view);
    }

    private final void F1() {
        FragmentManager fragmentManager = this.getParentFragmentManager();
        androidx.lifecycle.u u8 = this.getViewLifecycleOwner();
        l0 l02 = new l0(this);
        fragmentManager.G1("phone_bottom_sheet_result", u8, l02);
    }

    public static /* synthetic */ Unit G0(RewardsCenterFragment rewardsCenterFragment, View view) {
        return RewardsCenterFragment.e1(rewardsCenterFragment, view);
    }

    private static final void G1(RewardsCenterFragment object, String object2, Bundle object3) {
        String string2;
        String string3;
        String string4 = "<unused var>";
        Intrinsics.h(object2, string4);
        Intrinsics.h(object3, "bundle");
        ((RewardsCenterFragment)object).W0();
        object2 = TopUpType.BANNER;
        int n8 = ((TopUpType)((Object)object2)).getValue();
        n8 = ((BaseBundle)object3).getInt("source", n8);
        String string5 = ((BaseBundle)object3).getString("number");
        Object object4 = "";
        if (string5 == null) {
            string5 = object4;
        }
        if ((string3 = ((BaseBundle)object3).getString("cc")) == null) {
            string3 = object4;
        }
        if ((object3 = ((BaseBundle)object3).getString(string2 = "iso")) != null) {
            object4 = object3;
        }
        object3 = com.transsion.rewardscenter.utils.b.a;
        ((b)object3).g(string3, (String)object4, string5);
        int n9 = ((TopUpType)((Object)object2)).getValue();
        if (n8 != n9 && n8 != (n9 = ((TopUpType)((Object)(object2 = TopUpType.REDEEM))).getValue())) {
            object2 = TopUpType.PHONE_CREDIT;
            n9 = ((TopUpType)((Object)object2)).getValue();
            if (n8 == n9) {
                object = ((RewardsCenterFragment)object).a1();
                ((RewardsCenterModel)object).B(string3, string5, (String)object4);
            }
        } else {
            object2 = ((RewardsCenterFragment)object).a1();
            object = ((Fragment)object).getActivity();
            object3 = "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity";
            Intrinsics.f(object, (String)object3);
            object = (AppCompatActivity)object;
            ((RewardsCenterModel)object2).y((AppCompatActivity)object, string5, n8);
        }
    }

    public static /* synthetic */ ILoginApi H0() {
        return RewardsCenterFragment.loginApi_delegate$lambda$1();
    }

    private final void H1(User object) {
        boolean bl;
        Object object2;
        int n8;
        Object object3 = (d)this.getMViewBinding();
        if (object3 != null && (object3 = ((d)object3).f) != null && (object3 = ((h)object3).g) != null) {
            n8 = ((User)object).getPoint();
            object2 = this.X0(n8);
            ((TextView)object3).setText((CharSequence)object2);
        }
        if (bl = ((User)object).isLogin()) {
            object3 = ((User)object).getNickname();
            if (object3 == null) {
                object3 = "";
            }
        } else {
            object3 = "Log in";
        }
        object2 = androidx.core.text.a.c();
        Object object4 = u.a;
        object3 = ((androidx.core.text.a)object2).m((String)object3, (t)object4);
        object2 = (d)this.getMViewBinding();
        if (object2 != null && (object2 = ((d)object2).f) != null && (object2 = ((h)object2).f) != null) {
            ((TextView)object2).setText((CharSequence)object3);
        }
        if ((object = ((User)object).getAvatar()) != null && (object3 = (d)this.getMViewBinding()) != null && (object3 = ((d)object3).f) != null && (object3 = ((h)object3).c) != null) {
            object2 = ej.f.a;
            object4 = this.requireContext();
            String string2 = "requireContext(...)";
            Intrinsics.g(object4, string2);
            object2 = ((f$a)object2).m((Context)object4);
            object = ((f$b)object2).g((String)object);
            n8 = R$mipmap.profile_default_avatar;
            object = ((f$b)object).i(n8);
            ((f$b)object).d((ImageView)object3);
        }
    }

    public static /* synthetic */ void I0(RewardsCenterFragment rewardsCenterFragment, String string2, Bundle bundle) {
        RewardsCenterFragment.D1(rewardsCenterFragment, string2, bundle);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final void I1() {
        Throwable throwable2;
        block6: {
            Object object;
            block5: {
                try {
                    object = Result.Companion;
                    object = this.getLoginApi();
                    if (object == null) break block5;
                    object.p(this);
                }
                catch (Throwable throwable2) {
                    break block6;
                }
            }
            if ((object = this.getLoginApi()) != null) {
                object.g(this);
            }
            if ((object = this.getLoginApi()) != null) {
                Context context = this.requireContext();
                String string2 = "requireContext(...)";
                Intrinsics.g(context, string2);
                object.j(context);
                object = Unit.a;
            } else {
                object = null;
            }
            Result.constructor-impl(object);
            return;
        }
        Result$Companion result$Companion = Result.Companion;
        Object object = ResultKt.a(throwable2);
        Result.constructor-impl(object);
    }

    public static /* synthetic */ void J0(RewardsCenterFragment rewardsCenterFragment, String string2, Bundle bundle) {
        RewardsCenterFragment.G1(rewardsCenterFragment, string2, bundle);
    }

    public static /* synthetic */ Unit K0(RewardsCenterFragment rewardsCenterFragment, User user) {
        return RewardsCenterFragment.t1(rewardsCenterFragment, user);
    }

    public static /* synthetic */ void K1(RewardsCenterFragment rewardsCenterFragment, TopUpType topUpType, SkuPoint skuPoint, int n8, Object object) {
        if ((n8 &= 2) != 0) {
            skuPoint = null;
        }
        rewardsCenterFragment.J1(topUpType, skuPoint);
    }

    public static /* synthetic */ void L0(RewardsCenterFragment rewardsCenterFragment) {
        RewardsCenterFragment.T0(rewardsCenterFragment);
    }

    public static /* synthetic */ Unit M0(RewardsCenterFragment rewardsCenterFragment, Pair pair) {
        return RewardsCenterFragment.r1(rewardsCenterFragment, pair);
    }

    public static /* synthetic */ void N0(RewardsCenterFragment rewardsCenterFragment, View view) {
        RewardsCenterFragment.h1(rewardsCenterFragment, view);
    }

    public static /* synthetic */ BaseMemberLoadingDialog O0() {
        return RewardsCenterFragment.w1();
    }

    public static /* synthetic */ void P0(RewardsCenterFragment rewardsCenterFragment, ActivityResult activityResult) {
        RewardsCenterFragment.U0(rewardsCenterFragment, activityResult);
    }

    public static /* synthetic */ Unit Q0(RewardsCenterFragment rewardsCenterFragment) {
        return RewardsCenterFragment.B1(rewardsCenterFragment);
    }

    public static /* synthetic */ void R0(RewardsCenterFragment rewardsCenterFragment) {
        RewardsCenterFragment.k1(rewardsCenterFragment);
    }

    private final void S0() {
        Object object = this.getActivity();
        if (object != null && (object = ((Activity)object).getIntent()) != null) {
            boolean bl;
            v v8 = null;
            String string2 = "extra_rewards_center_scroll_bottom";
            boolean bl2 = ((Intent)object).getBooleanExtra(string2, false);
            if (bl2 == (bl = true)) {
                object = (d)this.getMViewBinding();
                if (object != null && (object = ((d)object).e) != null) {
                    v8 = new v(this);
                    long l8 = 500L;
                    ((View)object).postDelayed(v8, l8);
                }
                if ((object = this.getActivity()) != null && (object = ((Activity)object).getIntent()) != null) {
                    ((Intent)object).removeExtra(string2);
                }
            }
        }
    }

    private static final void T0(RewardsCenterFragment object) {
        if ((object = (d)((PageStatusFragment)object).getMViewBinding()) != null && (object = ((d)object).q) != null) {
            int n8 = 130;
            ((NestedScrollView)object).fullScroll(n8);
        }
    }

    private static final void U0(RewardsCenterFragment object, ActivityResult object2) {
        Object object3 = "it";
        Intrinsics.h(object2, (String)object3);
        int bl = ((ActivityResult)object2).getResultCode();
        int n8 = -1;
        if (bl == n8) {
            object2 = super.a1().q();
            object3 = super.a1();
            ((RewardsCenterModel)object3).A(null);
            if (object2 != null && (object3 = (d)((PageStatusFragment)object).getMViewBinding()) != null && (object3 = ((d)object3).j) != null) {
                ((PrizeListView)object3).markClaimed((String)object2);
            }
            int n9 = R$string.success_claim;
            object = ((Fragment)object).getString(n9);
            object2 = "getString(...)";
            Intrinsics.g(object, (String)object2);
            boolean bl2 = true;
            p.a(bl2, (String)object);
        } else {
            object = super.a1();
            ((RewardsCenterModel)object).A(null);
        }
    }

    private final void W0() {
        Object object = this.getParentFragmentManager();
        String string2 = "PhoneBottomSheetFragment";
        boolean bl = (object = ((FragmentManager)object).k0(string2)) instanceof PhoneBottomSheetFragment;
        if ((object = bl ? (PhoneBottomSheetFragment)object : null) == null) {
            return;
        }
        ((BottomSheetDialogFragment)object).dismissAllowingStateLoss();
    }

    private final String X0(int n8) {
        Object object;
        int n9 = 1;
        int n10 = 1000;
        if (n8 < n10) {
            object = String.valueOf(n8);
        } else {
            int n11 = 10000;
            if (n8 < n11) {
                object = n8;
                Object[] objectArray = new Object[n9];
                n11 = 0;
                objectArray[0] = object;
                object = Arrays.copyOf(objectArray, n9);
                object = String.format("%,d", object);
                String string2 = "format(...)";
                Intrinsics.g(object, string2);
            } else {
                n9 = 1000000;
                if (n8 < n9) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(n8 /= n10);
                    stringBuilder.append("k");
                    object = stringBuilder.toString();
                } else {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(n8 /= n9);
                    stringBuilder.append("M");
                    object = stringBuilder.toString();
                }
            }
        }
        return object;
    }

    private final BaseMemberLoadingDialog Y0() {
        return (BaseMemberLoadingDialog)this.h.getValue();
    }

    private final MemberViewModel Z0() {
        return (MemberViewModel)this.g.getValue();
    }

    private final RewardsCenterModel a1() {
        return (RewardsCenterModel)this.f.getValue();
    }

    private static final Unit c1(RewardsCenterFragment object, View object2) {
        String string2 = "it";
        Intrinsics.h(object2, string2);
        object2 = ((Fragment)object).getParentFragmentManager();
        ((FragmentManager)object2).g1();
        object = ((Fragment)object).getActivity();
        if (object != null && (object = ((ComponentActivity)object).getOnBackPressedDispatcher()) != null) {
            ((OnBackPressedDispatcher)object).l();
        }
        return Unit.a;
    }

    private static final Unit d1(RewardsCenterFragment rewardsCenterFragment, View view) {
        Intrinsics.h(view, "it");
        rewardsCenterFragment.z1();
        return Unit.a;
    }

    private static final Unit e1(RewardsCenterFragment rewardsCenterFragment, View view) {
        Intrinsics.h(view, "it");
        rewardsCenterFragment.z1();
        return Unit.a;
    }

    private static final Unit f1(RewardsCenterFragment rewardsCenterFragment, View view) {
        Intrinsics.h(view, "it");
        rewardsCenterFragment.x1();
        return Unit.a;
    }

    private static final Unit g1(RewardsCenterFragment object, View view) {
        String string2 = "it";
        Intrinsics.h(view, string2);
        object = (d)((PageStatusFragment)object).getMViewBinding();
        if (object != null && (object = ((d)object).o) != null) {
            ((RewardsCenterTaskView)object).scrollToSelf();
        }
        return Unit.a;
    }

    private final ILoginApi getLoginApi() {
        return (ILoginApi)this.i.getValue();
    }

    private static final void h1(RewardsCenterFragment rewardsCenterFragment, View object) {
        boolean bl;
        object = rewardsCenterFragment.a1().w();
        if (object != null && !(bl = ((User)object).isLogin())) {
            rewardsCenterFragment.I1();
        }
    }

    private static final Unit i1(RewardsCenterFragment object, Redeem object2) {
        if (object2 != null) {
            int n8;
            Object object3 = (d)((PageStatusFragment)object).getMViewBinding();
            if (object3 != null && (object3 = ((d)object3).m) != null) {
                ((RedeemView)object3).setRedeemData((Redeem)object2);
            }
            if ((object3 = ((Redeem)object2).getLotteryPrize()) != null || (object2 = (Collection)((Redeem)object2).getSkuPointList()) != null && (n8 = object2.isEmpty()) == 0) {
                if ((object = (d)((PageStatusFragment)object).getMViewBinding()) != null && (object = ((d)object).l) != null) {
                    jg.c.k((View)object);
                }
                object = "redeem_rewards";
                n8 = 2;
                object3 = null;
                q.c((String)object, null, n8, null);
            }
        }
        return Unit.a;
    }

    private static final Unit j1(RewardsCenterFragment rewardsCenterFragment, Task object) {
        if (object != null) {
            Object object2 = (d)rewardsCenterFragment.getMViewBinding();
            if (object2 != null && (object2 = ((d)object2).o) != null) {
                ((RewardsCenterTaskView)object2).setTaskData((Task)object);
            }
            if ((object = (d)rewardsCenterFragment.getMViewBinding()) != null && (object = ((d)object).n) != null) {
                jg.c.k((View)object);
            }
            object = "earn_points";
            int n8 = 2;
            q.c((String)object, null, n8, null);
            boolean bl = rewardsCenterFragment.d;
            if (bl && (object = (d)rewardsCenterFragment.getMViewBinding()) != null && (object = ((d)object).o) != null) {
                object2 = new m0(rewardsCenterFragment);
                long l8 = 500L;
                ((View)object).postDelayed((Runnable)object2, l8);
            }
        }
        return Unit.a;
    }

    private static final void k1(RewardsCenterFragment object) {
        if ((object = (d)((PageStatusFragment)object).getMViewBinding()) != null && (object = ((d)object).o) != null) {
            ((RewardsCenterTaskView)object).scrollToSelf();
        }
    }

    private static final Unit l1(RewardsCenterFragment object, Rule object2) {
        block7: {
            block9: {
                block8: {
                    int n8;
                    int n9;
                    Object object3;
                    Object e9;
                    boolean bl;
                    Object object4;
                    if (object2 == null) break block7;
                    Object object5 = ((Rule)object2).getTerms();
                    if (object5 != null) {
                        object5 = (Iterable)object5;
                        object4 = new ArrayList();
                        object5 = object5.iterator();
                        while (bl = object5.hasNext()) {
                            e9 = object5.next();
                            object3 = e9;
                            object3 = (String)e9;
                            n9 = object3.length();
                            if (n9 <= 0) continue;
                            object4.add(e9);
                        }
                    } else {
                        object4 = null;
                    }
                    if (object4 != null && (n8 = object4.size()) == 0) break block7;
                    if ((object2 = ((Rule)object2).getTerms()) == null) break block8;
                    object5 = object2;
                    object5 = (Iterable)object2;
                    int n10 = 62;
                    object4 = "\n";
                    bl = false;
                    e9 = null;
                    n9 = 0;
                    object3 = null;
                    object2 = CollectionsKt.s0((Iterable)object5, (CharSequence)object4, null, null, 0, null, null, n10, null);
                    if (object2 != null) break block9;
                }
                object2 = "";
            }
            if ((object = (d)((PageStatusFragment)object).getMViewBinding()) != null && (object = ((d)object).t) != null) {
                ((TextView)object).setText((CharSequence)object2);
            }
        }
        return Unit.a;
    }

    private static final ILoginApi loginApi_delegate$lambda$1() {
        Object[] objectArray = new Object[]{};
        return (ILoginApi)TheRouter.d(ILoginApi.class, objectArray);
    }

    private static final Unit m1(RewardsCenterFragment rewardsCenterFragment, Boolean bl) {
        boolean bl2 = bl;
        if (bl2) {
            rewardsCenterFragment.showLoading();
        } else {
            rewardsCenterFragment.V0();
        }
        return Unit.a;
    }

    private static final Unit n1(RewardsCenterFragment rewardsCenterFragment, Pair object) {
        if (object == null) {
            return Unit.a;
        }
        rewardsCenterFragment.a1().m().n(null);
        String string2 = (String)((Pair)object).getFirst();
        boolean bl = Intrinsics.c(string2, "400");
        String string3 = "getString(...)";
        if (bl) {
            if ((object = (String)((Pair)object).getSecond()) == null) {
                int n8 = R$string.claim_failed;
                object = rewardsCenterFragment.getString(n8);
                Intrinsics.g(object, string3);
            }
        } else {
            int n9 = R$string.claim_failed;
            object = rewardsCenterFragment.getString(n9);
            Intrinsics.g(object, string3);
        }
        p.a(false, (String)object);
        return Unit.a;
    }

    private static final Unit o1(RewardsCenterFragment object, Pair object2) {
        if (object2 == null) {
            return Unit.a;
        }
        String string2 = (String)((Pair)object2).component1();
        object2 = (Boolean)((Pair)object2).component2();
        boolean bl = (Boolean)object2;
        androidx.lifecycle.b0 b02 = super.a1().n();
        b02.n(null);
        if (bl) {
            object2 = (d)((PageStatusFragment)object).getMViewBinding();
            if (object2 != null && (object2 = ((d)object2).j) != null) {
                ((PrizeListView)object2).markClaimed(string2);
            }
            int n8 = R$string.success_claim;
            object = ((Fragment)object).getString(n8);
            object2 = "getString(...)";
            Intrinsics.g(object, (String)object2);
            boolean bl2 = true;
            p.a(bl2, (String)object);
        } else if ((object = (d)((PageStatusFragment)object).getMViewBinding()) != null && (object = ((d)object).j) != null) {
            ((PrizeListView)object).markTopUp(string2);
        }
        object = new Object[]{};
        object2 = IRewardsCenterApi.class;
        object = (IRewardsCenterApi)TheRouter.d(object2, (Object[])object);
        if (object != null) {
            object.d();
        }
        return Unit.a;
    }

    private static final Unit p1(RewardsCenterFragment rewardsCenterFragment, List collection) {
        l l8 = rewardsCenterFragment.j;
        if (l8 != null) {
            collection = collection;
            l8.n1(collection);
        }
        rewardsCenterFragment.S0();
        return Unit.a;
    }

    private static final Unit q1(RewardsCenterFragment object, zm.d object2) {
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
                                object5 = ((RewardsCenterFragment)object).j;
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
                        int n11 = ((zm.d)object2).a();
                        object6 = ((zm.d)object2).d();
                        if ((object2 = ((zm.d)object2).b()) == null) break block8;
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
            if ((object = ((RewardsCenterFragment)object).j) != null) {
                ((RecyclerView$Adapter)object).notifyDataSetChanged();
            }
        }
        return Unit.a;
    }

    private static final Unit r1(RewardsCenterFragment object, Pair serializable) {
        Object object2 = ((RewardsCenterFragment)object).j;
        if (object2 != null && (object2 = ((BaseQuickAdapter)object2).getData()) != null) {
            Object object3;
            int n8;
            block9: {
                object2 = ((Iterable)object2).iterator();
                while ((n8 = object2.hasNext()) != 0) {
                    int n9;
                    int n10;
                    Object object4 = object3 = object2.next();
                    object4 = ((MemberTaskItem)object3).getTaskSubType();
                    if (object4 == null || (n10 = ((Integer)object4).intValue()) != (n9 = 8)) continue;
                    break block9;
                }
                n8 = 0;
                object3 = null;
            }
            object3 = (MemberTaskItem)object3;
            if (object3 != null) {
                object2 = (Number)((Pair)serializable).getFirst();
                int n11 = ((Number)object2).intValue();
                if ((serializable = (MemberTaskSubmitCheckInRes)((Pair)serializable).getSecond()) != null) {
                    if ((object3 = ((MemberTaskItem)object3).getCheckInList()) != null && (object2 = (MemberTaskItemCheckInInfo)object3.get(n11)) != null) {
                        n8 = 1;
                        ((MemberTaskItemCheckInInfo)object2).setHasCheckIn(n8 != 0);
                    }
                    if ((n11 = ((MemberTaskSubmitCheckInRes)serializable).getRewardType()) == (n8 = 2)) {
                        object2 = super.a1().w();
                        if (object2 != null) {
                            n11 = ((User)object2).getPoint();
                        } else {
                            n11 = 0;
                            object2 = null;
                        }
                        int n12 = ((MemberTaskSubmitCheckInRes)serializable).getRewardAmount();
                        object3 = super.a1();
                        ((RewardsCenterModel)object3).C(n11 += n12);
                    }
                }
                if ((object = ((RewardsCenterFragment)object).j) != null) {
                    ((RecyclerView$Adapter)object).notifyDataSetChanged();
                }
            }
        }
        return Unit.a;
    }

    public static /* synthetic */ Unit s0(RewardsCenterFragment rewardsCenterFragment, List list2) {
        return RewardsCenterFragment.p1(rewardsCenterFragment, list2);
    }

    private static final Unit s1(RewardsCenterFragment rewardsCenterFragment, Lottery lottery) {
        rewardsCenterFragment.E1(lottery);
        return Unit.a;
    }

    public static /* synthetic */ Unit t0(RewardsCenterFragment rewardsCenterFragment, Redeem redeem2) {
        return RewardsCenterFragment.i1(rewardsCenterFragment, redeem2);
    }

    private static final Unit t1(RewardsCenterFragment rewardsCenterFragment, User user) {
        if (user != null) {
            rewardsCenterFragment.H1(user);
        }
        return Unit.a;
    }

    public static /* synthetic */ Unit u0(RewardsCenterFragment rewardsCenterFragment, View view) {
        return RewardsCenterFragment.g1(rewardsCenterFragment, view);
    }

    public static /* synthetic */ Unit v0(RewardsCenterFragment rewardsCenterFragment, Pair pair) {
        return RewardsCenterFragment.n1(rewardsCenterFragment, pair);
    }

    private final void v1(String string2) {
        Object object = TheRouter.c("/rewards/claim_reward");
        Context context = this.requireContext();
        object = ((Navigator)object).l(context);
        ((Intent)object).putExtra("prize_id", string2);
        this.l.a(object);
    }

    public static /* synthetic */ Unit w0(RewardsCenterFragment rewardsCenterFragment, View view) {
        return RewardsCenterFragment.d1(rewardsCenterFragment, view);
    }

    private static final BaseMemberLoadingDialog w1() {
        BaseMemberLoadingDialog baseMemberLoadingDialog = new BaseMemberLoadingDialog();
        return baseMemberLoadingDialog;
    }

    public static /* synthetic */ Unit x0(RewardsCenterFragment rewardsCenterFragment, Pair pair) {
        return RewardsCenterFragment.o1(rewardsCenterFragment, pair);
    }

    private final void x1() {
        Object object = this.a1().w();
        if (object != null) {
            Object object2;
            Object object3;
            boolean bl = ((User)object).isLogin();
            if (bl) {
                object3 = TopUpType.BANNER;
                object2 = this.e;
                this.J1((TopUpType)((Object)object3), (SkuPoint)object2);
            } else {
                this.I1();
            }
            object3 = new HashMap();
            boolean bl2 = ((User)object).isLogin();
            object = bl2 ? "1" : "0";
            object2 = "is_login";
            object3.put(object2, object);
            object = "banner";
            q.a((String)object, (Map)object3);
        }
    }

    public static /* synthetic */ Unit y0(RewardsCenterFragment rewardsCenterFragment, View view) {
        return RewardsCenterFragment.f1(rewardsCenterFragment, view);
    }

    private static final Unit y1(RewardsCenterFragment object, String string2) {
        String string3 = "it";
        Intrinsics.h(string2, string3);
        object = (d)((PageStatusFragment)object).getMViewBinding();
        if (object != null && (object = ((d)object).o) != null) {
            ((RewardsCenterTaskView)object).onPackageInstall(string2);
        }
        return Unit.a;
    }

    public static /* synthetic */ Unit z0(RewardsCenterFragment rewardsCenterFragment, zm.d d9) {
        return RewardsCenterFragment.q1(rewardsCenterFragment, d9);
    }

    private final void z1() {
        Navigator navigator = TheRouter.c("/member/point_history");
        Context context = this.requireContext();
        Navigator.x(navigator, context, null, 2, null);
    }

    public final void A1() {
        this.showLoading();
        RewardsCenterModel rewardsCenterModel = this.a1();
        x x8 = new x(this);
        rewardsCenterModel.i(x8);
        this.Z0().y();
    }

    public final void J1(TopUpType object, SkuPoint linkedHashMap) {
        Intrinsics.h(object, "topUpType");
        Object object2 = this.getParentFragmentManager();
        String string2 = "PhoneBottomSheetFragment";
        object2 = ((FragmentManager)object2).k0(string2);
        if (object2 != null) {
            return;
        }
        linkedHashMap = PhoneBottomSheetFragment.e.a((TopUpType)((Object)object), (SkuPoint)((Object)linkedHashMap));
        object2 = this.getParentFragmentManager();
        ((DialogFragment)((Object)linkedHashMap)).show((FragmentManager)object2, string2);
        linkedHashMap = new LinkedHashMap<String, TopUpType>();
        object = String.valueOf(object.getValue());
        linkedHashMap.put("source", (TopUpType)((Object)object));
        q.b("payment", linkedHashMap);
    }

    public final void V0() {
        Object object = Result.Companion;
        object = this.Y0();
        ((DialogFragment)object).dismissAllowingStateLoss();
        object = Unit.a;
        try {
            Result.constructor-impl(object);
        }
        catch (Throwable throwable) {
            Object object2 = ResultKt.a(throwable);
            Result.constructor-impl(object2);
        }
    }

    public d b1(LayoutInflater object) {
        Intrinsics.h(object, "inflater");
        object = vp.d.c((LayoutInflater)object);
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
        Object object2 = (d)this.getMViewBinding();
        if (object2 != null && (object = ((d)object2).b) != null) {
            function1 = new n0(this);
            n8 = 1;
            l8 = 0L;
            jg.c.c((View)object, l8, function1, n8, null);
        }
        if ((object2 = (d)this.getMViewBinding()) != null && (object2 = ((d)object2).f) != null && (object = ((h)object2).b) != null) {
            function1 = new o0(this);
            n8 = 1;
            l8 = 0L;
            jg.c.c((View)object, l8, function1, n8, null);
        }
        if ((object2 = (d)this.getMViewBinding()) != null && (object2 = ((d)object2).f) != null && (object = ((h)object2).g) != null) {
            function1 = new p0(this);
            n8 = 1;
            l8 = 0L;
            jg.c.c((View)object, l8, function1, n8, null);
        }
        if ((object2 = (d)this.getMViewBinding()) != null && (object = ((d)object2).c) != null) {
            function1 = new q0(this);
            n8 = 1;
            l8 = 0L;
            jg.c.c((View)object, l8, function1, n8, null);
        }
        if ((object2 = (d)this.getMViewBinding()) != null && (object2 = ((d)object2).f) != null && (object = ((h)object2).e) != null) {
            function1 = new r0(this);
            n8 = 1;
            l8 = 0L;
            jg.c.c((View)object, l8, function1, n8, null);
        }
        object2 = o.a;
        object = (d)this.getMViewBinding();
        ShapeableImageView shapeableImageView = null;
        object = object != null && (object = ((d)object).f) != null ? ((h)object).f : null;
        View[] viewArray = (d)this.getMViewBinding();
        if (viewArray != null && (viewArray = viewArray.f) != null) {
            shapeableImageView = viewArray.c;
        }
        viewArray = new View[]{object, shapeableImageView};
        object = new s0(this);
        ((o)object2).a(viewArray, (View.OnClickListener)object);
    }

    public void initViewData() {
        super.initViewData();
        Object object = this.getViewLifecycleOwner();
        Object object2 = "getViewLifecycleOwner(...)";
        Intrinsics.g(object, (String)object2);
        Object object3 = this.a1();
        WeakReference<RewardsCenterFragment> weakReference = new WeakReference<RewardsCenterFragment>(this);
        Object object4 = this.getViewLifecycleOwner();
        Intrinsics.g(object4, (String)object2);
        object4 = androidx.lifecycle.v.a((androidx.lifecycle.u)object4);
        Object object5 = new wp.a((androidx.lifecycle.u)object, (RewardsCenterModel)object3, weakReference, (kotlinx.coroutines.n0)object4);
        object = (d)this.getMViewBinding();
        if (object != null && (object = ((d)object).m) != null) {
            ((RedeemView)object).setCtxConfig((wp.a)object5);
        }
        if ((object = (d)this.getMViewBinding()) != null && (object = ((d)object).o) != null) {
            ((RewardsCenterTaskView)object).setCtxConfig((wp.a)object5);
        }
        if ((object = (d)this.getMViewBinding()) != null && (object = ((d)object).j) != null) {
            ((PrizeListView)object).setCtxConfig((wp.a)object5);
        }
        if ((object5 = (d)this.getMViewBinding()) != null && (object5 = ((d)object5).e) != null) {
            object3 = ((View)object5).getContext();
            int n8 = 1;
            object4 = null;
            object = new LinearLayoutManager((Context)object3, n8, false);
            ((RecyclerView)object5).setLayoutManager((RecyclerView$m)object);
            object = new l$a();
            ((RecyclerView)object5).addItemDecoration((RecyclerView$l)object);
            object3 = this.getViewLifecycleOwner();
            Intrinsics.g(object3, (String)object2);
            object2 = this.Z0();
            this.j = object = new l((androidx.lifecycle.u)object3, (MemberViewModel)object2, this);
            ((RecyclerView)object5).setAdapter((RecyclerView$Adapter)object);
        }
    }

    public void initViewModel() {
        LiveData liveData = this.a1().p();
        androidx.lifecycle.u u8 = this.getViewLifecycleOwner();
        Function1 function1 = new y(this);
        RewardsCenterFragment$b rewardsCenterFragment$b = new RewardsCenterFragment$b(function1);
        liveData.j(u8, rewardsCenterFragment$b);
        liveData = this.a1().x();
        u8 = this.getViewLifecycleOwner();
        function1 = new a0(this);
        rewardsCenterFragment$b = new RewardsCenterFragment$b(function1);
        liveData.j(u8, rewardsCenterFragment$b);
        liveData = this.a1().r();
        u8 = this.getViewLifecycleOwner();
        function1 = new b0(this);
        rewardsCenterFragment$b = new RewardsCenterFragment$b(function1);
        liveData.j(u8, rewardsCenterFragment$b);
        liveData = this.a1().v();
        u8 = this.getViewLifecycleOwner();
        function1 = new c0(this);
        rewardsCenterFragment$b = new RewardsCenterFragment$b(function1);
        liveData.j(u8, rewardsCenterFragment$b);
        liveData = this.a1().t();
        u8 = this.getViewLifecycleOwner();
        function1 = new d0(this);
        rewardsCenterFragment$b = new RewardsCenterFragment$b(function1);
        liveData.j(u8, rewardsCenterFragment$b);
        liveData = this.a1().o();
        u8 = this.getViewLifecycleOwner();
        function1 = new e0(this);
        rewardsCenterFragment$b = new RewardsCenterFragment$b(function1);
        liveData.j(u8, rewardsCenterFragment$b);
        liveData = this.a1().m();
        u8 = this.getViewLifecycleOwner();
        function1 = new f0(this);
        rewardsCenterFragment$b = new RewardsCenterFragment$b(function1);
        liveData.j(u8, rewardsCenterFragment$b);
        liveData = this.a1().n();
        u8 = this.getViewLifecycleOwner();
        function1 = new h0(this);
        rewardsCenterFragment$b = new RewardsCenterFragment$b(function1);
        liveData.j(u8, rewardsCenterFragment$b);
        liveData = this.Z0().N();
        u8 = this.getViewLifecycleOwner();
        function1 = new i0(this);
        rewardsCenterFragment$b = new RewardsCenterFragment$b(function1);
        liveData.j(u8, rewardsCenterFragment$b);
        liveData = this.Z0().M();
        u8 = this.getViewLifecycleOwner();
        function1 = new j0(this);
        rewardsCenterFragment$b = new RewardsCenterFragment$b(function1);
        liveData.j(u8, rewardsCenterFragment$b);
        liveData = this.Z0().L();
        u8 = this.getViewLifecycleOwner();
        function1 = new z(this);
        rewardsCenterFragment$b = new RewardsCenterFragment$b(function1);
        liveData.j(u8, rewardsCenterFragment$b);
        this.F1();
        this.C1();
    }

    protected View n0() {
        Object object = (d)this.getMViewBinding();
        object = object != null ? ((d)object).s : null;
        return object;
    }

    public hj.b newLogViewConfig() {
        int n8 = 2;
        String string2 = null;
        hj.b b9 = new hj.b("rewards_center", false, n8, null);
        HashMap hashMap = b9.g();
        String string3 = "me";
        hashMap.put("user_status", string3);
        hashMap = b9.g();
        Object object = this.getLoginApi();
        if (object != null && (object = object.i()) != null) {
            string2 = ((UserInfo)object).getUserId();
        }
        object = String.valueOf(string2);
        hashMap.put("user_id", object);
        return b9;
    }

    protected View o0() {
        Object object = (d)this.getMViewBinding();
        object = object != null ? ((d)object).q : null;
        return object;
    }

    public void onCreate(Bundle object) {
        Object object2;
        Object object3;
        super.onCreate((Bundle)object);
        object = this.getArguments();
        if (object != null) {
            boolean bl;
            String string2;
            object3 = "source";
            object2 = ((BaseBundle)object).getString((String)object3);
            this.b = object2;
            object2 = "scene_id";
            this.c = string2 = ((BaseBundle)object).getString((String)object2);
            string2 = "is_from_ad_task";
            this.d = bl = ((BaseBundle)object).getBoolean(string2, false);
            object = this.getLogViewConfig();
            if (object != null && (object = ((hj.b)object).g()) != null) {
                string2 = this.b;
                object = ((HashMap)object).put(object3, string2);
            }
            if ((object = this.getLogViewConfig()) != null && (object = ((hj.b)object).g()) != null) {
                object3 = this.c;
                object = (String)((HashMap)object).put(object2, object3);
            }
        }
        if ((object = this.getLogViewConfig()) != null) {
            boolean bl = true;
            ((hj.b)object).k(bl);
        }
        object = AppInstallBroadcastHelper.a;
        object3 = this.requireContext();
        Intrinsics.g(object3, "requireContext(...)");
        object2 = new g0(this);
        ((AppInstallBroadcastHelper)object).a((Context)object3, (Function1)object2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void onDestroy() {
        Throwable throwable2;
        Object object;
        block6: {
            Object object2;
            block5: {
                block4: {
                    super.onDestroy();
                    object2 = AppInstallBroadcastHelper.a;
                    object = this.requireContext();
                    String string2 = "requireContext(...)";
                    Intrinsics.g(object, string2);
                    ((AppInstallBroadcastHelper)object2).b((Context)object);
                    object2 = (d)this.getMViewBinding();
                    if (object2 != null && (object2 = ((d)object2).g) != null) {
                        ((PrizeFlowView)object2).destroy();
                    }
                    if ((object2 = (d)this.getMViewBinding()) != null && (object2 = ((d)object2).o) != null) {
                        ((RewardsCenterTaskView)object2).destroy();
                    }
                    try {
                        object2 = Result.Companion;
                        object2 = this.getLoginApi();
                        if (object2 == null) break block4;
                        object2.p(this);
                        object2 = Unit.a;
                        break block5;
                    }
                    catch (Throwable throwable2) {
                        break block6;
                    }
                }
                object2 = null;
            }
            Result.constructor-impl(object2);
            return;
        }
        object = Result.Companion;
        Object object3 = ResultKt.a(throwable2);
        Result.constructor-impl(object3);
    }

    public void onLogin(UserInfo userInfo) {
        Intrinsics.h(userInfo, "user");
        dz.a$a.a(this, userInfo);
        RewardsCenterModel.j(this.a1(), null, 1, null);
    }

    public void onLogout() {
        dz.a$a.b(this);
    }

    public void onPause() {
        super.onPause();
        Object object = (d)this.getMViewBinding();
        if (object != null && (object = ((d)object).o) != null) {
            ((RewardsCenterTaskView)object).onPause();
        }
    }

    public void onResume() {
        Object object;
        super.onResume();
        boolean bl = this.k;
        if (bl) {
            bl = false;
            object = null;
            this.k = false;
            this.A1();
        } else {
            object = this.Z0();
            ((MemberViewModel)object).y();
        }
        object = this.j;
        if (object != null) {
            ((RecyclerView$Adapter)object).notifyDataSetChanged();
        }
        this.S0();
        object = (d)this.getMViewBinding();
        if (object != null && (object = ((d)object).o) != null) {
            ((RewardsCenterTaskView)object).onResume();
        }
    }

    public void onUpdateUserInfo(UserInfo userInfo) {
        dz.a$a.c(this, userInfo);
    }

    public void retryLoadData() {
    }

    public final void showLoading() {
        this.Y0().l0(this, "LoadingDialog");
    }

    public final void u1(DrawResult object) {
        int n8;
        int n9;
        Intrinsics.h(object, "drawResult");
        Object object2 = this.a1().w();
        if (object2 != null && (n9 = ((User)object2).isLogin()) == (n8 = 1)) {
            object2 = ((DrawResult)object).getDrawResultId();
            if (object2 != null) {
                Object object3 = this.a1();
                ((RewardsCenterModel)object3).A((String)object2);
                object = ((DrawResult)object).getPrizeType();
                if (object != null) {
                    int n10;
                    n8 = ((String)object).hashCode();
                    if (n8 != (n10 = -277650678)) {
                        n10 = -206450473;
                        if (n8 != n10) {
                            boolean bl;
                            n10 = 84989;
                            if (n8 == n10 && (bl = ((String)object).equals(object3 = "VIP"))) {
                                object = this.a1();
                                ((RewardsCenterModel)object).f((String)object2);
                            }
                        } else {
                            object3 = "PHYSICAL";
                            boolean bl = ((String)object).equals(object3);
                            if (bl) {
                                this.v1((String)object2);
                            }
                        }
                    } else {
                        object2 = "PHONE_CREDIT";
                        boolean bl = ((String)object).equals(object2);
                        if (bl) {
                            object = TopUpType.PHONE_CREDIT;
                            n9 = 2;
                            n8 = 0;
                            object3 = null;
                            RewardsCenterFragment.K1(this, (TopUpType)((Object)object), null, n9, null);
                        }
                    }
                }
            } else {
                int n11 = com.tn.lib.widget.R$string.common_failed;
                object = this.getString(n11);
                Intrinsics.g(object, "getString(...)");
                n9 = 0;
                object2 = null;
                p.a(false, (String)object);
            }
        } else {
            this.I1();
        }
    }
}

