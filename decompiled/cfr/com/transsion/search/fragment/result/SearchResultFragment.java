/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search.fragment.result;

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
import androidx.lifecycle.c0;
import androidx.lifecycle.u;
import androidx.lifecycle.v0;
import androidx.lifecycle.y0;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.viewpager2.widget.ViewPager2;
import bk.h;
import com.blankj.utilcode.util.a0;
import com.tn.lib.view.GradientLinePagerIndicator;
import com.tn.lib.widget.R$color;
import com.tn.lib.widget.R$mipmap;
import com.transsion.baseui.fragment.BaseFragment;
import com.transsion.baseui.widget.CustomPagerTitleView;
import com.transsion.baseui.widget.ResourcesRequestView;
import com.transsion.publish.model.PostEntity;
import com.transsion.pushapi.NoticePermissionFrom;
import com.transsion.search.R$id;
import com.transsion.search.R$layout;
import com.transsion.search.R$string;
import com.transsion.search.bean.SearchResultEntity;
import com.transsion.search.bean.TabItem;
import com.transsion.search.fragment.BaseSearchMainFragment;
import com.transsion.search.fragment.result.SearchResultFragment$a;
import com.transsion.search.fragment.result.SearchResultFragment$b;
import com.transsion.search.fragment.result.SearchResultFragment$c;
import com.transsion.search.fragment.result.SearchResultFragment$d;
import com.transsion.search.fragment.result.SearchResultFragment$e;
import com.transsion.search.fragment.result.SearchResultFragment$f;
import com.transsion.search.fragment.result.SearchResultTabFragment;
import com.transsion.search.fragment.result.SearchResultTabFragment$a;
import com.transsion.search.fragment.result.SearchResultViewModel;
import com.transsion.search.fragment.result.a;
import com.transsion.search.fragment.result.b;
import com.transsion.search.fragment.result.c;
import com.transsion.search.fragment.result.d;
import com.transsion.search.fragment.result.e;
import com.transsion.search.viewmodel.SearchViewModel;
import com.transsion.search.widget.d$a;
import java.util.Collection;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import lg.a$a;
import net.lucode.hackware.magicindicator.MagicIndicator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator;
import nh.m;
import rq.g;

public final class SearchResultFragment
extends BaseSearchMainFragment {
    public static final SearchResultFragment$a h;
    private String a;
    private final Lazy b;
    private SearchViewModel c;
    private SearchResultEntity d;
    private ResourcesRequestView e;
    private Integer f;
    private String g;

    static {
        SearchResultFragment$a searchResultFragment$a;
        h = searchResultFragment$a = new SearchResultFragment$a(null);
    }

    public SearchResultFragment() {
        Object object = new a(this);
        this.b = object = LazyKt.b((Function0)object);
    }

    public static /* synthetic */ void a0(SearchResultFragment searchResultFragment, View view) {
        SearchResultFragment.u0(searchResultFragment, view);
    }

    public static /* synthetic */ SearchResultViewModel b0(SearchResultFragment searchResultFragment) {
        return SearchResultFragment.w0(searchResultFragment);
    }

    public static /* synthetic */ Unit c0(SearchResultFragment searchResultFragment, SearchResultEntity searchResultEntity) {
        return SearchResultFragment.p0(searchResultFragment, searchResultEntity);
    }

    public static /* synthetic */ Unit d0(SearchResultFragment searchResultFragment, PostEntity postEntity) {
        return SearchResultFragment.q0(searchResultFragment, postEntity);
    }

    public static /* synthetic */ void e0(SearchResultFragment searchResultFragment, String string2, ResourcesRequestView resourcesRequestView, View view) {
        SearchResultFragment.t0(searchResultFragment, string2, resourcesRequestView, view);
    }

    public static final /* synthetic */ Fragment f0(SearchResultFragment searchResultFragment, TabItem tabItem) {
        return searchResultFragment.m0(tabItem);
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

    public static final /* synthetic */ j00.c h0(SearchResultFragment searchResultFragment, Context context) {
        return searchResultFragment.getIndicatorView(context);
    }

    public static final /* synthetic */ String i0(SearchResultFragment searchResultFragment) {
        return searchResultFragment.a;
    }

    private final void initViewPager() {
        Object object;
        Object object2 = (g)this.getMViewBinding();
        if (object2 != null && (object2 = ((g)object2).c) != null) {
            Object object3 = this.getContext();
            object = new CommonNavigator((Context)object3);
            object3 = new SearchResultFragment$d(this);
            ((CommonNavigator)object).setAdapter((j00.a)object3);
            ((MagicIndicator)object2).setNavigator((h00.a)object);
        }
        if ((object2 = (g)this.getMViewBinding()) != null && (object2 = ((g)object2).f) != null) {
            object = new SearchResultFragment$e(this);
            ((ViewPager2)object2).setAdapter((RecyclerView$Adapter)object);
        }
    }

    public static final /* synthetic */ SearchResultEntity j0(SearchResultFragment searchResultFragment) {
        return searchResultFragment.d;
    }

    public static final /* synthetic */ SearchViewModel k0(SearchResultFragment searchResultFragment) {
        return searchResultFragment.c;
    }

    private final void l0(MagicIndicator magicIndicator, ViewPager2 viewPager2) {
        SearchResultFragment$b searchResultFragment$b = new SearchResultFragment$b(magicIndicator, this);
        viewPager2.registerOnPageChangeCallback(searchResultFragment$b);
    }

    private final Fragment m0(TabItem tabItem) {
        boolean bl;
        Object object;
        SearchResultEntity searchResultEntity = null;
        if (tabItem != null) {
            object = tabItem.getTabId();
        } else {
            bl = false;
            object = null;
        }
        Object object2 = this.d;
        object2 = object2 != null ? ((SearchResultEntity)object2).getTabId() : null;
        bl = Intrinsics.c(object, object2);
        if (bl) {
            searchResultEntity = this.d;
        }
        object = SearchResultTabFragment.n;
        object2 = this.a;
        String string2 = this.g;
        return ((SearchResultTabFragment$a)object).a((String)object2, tabItem, searchResultEntity, string2);
    }

    private final SearchResultViewModel o0() {
        return (SearchResultViewModel)this.b.getValue();
    }

    private static final Unit p0(SearchResultFragment object, SearchResultEntity object2) {
        boolean bl;
        Object object3;
        ((SearchResultFragment)object).hideLoading();
        if (object2 != null && (object3 = (Collection)((SearchResultEntity)object2).getTabs()) != null && !(bl = object3.isEmpty()) && (object3 = (Collection)((SearchResultEntity)object2).getResults()) != null && !(bl = object3.isEmpty())) {
            ((SearchResultFragment)object).d = object2;
            object2 = (g)((BaseFragment)object).getMViewBinding();
            if (object2 != null && (object2 = ((g)object2).c) != null && (object2 = ((MagicIndicator)object2).getNavigator()) != null) {
                object2.notifyDataSetChanged();
            }
            if ((object = (g)((BaseFragment)object).getMViewBinding()) != null && (object = ((g)object).f) != null && (object = ((ViewPager2)object).getAdapter()) != null) {
                ((RecyclerView$Adapter)object).notifyDataSetChanged();
            }
        } else {
            boolean bl2;
            int n8;
            Object object4;
            object3 = (g)((BaseFragment)object).getMViewBinding();
            if (object3 != null && (object3 = ((g)object3).b) != null) {
                ((ViewGroup)object3).removeAllViews();
            }
            if ((object3 = (g)((BaseFragment)object).getMViewBinding()) != null && (object3 = ((g)object3).b) != null) {
                object4 = ((SearchResultFragment)object).s0();
                ((ViewGroup)object3).addView((View)object4);
            }
            if ((object3 = (g)((BaseFragment)object).getMViewBinding()) != null && (object3 = ((g)object3).d) != null) {
                n8 = 4;
                ((View)object3).setVisibility(n8);
            }
            if ((object3 = (g)((BaseFragment)object).getMViewBinding()) != null && (object3 = ((g)object3).b) != null) {
                n8 = 0;
                object4 = null;
                ((View)object3).setVisibility(0);
            }
            if (object2 != null) {
                object3 = ((SearchResultEntity)object2).getPager();
            } else {
                bl = false;
                object3 = null;
            }
            if (object3 != null && ((object2 = (Collection)((SearchResultEntity)object2).getResults()) == null || (bl2 = object2.isEmpty()))) {
                object2 = com.transsion.search.widget.d.a;
                object3 = ((SearchResultFragment)object).a;
                object4 = ((SearchResultFragment)object).g;
                object = ((SearchResultFragment)object).c;
                if (object == null || (object = ((SearchViewModel)object).s()) == null) {
                    object = "mb_sug";
                }
                ((d$a)object2).i((String)object3, (String)object4, (String)object);
            }
        }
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
        if (object2 != null && (object3 = ((SearchResultFragment)object).f) == null) {
            object3 = ((PostEntity)object2).getCount();
            if (object3 == null) {
                object3 = 0;
            }
            ((SearchResultFragment)object).f = object3;
            object = ((SearchResultFragment)object).e;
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

    private final View s0() {
        boolean bl = true;
        Object object = m.a;
        boolean n8 = ((m)object).e();
        int n9 = 0;
        Object object2 = null;
        Object object3 = null;
        if (n8) {
            CharSequence charSequence;
            int n10;
            int n11;
            ResourcesRequestView resourcesRequestView;
            object = this.getLayoutInflater();
            int n12 = R$layout.view_search_empty;
            Object object4 = (g)this.getMViewBinding();
            if (object4 != null) {
                object4 = ((g)object4).b;
            } else {
                boolean bl2 = false;
                object4 = null;
            }
            object = ((LayoutInflater)object).inflate(n12, (ViewGroup)object4, false);
            n12 = R$id.resources_request;
            this.e = resourcesRequestView = (ResourcesRequestView)((View)object).findViewById(n12);
            object4 = this.a;
            if (object4 == null) {
                object4 = "";
            }
            if ((n11 = ((String)object4).length()) > (n10 = 10)) {
                object4 = ((String)object4).substring(0, n10);
                Intrinsics.g(object4, "substring(...)");
                charSequence = new StringBuilder();
                ((StringBuilder)charSequence).append((String)object4);
                ((StringBuilder)charSequence).append("...");
                object4 = ((StringBuilder)charSequence).toString();
            }
            n11 = R$string.search_value_no_result;
            String string2 = this.a;
            Object[] objectArray = new Object[bl];
            objectArray[0] = string2;
            object3 = this.getString(n11, objectArray);
            charSequence = "getString(...)";
            Intrinsics.g(object3, (String)charSequence);
            resourcesRequestView.set((String)object3);
            resourcesRequestView.setGray(bl);
            object3 = this.o0();
            ((SearchResultViewModel)object3).m((String)object4, bl);
            this.f = null;
            Object object5 = resourcesRequestView.getMViewBinding();
            if (object5 != null && (object5 = ((h)object5).e) != null) {
                object2 = new d(this, (String)object4, resourcesRequestView);
                ((View)object5).setOnClickListener((View.OnClickListener)object2);
            }
            Intrinsics.e(object);
            return object;
        }
        Object object6 = this.getLayoutInflater();
        int n13 = R$layout.view_search_no_network;
        Object object7 = (g)this.getMViewBinding();
        if (object7 != null) {
            object2 = ((g)object7).b;
        }
        object6 = ((LayoutInflater)object6).inflate(n13, (ViewGroup)object2, false);
        int n14 = R$id.tv_empty_tips;
        object = (TextView)((View)object6).findViewById(n14);
        n9 = R$id.iv_tips;
        object2 = (ImageView)((View)object6).findViewById(n9);
        int n15 = R$id.tv_retry;
        object7 = (AppCompatTextView)((View)object6).findViewById(n15);
        int n16 = com.transsion.baseui.R$string.base_net_err;
        ((TextView)object).setText(n16);
        int n17 = R$mipmap.ic_no_network;
        ((ImageView)object2).setImageResource(n17);
        ((View)object7).setVisibility(0);
        object = new e(this);
        ((View)object7).setOnClickListener((View.OnClickListener)object);
        Intrinsics.e(object6);
        return object6;
    }

    private static final void t0(SearchResultFragment searchResultFragment, String object, ResourcesRequestView resourcesRequestView, View object2) {
        object2 = tp.e.a;
        NoticePermissionFrom noticePermissionFrom = NoticePermissionFrom.DETAIL_NO_RES;
        ((tp.e)object2).e(searchResultFragment, noticePermissionFrom);
        object2 = searchResultFragment.o0();
        noticePermissionFrom = null;
        int n8 = 2;
        SearchResultViewModel.n((SearchResultViewModel)object2, (String)object, false, n8, null);
        object = searchResultFragment.f;
        if (object != null) {
            Intrinsics.e(object);
            int n9 = (Integer)object + 1;
            searchResultFragment.f = object = Integer.valueOf(n9);
            Intrinsics.e(object);
            int n10 = (Integer)object;
            ResourcesRequestView.setCount$default(resourcesRequestView, n10, false, n8, null);
        }
    }

    private static final void u0(SearchResultFragment searchResultFragment, View object) {
        object = searchResultFragment.a;
        if (object == null) {
            object = "";
        }
        String string2 = searchResultFragment.g;
        searchResultFragment.v0((String)object, string2);
    }

    private static final SearchResultViewModel w0(SearchResultFragment y02) {
        y02 = y02.requireActivity();
        Intrinsics.g(y02, "requireActivity(...)");
        v0 v02 = new v0(y02);
        return (SearchResultViewModel)v02.a(SearchResultViewModel.class);
    }

    public void hideLoading() {
        int n8;
        Object object = (g)this.getMViewBinding();
        if (object != null && (object = ((g)object).e) != null) {
            n8 = 4;
            ((View)object).setVisibility(n8);
        }
        object = (g)this.getMViewBinding();
        n8 = 0;
        if (object != null && (object = ((g)object).f) != null) {
            ((View)object).setVisibility(0);
        }
        if ((object = (g)this.getMViewBinding()) != null && (object = ((g)object).c) != null) {
            ((View)object).setVisibility(0);
        }
        if ((object = (g)this.getMViewBinding()) != null && (object = ((g)object).d) != null) {
            ((View)object).setVisibility(0);
        }
    }

    public void initView(View object, Bundle object2) {
        Intrinsics.h(object, "view");
        this.initViewPager();
        object = this.o0().k();
        object2 = this.getViewLifecycleOwner();
        Object object3 = new b(this);
        SearchResultFragment$f searchResultFragment$f = new SearchResultFragment$f((Function1)object3);
        ((LiveData)object).j((u)object2, searchResultFragment$f);
        object = this.o0().i();
        object2 = new c(this);
        object3 = new SearchResultFragment$f((Function1)object2);
        ((LiveData)object).j(this, (c0)object3);
        object = (g)this.getMViewBinding();
        if (object != null) {
            object2 = ((g)object).c;
            Intrinsics.g(object2, "searchResultMagicIndicator");
            object = ((g)object).f;
            object3 = "searchResultViewPager";
            Intrinsics.g(object, (String)object3);
            this.l0((MagicIndicator)object2, (ViewPager2)object);
        }
    }

    public void lazyLoadData() {
    }

    public g n0(LayoutInflater object) {
        Intrinsics.h(object, "inflater");
        object = rq.g.c((LayoutInflater)object);
        Intrinsics.g(object, "inflate(...)");
        return object;
    }

    public hj.b newLogViewConfig() {
        hj.b b9 = new hj.b("searchresult", false, 2, null);
        boolean bl = true;
        b9.l(bl);
        HashMap hashMap = b9.g();
        Object object = BaseSearchMainFragment.Companion.a();
        String string2 = "search_id";
        hashMap.put(string2, object);
        hashMap = b9.g();
        object = this.c;
        if (object == null || (object = ((SearchViewModel)object).s()) == null) {
            object = "mb_sug";
        }
        hashMap.put("sug_source", object);
        return b9;
    }

    public void onCreate(Bundle object) {
        super.onCreate((Bundle)object);
        object = Result.Companion;
        Class<SearchViewModel> clazz = this.requireActivity();
        String string2 = "requireActivity(...)";
        Intrinsics.g(clazz, string2);
        object = new v0((y0)((Object)clazz));
        clazz = SearchViewModel.class;
        object = ((v0)object).a(clazz);
        object = (SearchViewModel)object;
        try {
            object = Result.constructor-impl(object);
        }
        catch (Throwable throwable) {
            clazz = Result.Companion;
            object = Result.constructor-impl(ResultKt.a(throwable));
        }
        boolean bl = Result.isFailure-impl(object);
        if (bl) {
            object = null;
        }
        this.c = object = (SearchViewModel)object;
    }

    public final void r0(String object) {
        int n8;
        Intrinsics.h(object, "id");
        Object object2 = this.d;
        if (object2 != null && (object2 = ((SearchResultEntity)object2).getTabs()) != null) {
            int n9;
            block7: {
                boolean bl;
                object2 = object2.iterator();
                n9 = 0;
                while (bl = object2.hasNext()) {
                    String string2 = ((TabItem)object2.next()).getTabId();
                    bl = Intrinsics.c(string2, object);
                    if (!bl) {
                        ++n9;
                        continue;
                    }
                    break block7;
                }
                n9 = -1;
            }
            object = n9;
        } else {
            n8 = 0;
            object = null;
        }
        object2 = (g)this.getMViewBinding();
        if (object2 != null && (object2 = ((g)object2).f) != null) {
            if (object != null) {
                n8 = (Integer)object;
            } else {
                n8 = 0;
                object = null;
            }
            ((ViewPager2)object2).setCurrentItem(n8, false);
        }
    }

    public void startLoading() {
        int n8;
        Object object = (g)this.getMViewBinding();
        if (object != null && (object = ((g)object).e) != null) {
            n8 = 0;
            ((View)object).setVisibility(0);
        }
        object = (g)this.getMViewBinding();
        n8 = 4;
        if (object != null && (object = ((g)object).f) != null) {
            ((View)object).setVisibility(n8);
        }
        if ((object = (g)this.getMViewBinding()) != null && (object = ((g)object).c) != null) {
            ((View)object).setVisibility(n8);
        }
        if ((object = (g)this.getMViewBinding()) != null && (object = ((g)object).d) != null) {
            ((View)object).setVisibility(n8);
        }
        if ((object = (g)this.getMViewBinding()) != null && (object = ((g)object).b) != null) {
            ((View)object).setVisibility(n8);
        }
    }

    public final void v0(String string2, String object) {
        String string3 = "keyword";
        Intrinsics.h(string2, string3);
        this.a = string2;
        this.startLoading();
        this.d = null;
        this.initViewPager();
        this.g = object;
        Object object2 = this.o0();
        int n8 = 1;
        ((SearchResultViewModel)object2).r(n8);
        SearchResultViewModel searchResultViewModel = this.o0();
        int n9 = 6;
        SearchResultViewModel.p(searchResultViewModel, string2, null, false, n9, null);
        object2 = com.transsion.search.widget.d.a;
        Object object3 = this.c;
        if (object3 == null || (object3 = ((SearchViewModel)object3).s()) == null) {
            object3 = "mb_sug";
        }
        ((d$a)object2).q(string2, (String)object, (String)object3);
        object = this.getLogViewConfig();
        if (object != null && (object = ((hj.b)object).g()) != null) {
            string2 = ((HashMap)object).put(string3, string2);
        }
    }
}

