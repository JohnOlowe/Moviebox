/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.fragment.home;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.TranslateAnimation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextSwitcher;
import android.widget.TextView;
import android.widget.ViewAnimator;
import android.widget.ViewSwitcher;
import androidx.constraintlayout.widget.ConstraintLayout$b;
import androidx.core.content.b;
import androidx.lifecycle.Lifecycle$State;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.u;
import com.blankj.utilcode.util.d;
import com.tn.lib.view.GradientLinePagerIndicator;
import com.tn.lib.widget.R$color;
import com.tn.lib.widget.TnTextView;
import com.transsion.baselib.helper.a;
import com.transsion.baseui.widget.CustomPagerTitleView;
import com.transsion.home.R$layout;
import com.transsion.home.bean.AppTab;
import com.transsion.home.bean.HotSearchKeyWord;
import com.transsion.home.bean.HotSubjectEntity;
import com.transsion.home.enum.HomeTabId;
import com.transsion.home.fragment.home.HomeFragment;
import com.transsion.home.fragment.home.HomeSearchViewManager$a;
import com.transsion.home.fragment.home.HomeSearchViewManager$b;
import com.transsion.home.fragment.home.HomeSearchViewManager$handleUpdateIcon$1$1;
import com.transsion.home.fragment.home.a0;
import com.transsion.home.fragment.home.b0;
import com.transsion.home.fragment.home.c0;
import com.transsion.home.fragment.home.d0;
import com.transsion.home.fragment.home.e0;
import com.transsion.home.fragment.home.t;
import com.transsion.home.fragment.home.v;
import com.transsion.home.fragment.home.w;
import com.transsion.home.fragment.home.x;
import com.transsion.home.fragment.home.y;
import com.transsion.home.fragment.home.z;
import com.transsion.home.fragment.tab.SubTabFragment;
import com.transsion.home.fragment.tab.SubTabFragment$a;
import com.transsion.home.view.CustomTabAdView;
import com.transsion.home.view.g;
import com.transsion.home.viewmodel.preload.PreloadTrendingData;
import com.transsion.usercenterapi.UpdateResultEvent;
import com.transsion.version.update.UpdateManager;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import gl.r;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.a2;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;
import lg.a$a;
import net.lucode.hackware.magicindicator.MagicIndicator;
import net.lucode.hackware.magicindicator.R$id;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.titles.SimplePagerTitleView;

public final class HomeSearchViewManager {
    private final r a;
    private final HomeFragment b;
    private t c;
    private Context d;
    private final ArrayList e;
    private int f;
    private String g;
    private CommonNavigator h;
    private HomeSearchViewManager$a i;
    private boolean j;
    private ConstraintLayout$b k;
    private n0 l;
    private final Handler m;

    public HomeSearchViewManager(r object, HomeFragment object2) {
        Intrinsics.h(object, "mViewBinding");
        Intrinsics.h(object2, "mFragment");
        this.a = object;
        this.b = object2;
        object = new ArrayList();
        this.e = object;
        this.l = object = o0.a(y0.b());
        object2 = Looper.getMainLooper();
        w w8 = new w(this);
        this.m = object = new Handler((Looper)object2, w8);
    }

    private final void A(List object) {
        int n8;
        int n9;
        Object object2 = this.a.p;
        Object object3 = "";
        ((TnTextView)object2).setTextWithString((CharSequence)object3);
        object2 = this.e;
        ((ArrayList)object2).clear();
        object = ((Iterable)object).iterator();
        while ((n9 = object.hasNext()) != 0) {
            object2 = (HotSearchKeyWord)object.next();
            ArrayList arrayList = this.e;
            if ((object2 = ((HotSearchKeyWord)object2).getTitle()) == null) {
                object2 = object3;
            }
            arrayList.add(object2);
        }
        object = this.a.m;
        n9 = ((ViewGroup)object).getChildCount();
        if (n9 == 0) {
            object2 = new d0(this);
            ((ViewSwitcher)object).setFactory((ViewSwitcher.ViewFactory)object2);
        }
        if ((n9 = this.f) >= 0 && n9 < (n8 = ((ArrayList)(object3 = this.e)).size())) {
            object2 = this.e;
            n8 = this.f;
            this.g = object2 = (String)((ArrayList)object2).get(n8);
            ((TextSwitcher)object).setText((CharSequence)object2);
        }
        object2 = this.q();
        ((ViewAnimator)object).setInAnimation((Animation)object2);
        object2 = this.J();
        ((ViewAnimator)object).setOutAnimation((Animation)object2);
        HomeSearchViewManager.N(this, false, 1, null);
    }

    private static final View B(HomeSearchViewManager object) {
        object = LayoutInflater.from(((HomeSearchViewManager)object).b.requireContext());
        int n8 = R$layout.view_text;
        return ((LayoutInflater)object).inflate(n8, null);
    }

    private final void E(boolean bl) {
        com.transsion.home.view.g.a.b(false);
        yj.b b9 = (yj.b)yj.a.a.a(yj.b.class);
        String string2 = "requireContext(...)";
        String string3 = "";
        if (bl) {
            if (b9 != null) {
                Object object = this.g;
                Object object2 = object == null ? string3 : object;
                if (object != null) {
                    string3 = object;
                }
                object = this.e;
                Context context = this.b.requireContext();
                Intrinsics.g(context, string2);
                b9.a((String)object2, string3, (List)object, context);
            }
        } else if (b9 != null) {
            Object object = this.g;
            if (object != null) {
                string3 = object;
            }
            object = this.e;
            Context context = this.b.requireContext();
            Intrinsics.g(context, string2);
            b9.b(string3, (List)object, context);
        }
        this.K(bl);
    }

    static /* synthetic */ void F(HomeSearchViewManager homeSearchViewManager, boolean bl, int n8, Object object) {
        if ((n8 &= 1) != 0) {
            bl = false;
        }
        homeSearchViewManager.E(bl);
    }

    private static final boolean H(HomeSearchViewManager homeSearchViewManager, Message object) {
        String string2 = "it";
        Intrinsics.h(object, string2);
        int n8 = ((Message)object).what;
        int n9 = 100;
        int n10 = 1;
        if (n8 == n9) {
            homeSearchViewManager.f = n8 = homeSearchViewManager.f + n10;
            object = homeSearchViewManager.e;
            n8 = object.isEmpty() ? 1 : 0;
            if (n8 == 0) {
                object = homeSearchViewManager.e;
                n9 = homeSearchViewManager.f;
                int n11 = ((ArrayList)object).size();
                object = (String)((ArrayList)object).get(n9 %= n11);
            } else {
                object = "";
            }
            homeSearchViewManager.g = object;
            homeSearchViewManager.a.m.setText((CharSequence)object);
            n8 = 0;
            object = null;
            n9 = 0;
            string2 = null;
            HomeSearchViewManager.N(homeSearchViewManager, false, n10, null);
        }
        return n10 != 0;
    }

    private final AnimationSet J() {
        TranslateAnimation translateAnimation;
        Animation animation = translateAnimation;
        translateAnimation = new TranslateAnimation(1, 0.0f, 1, 0.0f, 1, 0.0f, 1, -1.0f);
        long l8 = 1000L;
        translateAnimation.setDuration(l8);
        AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
        alphaAnimation.setDuration(l8);
        animation = new AnimationSet(false);
        ((AnimationSet)animation).addAnimation(translateAnimation);
        ((AnimationSet)animation).addAnimation(alphaAnimation);
        return animation;
    }

    private final void K(boolean bl) {
        LinkedHashMap<String, String> linkedHashMap = new LinkedHashMap<String, String>();
        Object object = bl ? "search_button" : "search";
        Object object2 = "module_name";
        linkedHashMap.put((String)object2, (String)object);
        object = this.g;
        if (object == null) {
            object = "";
        }
        linkedHashMap.put("hot_search_word", (String)object);
        object = com.transsion.baselib.helper.a.a;
        object2 = SubTabFragment.u;
        int n8 = HomeTabId.Companion.g();
        object2 = ((SubTabFragment$a)object2).a(n8);
        ((a)object).i((String)object2, linkedHashMap);
    }

    public static /* synthetic */ void N(HomeSearchViewManager homeSearchViewManager, boolean bl, int n8, Object object) {
        if ((n8 &= 1) != 0) {
            bl = false;
        }
        homeSearchViewManager.M(bl);
    }

    public static /* synthetic */ void a(View view) {
        HomeSearchViewManager.w(view);
    }

    public static /* synthetic */ Unit b() {
        return HomeSearchViewManager.s();
    }

    public static /* synthetic */ void c(HomeSearchViewManager homeSearchViewManager, View view) {
        HomeSearchViewManager.u(homeSearchViewManager, view);
    }

    public static /* synthetic */ View d(HomeSearchViewManager homeSearchViewManager) {
        return HomeSearchViewManager.B(homeSearchViewManager);
    }

    public static /* synthetic */ Unit e(HomeSearchViewManager homeSearchViewManager, UpdateResultEvent updateResultEvent) {
        return HomeSearchViewManager.y(homeSearchViewManager, updateResultEvent);
    }

    public static /* synthetic */ void f(HomeSearchViewManager homeSearchViewManager, View view) {
        HomeSearchViewManager.p(homeSearchViewManager, view);
    }

    public static /* synthetic */ boolean g(HomeSearchViewManager homeSearchViewManager, Message message) {
        return HomeSearchViewManager.H(homeSearchViewManager, message);
    }

    public static /* synthetic */ void h(HomeSearchViewManager homeSearchViewManager, View view) {
        HomeSearchViewManager.v(homeSearchViewManager, view);
    }

    public static /* synthetic */ Unit i(HomeSearchViewManager homeSearchViewManager, HotSubjectEntity hotSubjectEntity) {
        return HomeSearchViewManager.x(homeSearchViewManager, hotSubjectEntity);
    }

    public static final /* synthetic */ Context j(HomeSearchViewManager homeSearchViewManager) {
        return homeSearchViewManager.d;
    }

    public static final /* synthetic */ r k(HomeSearchViewManager homeSearchViewManager) {
        return homeSearchViewManager.a;
    }

    private final void m(boolean bl) {
        ViewGroup viewGroup = this.h;
        if (viewGroup != null) {
            int n8;
            Context context = viewGroup.getContext();
            int n9 = R$color.common_white;
            int n10 = androidx.core.content.b.getColor(context, n9);
            Context context2 = viewGroup.getContext();
            int n11 = R$color.transparent;
            n9 = androidx.core.content.b.getColor(context2, n11);
            n11 = R$id.title_container;
            viewGroup = (LinearLayout)viewGroup.findViewById(n11);
            n11 = viewGroup.getChildCount();
            int n12 = 0;
            for (n8 = 0; n8 < n11; ++n8) {
                Object object;
                int n13;
                Object object2;
                View view = viewGroup.getChildAt(n8);
                int n14 = view instanceof CustomPagerTitleView;
                if (n14 != 0) {
                    view = (CustomPagerTitleView)view;
                    object2 = viewGroup.getContext();
                    n13 = R$color.white_60;
                    n14 = androidx.core.content.b.getColor((Context)object2, n13);
                    ((SimplePagerTitleView)view).setNormalColor(n14);
                    ((SimplePagerTitleView)view).setSelectedColor(n10);
                    object2 = this.b;
                    n14 = ((HomeFragment)object2).I0();
                    if (n8 == n14) {
                        ((TextView)view).setTextColor(n10);
                    } else {
                        object2 = viewGroup.getContext();
                        n13 = R$color.white_60;
                        n14 = androidx.core.content.b.getColor((Context)object2, n13);
                        ((TextView)view).setTextColor(n14);
                    }
                    object2 = view.getLayoutParams();
                    object = "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams";
                    Intrinsics.f(object2, (String)object);
                    object2 = (LinearLayout.LayoutParams)object2;
                    ((LinearLayout.LayoutParams)object2).width = -2;
                    ((LinearLayout.LayoutParams)object2).height = n13 = -1;
                    view.setLayoutParams((ViewGroup.LayoutParams)object2);
                    continue;
                }
                n14 = view instanceof CustomTabAdView;
                if (n14 == 0) continue;
                view = (CustomTabAdView)view;
                object2 = viewGroup.getContext();
                n13 = R$color.white_60;
                n14 = androidx.core.content.b.getColor((Context)object2, n13);
                object = viewGroup.getContext();
                int n15 = R$color.common_white;
                n13 = androidx.core.content.b.getColor((Context)object, n15);
                ((CustomTabAdView)view).changeTextColor(n14, n13);
                object2 = this.b;
                n14 = ((HomeFragment)object2).I0();
                if (n8 == n14) {
                    ((CustomTabAdView)view).setTextColor(n10);
                    continue;
                }
                object2 = viewGroup.getContext();
                n13 = R$color.white_60;
                n14 = androidx.core.content.b.getColor((Context)object2, n13);
                ((CustomTabAdView)view).setTextColor(n14);
            }
            viewGroup = this.h;
            if (viewGroup != null && (viewGroup = (LinearLayout)viewGroup.findViewById(n10 = R$id.indicator_container)) != null) {
                n10 = viewGroup.getChildCount();
                while (n12 < n10) {
                    View view = viewGroup.getChildAt(n12);
                    n8 = view instanceof GradientLinePagerIndicator;
                    if (n8 != 0) {
                        view = (GradientLinePagerIndicator)view;
                        ((GradientLinePagerIndicator)view).setColors(n9, n9, n9);
                    }
                    ++n12;
                }
            }
        }
    }

    private final void o() {
        Object object = UpdateManager.f.a();
        boolean bl = ((UpdateManager)object).g();
        if (bl) {
            object = this.a.i;
            boolean bl2 = false;
            ((View)object).setVisibility(0);
            object = this.a.i;
            c0 c02 = new c0(this);
            ((View)object).setOnClickListener(c02);
        } else {
            object = this.a.i;
            int n8 = 8;
            ((View)object).setVisibility(n8);
        }
    }

    private static final void p(HomeSearchViewManager homeSearchViewManager, View view) {
        n0 n02 = homeSearchViewManager.l;
        HomeSearchViewManager$handleUpdateIcon$1$1 homeSearchViewManager$handleUpdateIcon$1$1 = new HomeSearchViewManager$handleUpdateIcon$1$1(homeSearchViewManager, null);
        kotlinx.coroutines.i.d(n02, null, null, homeSearchViewManager$handleUpdateIcon$1$1, 3, null);
    }

    private final AnimationSet q() {
        TranslateAnimation translateAnimation;
        Animation animation = translateAnimation;
        translateAnimation = new TranslateAnimation(1, 0.0f, 1, 0.0f, 1, 1.0f, 1, 0.0f);
        long l8 = 1000L;
        translateAnimation.setDuration(l8);
        AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
        alphaAnimation.setDuration(l8);
        animation = new AnimationSet(false);
        ((AnimationSet)animation).addAnimation(translateAnimation);
        ((AnimationSet)animation).addAnimation(alphaAnimation);
        return animation;
    }

    private final void r() {
        Object object = this.a.p;
        e0 e02 = new e0();
        ((TnTextView)object).setLocalChangeListener(e02);
        object = this.b.getActivity();
        boolean bl = false;
        e02 = null;
        if (object != null && (object = ((Activity)object).getIntent()) != null) {
            String string2 = "extra_language_activity_restart";
            bl = ((Intent)object).getBooleanExtra(string2, false);
        }
        if (bl) {
            object = PreloadTrendingData.n.a();
            ((PreloadTrendingData)object).z();
        }
    }

    private static final Unit s() {
        PreloadTrendingData.n.a().z();
        return Unit.a;
    }

    private final void t() {
        Object object = this.a.r;
        Object object2 = new x(this);
        ((View)object).setOnClickListener((View.OnClickListener)object2);
        object = this.a.q;
        object2 = new y(this);
        ((View)object).setOnClickListener((View.OnClickListener)object2);
        object = this.a.g;
        object2 = new z();
        ((View)object).setOnClickListener((View.OnClickListener)object2);
        this.r();
        object = PreloadTrendingData.n.a().H();
        object2 = this.b;
        a0 a02 = new a0(this);
        HomeSearchViewManager$b homeSearchViewManager$b = new HomeSearchViewManager$b(a02);
        ((LiveData)object).j((u)object2, homeSearchViewManager$b);
        HomeFragment homeFragment = this.b;
        b0 b02 = new b0(this);
        Object object3 = object = AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class);
        object3 = (FlowEventBus)object;
        String string2 = UpdateResultEvent.class.getName();
        Intrinsics.g(string2, "getName(...)");
        Lifecycle$State lifecycle$State = Lifecycle$State.CREATED;
        a2 a22 = y0.c().d();
        ((FlowEventBus)object3).observeEvent(homeFragment, string2, lifecycle$State, a22, false, b02);
    }

    private static final void u(HomeSearchViewManager homeSearchViewManager, View view) {
        HomeSearchViewManager.F(homeSearchViewManager, false, 1, null);
    }

    private static final void v(HomeSearchViewManager homeSearchViewManager, View view) {
        homeSearchViewManager.E(true);
    }

    private static final void w(View view) {
    }

    private static final Unit x(HomeSearchViewManager homeSearchViewManager, HotSubjectEntity object) {
        if (object != null && (object = ((HotSubjectEntity)object).getEveryoneSearch()) != null) {
            homeSearchViewManager.A((List)object);
        }
        return Unit.a;
    }

    private static final Unit y(HomeSearchViewManager homeSearchViewManager, UpdateResultEvent updateResultEvent) {
        Intrinsics.h(updateResultEvent, "it");
        homeSearchViewManager.o();
        return Unit.a;
    }

    private final void z(AppTab object) {
        Context context = this.d;
        if (context == null) {
            Intrinsics.z("context");
            context = null;
        }
        Object object2 = new CommonNavigator(context);
        this.h = object2;
        this.i = object2 = new HomeSearchViewManager$a(this, (AppTab)object);
        object = this.h;
        if (object != null) {
            ((CommonNavigator)object).setAdapter((j00.a)object2);
        }
        object = this.a.k;
        object2 = this.h;
        ((MagicIndicator)object).setNavigator((h00.a)object2);
    }

    public final void C(AppTab object) {
        Object object2 = this.b.requireContext();
        this.d = object2;
        object2 = this.a.r.getLayoutParams();
        Intrinsics.f(object2, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        object2 = (ConstraintLayout$b)object2;
        float f9 = 4.0f;
        int n8 = com.blankj.utilcode.util.a0.a(f9);
        int n9 = com.blankj.utilcode.util.d.c();
        ((ViewGroup.MarginLayoutParams)object2).topMargin = n8 += n9;
        Object object3 = this.a.r;
        ((View)object3).setLayoutParams((ViewGroup.LayoutParams)object2);
        this.k = object2;
        this.o();
        this.z((AppTab)object);
        this.t();
        object = Result.Companion;
        object = new t();
        this.c = object;
        object2 = this.a;
        object2 = ((r)object2).c;
        object3 = "flGameCenter";
        Intrinsics.g(object2, (String)object3);
        object3 = this.a;
        object3 = ((r)object3).d;
        Object object4 = "flPhoneCenter";
        Intrinsics.g(object3, (String)object4);
        object4 = this.a;
        object4 = ((r)object4).g;
        Object object5 = "ivMbLogo";
        Intrinsics.g(object4, (String)object5);
        object5 = this.b;
        object5 = androidx.lifecycle.v.a((u)object5);
        ((t)object).b((FrameLayout)object2, (FrameLayout)object3, (View)object4, (n0)object5);
        object = Unit.a;
        try {
            object = Result.constructor-impl(object);
        }
        catch (Throwable throwable) {
            object2 = Result.Companion;
            object = Result.constructor-impl(ResultKt.a(throwable));
        }
        object = Result.exceptionOrNull-impl(object);
        if (object != null) {
            object2 = lg.a.a;
            object3 = new StringBuilder();
            ((StringBuilder)object3).append("HomeSearchViewManager --> initGameCenter() --> it --> ");
            ((StringBuilder)object3).append(object);
            object4 = ((StringBuilder)object3).toString();
            int n10 = 4;
            object3 = "zxb_icon";
            object5 = null;
            a$a.l((a$a)object2, (String)object3, (String)object4, false, n10, null);
        }
        object2 = this.a.h;
        Intrinsics.g(object2, "ivNovelEnter");
        object = new v((ImageView)object2);
    }

    public final boolean D() {
        return this.j;
    }

    public final void G() {
        t t8 = this.c;
        if (t8 != null) {
            t8.c();
        }
    }

    public final void I(Network object, NetworkCapabilities networkCapabilities) {
        String string2 = "network";
        Intrinsics.h(object, string2);
        Intrinsics.h(networkCapabilities, "networkCapabilities");
        object = this.e;
        boolean bl = ((ArrayList)object).isEmpty();
        if (bl) {
            object = PreloadTrendingData.n.a();
            ((PreloadTrendingData)object).G();
        }
    }

    public final void L() {
        this.m.removeCallbacksAndMessages(null);
    }

    public final void M(boolean bl) {
        ArrayList arrayList = this.e;
        int n8 = arrayList.size();
        if (n8 <= 0) {
            return;
        }
        n8 = this.f;
        ArrayList arrayList2 = this.e;
        int n9 = arrayList2.size();
        if (n8 >= n9) {
            n8 = this.f;
            arrayList2 = this.e;
            n9 = arrayList2.size();
            this.f = n8 %= n9;
        }
        n8 = 100;
        if (bl) {
            this.L();
            Handler handler = this.m;
            long l8 = 500L;
            handler.sendEmptyMessageDelayed(n8, l8);
        } else {
            this.L();
            Handler handler = this.m;
            long l9 = 5000L;
            handler.sendEmptyMessageDelayed(n8, l9);
        }
    }

    public final void O(AppTab appTab) {
        boolean bl;
        Intrinsics.h(appTab, "appTab");
        HomeSearchViewManager$a homeSearchViewManager$a = this.i;
        if (homeSearchViewManager$a != null) {
            homeSearchViewManager$a.h(appTab);
        }
        if (bl = this.j) {
            bl = true;
            this.m(bl);
        }
    }

    public final void l(boolean bl) {
        this.j = bl;
        this.m(bl);
    }

    public final void n() {
        t t8 = this.c;
        if (t8 != null) {
            t8.a();
        }
    }
}

