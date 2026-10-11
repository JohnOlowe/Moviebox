package com.transsion.search_pugc.fragment.result;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.c0;
import androidx.lifecycle.v0;
import androidx.lifecycle.y0;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import com.blankj.utilcode.util.a0;
import com.cloud.tmc.kernel.minicover.NativeComponentConstants;
import com.mbridge.msdk.MBridgeConstans;
import com.tn.lib.view.GradientLinePagerIndicator;
import com.tn.lib.widget.R$color;
import com.tn.lib.widget.R$mipmap;
import com.transsion.baseui.R$string;
import com.transsion.baseui.widget.CustomPagerTitleView;
import com.transsion.baseui.widget.ResourcesRequestView;
import com.transsion.publish.model.PostEntity;
import com.transsion.search.R$id;
import com.transsion.search.R$layout;
import com.transsion.search_pugc.bean.SearchTab;
import com.transsion.search_pugc.bean.SecondTab;
import com.transsion.search_pugc.bean.UGCSearchResultData;
import com.transsion.search_pugc.fragment.BaseSearchMainFragment;
import java.util.List;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import lg.a;
import net.lucode.hackware.magicindicator.MagicIndicator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator;
import rq.g;

@SourceDebugExtension
@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 M2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u00014B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u001f\u0010\u000b\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ)\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001e\u001a\u00020\u00022\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ!\u0010#\u001a\u00020\u00052\u0006\u0010 \u001a\u00020\r2\b\u0010\"\u001a\u0004\u0018\u00010!H\u0017¢\u0006\u0004\b#\u0010$J\u0019\u0010'\u001a\u0004\u0018\u00010&2\b\u0010%\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\u0005H\u0016¢\u0006\u0004\b)\u0010\u0004J\u000f\u0010*\u001a\u00020\u0005H\u0016¢\u0006\u0004\b*\u0010\u0004J\u000f\u0010+\u001a\u00020\u0005H\u0016¢\u0006\u0004\b+\u0010\u0004J+\u0010/\u001a\u00020\u00052\u0006\u0010,\u001a\u00020\u00142\b\u0010-\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010.\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b/\u00100J\u000f\u00102\u001a\u000201H\u0016¢\u0006\u0004\b2\u00103R\u0018\u0010,\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b4\u00105R\u001b\u0010;\u001a\u0002068BX\u0002¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u0010:R\u0018\u0010>\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b<\u0010=R\u0018\u0010-\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b?\u00105R\u0018\u0010.\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b@\u00105R\u0018\u0010D\u001a\u0004\u0018\u00010A8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bB\u0010CR\u0018\u0010G\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bE\u0010FR\u001b\u0010L\u001a\u00020H8BX\u0002¢\u0006\f\n\u0004\bI\u00108\u001a\u0004\bJ\u0010K¨\u0006N"}, d2 = {"Lcom/transsion/search_pugc/fragment/result/SearchResultFragment;", "Lcom/transsion/search_pugc/fragment/BaseSearchMainFragment;", "Lrq/g;", "<init>", "()V", "", "initViewPager", "Lnet/lucode/hackware/magicindicator/MagicIndicator;", "magicIndicator", "Landroidx/viewpager2/widget/ViewPager2;", "viewPager", "l0", "(Lnet/lucode/hackware/magicindicator/MagicIndicator;Landroidx/viewpager2/widget/ViewPager2;)V", "Landroid/view/View;", "r0", "()Landroid/view/View;", "Landroid/content/Context;", "context", "", "index", "", "textStr", "Lj00/d;", "getIndicatorText", "(Landroid/content/Context;ILjava/lang/String;)Lj00/d;", "Lj00/c;", "getIndicatorView", "(Landroid/content/Context;)Lj00/c;", "Landroid/view/LayoutInflater;", "inflater", "n0", "(Landroid/view/LayoutInflater;)Lrq/g;", "view", "Landroid/os/Bundle;", "savedInstanceState", "initView", "(Landroid/view/View;Landroid/os/Bundle;)V", "tabId", "Lcom/transsion/search_pugc/bean/UGCSearchResultData;", "m0", "(Ljava/lang/String;)Lcom/transsion/search_pugc/bean/UGCSearchResultData;", "startLoading", "hideLoading", "lazyLoadData", "keyword", "searchFrom", "fromUGCVideoId", "u0", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Lhj/b;", "newLogViewConfig", "()Lhj/b;", "a", "Ljava/lang/String;", "Lcom/transsion/search_pugc/fragment/result/SearchResultViewModel;", "b", "Lkotlin/Lazy;", "o0", "()Lcom/transsion/search_pugc/fragment/result/SearchResultViewModel;", "viewModel", "c", "Lcom/transsion/search_pugc/bean/UGCSearchResultData;", "searchResultData", "d", "e", "Lcom/transsion/baseui/widget/ResourcesRequestView;", "f", "Lcom/transsion/baseui/widget/ResourcesRequestView;", "requestView", "g", "Ljava/lang/Integer;", "requestMovieCount", "Lcom/transsion/search_pugc/g;", "h", "getSearchReporter", "()Lcom/transsion/search_pugc/g;", "searchReporter", "i", "Search_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class SearchResultFragment extends BaseSearchMainFragment<g> {

    /* renamed from: i  reason: collision with root package name */
    public static final a f64594i = new a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public String f64595a;

    /* renamed from: b  reason: collision with root package name */
    private final Lazy f64596b = LazyKt.b(new a(this));
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public UGCSearchResultData f64597c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public String f64598d;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public String f64599e;

    /* renamed from: f  reason: collision with root package name */
    private ResourcesRequestView f64600f;

    /* renamed from: g  reason: collision with root package name */
    private Integer f64601g;

    /* renamed from: h  reason: collision with root package name */
    private final Lazy f64602h = LazyKt.b(new b(this));

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* compiled from: source */
    public static final class b extends ViewPager2.OnPageChangeCallback {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ MagicIndicator f64603a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ SearchResultFragment f64604b;

        b(MagicIndicator magicIndicator, SearchResultFragment searchResultFragment) {
            this.f64603a = magicIndicator;
            this.f64604b = searchResultFragment;
        }

        public void onPageScrollStateChanged(int i11) {
            this.f64603a.onPageScrollStateChanged(i11);
        }

        public void onPageScrolled(int i11, float f11, int i12) {
            this.f64603a.onPageScrolled(i11, f11, i12);
        }

        public void onPageSelected(int i11) {
            SearchTab searchTab;
            this.f64603a.onPageSelected(i11);
            com.transsion.search_pugc.g a11 = com.transsion.search_pugc.g.f61110h.a(this.f64604b.getContext());
            String i02 = this.f64604b.f64595a;
            UGCSearchResultData k02 = this.f64604b.f64597c;
            String str = null;
            if (k02 != null) {
                searchTab = k02.getTabs().get(i11);
            } else {
                searchTab = null;
            }
            UGCSearchResultData k03 = this.f64604b.f64597c;
            if (k03 != null) {
                str = k03.getOps();
            }
            a11.C(i02, searchTab, str);
        }
    }

    /* compiled from: source */
    public static final class d extends j00.a {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ SearchResultFragment f64607b;

        d(SearchResultFragment searchResultFragment) {
            this.f64607b = searchResultFragment;
        }

        public int a() {
            List<SearchTab> tabs;
            UGCSearchResultData k02 = this.f64607b.f64597c;
            if (k02 == null || (tabs = k02.getTabs()) == null) {
                return 0;
            }
            return tabs.size();
        }

        public j00.c b(Context context) {
            Intrinsics.h(context, "context");
            return this.f64607b.getIndicatorView(context);
        }

        public j00.d c(Context context, int i11) {
            String str;
            List<SearchTab> tabs;
            SearchTab searchTab;
            Intrinsics.h(context, "context");
            SearchResultFragment searchResultFragment = this.f64607b;
            UGCSearchResultData k02 = searchResultFragment.f64597c;
            if (k02 == null || (tabs = k02.getTabs()) == null || (searchTab = tabs.get(i11)) == null) {
                str = null;
            } else {
                str = searchTab.getName();
            }
            return searchResultFragment.getIndicatorText(context, i11, str);
        }
    }

    /* compiled from: source */
    public static final class e extends FragmentStateAdapter {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ SearchResultFragment f64608a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        e(SearchResultFragment searchResultFragment) {
            super((Fragment) searchResultFragment);
            this.f64608a = searchResultFragment;
        }

        public Fragment createFragment(int i11) {
            SearchTab searchTab;
            List<SearchTab> tabs;
            List<SearchTab> tabs2;
            UGCSearchResultData k02 = this.f64608a.f64597c;
            if (!(k02 == null || (tabs2 = k02.getTabs()) == null)) {
                SearchTab searchTab2 = tabs2.get(i11);
            }
            UGCSearchResultData k03 = this.f64608a.f64597c;
            if (k03 == null || (tabs = k03.getTabs()) == null) {
                searchTab = null;
            } else {
                searchTab = tabs.get(i11);
            }
            return SearchResultTabFragment.f64610n.a(this.f64608a.f64595a, (UGCSearchResultData) null, searchTab, this.f64608a.f64598d, this.f64608a.f64599e);
        }

        public int getItemCount() {
            List<SearchTab> tabs;
            UGCSearchResultData k02 = this.f64608a.f64597c;
            if (k02 == null || (tabs = k02.getTabs()) == null) {
                return 0;
            }
            return tabs.size();
        }
    }

    /* compiled from: source */
    static final class f implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f64609a;

        f(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f64609a = function1;
        }

        public final Function a() {
            return this.f64609a;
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
            this.f64609a.invoke(obj);
        }
    }

    /* access modifiers changed from: private */
    public final j00.d getIndicatorText(Context context, int i11, String str) {
        CustomPagerTitleView customPagerTitleView = new CustomPagerTitleView(context, 17, a0.a(12.0f));
        customPagerTitleView.setSelectTextSize(16.0f);
        customPagerTitleView.setText(str);
        customPagerTitleView.setOnClickListener(new c(this, i11));
        return customPagerTitleView;
    }

    /* access modifiers changed from: private */
    public final j00.c getIndicatorView(Context context) {
        GradientLinePagerIndicator gradientLinePagerIndicator = new GradientLinePagerIndicator(context);
        gradientLinePagerIndicator.setMode(1);
        gradientLinePagerIndicator.setLineHeight((float) a0.a(2.0f));
        gradientLinePagerIndicator.setLineWidth((float) a0.a(24.0f));
        gradientLinePagerIndicator.setStartInterpolator(new AccelerateInterpolator());
        gradientLinePagerIndicator.setEndInterpolator(new DecelerateInterpolator(2.0f));
        int color = androidx.core.content.b.getColor(context, R$color.white);
        gradientLinePagerIndicator.setColors(color, color, color);
        return gradientLinePagerIndicator;
    }

    private final com.transsion.search_pugc.g getSearchReporter() {
        return (com.transsion.search_pugc.g) this.f64602h.getValue();
    }

    private final void initViewPager() {
        ViewPager2 viewPager2;
        MagicIndicator magicIndicator;
        g gVar = (g) getMViewBinding();
        if (!(gVar == null || (magicIndicator = gVar.f63135c) == null)) {
            CommonNavigator commonNavigator = new CommonNavigator(getContext());
            commonNavigator.setAdapter(new d(this));
            magicIndicator.setNavigator(commonNavigator);
        }
        g gVar2 = (g) getMViewBinding();
        if (gVar2 != null && (viewPager2 = gVar2.f63138f) != null) {
            viewPager2.setAdapter(new e(this));
        }
    }

    private final void l0(MagicIndicator magicIndicator, ViewPager2 viewPager2) {
        viewPager2.registerOnPageChangeCallback(new b(magicIndicator, this));
    }

    private final SearchResultViewModel o0() {
        return (SearchResultViewModel) this.f64596b.getValue();
    }

    /* access modifiers changed from: private */
    public static final Unit p0(SearchResultFragment searchResultFragment, UGCSearchResultData uGCSearchResultData) {
        ViewPager2 viewPager2;
        RecyclerView.Adapter adapter;
        MagicIndicator magicIndicator;
        h00.a navigator;
        FrameLayout frameLayout;
        View view;
        FrameLayout frameLayout2;
        FrameLayout frameLayout3;
        searchResultFragment.hideLoading();
        boolean z10 = false;
        if (uGCSearchResultData == null) {
            g gVar = (g) searchResultFragment.getMViewBinding();
            if (!(gVar == null || (frameLayout3 = gVar.f63134b) == null)) {
                frameLayout3.removeAllViews();
            }
            g gVar2 = (g) searchResultFragment.getMViewBinding();
            if (!(gVar2 == null || (frameLayout2 = gVar2.f63134b) == null)) {
                frameLayout2.addView(searchResultFragment.r0());
            }
            g gVar3 = (g) searchResultFragment.getMViewBinding();
            if (!(gVar3 == null || (view = gVar3.f63136d) == null)) {
                view.setVisibility(4);
            }
            g gVar4 = (g) searchResultFragment.getMViewBinding();
            if (!(gVar4 == null || (frameLayout = gVar4.f63134b) == null)) {
                frameLayout.setVisibility(0);
            }
            searchResultFragment.getSearchReporter().x("net_error", (String) null);
        } else if (uGCSearchResultData.getTabs().isEmpty() || uGCSearchResultData.getItems().isEmpty()) {
            searchResultFragment.getSearchReporter().x("empty", (String) null);
            searchResultFragment.o0().i().n(Boolean.TRUE);
        } else {
            searchResultFragment.f64597c = uGCSearchResultData;
            g gVar5 = (g) searchResultFragment.getMViewBinding();
            if (!(gVar5 == null || (magicIndicator = gVar5.f63135c) == null || (navigator = magicIndicator.getNavigator()) == null)) {
                navigator.notifyDataSetChanged();
            }
            g gVar6 = (g) searchResultFragment.getMViewBinding();
            if (!(gVar6 == null || (viewPager2 = gVar6.f63138f) == null || (adapter = viewPager2.getAdapter()) == null)) {
                adapter.notifyDataSetChanged();
            }
            searchResultFragment.getSearchReporter().x(NativeComponentConstants.KEY_COMPONENT_RESULT_SUCCESS, uGCSearchResultData.getOps());
            hj.b logViewConfig = searchResultFragment.getLogViewConfig();
            if (logViewConfig != null) {
                logViewConfig.g().put("ops", uGCSearchResultData.getOps());
            }
        }
        hj.b logViewConfig2 = searchResultFragment.getLogViewConfig();
        if (logViewConfig2 != null) {
            if (uGCSearchResultData != null) {
                z10 = true;
            }
            logViewConfig2.k(z10);
        }
        searchResultFragment.getSearchReporter().i(searchResultFragment.getLogViewConfig());
        searchResultFragment.getSearchReporter().D(searchResultFragment.getLogViewConfig());
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit q0(SearchResultFragment searchResultFragment, PostEntity postEntity) {
        Integer num;
        int i11;
        a.C0299a aVar = lg.a.f27369a;
        if (postEntity != null) {
            num = postEntity.getCount();
        } else {
            num = null;
        }
        a.C0299a.g(aVar, "Post request succeed " + postEntity + ", " + num, false, 2, (Object) null);
        if (postEntity != null && searchResultFragment.f64601g == null) {
            int count = postEntity.getCount();
            if (count == null) {
                count = 0;
            }
            searchResultFragment.f64601g = count;
            ResourcesRequestView resourcesRequestView = searchResultFragment.f64600f;
            if (resourcesRequestView != null) {
                Integer count2 = postEntity.getCount();
                if (count2 != null) {
                    i11 = count2.intValue();
                } else {
                    i11 = 0;
                }
                resourcesRequestView.setCount(i11, false);
            }
        }
        return Unit.f74408a;
    }

    private final View r0() {
        FrameLayout frameLayout;
        LayoutInflater layoutInflater = getLayoutInflater();
        int i11 = R$layout.view_search_no_network;
        g gVar = (g) getMViewBinding();
        if (gVar != null) {
            frameLayout = gVar.f63134b;
        } else {
            frameLayout = null;
        }
        View inflate = layoutInflater.inflate(i11, frameLayout, false);
        AppCompatTextView appCompatTextView = (AppCompatTextView) inflate.findViewById(R$id.tv_retry);
        ((TextView) inflate.findViewById(R$id.tv_empty_tips)).setText(R$string.base_net_err);
        ((ImageView) inflate.findViewById(R$id.iv_tips)).setImageResource(R$mipmap.ic_no_network);
        appCompatTextView.setVisibility(0);
        appCompatTextView.setOnClickListener(new e(this));
        Intrinsics.e(inflate);
        return inflate;
    }

    /* access modifiers changed from: private */
    public static final void s0(SearchResultFragment searchResultFragment, View view) {
        String str = searchResultFragment.f64595a;
        if (str == null) {
            str = "";
        }
        searchResultFragment.u0(str, searchResultFragment.f64598d, searchResultFragment.f64599e);
    }

    /* access modifiers changed from: private */
    public static final com.transsion.search_pugc.g t0(SearchResultFragment searchResultFragment) {
        return com.transsion.search_pugc.g.f61110h.a(searchResultFragment.getContext());
    }

    /* access modifiers changed from: private */
    public static final SearchResultViewModel v0(SearchResultFragment searchResultFragment) {
        FragmentActivity requireActivity = searchResultFragment.requireActivity();
        Intrinsics.g(requireActivity, "requireActivity(...)");
        return (SearchResultViewModel) new v0((y0) requireActivity).a(SearchResultViewModel.class);
    }

    public void hideLoading() {
        View view;
        MagicIndicator magicIndicator;
        ViewPager2 viewPager2;
        ProgressBar progressBar;
        g gVar = (g) getMViewBinding();
        if (!(gVar == null || (progressBar = gVar.f63137e) == null)) {
            progressBar.setVisibility(4);
        }
        g gVar2 = (g) getMViewBinding();
        if (!(gVar2 == null || (viewPager2 = gVar2.f63138f) == null)) {
            viewPager2.setVisibility(0);
        }
        g gVar3 = (g) getMViewBinding();
        if (!(gVar3 == null || (magicIndicator = gVar3.f63135c) == null)) {
            magicIndicator.setVisibility(0);
        }
        g gVar4 = (g) getMViewBinding();
        if (gVar4 != null && (view = gVar4.f63136d) != null) {
            view.setVisibility(0);
        }
    }

    public void initView(View view, Bundle bundle) {
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        initViewPager();
        o0().l().j(getViewLifecycleOwner(), new f(new c(this)));
        o0().h().j(this, new f(new d(this)));
        g gVar = (g) getMViewBinding();
        if (gVar != null) {
            MagicIndicator magicIndicator = gVar.f63135c;
            Intrinsics.g(magicIndicator, "searchResultMagicIndicator");
            ViewPager2 viewPager2 = gVar.f63138f;
            Intrinsics.g(viewPager2, "searchResultViewPager");
            l0(magicIndicator, viewPager2);
        }
        getSearchReporter().j(getLogViewConfig());
    }

    public final UGCSearchResultData m0(String str) {
        String str2;
        UGCSearchResultData uGCSearchResultData = this.f64597c;
        if (uGCSearchResultData != null) {
            str2 = uGCSearchResultData.getTabId();
        } else {
            str2 = null;
        }
        if (Intrinsics.c(str, str2)) {
            return this.f64597c;
        }
        return null;
    }

    /* renamed from: n0 */
    public g getViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.h(layoutInflater, "inflater");
        g c11 = g.c(layoutInflater);
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public hj.b newLogViewConfig() {
        return getSearchReporter().g("/ugc_search/search_result");
    }

    public void startLoading() {
        FrameLayout frameLayout;
        View view;
        MagicIndicator magicIndicator;
        ViewPager2 viewPager2;
        ProgressBar progressBar;
        g gVar = (g) getMViewBinding();
        if (!(gVar == null || (progressBar = gVar.f63137e) == null)) {
            progressBar.setVisibility(0);
        }
        g gVar2 = (g) getMViewBinding();
        if (!(gVar2 == null || (viewPager2 = gVar2.f63138f) == null)) {
            viewPager2.setVisibility(4);
        }
        g gVar3 = (g) getMViewBinding();
        if (!(gVar3 == null || (magicIndicator = gVar3.f63135c) == null)) {
            magicIndicator.setVisibility(4);
        }
        g gVar4 = (g) getMViewBinding();
        if (!(gVar4 == null || (view = gVar4.f63136d) == null)) {
            view.setVisibility(4);
        }
        g gVar5 = (g) getMViewBinding();
        if (gVar5 != null && (frameLayout = gVar5.f63134b) != null) {
            frameLayout.setVisibility(4);
        }
    }

    public final void u0(String str, String str2, String str3) {
        Intrinsics.h(str, "keyword");
        this.f64595a = str;
        this.f64598d = str2;
        this.f64599e = str3;
        startLoading();
        this.f64597c = null;
        initViewPager();
        o0().p(str3);
        o0().q(1);
        SearchResultViewModel.n(o0(), str, "", getSearchReporter().f(), false, (SecondTab) null, 24, (Object) null);
    }

    public void lazyLoadData() {
    }

    /* compiled from: source */
    public static final class c extends com.transsion.baseui.util.f {

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ SearchResultFragment f64605e;

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ int f64606f;

        c(SearchResultFragment searchResultFragment, int i11) {
            this.f64605e = searchResultFragment;
            this.f64606f = i11;
        }

        public void d(View view) {
            ViewPager2 viewPager2;
            g gVar = (g) this.f64605e.getMViewBinding();
            if (gVar != null && (viewPager2 = gVar.f63138f) != null) {
                viewPager2.setCurrentItem(this.f64606f, false);
            }
        }

        public void c(View view) {
        }
    }
}
