package com.transsion.postdetail.shorttv;

import ak.x;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import com.blankj.utilcode.util.i;
import com.gyf.immersionbar.ImmersionBar;
import com.mbridge.msdk.MBridgeConstans;
import com.tn.lib.view.GradientLinePagerIndicator;
import com.tn.lib.widget.R$color;
import com.transsion.baseui.fragment.BaseFragment;
import com.transsion.mb.config.manager.ConfigBean;
import com.transsion.postdetail.R$string;
import com.transsion.postdetail.shorttv.widget.ShortTVTabTitleView;
import com.transsion.postdetail.ui.fragment.ShortTvVideoFragment;
import com.transsion.postdetail.ui.fragment.VideoFragment;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import lg.a;
import net.lucode.hackware.magicindicator.MagicIndicator;
import net.lucode.hackware.magicindicator.R$id;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator;
import sm.f;
import so.t;

@SourceDebugExtension
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u0000 I2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001)B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\u0004J\u000f\u0010\n\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u0004J!\u0010\u000f\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0015\u0010\u0013J\u000f\u0010\u0016\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ!\u0010 \u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0016¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\bH\u0016¢\u0006\u0004\b\"\u0010\u0004J\u0015\u0010#\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b#\u0010\u0013J\u0017\u0010%\u001a\u00020\b2\u0006\u0010$\u001a\u00020\u001eH\u0016¢\u0006\u0004\b%\u0010&R\u001c\u0010+\u001a\n (*\u0004\u0018\u00010'0'8\u0002X\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u001a\u0010/\u001a\b\u0012\u0004\u0012\u00020\u000b0,8\u0002X\u0004¢\u0006\u0006\n\u0004\b-\u0010.R \u00104\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u000201008\u0002X\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u0018\u00108\u001a\u0004\u0018\u0001058\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u0016\u0010;\u001a\u00020\u000b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u0016\u0010=\u001a\u00020\u000b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b<\u0010:R\u0018\u0010A\u001a\u0004\u0018\u00010>8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b?\u0010@R\u0018\u0010D\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bB\u0010CR\u0018\u0010F\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bE\u0010CR\u0016\u0010\u000e\u001a\u00020\r8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bG\u0010H¨\u0006J"}, d2 = {"Lcom/transsion/postdetail/shorttv/ShortTVHomeFragment;", "Lcom/transsion/baseui/fragment/BaseFragment;", "Lso/t;", "<init>", "()V", "Landroidx/fragment/app/Fragment;", "p0", "()Landroidx/fragment/app/Fragment;", "", "initViewPager", "k0", "", "position", "", "isBanner", "o0", "(IZ)V", "isWhiteFont", "n0", "(Z)V", "isWhiteBg", "l0", "s0", "()Z", "Landroid/view/LayoutInflater;", "inflater", "q0", "(Landroid/view/LayoutInflater;)Lso/t;", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "initView", "(Landroid/view/View;Landroid/os/Bundle;)V", "lazyLoadData", "m0", "outState", "onSaveInstanceState", "(Landroid/os/Bundle;)V", "", "kotlin.jvm.PlatformType", "a", "Ljava/lang/String;", "TAG", "", "b", "[Ljava/lang/Integer;", "tabs", "", "Lcom/transsion/postdetail/shorttv/widget/ShortTVTabTitleView;", "c", "Ljava/util/Map;", "tabTitleViewMap", "Lnet/lucode/hackware/magicindicator/buildins/commonnavigator/CommonNavigator;", "d", "Lnet/lucode/hackware/magicindicator/buildins/commonnavigator/CommonNavigator;", "commonNavigator", "e", "I", "defaultTabIndex", "f", "selectTabIndex", "Landroidx/viewpager2/adapter/FragmentStateAdapter;", "g", "Landroidx/viewpager2/adapter/FragmentStateAdapter;", "vpAdapter", "h", "Ljava/lang/Integer;", "selectedColor", "i", "normalColor", "j", "Z", "k", "PostDetail_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class ShortTVHomeFragment extends BaseFragment<t> {

    /* renamed from: k  reason: collision with root package name */
    public static final a f58050k = new a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public final String f58051a = ShortTVHomeFragment.class.getSimpleName();
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public final Integer[] f58052b = {Integer.valueOf(R$string.discover), Integer.valueOf(R$string.title_for_you)};
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public final Map f58053c = new LinkedHashMap();

    /* renamed from: d  reason: collision with root package name */
    private CommonNavigator f58054d;

    /* renamed from: e  reason: collision with root package name */
    private int f58055e;
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public int f58056f;

    /* renamed from: g  reason: collision with root package name */
    private FragmentStateAdapter f58057g;

    /* renamed from: h  reason: collision with root package name */
    private Integer f58058h;

    /* renamed from: i  reason: collision with root package name */
    private Integer f58059i;
    /* access modifiers changed from: private */

    /* renamed from: j  reason: collision with root package name */
    public boolean f58060j;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* compiled from: source */
    public static final class c extends ViewPager2.OnPageChangeCallback {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ShortTVHomeFragment f58064a;

        c(ShortTVHomeFragment shortTVHomeFragment) {
            this.f58064a = shortTVHomeFragment;
        }

        public void onPageScrollStateChanged(int i11) {
            MagicIndicator magicIndicator;
            super.onPageScrollStateChanged(i11);
            t tVar = (t) this.f58064a.getMViewBinding();
            if (tVar != null && (magicIndicator = tVar.f63555b) != null) {
                magicIndicator.onPageScrollStateChanged(i11);
            }
        }

        public void onPageScrolled(int i11, float f11, int i12) {
            MagicIndicator magicIndicator;
            super.onPageScrolled(i11, f11, i12);
            t tVar = (t) this.f58064a.getMViewBinding();
            if (tVar != null && (magicIndicator = tVar.f63555b) != null) {
                magicIndicator.onPageScrolled(i11, f11, i12);
            }
        }

        public void onPageSelected(int i11) {
            MagicIndicator magicIndicator;
            super.onPageSelected(i11);
            t tVar = (t) this.f58064a.getMViewBinding();
            if (!(tVar == null || (magicIndicator = tVar.f63555b) == null)) {
                magicIndicator.onPageSelected(i11);
            }
            int unused = this.f58064a.f58056f;
            this.f58064a.l0(true);
            this.f58064a.n0(true);
            this.f58064a.f58056f = i11;
            ShortTVHomeFragment shortTVHomeFragment = this.f58064a;
            shortTVHomeFragment.m0(shortTVHomeFragment.f58060j);
        }
    }

    /* compiled from: source */
    public static final class d extends FragmentStateAdapter {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ShortTVHomeFragment f58065a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        d(ShortTVHomeFragment shortTVHomeFragment) {
            super((Fragment) shortTVHomeFragment);
            this.f58065a = shortTVHomeFragment;
        }

        public Fragment createFragment(int i11) {
            a.C0299a aVar = lg.a.f27369a;
            String f02 = this.f58065a.f58051a;
            Intrinsics.g(f02, "access$getTAG$p(...)");
            a.C0299a.f(aVar, f02, "createFragment, position:" + i11, false, 4, (Object) null);
            return this.f58065a.p0();
        }

        public int getItemCount() {
            return this.f58065a.f58052b.length;
        }
    }

    private final void initViewPager() {
        ViewPager2 viewPager2;
        this.f58057g = new d(this);
        t tVar = (t) getMViewBinding();
        if (!(tVar == null || (viewPager2 = tVar.f63556c) == null)) {
            viewPager2.setAdapter(this.f58057g);
        }
        k0();
        new Handler().postDelayed(new i(this), 10);
    }

    private final void k0() {
        ViewPager2 viewPager2;
        ViewPager2 viewPager22;
        MagicIndicator magicIndicator;
        CommonNavigator commonNavigator = new CommonNavigator(requireContext());
        commonNavigator.setFollowTouch(true);
        commonNavigator.setAdapter(new b(this));
        this.f58054d = commonNavigator;
        t tVar = (t) getMViewBinding();
        if (!(tVar == null || (magicIndicator = tVar.f63555b) == null)) {
            magicIndicator.setNavigator(this.f58054d);
        }
        t tVar2 = (t) getMViewBinding();
        if (!(tVar2 == null || (viewPager22 = tVar2.f63556c) == null)) {
            viewPager22.registerOnPageChangeCallback(new c(this));
        }
        t tVar3 = (t) getMViewBinding();
        if (tVar3 != null && (viewPager2 = tVar3.f63556c) != null) {
            viewPager2.setCurrentItem(this.f58056f, false);
        }
    }

    /* access modifiers changed from: private */
    public final void l0(boolean z10) {
        if (isVisible()) {
            uy.d dVar = new uy.d(z10);
            String name = uy.d.class.getName();
            Intrinsics.g(name, "getName(...)");
            ((FlowEventBus) AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class)).postEvent(name, dVar, 0);
        }
    }

    /* access modifiers changed from: private */
    public final void n0(boolean z10) {
        ImmersionBar with = ImmersionBar.with((Fragment) this);
        boolean z11 = false;
        if (!z10 && !x.f50116a.a()) {
            z11 = true;
        }
        with.statusBarDarkFont(z11);
        with.init();
    }

    private final void o0(int i11, boolean z10) {
        int i12;
        int i13;
        LinearLayout linearLayout;
        GradientLinePagerIndicator gradientLinePagerIndicator;
        ViewGroup.LayoutParams layoutParams;
        Context requireContext = requireContext();
        Integer num = this.f58058h;
        if (num != null) {
            i12 = num.intValue();
        } else {
            i12 = R$color.text_01;
        }
        int color = androidx.core.content.b.getColor(requireContext, i12);
        Context requireContext2 = requireContext();
        Integer num2 = this.f58059i;
        if (num2 != null) {
            i13 = num2.intValue();
        } else {
            i13 = com.transsion.postdetail.R$color.short_tv_top_title_gray_color;
        }
        int color2 = androidx.core.content.b.getColor(requireContext2, i13);
        int color3 = androidx.core.content.b.getColor(requireContext(), R$color.white);
        int color4 = androidx.core.content.b.getColor(requireContext(), R$color.white_60);
        CommonNavigator commonNavigator = this.f58054d;
        if (commonNavigator != null) {
            LinearLayout linearLayout2 = (LinearLayout) commonNavigator.findViewById(R$id.title_container);
            View childAt = linearLayout2.getChildAt(0);
            View childAt2 = linearLayout2.getChildAt(1);
            if (i11 != 0) {
                if (i11 == 1) {
                    if (childAt instanceof ShortTVTabTitleView) {
                        ShortTVTabTitleView shortTVTabTitleView = (ShortTVTabTitleView) childAt;
                        shortTVTabTitleView.setNormalColor(color4);
                        shortTVTabTitleView.setTextColor(color4);
                    }
                    if (childAt2 instanceof ShortTVTabTitleView) {
                        ShortTVTabTitleView shortTVTabTitleView2 = (ShortTVTabTitleView) childAt2;
                        shortTVTabTitleView2.setSelectedColor(color3);
                        shortTVTabTitleView2.setTextColor(color3);
                    }
                }
            } else if (z10) {
                if (childAt instanceof ShortTVTabTitleView) {
                    ShortTVTabTitleView shortTVTabTitleView3 = (ShortTVTabTitleView) childAt;
                    shortTVTabTitleView3.setSelectedColor(color3);
                    shortTVTabTitleView3.setTextColor(color3);
                }
                if (childAt2 instanceof ShortTVTabTitleView) {
                    ShortTVTabTitleView shortTVTabTitleView4 = (ShortTVTabTitleView) childAt2;
                    shortTVTabTitleView4.setNormalColor(color4);
                    shortTVTabTitleView4.setTextColor(color4);
                }
            } else {
                if (childAt instanceof ShortTVTabTitleView) {
                    ShortTVTabTitleView shortTVTabTitleView5 = (ShortTVTabTitleView) childAt;
                    shortTVTabTitleView5.setSelectedColor(color);
                    shortTVTabTitleView5.setTextColor(color);
                }
                if (childAt2 instanceof ShortTVTabTitleView) {
                    ShortTVTabTitleView shortTVTabTitleView6 = (ShortTVTabTitleView) childAt2;
                    shortTVTabTitleView6.setNormalColor(color2);
                    shortTVTabTitleView6.setTextColor(color2);
                }
            }
            for (View view : CollectionsKt.o(childAt, childAt2)) {
                if (view != null) {
                    layoutParams = view.getLayoutParams();
                } else {
                    layoutParams = null;
                }
                Intrinsics.f(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
                layoutParams2.width = -2;
                layoutParams2.height = -1;
                view.setLayoutParams(layoutParams2);
            }
        }
        CommonNavigator commonNavigator2 = this.f58054d;
        if (commonNavigator2 != null && (linearLayout = (LinearLayout) commonNavigator2.findViewById(R$id.indicator_container)) != null) {
            try {
                Result.Companion companion = Result.Companion;
                int childCount = linearLayout.getChildCount();
                for (int i14 = 0; i14 < childCount; i14++) {
                    View childAt3 = linearLayout.getChildAt(i14);
                    if (childAt3 instanceof GradientLinePagerIndicator) {
                        gradientLinePagerIndicator = (GradientLinePagerIndicator) childAt3;
                    } else {
                        gradientLinePagerIndicator = null;
                    }
                    if (z10 || this.f58056f != 0) {
                        if (gradientLinePagerIndicator != null) {
                            gradientLinePagerIndicator.setColors(color3, color3, color3);
                        }
                    } else if (gradientLinePagerIndicator != null) {
                        gradientLinePagerIndicator.setColors(androidx.core.content.b.getColor(requireContext(), R$color.brand_gradient_start), androidx.core.content.b.getColor(requireContext(), R$color.brand_gradient_center), androidx.core.content.b.getColor(requireContext(), R$color.brand_gradient_end));
                    }
                }
                Result.m1constructorimpl(Unit.f74408a);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.Companion;
                Result.m1constructorimpl(ResultKt.a(th2));
            }
        }
    }

    /* access modifiers changed from: private */
    public final Fragment p0() {
        String str;
        ConfigBean c11 = f.f2508c.a().c("sa_for_you_mode", true);
        if (c11 != null) {
            str = c11.getValue();
        } else {
            str = null;
        }
        if (str != null && str.length() != 0 && !Intrinsics.c(str, "1")) {
            return VideoFragment.a.b(VideoFragment.Companion, (String) null, (String) null, (Integer) null, true, false, (String) null, true, (String) null, (String) null, false, (ArrayList) null, false, false, 8064, (Object) null);
        }
        ShortTvVideoFragment.a aVar = ShortTvVideoFragment.f58506u;
        Context requireContext = requireContext();
        Intrinsics.g(requireContext, "requireContext(...)");
        return ShortTvVideoFragment.a.b(aVar, requireContext, (String) null, (String) null, (Integer) null, true, false, (String) null, true, 64, (Object) null);
    }

    /* access modifiers changed from: private */
    public static final void r0(ShortTVHomeFragment shortTVHomeFragment) {
        try {
            Result.Companion companion = Result.Companion;
            if (shortTVHomeFragment.isAdded() && shortTVHomeFragment.getContext() != null) {
                shortTVHomeFragment.m0(shortTVHomeFragment.f58060j);
            }
            Result.m1constructorimpl(Unit.f74408a);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            Result.m1constructorimpl(ResultKt.a(th2));
        }
    }

    private final boolean s0() {
        String str;
        ConfigBean c11 = f.f2508c.a().c("shorts_tab_in_for_you", true);
        if (c11 != null) {
            str = c11.getValue();
        } else {
            str = null;
        }
        if (str == null) {
            return false;
        }
        return Intrinsics.c(str, "true");
    }

    public void initView(View view, Bundle bundle) {
        ViewGroup.LayoutParams layoutParams;
        MagicIndicator magicIndicator;
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        t tVar = (t) getMViewBinding();
        if (tVar == null || (magicIndicator = tVar.f63555b) == null) {
            layoutParams = null;
        } else {
            layoutParams = magicIndicator.getLayoutParams();
        }
        Intrinsics.f(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        ((FrameLayout.LayoutParams) layoutParams).topMargin = com.blankj.utilcode.util.d.c();
        int s02 = s0();
        this.f58055e = s02;
        if (bundle != null) {
            s02 = bundle.getInt("CURRENT_TAB", s02);
        }
        this.f58056f = s02;
        boolean z10 = true;
        if (bundle != null) {
            z10 = bundle.getBoolean("IS_BANNER", true);
        }
        this.f58060j = z10;
        initViewPager();
    }

    public final void m0(boolean z10) {
        this.f58060j = z10;
        o0(this.f58056f, z10);
    }

    public void onSaveInstanceState(Bundle bundle) {
        Intrinsics.h(bundle, "outState");
        super.onSaveInstanceState(bundle);
        bundle.putInt("CURRENT_TAB", this.f58056f);
        bundle.putBoolean("IS_BANNER", this.f58060j);
    }

    /* renamed from: q0 */
    public t getViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.h(layoutInflater, "inflater");
        t c11 = t.c(layoutInflater);
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public void lazyLoadData() {
    }

    /* compiled from: source */
    public static final class b extends j00.a {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ ShortTVHomeFragment f58061b;

        b(ShortTVHomeFragment shortTVHomeFragment) {
            this.f58061b = shortTVHomeFragment;
        }

        public int a() {
            return this.f58061b.f58052b.length;
        }

        public j00.c b(Context context) {
            Intrinsics.h(context, "context");
            Context requireContext = this.f58061b.requireContext();
            Intrinsics.g(requireContext, "requireContext(...)");
            GradientLinePagerIndicator gradientLinePagerIndicator = new GradientLinePagerIndicator(requireContext);
            ShortTVHomeFragment shortTVHomeFragment = this.f58061b;
            gradientLinePagerIndicator.setMode(2);
            gradientLinePagerIndicator.setLineHeight((float) i.e(3.0f));
            gradientLinePagerIndicator.setLineWidth((float) i.e(24.0f));
            gradientLinePagerIndicator.setRoundRadius((float) i.e(1.5f));
            gradientLinePagerIndicator.setStartInterpolator(new AccelerateInterpolator());
            gradientLinePagerIndicator.setEndInterpolator(new DecelerateInterpolator(2.0f));
            gradientLinePagerIndicator.setColors(androidx.core.content.b.getColor(shortTVHomeFragment.requireContext(), R$color.brand_gradient_start), androidx.core.content.b.getColor(shortTVHomeFragment.requireContext(), R$color.brand_gradient_center), androidx.core.content.b.getColor(shortTVHomeFragment.requireContext(), R$color.brand_gradient_end));
            return gradientLinePagerIndicator;
        }

        public j00.d c(Context context, int i11) {
            Intrinsics.h(context, "context");
            ShortTVTabTitleView shortTVTabTitleView = new ShortTVTabTitleView(context);
            ShortTVHomeFragment shortTVHomeFragment = this.f58061b;
            shortTVTabTitleView.setTextById(shortTVHomeFragment.f58052b[i11].intValue());
            shortTVTabTitleView.setOnClickListener(new a(shortTVHomeFragment, i11));
            shortTVHomeFragment.f58053c.put(Integer.valueOf(i11), shortTVTabTitleView);
            return shortTVTabTitleView;
        }

        /* compiled from: source */
        public static final class a extends com.transsion.baseui.util.f {

            /* renamed from: e  reason: collision with root package name */
            final /* synthetic */ ShortTVHomeFragment f58062e;

            /* renamed from: f  reason: collision with root package name */
            final /* synthetic */ int f58063f;

            a(ShortTVHomeFragment shortTVHomeFragment, int i11) {
                this.f58062e = shortTVHomeFragment;
                this.f58063f = i11;
            }

            public void d(View view) {
                ViewPager2 viewPager2;
                t tVar = (t) this.f58062e.getMViewBinding();
                if (!(tVar == null || (viewPager2 = tVar.f63556c) == null)) {
                    viewPager2.setCurrentItem(this.f58063f, false);
                }
                if (this.f58063f == 0) {
                    this.f58062e.f58056f = 0;
                }
            }

            public void c(View view) {
            }
        }
    }
}
