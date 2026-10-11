/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search_pugc.fragment.result;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.BaseInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.b0;
import androidx.lifecycle.c0;
import androidx.lifecycle.u;
import androidx.lifecycle.v0;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.viewpager2.widget.ViewPager2;
import com.blankj.utilcode.util.a0;
import com.tn.lib.view.GradientLinePagerIndicator;
import com.tn.lib.widget.R$color;
import com.tn.lib.widget.R$mipmap;
import com.transsion.baseui.R$string;
import com.transsion.baseui.fragment.BaseFragment;
import com.transsion.baseui.widget.CustomPagerTitleView;
import com.transsion.baseui.widget.ResourcesRequestView;
import com.transsion.publish.model.PostEntity;
import com.transsion.search.R$id;
import com.transsion.search.R$layout;
import com.transsion.search_pugc.bean.UGCSearchResultData;
import com.transsion.search_pugc.fragment.BaseSearchMainFragment;
import com.transsion.search_pugc.fragment.result.SearchResultFragment$a;
import com.transsion.search_pugc.fragment.result.SearchResultFragment$b;
import com.transsion.search_pugc.fragment.result.SearchResultFragment$c;
import com.transsion.search_pugc.fragment.result.SearchResultFragment$d;
import com.transsion.search_pugc.fragment.result.SearchResultFragment$e;
import com.transsion.search_pugc.fragment.result.SearchResultFragment$f;
import com.transsion.search_pugc.fragment.result.SearchResultViewModel;
import com.transsion.search_pugc.fragment.result.a;
import com.transsion.search_pugc.fragment.result.b;
import com.transsion.search_pugc.fragment.result.c;
import com.transsion.search_pugc.fragment.result.d;
import com.transsion.search_pugc.fragment.result.e;
import com.transsion.search_pugc.g;
import com.transsion.search_pugc.g$b;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import lg.a$a;
import net.lucode.hackware.magicindicator.MagicIndicator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator;

public final class SearchResultFragment
extends BaseSearchMainFragment {
    public static final SearchResultFragment$a i;
    private String a;
    private final Lazy b;
    private UGCSearchResultData c;
    private String d;
    private String e;
    private ResourcesRequestView f;
    private Integer g;
    private final Lazy h;

    static {
        SearchResultFragment$a searchResultFragment$a;
        i = searchResultFragment$a = new SearchResultFragment$a(null);
    }

    public SearchResultFragment() {
        Object object = new a(this);
        this.b = object = LazyKt.b((Function0)object);
        object = new b(this);
        this.h = object = LazyKt.b((Function0)object);
    }

    public static /* synthetic */ SearchResultViewModel a0(SearchResultFragment searchResultFragment) {
        return SearchResultFragment.v0(searchResultFragment);
    }

    public static /* synthetic */ Unit b0(SearchResultFragment searchResultFragment, PostEntity postEntity) {
        return SearchResultFragment.q0(searchResultFragment, postEntity);
    }

    public static /* synthetic */ Unit c0(SearchResultFragment searchResultFragment, UGCSearchResultData uGCSearchResultData) {
        return SearchResultFragment.p0(searchResultFragment, uGCSearchResultData);
    }

    public static /* synthetic */ void d0(SearchResultFragment searchResultFragment, View view) {
        SearchResultFragment.s0(searchResultFragment, view);
    }

    public static /* synthetic */ g e0(SearchResultFragment searchResultFragment) {
        return SearchResultFragment.t0(searchResultFragment);
    }

    public static final /* synthetic */ String f0(SearchResultFragment searchResultFragment) {
        return searchResultFragment.e;
    }

    public static final /* synthetic */ j00.d g0(SearchResultFragment searchResultFragment, Context context, int n8, String string2) {
        return searchResultFragment.getIndicatorText(context, n8, string2);
    }

    private final j00.d getIndicatorText(Context object, int n8, String string2) {
        int n9 = a0.a(12.0f);
        CustomPagerTitleView customPagerTitleView = new CustomPagerTitleView((Context)object, 17, n9);
        customPagerTitleView.setSelectTextSize(16.0f);
        customPagerTitleView.setText(string2);
        object = new SearchResultFragment$c(this, n8);
        customPagerTitleView.setOnClickListener((View.OnClickListener)object);
        return customPagerTitleView;
    }

    private final j00.c getIndicatorView(Context context) {
        GradientLinePagerIndicator gradientLinePagerIndicator = new GradientLinePagerIndicator(context);
        gradientLinePagerIndicator.setMode(1);
        float f9 = 2.0f;
        float f10 = a0.a(f9);
        gradientLinePagerIndicator.setLineHeight(f10);
        f10 = a0.a(24.0f);
        gradientLinePagerIndicator.setLineWidth(f10);
        BaseInterpolator baseInterpolator = new AccelerateInterpolator();
        gradientLinePagerIndicator.setStartInterpolator(baseInterpolator);
        baseInterpolator = new DecelerateInterpolator(f9);
        gradientLinePagerIndicator.setEndInterpolator(baseInterpolator);
        int n8 = R$color.white;
        int n9 = androidx.core.content.b.getColor(context, n8);
        gradientLinePagerIndicator.setColors(n9, n9, n9);
        return gradientLinePagerIndicator;
    }

    private final g getSearchReporter() {
        return (g)this.h.getValue();
    }

    public static final /* synthetic */ j00.c h0(SearchResultFragment searchResultFragment, Context context) {
        return searchResultFragment.getIndicatorView(context);
    }

    public static final /* synthetic */ String i0(SearchResultFragment searchResultFragment) {
        return searchResultFragment.a;
    }

    private final void initViewPager() {
        Object object;
        Object object2 = (rq.g)this.getMViewBinding();
        if (object2 != null && (object2 = ((rq.g)object2).c) != null) {
            Object object3 = this.getContext();
            object = new CommonNavigator((Context)object3);
            object3 = new SearchResultFragment$d(this);
            ((CommonNavigator)object).setAdapter((j00.a)object3);
            ((MagicIndicator)object2).setNavigator((h00.a)object);
        }
        if ((object2 = (rq.g)this.getMViewBinding()) != null && (object2 = ((rq.g)object2).f) != null) {
            object = new SearchResultFragment$e(this);
            ((ViewPager2)object2).setAdapter((RecyclerView$Adapter)object);
        }
    }

    public static final /* synthetic */ String j0(SearchResultFragment searchResultFragment) {
        return searchResultFragment.d;
    }

    public static final /* synthetic */ UGCSearchResultData k0(SearchResultFragment searchResultFragment) {
        return searchResultFragment.c;
    }

    private final void l0(MagicIndicator magicIndicator, ViewPager2 viewPager2) {
        SearchResultFragment$b searchResultFragment$b = new SearchResultFragment$b(magicIndicator, this);
        viewPager2.registerOnPageChangeCallback(searchResultFragment$b);
    }

    private final SearchResultViewModel o0() {
        return (SearchResultViewModel)this.b.getValue();
    }

    private static final Unit p0(SearchResultFragment object, UGCSearchResultData object2) {
        ((SearchResultFragment)object).hideLoading();
        Object object3 = null;
        boolean bl = false;
        if (object2 == null) {
            Object object4;
            Object object5 = (rq.g)((BaseFragment)object).getMViewBinding();
            if (object5 != null && (object5 = ((rq.g)object5).b) != null) {
                ((ViewGroup)object5).removeAllViews();
            }
            if ((object5 = (rq.g)((BaseFragment)object).getMViewBinding()) != null && (object5 = ((rq.g)object5).b) != null) {
                object4 = ((SearchResultFragment)object).r0();
                ((ViewGroup)object5).addView((View)object4);
            }
            if ((object5 = (rq.g)((BaseFragment)object).getMViewBinding()) != null && (object5 = ((rq.g)object5).d) != null) {
                int n8 = 4;
                ((View)object5).setVisibility(n8);
            }
            if ((object5 = (rq.g)((BaseFragment)object).getMViewBinding()) != null && (object5 = ((rq.g)object5).b) != null) {
                ((View)object5).setVisibility(0);
            }
            object5 = ((SearchResultFragment)object).getSearchReporter();
            object4 = "net_error";
            ((g)object5).x((String)object4, null);
        } else {
            Object object6 = ((UGCSearchResultData)object2).getTabs();
            boolean bl2 = object6.isEmpty();
            if (!bl2 && !(bl2 = (object6 = ((UGCSearchResultData)object2).getItems()).isEmpty())) {
                ((SearchResultFragment)object).c = object2;
                object3 = (rq.g)((BaseFragment)object).getMViewBinding();
                if (object3 != null && (object3 = ((rq.g)object3).c) != null && (object3 = ((MagicIndicator)object3).getNavigator()) != null) {
                    object3.notifyDataSetChanged();
                }
                if ((object3 = (rq.g)((BaseFragment)object).getMViewBinding()) != null && (object3 = ((rq.g)object3).f) != null && (object3 = ((ViewPager2)object3).getAdapter()) != null) {
                    ((RecyclerView$Adapter)object3).notifyDataSetChanged();
                }
                object3 = ((SearchResultFragment)object).getSearchReporter();
                object6 = "success";
                String string2 = ((UGCSearchResultData)object2).getOps();
                ((g)object3).x((String)object6, string2);
                object3 = ((BaseFragment)object).getLogViewConfig();
                if (object3 != null) {
                    object3 = ((hj.b)object3).g();
                    object6 = "ops";
                    string2 = ((UGCSearchResultData)object2).getOps();
                    object3.put(object6, string2);
                }
            } else {
                object6 = ((SearchResultFragment)object).getSearchReporter();
                String string3 = "empty";
                ((g)object6).x(string3, null);
                object3 = ((SearchResultFragment)object).o0().i();
                object6 = Boolean.TRUE;
                ((b0)object3).n(object6);
            }
        }
        object3 = ((BaseFragment)object).getLogViewConfig();
        if (object3 != null) {
            if (object2 != null) {
                bl = true;
            }
            ((hj.b)object3).k(bl);
        }
        object2 = ((SearchResultFragment)object).getSearchReporter();
        object3 = ((BaseFragment)object).getLogViewConfig();
        ((g)object2).i((hj.b)object3);
        object2 = ((SearchResultFragment)object).getSearchReporter();
        object = ((BaseFragment)object).getLogViewConfig();
        ((g)object2).D((hj.b)object);
        return Unit.a;
    }

    private static final Unit q0(SearchResultFragment object, PostEntity object2) {
        Object object3 = lg.a.a;
        Object object4 = object2 != null ? ((PostEntity)object2).getCount() : null;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Post request succeed ");
        stringBuilder.append(object2);
        stringBuilder.append(", ");
        stringBuilder.append(object4);
        object4 = stringBuilder.toString();
        int n8 = 2;
        a$a.g((a$a)object3, (String)object4, false, n8, null);
        if (object2 != null && (object3 = ((SearchResultFragment)object).g) == null) {
            object3 = ((PostEntity)object2).getCount();
            if (object3 == null) {
                object3 = 0;
            }
            ((SearchResultFragment)object).g = object3;
            object = ((SearchResultFragment)object).f;
            if (object != null) {
                int n9;
                if ((object2 = ((PostEntity)object2).getCount()) != null) {
                    n9 = (Integer)object2;
                } else {
                    n9 = 0;
                    object2 = null;
                }
                ((ResourcesRequestView)object).setCount(n9, false);
            }
        }
        return Unit.a;
    }

    private final View r0() {
        int n8;
        Object object = this.getLayoutInflater();
        int n9 = R$layout.view_search_no_network;
        Object object2 = (rq.g)this.getMViewBinding();
        if (object2 != null) {
            object2 = ((rq.g)object2).b;
        } else {
            n8 = 0;
            object2 = null;
        }
        object = ((LayoutInflater)object).inflate(n9, (ViewGroup)object2, false);
        n9 = R$id.tv_empty_tips;
        Object object3 = (TextView)((View)object).findViewById(n9);
        n8 = R$id.iv_tips;
        object2 = (ImageView)((View)object).findViewById(n8);
        int n10 = R$id.tv_retry;
        AppCompatTextView appCompatTextView = (AppCompatTextView)((View)object).findViewById(n10);
        int n11 = R$string.base_net_err;
        ((TextView)object3).setText(n11);
        n9 = R$mipmap.ic_no_network;
        ((ImageView)object2).setImageResource(n9);
        appCompatTextView.setVisibility(0);
        object3 = new e(this);
        appCompatTextView.setOnClickListener((View.OnClickListener)object3);
        Intrinsics.e(object);
        return object;
    }

    private static final void s0(SearchResultFragment searchResultFragment, View object) {
        object = searchResultFragment.a;
        if (object == null) {
            object = "";
        }
        String string2 = searchResultFragment.d;
        String string3 = searchResultFragment.e;
        searchResultFragment.u0((String)object, string2, string3);
    }

    private static final g t0(SearchResultFragment object) {
        g$b g$b = com.transsion.search_pugc.g.h;
        object = ((Fragment)object).getContext();
        return g$b.a((Context)object);
    }

    private static final SearchResultViewModel v0(SearchResultFragment y02) {
        y02 = y02.requireActivity();
        Intrinsics.g(y02, "requireActivity(...)");
        v0 v02 = new v0(y02);
        return (SearchResultViewModel)v02.a(SearchResultViewModel.class);
    }

    public void hideLoading() {
        int n8;
        Object object = (rq.g)this.getMViewBinding();
        if (object != null && (object = ((rq.g)object).e) != null) {
            n8 = 4;
            ((View)object).setVisibility(n8);
        }
        object = (rq.g)this.getMViewBinding();
        n8 = 0;
        if (object != null && (object = ((rq.g)object).f) != null) {
            ((View)object).setVisibility(0);
        }
        if ((object = (rq.g)this.getMViewBinding()) != null && (object = ((rq.g)object).c) != null) {
            ((View)object).setVisibility(0);
        }
        if ((object = (rq.g)this.getMViewBinding()) != null && (object = ((rq.g)object).d) != null) {
            ((View)object).setVisibility(0);
        }
    }

    public void initView(View object, Bundle object2) {
        Intrinsics.h(object, "view");
        this.initViewPager();
        object = this.o0().l();
        object2 = this.getViewLifecycleOwner();
        Object object3 = new c(this);
        SearchResultFragment$f searchResultFragment$f = new SearchResultFragment$f((Function1)object3);
        ((LiveData)object).j((u)object2, searchResultFragment$f);
        object = this.o0().h();
        object2 = new d(this);
        object3 = new SearchResultFragment$f((Function1)object2);
        ((LiveData)object).j(this, (c0)object3);
        object = (rq.g)this.getMViewBinding();
        if (object != null) {
            object2 = ((rq.g)object).c;
            Intrinsics.g(object2, "searchResultMagicIndicator");
            object = ((rq.g)object).f;
            object3 = "searchResultViewPager";
            Intrinsics.g(object, (String)object3);
            this.l0((MagicIndicator)object2, (ViewPager2)object);
        }
        object = this.getSearchReporter();
        object2 = this.getLogViewConfig();
        ((g)object).j((hj.b)object2);
    }

    public void lazyLoadData() {
    }

    public final UGCSearchResultData m0(String string2) {
        Object object = this.c;
        UGCSearchResultData uGCSearchResultData = null;
        boolean bl = Intrinsics.c(string2, object = object != null ? ((UGCSearchResultData)object).getTabId() : null);
        if (bl) {
            uGCSearchResultData = this.c;
        }
        return uGCSearchResultData;
    }

    public rq.g n0(LayoutInflater object) {
        Intrinsics.h(object, "inflater");
        object = rq.g.c((LayoutInflater)object);
        Intrinsics.g(object, "inflate(...)");
        return object;
    }

    public hj.b newLogViewConfig() {
        return this.getSearchReporter().g("/ugc_search/search_result");
    }

    public void startLoading() {
        int n8;
        Object object = (rq.g)this.getMViewBinding();
        if (object != null && (object = ((rq.g)object).e) != null) {
            n8 = 0;
            ((View)object).setVisibility(0);
        }
        object = (rq.g)this.getMViewBinding();
        n8 = 4;
        if (object != null && (object = ((rq.g)object).f) != null) {
            ((View)object).setVisibility(n8);
        }
        if ((object = (rq.g)this.getMViewBinding()) != null && (object = ((rq.g)object).c) != null) {
            ((View)object).setVisibility(n8);
        }
        if ((object = (rq.g)this.getMViewBinding()) != null && (object = ((rq.g)object).d) != null) {
            ((View)object).setVisibility(n8);
        }
        if ((object = (rq.g)this.getMViewBinding()) != null && (object = ((rq.g)object).b) != null) {
            ((View)object).setVisibility(n8);
        }
    }

    public final void u0(String string2, String string3, String string4) {
        Intrinsics.h(string2, "keyword");
        this.a = string2;
        this.d = string3;
        this.e = string4;
        this.startLoading();
        this.c = null;
        this.initViewPager();
        this.o0().p(string4);
        this.o0().q(1);
        SearchResultViewModel searchResultViewModel = this.o0();
        String string5 = this.getSearchReporter().f();
        SearchResultViewModel.n(searchResultViewModel, string2, "", string5, false, null, 24, null);
    }
}

