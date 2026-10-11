package com.transsion.home.fragment.home;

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
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AlphaAnimation;
import android.view.animation.AnimationSet;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.TranslateAnimation;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextSwitcher;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.c0;
import androidx.lifecycle.v;
import com.blankj.utilcode.util.a0;
import com.blankj.utilcode.util.d;
import com.blankj.utilcode.util.i;
import com.tn.lib.view.GradientLinePagerIndicator;
import com.tn.lib.widget.R$color;
import com.transsion.baseui.util.f;
import com.transsion.baseui.widget.CustomPagerTitleView;
import com.transsion.home.R$layout;
import com.transsion.home.bean.AppTab;
import com.transsion.home.bean.HomeTabItem;
import com.transsion.home.bean.HotSearchKeyWord;
import com.transsion.home.bean.HotSubjectEntity;
import com.transsion.home.fragment.tab.SubTabFragment;
import com.transsion.home.p000enum.HomeTabId;
import com.transsion.home.view.CustomTabAdView;
import com.transsion.home.view.g;
import com.transsion.home.viewmodel.preload.PreloadTrendingData;
import com.transsion.usercenterapi.UpdateResultEvent;
import com.transsion.version.update.UpdateManager;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import gl.r;
import j00.c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Function;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import lg.a;
import net.lucode.hackware.magicindicator.R$id;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator;

/* compiled from: source */
public final class HomeSearchViewManager {
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public final r f54252a;

    /* renamed from: b  reason: collision with root package name */
    private final HomeFragment f54253b;

    /* renamed from: c  reason: collision with root package name */
    private t f54254c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public Context f54255d;

    /* renamed from: e  reason: collision with root package name */
    private final ArrayList f54256e = new ArrayList();

    /* renamed from: f  reason: collision with root package name */
    private int f54257f;

    /* renamed from: g  reason: collision with root package name */
    private String f54258g;

    /* renamed from: h  reason: collision with root package name */
    private CommonNavigator f54259h;

    /* renamed from: i  reason: collision with root package name */
    private a f54260i;

    /* renamed from: j  reason: collision with root package name */
    private boolean f54261j;

    /* renamed from: k  reason: collision with root package name */
    private ConstraintLayout.b f54262k;

    /* renamed from: l  reason: collision with root package name */
    private n0 f54263l = o0.a(y0.b());

    /* renamed from: m  reason: collision with root package name */
    private final Handler f54264m = new Handler(Looper.getMainLooper(), new w(this));

    /* compiled from: source */
    static final class b implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f54271a;

        b(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f54271a = function1;
        }

        public final Function a() {
            return this.f54271a;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof c0) || !(obj instanceof FunctionAdapter)) {
                return false;
            }
            return Intrinsics.c(a(), ((FunctionAdapter) obj).a());
        }

        public final int hashCode() {
            return a().hashCode();
        }

        public final /* synthetic */ void onChanged(Object obj) {
            this.f54271a.invoke(obj);
        }
    }

    public HomeSearchViewManager(r rVar, HomeFragment homeFragment) {
        Intrinsics.h(rVar, "mViewBinding");
        Intrinsics.h(homeFragment, "mFragment");
        this.f54252a = rVar;
        this.f54253b = homeFragment;
    }

    private final void A(List list) {
        this.f54252a.f61529p.setTextWithString("");
        this.f54256e.clear();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ArrayList arrayList = this.f54256e;
            String title = ((HotSearchKeyWord) it.next()).getTitle();
            if (title == null) {
                title = "";
            }
            arrayList.add(title);
        }
        TextSwitcher textSwitcher = this.f54252a.f61526m;
        if (textSwitcher.getChildCount() == 0) {
            textSwitcher.setFactory(new d0(this));
        }
        int i11 = this.f54257f;
        if (i11 >= 0 && i11 < this.f54256e.size()) {
            String str = (String) this.f54256e.get(this.f54257f);
            this.f54258g = str;
            textSwitcher.setText(str);
        }
        textSwitcher.setInAnimation(q());
        textSwitcher.setOutAnimation(J());
        N(this, false, 1, (Object) null);
    }

    /* access modifiers changed from: private */
    public static final View B(HomeSearchViewManager homeSearchViewManager) {
        return LayoutInflater.from(homeSearchViewManager.f54253b.requireContext()).inflate(R$layout.view_text, (ViewGroup) null);
    }

    private final void E(boolean z10) {
        String str;
        g.f54866a.b(false);
        yj.b bVar = (yj.b) yj.a.f64358a.a(yj.b.class);
        String str2 = "";
        if (z10) {
            if (bVar != null) {
                String str3 = this.f54258g;
                if (str3 == null) {
                    str = str2;
                } else {
                    str = str3;
                }
                if (str3 != null) {
                    str2 = str3;
                }
                ArrayList arrayList = this.f54256e;
                Context requireContext = this.f54253b.requireContext();
                Intrinsics.g(requireContext, "requireContext(...)");
                bVar.a(str, str2, arrayList, requireContext);
            }
        } else if (bVar != null) {
            String str4 = this.f54258g;
            if (str4 != null) {
                str2 = str4;
            }
            ArrayList arrayList2 = this.f54256e;
            Context requireContext2 = this.f54253b.requireContext();
            Intrinsics.g(requireContext2, "requireContext(...)");
            bVar.b(str2, arrayList2, requireContext2);
        }
        K(z10);
    }

    static /* synthetic */ void F(HomeSearchViewManager homeSearchViewManager, boolean z10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z10 = false;
        }
        homeSearchViewManager.E(z10);
    }

    /* access modifiers changed from: private */
    public static final boolean H(HomeSearchViewManager homeSearchViewManager, Message message) {
        String str;
        Intrinsics.h(message, "it");
        if (message.what == 100) {
            homeSearchViewManager.f54257f++;
            if (!homeSearchViewManager.f54256e.isEmpty()) {
                ArrayList arrayList = homeSearchViewManager.f54256e;
                str = (String) arrayList.get(homeSearchViewManager.f54257f % arrayList.size());
            } else {
                str = "";
            }
            homeSearchViewManager.f54258g = str;
            homeSearchViewManager.f54252a.f61526m.setText(str);
            N(homeSearchViewManager, false, 1, (Object) null);
        }
        return true;
    }

    private final AnimationSet J() {
        TranslateAnimation translateAnimation = new TranslateAnimation(1, 0.0f, 1, 0.0f, 1, 0.0f, 1, -1.0f);
        translateAnimation.setDuration(1000);
        AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
        alphaAnimation.setDuration(1000);
        AnimationSet animationSet = new AnimationSet(false);
        animationSet.addAnimation(translateAnimation);
        animationSet.addAnimation(alphaAnimation);
        return animationSet;
    }

    private final void K(boolean z10) {
        String str;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (z10) {
            str = "search_button";
        } else {
            str = "search";
        }
        linkedHashMap.put("module_name", str);
        String str2 = this.f54258g;
        if (str2 == null) {
            str2 = "";
        }
        linkedHashMap.put("hot_search_word", str2);
        com.transsion.baselib.helper.a.f52514a.i(SubTabFragment.f54435u.a(HomeTabId.Companion.g()), linkedHashMap);
    }

    public static /* synthetic */ void N(HomeSearchViewManager homeSearchViewManager, boolean z10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z10 = false;
        }
        homeSearchViewManager.M(z10);
    }

    private final void m(boolean z10) {
        LinearLayout linearLayout;
        CommonNavigator commonNavigator = this.f54259h;
        if (commonNavigator != null) {
            int color = androidx.core.content.b.getColor(commonNavigator.getContext(), R$color.common_white);
            int color2 = androidx.core.content.b.getColor(commonNavigator.getContext(), R$color.transparent);
            LinearLayout linearLayout2 = (LinearLayout) commonNavigator.findViewById(R$id.title_container);
            int childCount = linearLayout2.getChildCount();
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = linearLayout2.getChildAt(i11);
                if (childAt instanceof CustomPagerTitleView) {
                    CustomPagerTitleView customPagerTitleView = (CustomPagerTitleView) childAt;
                    customPagerTitleView.setNormalColor(androidx.core.content.b.getColor(linearLayout2.getContext(), R$color.white_60));
                    customPagerTitleView.setSelectedColor(color);
                    if (i11 == this.f54253b.I0()) {
                        customPagerTitleView.setTextColor(color);
                    } else {
                        customPagerTitleView.setTextColor(androidx.core.content.b.getColor(linearLayout2.getContext(), R$color.white_60));
                    }
                    ViewGroup.LayoutParams layoutParams = customPagerTitleView.getLayoutParams();
                    Intrinsics.f(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                    LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
                    layoutParams2.width = -2;
                    layoutParams2.height = -1;
                    customPagerTitleView.setLayoutParams(layoutParams2);
                } else if (childAt instanceof CustomTabAdView) {
                    CustomTabAdView customTabAdView = (CustomTabAdView) childAt;
                    customTabAdView.changeTextColor(androidx.core.content.b.getColor(linearLayout2.getContext(), R$color.white_60), androidx.core.content.b.getColor(linearLayout2.getContext(), R$color.common_white));
                    if (i11 == this.f54253b.I0()) {
                        customTabAdView.setTextColor(color);
                    } else {
                        customTabAdView.setTextColor(androidx.core.content.b.getColor(linearLayout2.getContext(), R$color.white_60));
                    }
                }
            }
            CommonNavigator commonNavigator2 = this.f54259h;
            if (commonNavigator2 != null && (linearLayout = (LinearLayout) commonNavigator2.findViewById(R$id.indicator_container)) != null) {
                int childCount2 = linearLayout.getChildCount();
                for (int i12 = 0; i12 < childCount2; i12++) {
                    View childAt2 = linearLayout.getChildAt(i12);
                    if (childAt2 instanceof GradientLinePagerIndicator) {
                        ((GradientLinePagerIndicator) childAt2).setColors(color2, color2, color2);
                    }
                }
            }
        }
    }

    private final void o() {
        if (UpdateManager.f69625f.a().g()) {
            this.f54252a.f61522i.setVisibility(0);
            this.f54252a.f61522i.setOnClickListener(new c0(this));
            return;
        }
        this.f54252a.f61522i.setVisibility(8);
    }

    /* access modifiers changed from: private */
    public static final void p(HomeSearchViewManager homeSearchViewManager, View view) {
        t1 unused = k.d(homeSearchViewManager.f54263l, (CoroutineContext) null, (CoroutineStart) null, new HomeSearchViewManager$handleUpdateIcon$1$1(homeSearchViewManager, (Continuation<? super HomeSearchViewManager$handleUpdateIcon$1$1>) null), 3, (Object) null);
    }

    private final AnimationSet q() {
        TranslateAnimation translateAnimation = new TranslateAnimation(1, 0.0f, 1, 0.0f, 1, 1.0f, 1, 0.0f);
        translateAnimation.setDuration(1000);
        AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
        alphaAnimation.setDuration(1000);
        AnimationSet animationSet = new AnimationSet(false);
        animationSet.addAnimation(translateAnimation);
        animationSet.addAnimation(alphaAnimation);
        return animationSet;
    }

    private final void r() {
        Intent intent;
        this.f54252a.f61529p.setLocalChangeListener(new e0());
        FragmentActivity activity = this.f54253b.getActivity();
        boolean z10 = false;
        if (!(activity == null || (intent = activity.getIntent()) == null)) {
            z10 = intent.getBooleanExtra("extra_language_activity_restart", false);
        }
        if (z10) {
            PreloadTrendingData.f1831n.a().z();
        }
    }

    /* access modifiers changed from: private */
    public static final Unit s() {
        PreloadTrendingData.f1831n.a().z();
        return Unit.f74408a;
    }

    private final void t() {
        this.f54252a.f61531r.setOnClickListener(new x(this));
        this.f54252a.f61530q.setOnClickListener(new y(this));
        this.f54252a.f61520g.setOnClickListener(new z());
        r();
        PreloadTrendingData.f1831n.a().H().j(this.f54253b, new b(new a0(this)));
        HomeFragment homeFragment = this.f54253b;
        b0 b0Var = new b0(this);
        String name = UpdateResultEvent.class.getName();
        Intrinsics.g(name, "getName(...)");
        ((FlowEventBus) AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class)).observeEvent(homeFragment, name, Lifecycle.State.CREATED, y0.c().d(), false, b0Var);
    }

    /* access modifiers changed from: private */
    public static final void u(HomeSearchViewManager homeSearchViewManager, View view) {
        F(homeSearchViewManager, false, 1, (Object) null);
    }

    /* access modifiers changed from: private */
    public static final void v(HomeSearchViewManager homeSearchViewManager, View view) {
        homeSearchViewManager.E(true);
    }

    /* access modifiers changed from: private */
    public static final Unit x(HomeSearchViewManager homeSearchViewManager, HotSubjectEntity hotSubjectEntity) {
        List<HotSearchKeyWord> everyoneSearch;
        if (!(hotSubjectEntity == null || (everyoneSearch = hotSubjectEntity.getEveryoneSearch()) == null)) {
            homeSearchViewManager.A(everyoneSearch);
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit y(HomeSearchViewManager homeSearchViewManager, UpdateResultEvent updateResultEvent) {
        Intrinsics.h(updateResultEvent, "it");
        homeSearchViewManager.o();
        return Unit.f74408a;
    }

    private final void z(AppTab appTab) {
        Context context = this.f54255d;
        if (context == null) {
            Intrinsics.z("context");
            context = null;
        }
        this.f54259h = new CommonNavigator(context);
        a aVar = new a(appTab);
        this.f54260i = aVar;
        CommonNavigator commonNavigator = this.f54259h;
        if (commonNavigator != null) {
            commonNavigator.setAdapter(aVar);
        }
        this.f54252a.f61524k.setNavigator(this.f54259h);
    }

    public final void C(AppTab appTab) {
        Object obj;
        this.f54255d = this.f54253b.requireContext();
        ViewGroup.LayoutParams layoutParams = this.f54252a.f61531r.getLayoutParams();
        Intrinsics.f(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.b bVar = (ConstraintLayout.b) layoutParams;
        bVar.topMargin = a0.a(4.0f) + d.c();
        this.f54252a.f61531r.setLayoutParams(bVar);
        this.f54262k = bVar;
        o();
        z(appTab);
        t();
        try {
            Result.Companion companion = Result.Companion;
            t tVar = new t();
            this.f54254c = tVar;
            FrameLayout frameLayout = this.f54252a.f61516c;
            Intrinsics.g(frameLayout, "flGameCenter");
            FrameLayout frameLayout2 = this.f54252a.f61517d;
            Intrinsics.g(frameLayout2, "flPhoneCenter");
            AppCompatImageView appCompatImageView = this.f54252a.f61520g;
            Intrinsics.g(appCompatImageView, "ivMbLogo");
            tVar.b(frameLayout, frameLayout2, appCompatImageView, v.a(this.f54253b));
            obj = Result.m1constructorimpl(Unit.f74408a);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m1constructorimpl(ResultKt.a(th2));
        }
        Throwable r72 = Result.m4exceptionOrNullimpl(obj);
        if (r72 != null) {
            a.C0299a aVar = lg.a.f27369a;
            a.C0299a.l(aVar, "zxb_icon", "HomeSearchViewManager --> initGameCenter() --> it --> " + r72, false, 4, (Object) null);
        }
        AppCompatImageView appCompatImageView2 = this.f54252a.f61521h;
        Intrinsics.g(appCompatImageView2, "ivNovelEnter");
        new v(appCompatImageView2);
    }

    public final boolean D() {
        return this.f54261j;
    }

    public final void G() {
        t tVar = this.f54254c;
        if (tVar != null) {
            tVar.c();
        }
    }

    public final void I(Network network, NetworkCapabilities networkCapabilities) {
        Intrinsics.h(network, "network");
        Intrinsics.h(networkCapabilities, "networkCapabilities");
        if (this.f54256e.isEmpty()) {
            PreloadTrendingData.f1831n.a().G();
        }
    }

    public final void L() {
        this.f54264m.removeCallbacksAndMessages((Object) null);
    }

    public final void M(boolean z10) {
        if (this.f54256e.size() > 0) {
            if (this.f54257f >= this.f54256e.size()) {
                this.f54257f %= this.f54256e.size();
            }
            if (z10) {
                L();
                this.f54264m.sendEmptyMessageDelayed(100, 500);
                return;
            }
            L();
            this.f54264m.sendEmptyMessageDelayed(100, 5000);
        }
    }

    public final void O(AppTab appTab) {
        Intrinsics.h(appTab, "appTab");
        a aVar = this.f54260i;
        if (aVar != null) {
            aVar.h(appTab);
        }
        if (this.f54261j) {
            m(true);
        }
    }

    public final void l(boolean z10) {
        this.f54261j = z10;
        m(z10);
    }

    public final void n() {
        t tVar = this.f54254c;
        if (tVar != null) {
            tVar.a();
        }
    }

    /* compiled from: source */
    private final class a extends j00.a {

        /* renamed from: b  reason: collision with root package name */
        private AppTab f54265b;

        public a(AppTab appTab) {
            this.f54265b = appTab;
        }

        public int a() {
            List<HomeTabItem> homeTabs;
            AppTab appTab = this.f54265b;
            if (appTab == null || (homeTabs = appTab.getHomeTabs()) == null) {
                return 1;
            }
            return homeTabs.size();
        }

        public c b(Context context) {
            Intrinsics.h(context, "context");
            Context j11 = HomeSearchViewManager.this.f54255d;
            if (j11 == null) {
                Intrinsics.z("context");
                j11 = null;
            }
            GradientLinePagerIndicator gradientLinePagerIndicator = new GradientLinePagerIndicator(j11);
            gradientLinePagerIndicator.setMode(2);
            gradientLinePagerIndicator.setLineHeight((float) i.e(3.0f));
            gradientLinePagerIndicator.setLineWidth((float) i.e(24.0f));
            gradientLinePagerIndicator.setRoundRadius((float) i.e(1.5f));
            gradientLinePagerIndicator.setStartInterpolator(new AccelerateInterpolator());
            gradientLinePagerIndicator.setEndInterpolator(new DecelerateInterpolator(2.0f));
            int color = androidx.core.content.b.getColor(context, R$color.transparent);
            gradientLinePagerIndicator.setColors(color, color, color);
            return gradientLinePagerIndicator;
        }

        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v5, resolved type: com.transsion.home.bean.HomeTabItem} */
        /* JADX WARNING: type inference failed for: r0v0 */
        /* JADX WARNING: type inference failed for: r0v1, types: [java.lang.CharSequence] */
        /* JADX WARNING: type inference failed for: r0v8 */
        /* JADX WARNING: type inference failed for: r0v9 */
        /* JADX WARNING: Multi-variable type inference failed */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public j00.d c(android.content.Context r5, int r6) {
            /*
                r4 = this;
                com.transsion.home.bean.AppTab r5 = r4.f54265b
                r0 = 0
                if (r5 == 0) goto L_0x0018
                java.util.List r5 = r5.getHomeTabs()
                if (r5 == 0) goto L_0x0018
                java.lang.Object r5 = r5.get(r6)
                com.transsion.home.bean.HomeTabItem r5 = (com.transsion.home.bean.HomeTabItem) r5
                if (r5 == 0) goto L_0x0018
                com.transsion.home.bean.NameImage r5 = r5.getNameImage()
                goto L_0x0019
            L_0x0018:
                r5 = r0
            L_0x0019:
                java.lang.String r1 = "context"
                if (r5 == 0) goto L_0x004d
                com.transsion.home.view.CustomTabAdView r5 = new com.transsion.home.view.CustomTabAdView
                com.transsion.home.fragment.home.HomeSearchViewManager r2 = com.transsion.home.fragment.home.HomeSearchViewManager.this
                android.content.Context r2 = r2.f54255d
                if (r2 != 0) goto L_0x002b
                kotlin.jvm.internal.Intrinsics.z(r1)
                r2 = r0
            L_0x002b:
                r5.<init>(r2)
                com.transsion.home.fragment.home.HomeSearchViewManager r1 = com.transsion.home.fragment.home.HomeSearchViewManager.this
                com.transsion.home.fragment.home.HomeSearchViewManager$a$a r2 = new com.transsion.home.fragment.home.HomeSearchViewManager$a$a
                r2.<init>(r1, r6)
                r5.setOnClickListener(r2)
                com.transsion.home.bean.AppTab r1 = r4.f54265b
                if (r1 == 0) goto L_0x0049
                java.util.List r1 = r1.getHomeTabs()
                if (r1 == 0) goto L_0x0049
                java.lang.Object r6 = r1.get(r6)
                r0 = r6
                com.transsion.home.bean.HomeTabItem r0 = (com.transsion.home.bean.HomeTabItem) r0
            L_0x0049:
                r5.showData(r0)
                return r5
            L_0x004d:
                r5 = 1092616192(0x41200000, float:10.0)
                int r5 = com.blankj.utilcode.util.a0.a(r5)
                com.transsion.baseui.widget.CustomPagerTitleView r2 = new com.transsion.baseui.widget.CustomPagerTitleView
                com.transsion.home.fragment.home.HomeSearchViewManager r3 = com.transsion.home.fragment.home.HomeSearchViewManager.this
                android.content.Context r3 = r3.f54255d
                if (r3 != 0) goto L_0x0061
                kotlin.jvm.internal.Intrinsics.z(r1)
                r3 = r0
            L_0x0061:
                r1 = 17
                r2.<init>(r3, r1, r5)
                com.transsion.home.fragment.home.HomeSearchViewManager r5 = com.transsion.home.fragment.home.HomeSearchViewManager.this
                com.transsion.home.bean.AppTab r1 = r4.f54265b
                if (r1 == 0) goto L_0x007e
                java.util.List r1 = r1.getHomeTabs()
                if (r1 == 0) goto L_0x007e
                java.lang.Object r1 = r1.get(r6)
                com.transsion.home.bean.HomeTabItem r1 = (com.transsion.home.bean.HomeTabItem) r1
                if (r1 == 0) goto L_0x007e
                java.lang.String r0 = r1.getName()
            L_0x007e:
                r2.setText(r0)
                r0 = 1098907648(0x41800000, float:16.0)
                r2.setTextSize(r0)
                com.transsion.home.fragment.home.HomeSearchViewManager$a$b r0 = new com.transsion.home.fragment.home.HomeSearchViewManager$a$b
                r0.<init>(r5, r6)
                r2.setOnClickListener(r0)
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.transsion.home.fragment.home.HomeSearchViewManager.a.c(android.content.Context, int):j00.d");
        }

        public final void h(AppTab appTab) {
            this.f54265b = appTab;
            e();
        }

        /* renamed from: com.transsion.home.fragment.home.HomeSearchViewManager$a$a  reason: collision with other inner class name */
        /* compiled from: source */
        public static final class C0681a extends f {

            /* renamed from: e  reason: collision with root package name */
            final /* synthetic */ HomeSearchViewManager f54267e;

            /* renamed from: f  reason: collision with root package name */
            final /* synthetic */ int f54268f;

            C0681a(HomeSearchViewManager homeSearchViewManager, int i11) {
                this.f54267e = homeSearchViewManager;
                this.f54268f = i11;
            }

            public void d(View view) {
                this.f54267e.f54252a.f61532s.setCurrentItem(this.f54268f, false);
                this.f54267e.f54252a.f61524k.onPageScrolled(this.f54268f, 0.0f, 0);
            }

            public void c(View view) {
            }
        }

        /* compiled from: source */
        public static final class b extends f {

            /* renamed from: e  reason: collision with root package name */
            final /* synthetic */ HomeSearchViewManager f54269e;

            /* renamed from: f  reason: collision with root package name */
            final /* synthetic */ int f54270f;

            b(HomeSearchViewManager homeSearchViewManager, int i11) {
                this.f54269e = homeSearchViewManager;
                this.f54270f = i11;
            }

            public void d(View view) {
                this.f54269e.f54252a.f61532s.setCurrentItem(this.f54270f, false);
                this.f54269e.f54252a.f61524k.onPageScrolled(this.f54270f, 0.0f, 0);
            }

            public void c(View view) {
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void w(View view) {
    }
}
