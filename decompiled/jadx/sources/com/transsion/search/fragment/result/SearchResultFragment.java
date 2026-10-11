package com.transsion.search.fragment.result;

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
import bk.h;
import com.blankj.utilcode.util.a0;
import com.mbridge.msdk.MBridgeConstans;
import com.tn.lib.view.GradientLinePagerIndicator;
import com.tn.lib.widget.R$color;
import com.tn.lib.widget.R$mipmap;
import com.transsion.baseui.widget.CustomPagerTitleView;
import com.transsion.baseui.widget.DrawableCenterTextView;
import com.transsion.baseui.widget.ResourcesRequestView;
import com.transsion.publish.model.PostEntity;
import com.transsion.pushapi.NoticePermissionFrom;
import com.transsion.search.R$id;
import com.transsion.search.R$layout;
import com.transsion.search.R$string;
import com.transsion.search.bean.Pager;
import com.transsion.search.bean.SearchResultEntity;
import com.transsion.search.bean.TabItem;
import com.transsion.search.fragment.BaseSearchMainFragment;
import com.transsion.search.viewmodel.SearchViewModel;
import com.transsion.search.widget.d;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import lg.a;
import net.lucode.hackware.magicindicator.MagicIndicator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator;
import nh.m;
import rq.g;

@SourceDebugExtension
@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 Q2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u00019B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u0019\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u0010\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J)\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00172\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010#\u001a\u00020\u00022\u0006\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b#\u0010$J\u0019\u0010'\u001a\u00020\u00052\b\u0010&\u001a\u0004\u0018\u00010%H\u0016¢\u0006\u0004\b'\u0010(J!\u0010*\u001a\u00020\u00052\u0006\u0010)\u001a\u00020\u00122\b\u0010&\u001a\u0004\u0018\u00010%H\u0017¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020\u0005H\u0016¢\u0006\u0004\b,\u0010\u0004J\u000f\u0010-\u001a\u00020\u0005H\u0016¢\u0006\u0004\b-\u0010\u0004J\u000f\u0010.\u001a\u00020\u0005H\u0016¢\u0006\u0004\b.\u0010\u0004J\u001f\u00101\u001a\u00020\u00052\u0006\u0010/\u001a\u00020\u00192\b\u00100\u001a\u0004\u0018\u00010\u0019¢\u0006\u0004\b1\u00102J\u0015\u00104\u001a\u00020\u00052\u0006\u00103\u001a\u00020\u0019¢\u0006\u0004\b4\u00105J\u000f\u00107\u001a\u000206H\u0016¢\u0006\u0004\b7\u00108R\u0018\u0010/\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u001b\u0010@\u001a\u00020;8BX\u0002¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?R\u0018\u0010D\u001a\u0004\u0018\u00010A8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bB\u0010CR\u0018\u0010H\u001a\u0004\u0018\u00010E8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bF\u0010GR\u0018\u0010L\u001a\u0004\u0018\u00010I8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bJ\u0010KR\u0018\u0010O\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bM\u0010NR\u0018\u00100\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bP\u0010:¨\u0006R"}, d2 = {"Lcom/transsion/search/fragment/result/SearchResultFragment;", "Lcom/transsion/search/fragment/BaseSearchMainFragment;", "Lrq/g;", "<init>", "()V", "", "initViewPager", "Lcom/transsion/search/bean/TabItem;", "tabItem", "Landroidx/fragment/app/Fragment;", "m0", "(Lcom/transsion/search/bean/TabItem;)Landroidx/fragment/app/Fragment;", "Lnet/lucode/hackware/magicindicator/MagicIndicator;", "magicIndicator", "Landroidx/viewpager2/widget/ViewPager2;", "viewPager", "l0", "(Lnet/lucode/hackware/magicindicator/MagicIndicator;Landroidx/viewpager2/widget/ViewPager2;)V", "Landroid/view/View;", "s0", "()Landroid/view/View;", "Landroid/content/Context;", "context", "", "index", "", "textStr", "Lj00/d;", "getIndicatorText", "(Landroid/content/Context;ILjava/lang/String;)Lj00/d;", "Lj00/c;", "getIndicatorView", "(Landroid/content/Context;)Lj00/c;", "Landroid/view/LayoutInflater;", "inflater", "n0", "(Landroid/view/LayoutInflater;)Lrq/g;", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "view", "initView", "(Landroid/view/View;Landroid/os/Bundle;)V", "startLoading", "hideLoading", "lazyLoadData", "keyword", "searchFrom", "v0", "(Ljava/lang/String;Ljava/lang/String;)V", "id", "r0", "(Ljava/lang/String;)V", "Lhj/b;", "newLogViewConfig", "()Lhj/b;", "a", "Ljava/lang/String;", "Lcom/transsion/search/fragment/result/SearchResultViewModel;", "b", "Lkotlin/Lazy;", "o0", "()Lcom/transsion/search/fragment/result/SearchResultViewModel;", "viewModel", "Lcom/transsion/search/viewmodel/SearchViewModel;", "c", "Lcom/transsion/search/viewmodel/SearchViewModel;", "searchViewModel", "Lcom/transsion/search/bean/SearchResultEntity;", "d", "Lcom/transsion/search/bean/SearchResultEntity;", "searchResultData", "Lcom/transsion/baseui/widget/ResourcesRequestView;", "e", "Lcom/transsion/baseui/widget/ResourcesRequestView;", "requestView", "f", "Ljava/lang/Integer;", "requestMovieCount", "g", "h", "Search_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class SearchResultFragment extends BaseSearchMainFragment<g> {

    /* renamed from: h  reason: collision with root package name */
    public static final a f60885h = new a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public String f60886a;

    /* renamed from: b  reason: collision with root package name */
    private final Lazy f60887b = LazyKt.b(new a(this));
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public SearchViewModel f60888c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public SearchResultEntity f60889d;

    /* renamed from: e  reason: collision with root package name */
    private ResourcesRequestView f60890e;

    /* renamed from: f  reason: collision with root package name */
    private Integer f60891f;

    /* renamed from: g  reason: collision with root package name */
    private String f60892g;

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
        final /* synthetic */ MagicIndicator f60893a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ SearchResultFragment f60894b;

        b(MagicIndicator magicIndicator, SearchResultFragment searchResultFragment) {
            this.f60893a = magicIndicator;
            this.f60894b = searchResultFragment;
        }

        public void onPageScrollStateChanged(int i11) {
            this.f60893a.onPageScrollStateChanged(i11);
        }

        public void onPageScrolled(int i11, float f11, int i12) {
            this.f60893a.onPageScrolled(i11, f11, i12);
        }

        public void onPageSelected(int i11) {
            String str;
            String str2;
            List<TabItem> tabs;
            TabItem tabItem;
            this.f60893a.onPageSelected(i11);
            d.a aVar = com.transsion.search.widget.d.f61074a;
            String i02 = this.f60894b.f60886a;
            SearchResultEntity j02 = this.f60894b.f60889d;
            if (j02 == null || (tabs = j02.getTabs()) == null || (tabItem = tabs.get(i11)) == null) {
                str = null;
            } else {
                str = tabItem.getTabId();
            }
            SearchViewModel k02 = this.f60894b.f60888c;
            if (k02 == null || (str2 = k02.s()) == null) {
                str2 = "mb_sug";
            }
            aVar.x(i02, str, str2);
        }
    }

    /* compiled from: source */
    public static final class d extends j00.a {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ SearchResultFragment f60897b;

        d(SearchResultFragment searchResultFragment) {
            this.f60897b = searchResultFragment;
        }

        public int a() {
            List<TabItem> tabs;
            SearchResultEntity j02 = this.f60897b.f60889d;
            if (j02 == null || (tabs = j02.getTabs()) == null) {
                return 0;
            }
            return tabs.size();
        }

        public j00.c b(Context context) {
            Intrinsics.h(context, "context");
            return this.f60897b.getIndicatorView(context);
        }

        public j00.d c(Context context, int i11) {
            String str;
            List<TabItem> tabs;
            TabItem tabItem;
            Intrinsics.h(context, "context");
            SearchResultFragment searchResultFragment = this.f60897b;
            SearchResultEntity j02 = searchResultFragment.f60889d;
            if (j02 == null || (tabs = j02.getTabs()) == null || (tabItem = tabs.get(i11)) == null) {
                str = null;
            } else {
                str = tabItem.getName();
            }
            return searchResultFragment.getIndicatorText(context, i11, str);
        }
    }

    /* compiled from: source */
    public static final class e extends FragmentStateAdapter {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ SearchResultFragment f60898a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        e(SearchResultFragment searchResultFragment) {
            super((Fragment) searchResultFragment);
            this.f60898a = searchResultFragment;
        }

        public Fragment createFragment(int i11) {
            TabItem tabItem;
            List<TabItem> tabs;
            SearchResultFragment searchResultFragment = this.f60898a;
            SearchResultEntity j02 = searchResultFragment.f60889d;
            if (j02 == null || (tabs = j02.getTabs()) == null) {
                tabItem = null;
            } else {
                tabItem = tabs.get(i11);
            }
            return searchResultFragment.m0(tabItem);
        }

        public int getItemCount() {
            List<TabItem> tabs;
            SearchResultEntity j02 = this.f60898a.f60889d;
            if (j02 == null || (tabs = j02.getTabs()) == null) {
                return 0;
            }
            return tabs.size();
        }
    }

    /* compiled from: source */
    static final class f implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f60899a;

        f(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f60899a = function1;
        }

        public final Function a() {
            return this.f60899a;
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
            this.f60899a.invoke(obj);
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

    /* access modifiers changed from: private */
    public final Fragment m0(TabItem tabItem) {
        String str;
        String str2;
        SearchResultEntity searchResultEntity = null;
        if (tabItem != null) {
            str = tabItem.getTabId();
        } else {
            str = null;
        }
        SearchResultEntity searchResultEntity2 = this.f60889d;
        if (searchResultEntity2 != null) {
            str2 = searchResultEntity2.getTabId();
        } else {
            str2 = null;
        }
        if (Intrinsics.c(str, str2)) {
            searchResultEntity = this.f60889d;
        }
        return SearchResultTabFragment.f60900n.a(this.f60886a, tabItem, searchResultEntity, this.f60892g);
    }

    private final SearchResultViewModel o0() {
        return (SearchResultViewModel) this.f60887b.getValue();
    }

    /* access modifiers changed from: private */
    public static final Unit p0(SearchResultFragment searchResultFragment, SearchResultEntity searchResultEntity) {
        Pager pager;
        Collection results;
        String str;
        FrameLayout frameLayout;
        View view;
        FrameLayout frameLayout2;
        FrameLayout frameLayout3;
        Collection tabs;
        Collection results2;
        ViewPager2 viewPager2;
        RecyclerView.Adapter adapter;
        MagicIndicator magicIndicator;
        h00.a navigator;
        searchResultFragment.hideLoading();
        if (searchResultEntity == null || (tabs = searchResultEntity.getTabs()) == null || tabs.isEmpty() || (results2 = searchResultEntity.getResults()) == null || results2.isEmpty()) {
            g gVar = (g) searchResultFragment.getMViewBinding();
            if (!(gVar == null || (frameLayout3 = gVar.f63134b) == null)) {
                frameLayout3.removeAllViews();
            }
            g gVar2 = (g) searchResultFragment.getMViewBinding();
            if (!(gVar2 == null || (frameLayout2 = gVar2.f63134b) == null)) {
                frameLayout2.addView(searchResultFragment.s0());
            }
            g gVar3 = (g) searchResultFragment.getMViewBinding();
            if (!(gVar3 == null || (view = gVar3.f63136d) == null)) {
                view.setVisibility(4);
            }
            g gVar4 = (g) searchResultFragment.getMViewBinding();
            if (!(gVar4 == null || (frameLayout = gVar4.f63134b) == null)) {
                frameLayout.setVisibility(0);
            }
            if (searchResultEntity != null) {
                pager = searchResultEntity.getPager();
            } else {
                pager = null;
            }
            if (pager != null && ((results = searchResultEntity.getResults()) == null || results.isEmpty())) {
                d.a aVar = com.transsion.search.widget.d.f61074a;
                String str2 = searchResultFragment.f60886a;
                String str3 = searchResultFragment.f60892g;
                SearchViewModel searchViewModel = searchResultFragment.f60888c;
                if (searchViewModel == null || (str = searchViewModel.s()) == null) {
                    str = "mb_sug";
                }
                aVar.i(str2, str3, str);
            }
        } else {
            searchResultFragment.f60889d = searchResultEntity;
            g gVar5 = (g) searchResultFragment.getMViewBinding();
            if (!(gVar5 == null || (magicIndicator = gVar5.f63135c) == null || (navigator = magicIndicator.getNavigator()) == null)) {
                navigator.notifyDataSetChanged();
            }
            g gVar6 = (g) searchResultFragment.getMViewBinding();
            if (!(gVar6 == null || (viewPager2 = gVar6.f63138f) == null || (adapter = viewPager2.getAdapter()) == null)) {
                adapter.notifyDataSetChanged();
            }
        }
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
        if (postEntity != null && searchResultFragment.f60891f == null) {
            int count = postEntity.getCount();
            if (count == null) {
                count = 0;
            }
            searchResultFragment.f60891f = count;
            ResourcesRequestView resourcesRequestView = searchResultFragment.f60890e;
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

    private final View s0() {
        FrameLayout frameLayout;
        DrawableCenterTextView drawableCenterTextView;
        FrameLayout frameLayout2 = null;
        if (m.f34545a.e()) {
            LayoutInflater layoutInflater = getLayoutInflater();
            int i11 = R$layout.view_search_empty;
            g gVar = (g) getMViewBinding();
            if (gVar != null) {
                frameLayout = gVar.f63134b;
            } else {
                frameLayout = null;
            }
            View inflate = layoutInflater.inflate(i11, frameLayout, false);
            ResourcesRequestView resourcesRequestView = (ResourcesRequestView) inflate.findViewById(R$id.resources_request);
            this.f60890e = resourcesRequestView;
            String str = this.f60886a;
            if (str == null) {
                str = "";
            }
            if (str.length() > 10) {
                String substring = str.substring(0, 10);
                Intrinsics.g(substring, "substring(...)");
                str = substring + "...";
            }
            String string = getString(R$string.search_value_no_result, this.f60886a);
            Intrinsics.g(string, "getString(...)");
            resourcesRequestView.set(string);
            resourcesRequestView.setGray(true);
            o0().m(str, true);
            this.f60891f = null;
            h mViewBinding = resourcesRequestView.getMViewBinding();
            if (!(mViewBinding == null || (drawableCenterTextView = mViewBinding.f50352e) == null)) {
                drawableCenterTextView.setOnClickListener(new d(this, str, resourcesRequestView));
            }
            Intrinsics.e(inflate);
            return inflate;
        }
        LayoutInflater layoutInflater2 = getLayoutInflater();
        int i12 = R$layout.view_search_no_network;
        g gVar2 = (g) getMViewBinding();
        if (gVar2 != null) {
            frameLayout2 = gVar2.f63134b;
        }
        View inflate2 = layoutInflater2.inflate(i12, frameLayout2, false);
        AppCompatTextView appCompatTextView = (AppCompatTextView) inflate2.findViewById(R$id.tv_retry);
        ((TextView) inflate2.findViewById(R$id.tv_empty_tips)).setText(com.transsion.baseui.R$string.base_net_err);
        ((ImageView) inflate2.findViewById(R$id.iv_tips)).setImageResource(R$mipmap.ic_no_network);
        appCompatTextView.setVisibility(0);
        appCompatTextView.setOnClickListener(new e(this));
        Intrinsics.e(inflate2);
        return inflate2;
    }

    /* access modifiers changed from: private */
    public static final void t0(SearchResultFragment searchResultFragment, String str, ResourcesRequestView resourcesRequestView, View view) {
        tp.e.f63736a.e(searchResultFragment, NoticePermissionFrom.DETAIL_NO_RES);
        SearchResultViewModel.n(searchResultFragment.o0(), str, false, 2, (Object) null);
        Integer num = searchResultFragment.f60891f;
        if (num != null) {
            Intrinsics.e(num);
            Integer valueOf = Integer.valueOf(num.intValue() + 1);
            searchResultFragment.f60891f = valueOf;
            Intrinsics.e(valueOf);
            ResourcesRequestView.setCount$default(resourcesRequestView, valueOf.intValue(), false, 2, (Object) null);
        }
    }

    /* access modifiers changed from: private */
    public static final void u0(SearchResultFragment searchResultFragment, View view) {
        String str = searchResultFragment.f60886a;
        if (str == null) {
            str = "";
        }
        searchResultFragment.v0(str, searchResultFragment.f60892g);
    }

    /* access modifiers changed from: private */
    public static final SearchResultViewModel w0(SearchResultFragment searchResultFragment) {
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
        o0().k().j(getViewLifecycleOwner(), new f(new b(this)));
        o0().i().j(this, new f(new c(this)));
        g gVar = (g) getMViewBinding();
        if (gVar != null) {
            MagicIndicator magicIndicator = gVar.f63135c;
            Intrinsics.g(magicIndicator, "searchResultMagicIndicator");
            ViewPager2 viewPager2 = gVar.f63138f;
            Intrinsics.g(viewPager2, "searchResultViewPager");
            l0(magicIndicator, viewPager2);
        }
    }

    /* renamed from: n0 */
    public g getViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.h(layoutInflater, "inflater");
        g c11 = g.c(layoutInflater);
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public hj.b newLogViewConfig() {
        String str;
        hj.b bVar = new hj.b("searchresult", false, 2, (DefaultConstructorMarker) null);
        bVar.l(true);
        bVar.g().put("search_id", BaseSearchMainFragment.Companion.a());
        HashMap g11 = bVar.g();
        SearchViewModel searchViewModel = this.f60888c;
        if (searchViewModel == null || (str = searchViewModel.s()) == null) {
            str = "mb_sug";
        }
        g11.put("sug_source", str);
        return bVar;
    }

    public void onCreate(Bundle bundle) {
        Object obj;
        super.onCreate(bundle);
        try {
            Result.Companion companion = Result.Companion;
            FragmentActivity requireActivity = requireActivity();
            Intrinsics.g(requireActivity, "requireActivity(...)");
            obj = Result.m1constructorimpl((SearchViewModel) new v0((y0) requireActivity).a(SearchViewModel.class));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m1constructorimpl(ResultKt.a(th2));
        }
        if (Result.m7isFailureimpl(obj)) {
            obj = null;
        }
        this.f60888c = (SearchViewModel) obj;
    }

    public final void r0(String str) {
        Integer num;
        ViewPager2 viewPager2;
        int i11;
        List<TabItem> tabs;
        Intrinsics.h(str, "id");
        SearchResultEntity searchResultEntity = this.f60889d;
        if (searchResultEntity == null || (tabs = searchResultEntity.getTabs()) == null) {
            num = null;
        } else {
            Iterator<TabItem> it = tabs.iterator();
            int i12 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i12 = -1;
                    break;
                } else if (Intrinsics.c(it.next().getTabId(), str)) {
                    break;
                } else {
                    i12++;
                }
            }
            num = Integer.valueOf(i12);
        }
        g gVar = (g) getMViewBinding();
        if (gVar != null && (viewPager2 = gVar.f63138f) != null) {
            if (num != null) {
                i11 = num.intValue();
            } else {
                i11 = 0;
            }
            viewPager2.setCurrentItem(i11, false);
        }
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

    public final void v0(String str, String str2) {
        String str3;
        HashMap g11;
        Intrinsics.h(str, "keyword");
        this.f60886a = str;
        startLoading();
        this.f60889d = null;
        initViewPager();
        this.f60892g = str2;
        o0().r(1);
        SearchResultViewModel.p(o0(), str, (String) null, false, 6, (Object) null);
        d.a aVar = com.transsion.search.widget.d.f61074a;
        SearchViewModel searchViewModel = this.f60888c;
        if (searchViewModel == null || (str3 = searchViewModel.s()) == null) {
            str3 = "mb_sug";
        }
        aVar.q(str, str2, str3);
        hj.b logViewConfig = getLogViewConfig();
        if (logViewConfig != null && (g11 = logViewConfig.g()) != null) {
            String str4 = (String) g11.put("keyword", str);
        }
    }

    public void lazyLoadData() {
    }

    /* compiled from: source */
    public static final class c extends com.transsion.baseui.util.f {

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ SearchResultFragment f60895e;

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ int f60896f;

        c(SearchResultFragment searchResultFragment, int i11) {
            this.f60895e = searchResultFragment;
            this.f60896f = i11;
        }

        public void d(View view) {
            ViewPager2 viewPager2;
            g gVar = (g) this.f60895e.getMViewBinding();
            if (gVar != null && (viewPager2 = gVar.f63138f) != null) {
                viewPager2.setCurrentItem(this.f60896f, false);
            }
        }

        public void c(View view) {
        }
    }
}
