/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.me;

import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.Lifecycle$State;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.u;
import androidx.lifecycle.v;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$m;
import androidx.recyclerview.widget.RecyclerView$r;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.tencent.mmkv.MMKV;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.transsion.baselib.kids.KidsAccountManager$a;
import com.transsion.baseui.fragment.BaseFragment;
import com.transsion.memberapi.IMemberApi;
import com.transsion.memberapi.IPremiumApi;
import com.transsion.rewardscenterapi.IRewardsCenterApi;
import com.transsion.usercenter.me.MeFragment$a;
import com.transsion.usercenter.me.MeFragment$b;
import com.transsion.usercenter.me.MeFragment$c;
import com.transsion.usercenter.me.MeFragment$special$$inlined$viewModels$default$1;
import com.transsion.usercenter.me.MeFragment$special$$inlined$viewModels$default$2;
import com.transsion.usercenter.me.MeFragment$special$$inlined$viewModels$default$3;
import com.transsion.usercenter.me.MeViewmodel;
import com.transsion.usercenter.me.a;
import com.transsion.usercenter.me.b;
import com.transsion.usercenter.me.c;
import com.transsion.usercenter.me.d;
import com.transsion.usercenter.me.e;
import com.transsion.usercenter.me.f;
import com.transsion.usercenter.me.g;
import com.transsion.usercenter.me.h;
import com.transsion.usercenter.me.i;
import com.transsion.usercenter.me.j;
import com.transsion.usercenter.me.k;
import com.transsion.usercenter.me.l;
import com.transsion.usercenter.me.m;
import com.transsion.usercenter.me.n;
import com.transsion.usercenter.me.o;
import com.transsion.usercenter.me.p;
import com.transsion.usercenter.me.q;
import com.transsion.usercenter.me.r;
import com.transsion.usercenter.me.s;
import com.transsion.usercenter.me.t;
import com.transsion.usercenter.profile.bean.IconItemInfo;
import com.transsion.usercenter.profile.bean.MeHistoryInfo;
import com.transsion.usercenter.profile.bean.MeItemInfo;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import com.transsnet.loginapi.ILoginApi;
import com.transsnet.loginapi.bean.UserInfo;
import dz.a$a;
import fw.k0;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlinx.coroutines.a2;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.y0;

public final class MeFragment
extends BaseFragment
implements dz.a {
    public static final MeFragment$a p;
    private final Lazy a;
    private final Lazy b;
    private final Lazy c;
    private com.transsion.usercenter.me.adapter.o d;
    private boolean e;
    private boolean f;
    private int g;
    private int h;
    private Runnable i;
    private boolean j;
    private int k;
    private int l;
    private Runnable m;
    private final MeFragment$b n;
    private long o;

    static {
        MeFragment$a meFragment$a;
        p = meFragment$a = new MeFragment$a(null);
    }

    public MeFragment() {
        Object object = new MeFragment$special$$inlined$viewModels$default$1(this);
        KClass kClass = Reflection.b(MeViewmodel.class);
        MeFragment$special$$inlined$viewModels$default$2 meFragment$special$$inlined$viewModels$default$2 = new MeFragment$special$$inlined$viewModels$default$2((Function0)object);
        MeFragment$special$$inlined$viewModels$default$3 meFragment$special$$inlined$viewModels$default$3 = new MeFragment$special$$inlined$viewModels$default$3((Function0)object, this);
        this.a = object = FragmentViewModelLazyKt.a(this, kClass, meFragment$special$$inlined$viewModels$default$2, meFragment$special$$inlined$viewModels$default$3);
        object = new r();
        this.b = object = LazyKt.b((Function0)object);
        object = new s();
        this.c = object = LazyKt.b((Function0)object);
        this.n = object = new MeFragment$b(this);
    }

    private final IPremiumApi A0() {
        return (IPremiumApi)this.c.getValue();
    }

    private static final void A1(MeFragment meFragment, int n8) {
        meFragment.z1(n8);
    }

    private final int B0() {
        DisplayMetrics displayMetrics = this.getResources().getDisplayMetrics();
        return (int)TypedValue.applyDimension(1, 4.0f, displayMetrics);
    }

    private final int C0() {
        DisplayMetrics displayMetrics = this.getResources().getDisplayMetrics();
        return (int)TypedValue.applyDimension(1, 9.0f, displayMetrics);
    }

    private final MeViewmodel D0() {
        return (MeViewmodel)this.a.getValue();
    }

    private final int E0() {
        DisplayMetrics displayMetrics = this.getResources().getDisplayMetrics();
        return (int)TypedValue.applyDimension(1, 4.0f, displayMetrics);
    }

    private final int F0() {
        DisplayMetrics displayMetrics = this.getResources().getDisplayMetrics();
        return (int)TypedValue.applyDimension(1, 8.0f, displayMetrics);
    }

    private final int G0(View view) {
        int n8 = view.getHeight();
        if (n8 > 0) {
            return view.getHeight();
        }
        Object object = (k0)this.getMViewBinding();
        int n9 = 0;
        if (object == null) {
            return 0;
        }
        object = ((k0)object).b();
        n8 = ((View)object).getWidth();
        int n10 = this.c1(view);
        n8 -= n10;
        n10 = this.b1(view);
        if ((n8 -= n10) <= 0) {
            return 0;
        }
        n8 = View.MeasureSpec.makeMeasureSpec(n8, 0x40000000);
        n9 = View.MeasureSpec.makeMeasureSpec(0, 0);
        view.measure(n8, n9);
        return view.getMeasuredHeight();
    }

    private final String H0() {
        Locale locale = Locale.US;
        Object object = new SimpleDateFormat("yyyyMMdd", locale);
        Date date = new Date();
        object = ((DateFormat)object).format(date);
        Intrinsics.g(object, "format(...)");
        return object;
    }

    private final int J0(View view, View view2) {
        int n8 = this.K0(view, view2);
        int n9 = view.getHeight();
        return n8 + n9;
    }

    private final int K0(View view, View view2) {
        int n8 = 2;
        int[] nArray = new int[n8];
        int[] nArray2 = new int[n8];
        view.getLocationInWindow(nArray);
        view2.getLocationInWindow(nArray2);
        int n9 = 1;
        int n10 = nArray[n9];
        n9 = nArray2[n9];
        return n10 - n9;
    }

    private final void L0() {
        int n8;
        this.e1();
        this.j = false;
        this.k = 0;
        this.l = n8 = this.l + 1;
        Object object = (k0)this.getMViewBinding();
        if (object != null && (object = ((k0)object).h) != null) {
            int n9 = 4;
            ((View)object).setVisibility(n9);
        }
    }

    private static final IPremiumApi M0() {
        Object[] objectArray = new Object[]{};
        return (IPremiumApi)TheRouter.d(IPremiumApi.class, objectArray);
    }

    private static final Unit N0(MeFragment meFragment, List collection) {
        com.transsion.usercenter.me.adapter.o o8;
        int n8;
        int n9;
        Object object = meFragment.getLogViewConfig();
        int n10 = 1;
        if (object != null) {
            ((hj.b)object).k(n10 != 0);
        }
        object = (k0)meFragment.getMViewBinding();
        int n11 = 4;
        if (object == null || (object = ((k0)object).l) == null || (n9 = ((View)object).getVisibility()) == n11) {
            n9 = 0;
            object = null;
        } else {
            n9 = n10;
        }
        Object object2 = (k0)meFragment.getMViewBinding();
        if (object2 == null || (object2 = ((k0)object2).h) == null || (n8 = ((View)object2).getVisibility()) == n11) {
            n10 = 0;
        }
        if ((o8 = meFragment.d) != null) {
            collection = collection;
            o8.n1(collection);
        }
        if (n9 != 0) {
            meFragment.p1();
        } else {
            meFragment.j1();
        }
        if (n10 != 0) {
            meFragment.l1();
        } else {
            meFragment.h1();
        }
        return Unit.a;
    }

    private static final Unit O0(MeFragment meFragment, List list2) {
        meFragment.u1(list2);
        return Unit.a;
    }

    private final void P0() {
        Function1 function1 = new h(this);
        AppScopeVMlProvider appScopeVMlProvider = AppScopeVMlProvider.INSTANCE;
        Class<FlowEventBus> clazz = FlowEventBus.class;
        FlowEventBus flowEventBus = (FlowEventBus)appScopeVMlProvider.getApplicationScopeViewModel(clazz);
        String string2 = my.e.class.getName();
        String string3 = "getName(...)";
        Intrinsics.g(string2, string3);
        Lifecycle$State lifecycle$State = Lifecycle$State.CREATED;
        a2 a22 = y0.c().d();
        flowEventBus.observeEvent(this, string2, lifecycle$State, a22, false, function1);
        function1 = new i(this);
        flowEventBus = (FlowEventBus)appScopeVMlProvider.getApplicationScopeViewModel(clazz);
        string2 = my.d.class.getName();
        Intrinsics.g(string2, string3);
        a22 = y0.c().d();
        flowEventBus.observeEvent(this, string2, lifecycle$State, a22, false, function1);
    }

    private static final Unit Q0(MeFragment meFragment, my.e e9) {
        Intrinsics.h(e9, "value");
        meFragment.D0().y();
        return Unit.a;
    }

    private static final Unit R0(MeFragment meFragment, my.d d9) {
        Intrinsics.h(d9, "value");
        meFragment.D0().y();
        return Unit.a;
    }

    private final void S0() {
        g g9 = new g(this);
        FlowEventBus flowEventBus = (FlowEventBus)AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class);
        String string2 = KidsAccountManager$a.class.getName();
        Intrinsics.g(string2, "getName(...)");
        Lifecycle$State lifecycle$State = Lifecycle$State.CREATED;
        a2 a22 = y0.c().d();
        flowEventBus.observeEvent(this, string2, lifecycle$State, a22, false, g9);
    }

    private static final Unit T0(MeFragment meFragment, KidsAccountManager$a kidsAccountManager$a) {
        Intrinsics.h(kidsAccountManager$a, "value");
        meFragment.lazyLoadData();
        return Unit.a;
    }

    private final void U0() {
        Object object = (k0)this.getMViewBinding();
        if (object != null) {
            Object object2 = ((k0)object).b();
            Intrinsics.g(object2, "getRoot(...)");
            jg.c.e((View)object2);
            Object object3 = ((k0)object).c;
            Intrinsics.g(object3, "ivQrCode");
            Function1 function1 = new m(this);
            int n8 = 1;
            jg.c.c((View)object3, 0L, function1, n8, null);
            n n9 = new n(this);
            Function1 function12 = new o(this);
            int n10 = 1;
            Object object4 = object2;
            this.d = object2 = new com.transsion.usercenter.me.adapter.o(null, n9, function12, n10, null);
            ((k0)object).b.setAdapter((RecyclerView$Adapter)object2);
            object2 = ((k0)object).b;
            object3 = this.getContext();
            int n11 = 1;
            Object object5 = new LinearLayoutManager((Context)object3, n11, false);
            ((RecyclerView)object2).setLayoutManager((RecyclerView$m)object5);
            object2 = ((k0)object).b;
            object5 = this.n;
            ((RecyclerView)object2).addOnScrollListener((RecyclerView$r)object5);
            object3 = ((k0)object).k;
            object2 = "myActivityTipClose";
            Intrinsics.g(object3, (String)object2);
            function1 = new p(this);
            long l8 = 0L;
            jg.c.c((View)object3, l8, function1, n8, null);
            object4 = ((k0)object).g;
            object = "loginPremiumTipClose";
            Intrinsics.g(object4, (String)object);
            function12 = new q(this);
            long l9 = 0L;
            jg.c.c((View)object4, l9, function12, n10, null);
        }
    }

    private static final Unit V0(MeFragment object, View object2) {
        Intrinsics.h(object2, "it");
        object2 = TheRouter.c("/profile/qr_code");
        object = ((Fragment)object).requireContext();
        Navigator.x((Navigator)object2, (Context)object, null, 2, null);
        return Unit.a;
    }

    private static final Unit W0(MeFragment meFragment, MeItemInfo meItemInfo) {
        Intrinsics.h(meItemInfo, "item");
        meFragment.d1(meItemInfo);
        return Unit.a;
    }

    private static final Unit X0(MeFragment meFragment, MeItemInfo meItemInfo) {
        Intrinsics.h(meItemInfo, "item");
        meFragment.e = true;
        return Unit.a;
    }

    private static final Unit Y0(MeFragment meFragment, View view) {
        Intrinsics.h(view, "it");
        meFragment.x0();
        return Unit.a;
    }

    private static final Unit Z0(MeFragment meFragment, View view) {
        Intrinsics.h(view, "it");
        meFragment.w0();
        return Unit.a;
    }

    public static /* synthetic */ Unit a0(MeFragment meFragment, View view) {
        return MeFragment.Z0(meFragment, view);
    }

    private final void a1() {
        Object object = new Object[]{};
        Class<IRewardsCenterApi> clazz = IRewardsCenterApi.class;
        if ((object = (IRewardsCenterApi)TheRouter.d(clazz, (Object[])object)) != null) {
            clazz = this.requireContext().getApplicationContext();
            Intrinsics.g(clazz, "getApplicationContext(...)");
            Object object2 = this.getViewLifecycleOwner();
            String string2 = "getViewLifecycleOwner(...)";
            Intrinsics.g(object2, string2);
            object2 = v.a((u)object2);
            object.c((Context)((Object)clazz), (n0)object2);
        }
    }

    public static /* synthetic */ IPremiumApi b0() {
        return MeFragment.M0();
    }

    private final int b1(View object) {
        int n8;
        boolean bl = (object = ((View)object).getLayoutParams()) instanceof ViewGroup.MarginLayoutParams;
        if (bl) {
            object = (ViewGroup.MarginLayoutParams)object;
        } else {
            n8 = 0;
            object = null;
        }
        if (object != null) {
            n8 = ((ViewGroup.MarginLayoutParams)object).getMarginEnd();
        } else {
            n8 = 0;
            object = null;
        }
        return n8;
    }

    public static /* synthetic */ Unit c0(MeFragment meFragment, List list2) {
        return MeFragment.O0(meFragment, list2);
    }

    private final int c1(View object) {
        int n8;
        boolean bl = (object = ((View)object).getLayoutParams()) instanceof ViewGroup.MarginLayoutParams;
        if (bl) {
            object = (ViewGroup.MarginLayoutParams)object;
        } else {
            n8 = 0;
            object = null;
        }
        if (object != null) {
            n8 = ((ViewGroup.MarginLayoutParams)object).getMarginStart();
        } else {
            n8 = 0;
            object = null;
        }
        return n8;
    }

    public static /* synthetic */ Unit d0(MeFragment meFragment, my.e e9) {
        return MeFragment.Q0(meFragment, e9);
    }

    private final void d1(MeItemInfo meItemInfo) {
        int n8;
        int n9;
        Object object = meItemInfo.getData();
        int n10 = object instanceof IconItemInfo;
        int n11 = 0;
        String string2 = null;
        if (n10 != 0) {
            object = (IconItemInfo)object;
        } else {
            n9 = 0;
            object = null;
        }
        if (object != null) {
            string2 = ((IconItemInfo)object).getDeepLink();
        }
        if ((n9 = Intrinsics.c(string2, object = "my_activity_type")) != 0) {
            this.x0();
        }
        n9 = meItemInfo.getType();
        n10 = 5;
        n11 = 1;
        if (n9 == n10 || (n9 = meItemInfo.getType()) == n11 || (n9 = meItemInfo.getType()) == (n10 = 2) || (n8 = meItemInfo.getType()) == (n9 = 11)) {
            this.e = n11;
        }
    }

    public static /* synthetic */ Unit e0(MeFragment meFragment, my.d d9) {
        return MeFragment.R0(meFragment, d9);
    }

    private final void e1() {
        Runnable runnable2 = this.m;
        if (runnable2 == null) {
            return;
        }
        Object object = (k0)this.getMViewBinding();
        if (object != null && (object = ((k0)object).b) != null) {
            ((View)object).removeCallbacks(runnable2);
        }
        this.m = null;
    }

    public static /* synthetic */ void f0(MeFragment meFragment, int n8) {
        MeFragment.o1(meFragment, n8);
    }

    private final void f1() {
        Runnable runnable2 = this.i;
        if (runnable2 == null) {
            return;
        }
        Object object = (k0)this.getMViewBinding();
        if (object != null && (object = ((k0)object).b) != null) {
            ((View)object).removeCallbacks(runnable2);
        }
        this.i = null;
    }

    public static /* synthetic */ void g0(MeFragment meFragment, int n8) {
        MeFragment.A1(meFragment, n8);
    }

    private final FragmentActivity g1() {
        boolean bl;
        FragmentActivity fragmentActivity = this.getActivity();
        if (fragmentActivity == null || (bl = fragmentActivity.isDestroyed()) || (bl = fragmentActivity.isFinishing())) {
            fragmentActivity = null;
        }
        return fragmentActivity;
    }

    private final ILoginApi getMLoginApi() {
        return (ILoginApi)this.b.getValue();
    }

    public static /* synthetic */ void h0(MeFragment meFragment, k0 k02, int n8) {
        MeFragment.m1(meFragment, k02, n8);
    }

    private final void h1() {
        int n8;
        k0 k02 = (k0)this.getMViewBinding();
        if (k02 == null) {
            return;
        }
        this.e1();
        this.j = false;
        this.k = 0;
        this.l = n8 = this.l + 1;
        ConstraintLayout constraintLayout = k02.h;
        Object object = "loginPremiumTipContainer";
        Intrinsics.g(constraintLayout, (String)object);
        int n9 = 4;
        constraintLayout.setVisibility(n9);
        n8 = this.t1() ? 1 : 0;
        if (n8 == 0) {
            return;
        }
        n8 = this.l;
        this.m = object = new f(this, k02, n8);
        k02.b.postDelayed((Runnable)object, 50);
    }

    public static /* synthetic */ void i0(MeFragment meFragment, k0 k02, int n8) {
        MeFragment.k1(meFragment, k02, n8);
    }

    private static final void i1(MeFragment meFragment, k0 k02, int n8) {
        Object object = meFragment.g1();
        if (object == null) {
            return;
        }
        object = meFragment.getMViewBinding();
        int n9 = Intrinsics.c(object, k02);
        if (n9 != 0 && (n9 = meFragment.l) == n8) {
            meFragment.m = null;
            meFragment.j = true;
            n9 = 0;
            k02 = null;
            meFragment.k = 0;
            meFragment.w1(n8);
        }
    }

    public static /* synthetic */ void j0(MeFragment meFragment, k0 k02, int n8) {
        MeFragment.i1(meFragment, k02, n8);
    }

    private final void j1() {
        int n8;
        k0 k02 = (k0)this.getMViewBinding();
        if (k02 == null) {
            return;
        }
        this.f1();
        this.f = false;
        this.g = 0;
        this.h = n8 = this.h + 1;
        Object object = k02.l;
        Intrinsics.g(object, "myActivityTipContainer");
        int n9 = 4;
        ((View)object).setVisibility(n9);
        object = com.transsion.baselib.report.launch.b.a.b();
        String string2 = "key_my_activity_tip_dismissed";
        boolean n10 = ((MMKV)object).getBoolean(string2, false);
        if (n10) {
            return;
        }
        int n11 = this.h;
        this.i = object = new c(this, k02, n11);
        k02.b.postDelayed((Runnable)object, 50);
    }

    public static /* synthetic */ ILoginApi k0() {
        return MeFragment.mLoginApi_delegate$lambda$0();
    }

    private static final void k1(MeFragment meFragment, k0 k02, int n8) {
        Object object = meFragment.g1();
        if (object == null) {
            return;
        }
        object = meFragment.getMViewBinding();
        int n9 = Intrinsics.c(object, k02);
        if (n9 != 0 && (n9 = meFragment.h) == n8) {
            meFragment.i = null;
            meFragment.f = true;
            n9 = 0;
            k02 = null;
            meFragment.g = 0;
            meFragment.z1(n8);
        }
    }

    public static /* synthetic */ void l0(MeFragment meFragment, int n8) {
        MeFragment.x1(meFragment, n8);
    }

    private final void l1() {
        int n8;
        Object object = (k0)this.getMViewBinding();
        if (object == null) {
            return;
        }
        this.e1();
        int n9 = 1;
        this.j = n9;
        RecyclerView recyclerView = null;
        this.k = 0;
        this.l = n8 = this.l + n9;
        n9 = this.t1() ? 1 : 0;
        if (n9 == 0) {
            this.j = false;
            object = ((k0)object).h;
            Intrinsics.g(object, "loginPremiumTipContainer");
            ((View)object).setVisibility(4);
            return;
        }
        n9 = this.l;
        recyclerView = ((k0)object).b;
        e e9 = new e(this, (k0)object, n9);
        recyclerView.post(e9);
    }

    public static /* synthetic */ void m0(MeFragment meFragment, int n8) {
        MeFragment.s1(meFragment, n8);
    }

    private static final void m1(MeFragment meFragment, k0 k02, int n8) {
        g4.a a9 = meFragment.getMViewBinding();
        int n9 = Intrinsics.c(a9, k02);
        if (n9 != 0 && (n9 = meFragment.l) == n8) {
            meFragment.w1(n8);
        } else {
            n9 = 0;
            k02 = null;
            meFragment.j = false;
            meFragment.k = 0;
        }
    }

    private static final ILoginApi mLoginApi_delegate$lambda$0() {
        Object[] objectArray = new Object[]{};
        return (ILoginApi)TheRouter.d(ILoginApi.class, objectArray);
    }

    public static /* synthetic */ Unit n0(MeFragment meFragment, KidsAccountManager$a kidsAccountManager$a) {
        return MeFragment.T0(meFragment, kidsAccountManager$a);
    }

    private final void n1() {
        Object object = (k0)this.getMViewBinding();
        if (object == null) {
            return;
        }
        int n8 = this.t1();
        if (n8 == 0) {
            object = ((k0)object).h;
            Intrinsics.g(object, "loginPremiumTipContainer");
            ((View)object).setVisibility(4);
            return;
        }
        n8 = this.j;
        if (n8 != 0) {
            return;
        }
        this.j = true;
        this.k = 0;
        n8 = this.l;
        object = ((k0)object).b;
        t t8 = new t(this, n8);
        ((View)object).post(t8);
    }

    public static /* synthetic */ Unit o0(MeFragment meFragment, MeItemInfo meItemInfo) {
        return MeFragment.W0(meFragment, meItemInfo);
    }

    private static final void o1(MeFragment meFragment, int n8) {
        int n9 = meFragment.l;
        if (n9 == n8) {
            meFragment.w1(n8);
        }
    }

    public static /* synthetic */ Unit p0(MeFragment meFragment, MeItemInfo meItemInfo) {
        return MeFragment.X0(meFragment, meItemInfo);
    }

    private final void p1() {
        int n8;
        Object object = (k0)this.getMViewBinding();
        if (object == null) {
            return;
        }
        this.f1();
        int n9 = 1;
        this.f = n9;
        RecyclerView recyclerView = null;
        this.g = 0;
        this.h = n8 = this.h + n9;
        MMKV mMKV = com.transsion.baselib.report.launch.b.a.b();
        Object object2 = "key_my_activity_tip_dismissed";
        n9 = mMKV.getBoolean((String)object2, false) ? 1 : 0;
        if (n9 != 0) {
            this.f = false;
            object = ((k0)object).l;
            Intrinsics.g(object, "myActivityTipContainer");
            ((View)object).setVisibility(4);
            return;
        }
        n9 = this.h;
        recyclerView = ((k0)object).b;
        object2 = new b(this, (k0)object, n9);
        recyclerView.post((Runnable)object2);
    }

    public static /* synthetic */ Unit q0(MeFragment meFragment, List list2) {
        return MeFragment.N0(meFragment, list2);
    }

    private static final void q1(MeFragment meFragment, k0 k02, int n8) {
        g4.a a9 = meFragment.getMViewBinding();
        int n9 = Intrinsics.c(a9, k02);
        if (n9 != 0 && (n9 = meFragment.h) == n8) {
            meFragment.z1(n8);
        } else {
            n9 = 0;
            k02 = null;
            meFragment.f = false;
            meFragment.g = 0;
        }
    }

    public static /* synthetic */ void r0(MeFragment meFragment, k0 k02, int n8) {
        MeFragment.q1(meFragment, k02, n8);
    }

    private final void r1() {
        Object object;
        Object object2 = (k0)this.getMViewBinding();
        if (object2 == null) {
            return;
        }
        MMKV mMKV = com.transsion.baselib.report.launch.b.a.b();
        int n8 = mMKV.getBoolean((String)(object = "key_my_activity_tip_dismissed"), false);
        if (n8 != 0) {
            object2 = ((k0)object2).l;
            Intrinsics.g(object2, "myActivityTipContainer");
            ((View)object2).setVisibility(4);
            return;
        }
        n8 = this.f;
        if (n8 != 0) {
            return;
        }
        this.f = true;
        this.g = 0;
        n8 = this.h;
        object2 = ((k0)object2).b;
        object = new d(this, n8);
        ((View)object2).post((Runnable)object);
    }

    public static /* synthetic */ Unit s0(MeFragment meFragment, View view) {
        return MeFragment.Y0(meFragment, view);
    }

    private static final void s1(MeFragment meFragment, int n8) {
        int n9 = meFragment.h;
        if (n9 == n8) {
            meFragment.z1(n8);
        }
    }

    public static /* synthetic */ Unit t0(MeFragment meFragment, View view) {
        return MeFragment.V0(meFragment, view);
    }

    private final boolean t1() {
        boolean bl;
        Object object;
        ILoginApi iLoginApi = this.getMLoginApi();
        if (iLoginApi == null) {
            return false;
        }
        boolean bl2 = iLoginApi.a();
        if (bl2) {
            return false;
        }
        Object object2 = com.transsion.baselib.report.launch.b.a.b();
        String string2 = "";
        bl2 = Intrinsics.c(object2 = ((MMKV)object2).getString("key_login_premium_tip_close_date", string2), object = this.H0());
        if (bl2) {
            return false;
        }
        object2 = this.A0();
        if (object2 != null) {
            bl2 = object2.u();
        } else {
            bl2 = false;
            object2 = null;
        }
        object = this.A0();
        if (object != null) {
            bl = object.k();
        } else {
            bl = false;
            object = null;
        }
        boolean bl3 = iLoginApi.a();
        return !bl3 && (bl2 || bl);
    }

    public static final /* synthetic */ void u0(MeFragment meFragment) {
        meFragment.n1();
    }

    private final void u1(List list2) {
        boolean bl;
        com.transsion.usercenter.me.adapter.o o8 = this.d;
        if (o8 == null) {
            return;
        }
        Object object = ((Iterable)o8.getData()).iterator();
        int n8 = 0;
        while (bl = object.hasNext()) {
            int n9;
            int n10;
            Object object2 = object.next();
            int n11 = n8 + 1;
            if (n8 < 0) {
                CollectionsKt.u();
            }
            if ((n10 = ((MeItemInfo)(object2 = (MeItemInfo)object2)).getType()) == (n9 = 4)) {
                object = ((MeItemInfo)object2).getData();
                n11 = object instanceof MeHistoryInfo;
                object = n11 != 0 ? (MeHistoryInfo)object : null;
                if (object != null) {
                    ((MeHistoryInfo)object).setList(list2);
                } else {
                    object = new MeHistoryInfo(list2);
                    ((MeItemInfo)object2).setData(object);
                }
                o8.notifyItemChanged(n8);
                return;
            }
            n8 = n11;
        }
    }

    public static final /* synthetic */ void v0(MeFragment meFragment) {
        meFragment.r1();
    }

    private final boolean v1() {
        int n8;
        Object object = (k0)this.getMViewBinding();
        if (object == null) {
            return false;
        }
        KeyEvent.Callback callback = this.g1();
        if (callback == null) {
            return false;
        }
        int n9 = this.t1();
        int n10 = 4;
        String string2 = "loginPremiumTipContainer";
        if (n9 == 0) {
            object = ((k0)object).h;
            Intrinsics.g(object, string2);
            ((View)object).setVisibility(n10);
            return false;
        }
        n9 = this.z0();
        if (n9 == (n8 = -1)) {
            object = ((k0)object).h;
            Intrinsics.g(object, string2);
            ((View)object).setVisibility(n10);
            return false;
        }
        RecyclerView$m recyclerView$m = ((k0)object).b.getLayoutManager();
        int n11 = recyclerView$m instanceof LinearLayoutManager;
        recyclerView$m = n11 != 0 ? (LinearLayoutManager)recyclerView$m : null;
        if (recyclerView$m == null) {
            return false;
        }
        n11 = ((LinearLayoutManager)recyclerView$m).findFirstVisibleItemPosition();
        int n12 = ((LinearLayoutManager)recyclerView$m).findLastVisibleItemPosition();
        boolean bl = true;
        if (n11 != n8 && n12 != n8) {
            if (n9 >= n11 && n9 <= n12) {
                callback = ((LinearLayoutManager)recyclerView$m).findViewByPosition(n9);
                if (callback == null) {
                    return bl;
                }
                ConstraintLayout constraintLayout = ((k0)object).h;
                Intrinsics.g(constraintLayout, string2);
                int n13 = this.G0(constraintLayout);
                if (n13 <= 0) {
                    return bl;
                }
                object = ((k0)object).b();
                Intrinsics.g(object, "getRoot(...)");
                int n14 = this.J0((View)callback, (View)object);
                n9 = this.B0();
                n14 += n9;
                n9 = this.C0();
                float f9 = n14 - n9;
                constraintLayout.setY(f9);
                constraintLayout.setVisibility(0);
                return false;
            }
            object = ((k0)object).h;
            Intrinsics.g(object, string2);
            ((View)object).setVisibility(n10);
            return false;
        }
        return bl;
    }

    private final void w0() {
        MMKV mMKV = com.transsion.baselib.report.launch.b.a.b();
        String string2 = this.H0();
        mMKV.putString("key_login_premium_tip_close_date", string2);
        this.L0();
    }

    private final void w1(int n8) {
        int n9;
        int n10 = this.l;
        j j8 = null;
        if (n10 != n8) {
            this.j = false;
            this.k = 0;
            return;
        }
        n10 = this.v1() ? 1 : 0;
        if (n10 != 0 && (n10 = this.k) < (n9 = 3)) {
            this.k = ++n10;
            Object object = (k0)this.getMViewBinding();
            if (object != null && (object = ((k0)object).b) != null) {
                j8 = new j(this, n8);
                ((View)object).post(j8);
            }
        } else {
            this.j = false;
            this.k = 0;
        }
    }

    private final void x0() {
        int n8;
        Object object = com.transsion.baselib.report.launch.b.a.b();
        String string2 = "key_my_activity_tip_dismissed";
        int n9 = 1;
        ((MMKV)object).putBoolean(string2, n9 != 0);
        this.f1();
        this.f = false;
        this.g = 0;
        this.h = n8 = this.h + n9;
        object = (k0)this.getMViewBinding();
        if (object != null && (object = ((k0)object).l) != null) {
            int n10 = 4;
            ((View)object).setVisibility(n10);
        }
    }

    private static final void x1(MeFragment meFragment, int n8) {
        meFragment.w1(n8);
    }

    private final int y0() {
        int n8;
        int n9;
        block7: {
            boolean bl;
            Object object = this.d;
            n9 = -1;
            if (object == null) {
                return n9;
            }
            object = ((BaseQuickAdapter)object).getData().iterator();
            n8 = 0;
            while (bl = object.hasNext()) {
                Object object2 = ((MeItemInfo)object.next()).getData();
                boolean bl2 = object2 instanceof IconItemInfo;
                String string2 = null;
                if (bl2) {
                    object2 = (IconItemInfo)object2;
                } else {
                    bl = false;
                    object2 = null;
                }
                if (object2 != null) {
                    string2 = ((IconItemInfo)object2).getDeepLink();
                }
                if (!(bl = Intrinsics.c(string2, object2 = "my_activity_type"))) {
                    ++n8;
                    continue;
                }
                break block7;
            }
            n8 = n9;
        }
        if (n8 >= 0) {
            n9 = n8;
        }
        return n9;
    }

    private final boolean y1() {
        int n8;
        Object object = (k0)this.getMViewBinding();
        if (object == null) {
            return false;
        }
        Object object2 = this.g1();
        if (object2 == null) {
            return false;
        }
        object2 = com.transsion.baselib.report.launch.b.a.b();
        Object object3 = "key_my_activity_tip_dismissed";
        boolean n9 = ((MMKV)object2).getBoolean((String)object3, false);
        int n10 = 4;
        String string2 = "myActivityTipContainer";
        if (n9) {
            object = ((k0)object).l;
            Intrinsics.g(object, string2);
            ((View)object).setVisibility(n10);
            return false;
        }
        int n11 = this.y0();
        if (n11 == (n8 = -1)) {
            object = ((k0)object).l;
            Intrinsics.g(object, string2);
            ((View)object).setVisibility(n10);
            return false;
        }
        RecyclerView$m recyclerView$m = ((k0)object).b.getLayoutManager();
        int n12 = recyclerView$m instanceof LinearLayoutManager;
        recyclerView$m = n12 != 0 ? (LinearLayoutManager)recyclerView$m : null;
        if (recyclerView$m == null) {
            return false;
        }
        n12 = ((LinearLayoutManager)recyclerView$m).findFirstVisibleItemPosition();
        int n13 = ((LinearLayoutManager)recyclerView$m).findLastVisibleItemPosition();
        boolean bl = true;
        if (n12 != n8 && n13 != n8) {
            if (n11 >= n12 && n11 <= n13) {
                object2 = ((LinearLayoutManager)recyclerView$m).findViewByPosition(n11);
                if (object2 == null) {
                    return bl;
                }
                object3 = ((k0)object).l;
                Intrinsics.g(object3, string2);
                int n14 = this.G0((View)object3);
                if (n14 <= 0) {
                    return bl;
                }
                object = ((k0)object).b();
                Intrinsics.g(object, "getRoot(...)");
                int n15 = this.K0((View)object2, (View)object) - n14;
                int n17 = this.E0();
                n17 = this.F0();
                float f9 = (n15 -= n16) + n17;
                ((View)object3).setY(f9);
                ((View)object3).setVisibility(0);
                return false;
            }
            object = ((k0)object).l;
            Intrinsics.g(object, string2);
            ((View)object).setVisibility(n10);
            return false;
        }
        return bl;
    }

    private final int z0() {
        int n8;
        int n9;
        block4: {
            int n10;
            Object object = this.d;
            n9 = -1;
            if (object == null) {
                return n9;
            }
            object = ((BaseQuickAdapter)object).getData().iterator();
            n8 = 0;
            while ((n10 = object.hasNext()) != 0) {
                int n11;
                MeItemInfo meItemInfo = (MeItemInfo)object.next();
                n10 = meItemInfo.getType();
                if (n10 != (n11 = 1)) {
                    ++n8;
                    continue;
                }
                break block4;
            }
            n8 = n9;
        }
        if (n8 >= 0) {
            n9 = n8;
        }
        return n9;
    }

    private final void z1(int n8) {
        int n9;
        int n10 = this.h;
        k k8 = null;
        if (n10 != n8) {
            this.f = false;
            this.g = 0;
            return;
        }
        n10 = this.y1() ? 1 : 0;
        if (n10 != 0 && (n10 = this.g) < (n9 = 3)) {
            this.g = ++n10;
            Object object = (k0)this.getMViewBinding();
            if (object != null && (object = ((k0)object).b) != null) {
                k8 = new k(this, n8);
                ((View)object).post(k8);
            }
        } else {
            this.f = false;
            this.g = 0;
        }
    }

    public k0 I0(LayoutInflater object) {
        Intrinsics.h(object, "inflater");
        object = k0.c((LayoutInflater)object);
        Intrinsics.g(object, "inflate(...)");
        return object;
    }

    public void initData(View object, Bundle object2) {
        Intrinsics.h(object, "view");
        super.initData((View)object, (Bundle)object2);
        object = this.D0().I();
        object2 = new a(this);
        MeFragment$c meFragment$c = new MeFragment$c((Function1)object2);
        ((LiveData)object).j(this, meFragment$c);
        object = this.D0().C();
        object2 = new l(this);
        meFragment$c = new MeFragment$c((Function1)object2);
        ((LiveData)object).j(this, meFragment$c);
        this.P0();
        this.S0();
        object = this.getMLoginApi();
        if (object != null) {
            object.g(this);
        }
    }

    public void initView(View view, Bundle bundle) {
        Intrinsics.h(view, "view");
        this.U0();
    }

    public void lazyLoadData() {
        this.D0().z();
        this.D0().A();
        Object object = new Object[]{};
        Class<IMemberApi> clazz = IMemberApi.class;
        object = (IMemberApi)TheRouter.d(clazz, (Object[])object);
        if (object != null) {
            object.p();
        }
    }

    public void logPause() {
        super.logPause();
        long l8 = this.o;
        long l9 = 0L;
        long l10 = l8 == l9 ? 0 : (l8 < l9 ? -1 : 1);
        if (l10 != false) {
            l8 = SystemClock.elapsedRealtime();
            l9 = this.o;
            com.transsion.baselib.report.e e9 = com.transsion.baselib.report.e.a;
            Long l11 = l8 -= l9;
            Context context = this.getContext();
            String string2 = "profiledetail";
            e9.n(string2, l11, context);
        }
    }

    public void logResume() {
        long l8;
        super.logResume();
        this.o = l8 = SystemClock.elapsedRealtime();
    }

    public hj.b newLogViewConfig() {
        int n8 = 2;
        String string2 = null;
        hj.b b9 = new hj.b("profiledetail", false, n8, null);
        HashMap hashMap = b9.g();
        String string3 = "me";
        hashMap.put("user_status", string3);
        hashMap = b9.g();
        Object object = this.getMLoginApi();
        if (object != null && (object = object.i()) != null) {
            string2 = ((UserInfo)object).getUserId();
        }
        object = String.valueOf(string2);
        hashMap.put("user_id", object);
        return b9;
    }

    public void onDestroy() {
        super.onDestroy();
        ILoginApi iLoginApi = this.getMLoginApi();
        if (iLoginApi != null) {
            iLoginApi.p(this);
        }
    }

    public void onDestroyView() {
        int n8;
        this.f1();
        this.L0();
        this.h = n8 = this.h + 1;
        n8 = 0;
        this.f = false;
        this.g = 0;
        Object object = (k0)this.getMViewBinding();
        if (object != null && (object = ((k0)object).b) != null) {
            MeFragment$b meFragment$b = this.n;
            ((RecyclerView)object).removeOnScrollListener(meFragment$b);
        }
        super.onDestroyView();
    }

    public void onHiddenChanged(boolean bl) {
        super.onHiddenChanged(bl);
        boolean bl2 = this.isResumed();
        if (bl2) {
            if (bl) {
                this.logPause();
            } else {
                this.lazyLoadData();
                this.logResume();
            }
        }
        com.transsion.baseui.activity.k.h(null, this, bl, null, 9, null);
    }

    public void onLogin(UserInfo userInfo) {
        Intrinsics.h(userInfo, "user");
        a$a.a(this, userInfo);
        this.L0();
        this.lazyLoadData();
    }

    public void onLogout() {
        a$a.b(this);
        this.lazyLoadData();
    }

    public void onPause() {
        super.onPause();
        com.transsion.baseui.activity.k.l(null, this, null, 5, null);
    }

    public void onResume() {
        String string2;
        super.onResume();
        boolean bl = this.e;
        if (bl) {
            bl = false;
            string2 = null;
            this.e = false;
            this.lazyLoadData();
        }
        bl = this.isVisible();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("visible=");
        stringBuilder.append(bl);
        string2 = stringBuilder.toString();
        com.transsion.baseui.activity.k.p(null, this, string2, 1, null);
        this.a1();
    }

    public void onUpdateUserInfo(UserInfo userInfo) {
        a$a.c(this, userInfo);
    }
}

