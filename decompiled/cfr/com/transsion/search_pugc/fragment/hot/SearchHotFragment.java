/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search_pugc.fragment.hot;

import android.app.Activity;
import android.content.Context;
import android.os.BaseBundle;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.BaseInterpolator;
import android.view.animation.DecelerateInterpolator;
import androidx.core.widget.NestedScrollView;
import androidx.core.widget.NestedScrollView$e;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.c0;
import androidx.lifecycle.u;
import androidx.lifecycle.v;
import androidx.lifecycle.v0;
import androidx.lifecycle.y0;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$m;
import androidx.viewpager2.widget.ViewPager2;
import androidx.viewpager2.widget.ViewPager2$OnPageChangeCallback;
import com.blankj.utilcode.util.KeyboardUtils;
import com.blankj.utilcode.util.a0;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.google.android.flexbox.FlexboxLayoutManager;
import com.tn.lib.view.GradientLinePagerIndicator;
import com.tn.lib.widget.R$color;
import com.tn.lib.widget.R$drawable;
import com.tn.lib.widget.dialog.TRBaseDialog;
import com.tn.lib.widget.dialog.TRDialog;
import com.tn.lib.widget.dialog.TRDialog$a;
import com.tn.lib.widget.dialog.TRDialogListener;
import com.transsion.baseui.fragment.BaseFragment;
import com.transsion.baseui.widget.CustomPagerTitleView;
import com.transsion.mb.config.manager.ConfigBean;
import com.transsion.search.R$id;
import com.transsion.search.R$string;
import com.transsion.search_pugc.SearchManager;
import com.transsion.search_pugc.ad.SearchHotAdContainerView;
import com.transsion.search_pugc.ad.SearchHotAdHelper;
import com.transsion.search_pugc.bean.HotWord;
import com.transsion.search_pugc.bean.UGCEveryoneSearchData;
import com.transsion.search_pugc.bean.UGCRankSearchData;
import com.transsion.search_pugc.bean.UGCSearchResultData;
import com.transsion.search_pugc.fragment.BaseSearchMainFragment;
import com.transsion.search_pugc.fragment.SearchSubjectFragment;
import com.transsion.search_pugc.fragment.hot.SearchHotFragment$a;
import com.transsion.search_pugc.fragment.hot.SearchHotFragment$b;
import com.transsion.search_pugc.fragment.hot.SearchHotFragment$c;
import com.transsion.search_pugc.fragment.hot.SearchHotFragment$d;
import com.transsion.search_pugc.fragment.hot.SearchHotFragment$e;
import com.transsion.search_pugc.fragment.hot.SearchHotFragment$f;
import com.transsion.search_pugc.fragment.hot.SearchHotFragment$g;
import com.transsion.search_pugc.fragment.hot.SearchHotFragment$h;
import com.transsion.search_pugc.fragment.hot.adapter.a;
import com.transsion.search_pugc.fragment.hot.adapter.c;
import com.transsion.search_pugc.fragment.hot.adapter.e;
import com.transsion.search_pugc.fragment.result.SearchResultViewModel;
import com.transsion.search_pugc.g;
import com.transsion.search_pugc.g$b;
import com.transsion.search_pugc.widget.LinesFlexBoxLayoutManager;
import dr.b;
import dr.d;
import dr.f;
import dr.h;
import dr.i;
import dr.j;
import dr.k;
import dr.l;
import dr.m;
import dr.n;
import dr.o;
import dr.p;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import lg.a$a;
import net.lucode.hackware.magicindicator.MagicIndicator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator;

public final class SearchHotFragment
extends BaseSearchMainFragment
implements TRDialogListener {
    public static final SearchHotFragment$a Companion;
    public static final String PAGE_NAME = "/ugc_search/search_manager";
    private SearchHotAdHelper adHelper;
    private e everyOneSearchAdapter;
    private boolean expand;
    private int historyCollapseLine = 1;
    private int historyExpandLine = 2;
    private String hotSearchWord;
    private List mHistoryList;
    private c mSearchHistoryAdapter;
    private gr.c mSearchViewModel;
    private List rankList;
    private final Lazy searchReporter$delegate;

    static {
        SearchHotFragment$a searchHotFragment$a;
        Companion = searchHotFragment$a = new SearchHotFragment$a(null);
    }

    public SearchHotFragment() {
        Object object = new ArrayList();
        this.mHistoryList = object;
        object = CollectionsKt.l();
        this.rankList = object;
        LifecycleCoroutineScope lifecycleCoroutineScope = v.a(this);
        this.adHelper = object = new SearchHotAdHelper(lifecycleCoroutineScope);
        object = new dr.g(this);
        this.searchReporter$delegate = object = LazyKt.b((Function0)object);
    }

    public static /* synthetic */ void a0(SearchHotFragment searchHotFragment, NestedScrollView nestedScrollView, int n8, int n9, int n10, int n11) {
        SearchHotFragment.initView$lambda$2(searchHotFragment, nestedScrollView, n8, n9, n10, n11);
    }

    public static final /* synthetic */ j00.d access$getIndicatorText(SearchHotFragment searchHotFragment, Context context, int n8, String string2) {
        return searchHotFragment.getIndicatorText(context, n8, string2);
    }

    public static final /* synthetic */ j00.c access$getIndicatorView(SearchHotFragment searchHotFragment, Context context) {
        return searchHotFragment.getIndicatorView(context);
    }

    public static final /* synthetic */ List access$getRankList$p(SearchHotFragment searchHotFragment) {
        return searchHotFragment.rankList;
    }

    public static final /* synthetic */ void access$setMHistoryList$p(SearchHotFragment searchHotFragment, List list2) {
        searchHotFragment.mHistoryList = list2;
    }

    public static final /* synthetic */ void access$showHistoryList(SearchHotFragment searchHotFragment) {
        searchHotFragment.showHistoryList();
    }

    public static /* synthetic */ Unit b0(SearchHotFragment searchHotFragment, String string2) {
        return SearchHotFragment.initHistory$lambda$10$lambda$9(searchHotFragment, string2);
    }

    public static /* synthetic */ void c0(LinesFlexBoxLayoutManager linesFlexBoxLayoutManager, int n8, SearchHotFragment searchHotFragment, boolean bl) {
        SearchHotFragment.expandHistoryLine$lambda$12$lambda$11(linesFlexBoxLayoutManager, n8, searchHotFragment, bl);
    }

    private final void clearTipsDialog() {
        Object object = "getString(...)";
        Object object2 = new TRDialog$a();
        int n8 = R$string.search_clear_title;
        CharSequence charSequence = this.getString(n8);
        Intrinsics.g(charSequence, (String)object);
        object2 = ((TRDialog$a)object2).k((String)charSequence);
        n8 = R$string.search_clear_des;
        charSequence = this.getString(n8);
        Intrinsics.g(charSequence, (String)object);
        object2 = ((TRDialog$a)object2).g((String)charSequence);
        n8 = R$string.search_clear_cancel;
        charSequence = this.getString(n8);
        Intrinsics.g(charSequence, (String)object);
        object2 = ((TRDialog$a)object2).e((String)charSequence);
        n8 = R$string.search_clear_clear;
        charSequence = this.getString(n8);
        Intrinsics.g(charSequence, (String)object);
        object = ((TRDialog$a)object2).j((String)charSequence);
        int n9 = R$drawable.libui_sub_btn2_normal;
        object = ((TRDialog$a)object).h(n9);
        object = ((TRDialog$a)object).f(this);
        object = ((TRDialog$a)object).a();
        object2 = "clear_tips";
        try {
            ((TRBaseDialog)object).d0(this, (String)object2);
        }
        catch (Exception exception) {
            object2 = lg.a.a;
            String string2 = exception.getLocalizedMessage();
            charSequence = new StringBuilder();
            ((StringBuilder)charSequence).append("e ");
            ((StringBuilder)charSequence).append(string2);
            string2 = ((StringBuilder)charSequence).toString();
            n8 = 2;
            a$a.g((a$a)object2, string2, false, n8, null);
        }
    }

    public static /* synthetic */ void d0(SearchHotFragment searchHotFragment, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        SearchHotFragment.initEveryoneSearch$lambda$23$lambda$22(searchHotFragment, baseQuickAdapter, view, n8);
    }

    public static /* synthetic */ Unit e0(SearchHotFragment searchHotFragment, String string2) {
        return SearchHotFragment.initEveryoneSearch$lambda$23$lambda$22$lambda$21$lambda$20(searchHotFragment, string2);
    }

    private final void expandHistoryLine(boolean bl) {
        Object object = (rq.n)this.getMViewBinding();
        if (object != null && (object = ((rq.n)object).j) != null) {
            n n8 = new n(this, bl);
            ((View)object).post(n8);
        }
    }

    private static final void expandHistoryLine$lambda$12(SearchHotFragment searchHotFragment, boolean bl) {
        int n8;
        int n9;
        Object object = (rq.n)searchHotFragment.getMViewBinding();
        Object object2 = null;
        if (object != null && (object = ((rq.n)object).j) != null) {
            object = ((RecyclerView)object).getLayoutManager();
        } else {
            n9 = 0;
            object = null;
        }
        int n10 = object instanceof LinesFlexBoxLayoutManager;
        if (n10 != 0) {
            object2 = object;
            object2 = (LinesFlexBoxLayoutManager)object;
        }
        if (object2 == null) {
            return;
        }
        n9 = ((LinesFlexBoxLayoutManager)object2).n0();
        if (n9 <= 0) {
            return;
        }
        n10 = bl ? searchHotFragment.historyExpandLine : searchHotFragment.historyCollapseLine;
        ((LinesFlexBoxLayoutManager)object2).q0(n10);
        n10 = 1;
        if (!bl && n9 <= (n8 = searchHotFragment.historyCollapseLine)) {
            n9 = 0;
            object = null;
        } else {
            n9 = n10;
        }
        n8 = ((LinesFlexBoxLayoutManager)object2).o0() - n10;
        Object object3 = searchHotFragment.mSearchHistoryAdapter;
        if (object3 != null) {
            ((c)object3).Z1(n9 != 0, bl, n8);
        }
        if ((object3 = searchHotFragment.mSearchHistoryAdapter) != null) {
            ((RecyclerView$Adapter)object3).notifyDataSetChanged();
        }
        if (n9 != 0 && (object = (rq.n)searchHotFragment.getMViewBinding()) != null && (object = ((rq.n)object).j) != null) {
            object3 = new l((LinesFlexBoxLayoutManager)object2, n8, searchHotFragment, bl);
            ((View)object).post((Runnable)object3);
        }
    }

    private static final void expandHistoryLine$lambda$12$lambda$11(LinesFlexBoxLayoutManager object, int n8, SearchHotFragment searchHotFragment, boolean bl) {
        int n9 = ((RecyclerView$m)object).getChildCount();
        if (n9 <= n8 && (object = searchHotFragment.mSearchHistoryAdapter) != null) {
            int n10 = 1;
            ((c)object).Z1(n10 != 0, bl, n8 -= n10);
        }
        if ((object = searchHotFragment.mSearchHistoryAdapter) != null) {
            ((RecyclerView$Adapter)object).notifyDataSetChanged();
        }
    }

    public static /* synthetic */ Unit f0(SearchHotFragment searchHotFragment, UGCEveryoneSearchData uGCEveryoneSearchData) {
        return SearchHotFragment.initViewModel$lambda$5$lambda$3(searchHotFragment, uGCEveryoneSearchData);
    }

    public static /* synthetic */ g g0(SearchHotFragment searchHotFragment) {
        return SearchHotFragment.searchReporter_delegate$lambda$0(searchHotFragment);
    }

    private final j00.d getIndicatorText(Context object, int n8, String string2) {
        int n9 = a0.a(10.0f);
        CustomPagerTitleView customPagerTitleView = new CustomPagerTitleView((Context)object, 17, n9);
        customPagerTitleView.setSelectTextSize(16.0f);
        customPagerTitleView.setText(string2);
        object = new SearchHotFragment$c(this, n8);
        customPagerTitleView.setOnClickListener((View.OnClickListener)object);
        return customPagerTitleView;
    }

    private final j00.c getIndicatorView(Context context) {
        GradientLinePagerIndicator gradientLinePagerIndicator = new GradientLinePagerIndicator(context);
        gradientLinePagerIndicator.setMode(1);
        float f9 = 2.0f;
        float f10 = a0.a(f9);
        gradientLinePagerIndicator.setLineHeight(f10);
        f10 = a0.a(30.0f);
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
        return (g)this.searchReporter$delegate.getValue();
    }

    public static /* synthetic */ Unit h0(SearchHotFragment searchHotFragment) {
        return SearchHotFragment.showHistoryList$lambda$13(searchHotFragment);
    }

    public static /* synthetic */ void i0(SearchHotFragment searchHotFragment) {
        SearchHotFragment.showHistoryList$lambda$16(searchHotFragment);
    }

    private final void initEveryoneSearch() {
        String string2;
        Object object = this.getArguments();
        int n8 = 0;
        Object object2 = null;
        if (object != null) {
            string2 = "hot_search_word";
            object = ((BaseBundle)object).getString(string2);
        } else {
            object = null;
        }
        this.hotSearchWord = object;
        int n9 = 0;
        string2 = null;
        int n10 = 1;
        object = new e(0, n10, null);
        n8 = R$id.tv_keyword;
        object2 = new int[]{n8};
        ((BaseQuickAdapter)object).l((int[])object2);
        object2 = new h;
        ((h)object2)(this);
        ((BaseQuickAdapter)object).s1((p6.b)object2);
        this.everyOneSearchAdapter = object;
        object = (rq.n)this.getMViewBinding();
        if (object != null && (object = ((rq.n)object).d) != null) {
            object2 = new LinesFlexBoxLayoutManager;
            Context context = this.requireContext();
            String string3 = "requireContext(...)";
            Intrinsics.g(context, string3);
            ((LinesFlexBoxLayoutManager)object2)(context);
            ((FlexboxLayoutManager)object2).c0(0);
            ((FlexboxLayoutManager)object2).d0(n10);
            ((FlexboxLayoutManager)object2).e0(0);
            n9 = this.historyExpandLine;
            ((LinesFlexBoxLayoutManager)object2).q0(n9);
            ((RecyclerView)object).setLayoutManager((RecyclerView$m)object2);
            object2 = this.everyOneSearchAdapter;
            ((RecyclerView)object).setAdapter((RecyclerView$Adapter)object2);
        }
    }

    private static final void initEveryoneSearch$lambda$23$lambda$22(SearchHotFragment object, BaseQuickAdapter object2, View object3, int n8) {
        String string2 = "<unused var>";
        Intrinsics.h(object2, string2);
        Intrinsics.h(object3, string2);
        object2 = ((Fragment)object).getParentFragment();
        boolean bl = object2 instanceof SearchSubjectFragment;
        if (bl && (object3 = ((SearchHotFragment)object).everyOneSearchAdapter) != null && (object3 = (HotWord)((BaseQuickAdapter)object3).getItem(n8)) != null) {
            object2 = (SearchSubjectFragment)object2;
            string2 = ((HotWord)object3).getWord();
            m m8 = new m((SearchHotFragment)object);
            String string3 = "hot";
            ((SearchSubjectFragment)object2).A0(string2, string3, m8);
            object2 = ((SearchHotFragment)object).getSearchReporter();
            string2 = ((HotWord)object3).getWord();
            ((g)object2).E(string3, string2);
            object = ((SearchHotFragment)object).getSearchReporter();
            object2 = ((HotWord)object3).getWord();
            ((g)object).r((String)object2, n8);
        }
    }

    private static final Unit initEveryoneSearch$lambda$23$lambda$22$lambda$21$lambda$20(SearchHotFragment object, String string2) {
        Object object2 = "it";
        Intrinsics.h(string2, (String)object2);
        object = ((SearchHotFragment)object).mSearchHistoryAdapter;
        if (object != null) {
            int n8 = 1;
            object2 = new a(n8, string2);
            ((BaseQuickAdapter)object).p(object2);
        }
        return Unit.a;
    }

    private final void initHistory() {
        Object object;
        Object object2 = (rq.n)this.getMViewBinding();
        if (object2 != null && (object2 = ((rq.n)object2).t) != null) {
            object = new j(this);
            ((View)object2).setOnClickListener((View.OnClickListener)object);
        }
        this.mSearchHistoryAdapter = object2 = new c();
        int n8 = R$id.search_history_text;
        object = new int[]{n8};
        ((BaseQuickAdapter)object2).l((int[])object);
        object2 = this.mSearchHistoryAdapter;
        if (object2 != null) {
            object = new k(this);
            ((BaseQuickAdapter)object2).s1((p6.b)object);
        }
        this.loadHistoryData();
    }

    private static final void initHistory$lambda$10(SearchHotFragment object, BaseQuickAdapter object2, View object3, int n8) {
        Object object4 = "<unused var>";
        Intrinsics.h(object2, (String)object4);
        Intrinsics.h(object3, (String)object4);
        object2 = ((Fragment)object).getParentFragment();
        boolean bl = object2 instanceof SearchSubjectFragment;
        if (bl && (object3 = ((SearchHotFragment)object).mSearchHistoryAdapter) != null && (object3 = (a)((BaseQuickAdapter)object3).getItem(n8)) != null && (object3 = ((a)object3).a()) != null) {
            object2 = (SearchSubjectFragment)object2;
            object4 = new i((SearchHotFragment)object);
            String string2 = "history";
            ((SearchSubjectFragment)object2).A0((String)object3, string2, (Function1)object4);
            object2 = ((SearchHotFragment)object).getSearchReporter();
            ((g)object2).p((String)object3, n8);
            object = ((SearchHotFragment)object).getSearchReporter();
            ((g)object).E(string2, (String)object3);
        }
    }

    private static final Unit initHistory$lambda$10$lambda$9(SearchHotFragment object, String string2) {
        Object object2 = "it";
        Intrinsics.h(string2, (String)object2);
        object = ((SearchHotFragment)object).mSearchHistoryAdapter;
        if (object != null) {
            int n8 = 1;
            object2 = new a(n8, string2);
            ((BaseQuickAdapter)object).p(object2);
        }
        return Unit.a;
    }

    private static final void initHistory$lambda$8(SearchHotFragment object, View view) {
        ((SearchHotFragment)object).clearTipsDialog();
        object = view.getContext();
        String string2 = "null cannot be cast to non-null type android.app.Activity";
        Intrinsics.f(object, string2);
        object = (Activity)object;
        boolean bl = KeyboardUtils.g((Activity)object);
        if (bl) {
            object = view.getContext();
            Intrinsics.f(object, string2);
            object = (Activity)object;
            KeyboardUtils.d((Activity)object);
        }
    }

    private final void initHotWordWithData(List object) {
        Object object2;
        Object object3 = (rq.n)this.getMViewBinding();
        if (object3 != null && (object3 = ((rq.n)object3).u) != null) {
            object2 = new o();
            ((View)object3).setOnClickListener((View.OnClickListener)object2);
        }
        object3 = object;
        object3 = (Collection)object;
        boolean bl = object3.isEmpty();
        if (!bl) {
            boolean bl2;
            object3 = (rq.n)this.getMViewBinding();
            if (object3 != null && (object3 = ((rq.n)object3).k) != null) {
                jg.c.k((View)object3);
            }
            object = (Iterable)object;
            object3 = new Object();
            object = object.iterator();
            while (bl2 = object.hasNext()) {
                String string2;
                Object object4 = object2 = object.next();
                object4 = ((HotWord)object2).getWord();
                boolean bl3 = Intrinsics.c(object4, string2 = this.hotSearchWord);
                if (bl3) continue;
                object3.add(object2);
            }
            object = this.everyOneSearchAdapter;
            if (object != null) {
                ((BaseQuickAdapter)object).n1((Collection)object3);
            }
            if ((object = (rq.n)this.getMViewBinding()) != null && (object = ((rq.n)object).d) != null) {
                object2 = new p(this, (List)object3);
                ((View)object).post((Runnable)object2);
            }
        } else {
            object = (rq.n)this.getMViewBinding();
            if (object != null && (object = ((rq.n)object).k) != null) {
                jg.c.g((View)object);
            }
        }
    }

    private static final void initHotWordWithData$lambda$17(View view) {
    }

    private static final void initHotWordWithData$lambda$19(SearchHotFragment searchHotFragment, List list2) {
        int n8;
        Object object = (rq.n)searchHotFragment.getMViewBinding();
        if (object != null && (object = ((rq.n)object).d) != null) {
            object = ((RecyclerView)object).getLayoutManager();
        } else {
            n8 = 0;
            object = null;
        }
        int n9 = object instanceof LinesFlexBoxLayoutManager;
        if (n9 != 0) {
            object = (LinesFlexBoxLayoutManager)object;
            n8 = ((LinesFlexBoxLayoutManager)object).o0();
            for (n9 = 0; n9 < n8; ++n9) {
                int n10 = list2.size();
                if (n9 >= n10) continue;
                g g9 = searchHotFragment.getSearchReporter();
                String string2 = ((HotWord)list2.get(n9)).getWord();
                g9.q(string2, n9);
            }
        }
    }

    private final void initRankWithData(List object) {
        boolean bl = object.isEmpty();
        if (bl) {
            object = (rq.n)this.getMViewBinding();
            if (object != null && (object = ((rq.n)object).q) != null) {
                jg.c.h((View)object);
            }
        } else {
            object = (rq.n)this.getMViewBinding();
            if (object != null && (object = ((rq.n)object).q) != null) {
                jg.c.k((View)object);
            }
            if ((object = (rq.n)this.getMViewBinding()) != null && (object = ((rq.n)object).o) != null && (object = ((MagicIndicator)object).getNavigator()) != null) {
                object.notifyDataSetChanged();
            }
            if ((object = (rq.n)this.getMViewBinding()) != null && (object = ((rq.n)object).r) != null && (object = ((ViewPager2)object).getAdapter()) != null) {
                ((RecyclerView$Adapter)object).notifyDataSetChanged();
            }
        }
    }

    private static final void initView$lambda$2(SearchHotFragment object, NestedScrollView callback, int n8, int n9, int n10, int n11) {
        boolean bl;
        String string2 = "<unused var>";
        Intrinsics.h(callback, string2);
        callback = ((Fragment)object).getActivity();
        if (callback != null && (bl = KeyboardUtils.g((Activity)callback))) {
            object = (object = (rq.n)((BaseFragment)object).getMViewBinding()) != null ? ((rq.n)object).s : null;
            np.o.a((View)object);
        }
    }

    private final void initViewModel() {
        Object object = this.requireActivity();
        Object object2 = "requireActivity(...)";
        Intrinsics.g(object, (String)object2);
        Object object3 = new v0((y0)object);
        object3 = (gr.c)((v0)object3).a(gr.c.class);
        object = this.getSearchReporter();
        Object object4 = ((gr.c)object3).g();
        ((g)object).F((String)object4);
        object = ((gr.c)object3).k();
        object4 = new b(this);
        SearchHotFragment$h searchHotFragment$h = new SearchHotFragment$h((Function1)object4);
        ((LiveData)object).j(this, searchHotFragment$h);
        object = ((gr.c)object3).l();
        object4 = new dr.c(this);
        searchHotFragment$h = new SearchHotFragment$h((Function1)object4);
        ((LiveData)object).j(this, searchHotFragment$h);
        this.mSearchViewModel = object3;
        object = this.requireActivity();
        Intrinsics.g(object, (String)object2);
        object3 = new v0((y0)object);
        object3 = ((SearchResultViewModel)((v0)object3).a(SearchResultViewModel.class)).l();
        object = this.getViewLifecycleOwner();
        object2 = new d(this);
        object4 = new SearchHotFragment$h((Function1)object2);
        ((LiveData)object3).j((u)object, (c0)object4);
    }

    private static final Unit initViewModel$lambda$5$lambda$3(SearchHotFragment object, UGCEveryoneSearchData object2) {
        Object object3 = (rq.n)((BaseFragment)object).getMViewBinding();
        if (object3 != null && (object3 = ((rq.n)object3).h) != null) {
            int bl = 8;
            ((View)object3).setVisibility(bl);
        }
        object3 = (rq.n)((BaseFragment)object).getMViewBinding();
        boolean bl = false;
        if (object3 != null && (object3 = ((rq.n)object3).n) != null) {
            ((View)object3).setVisibility(0);
        }
        if (object2 == null || (object3 = ((UGCEveryoneSearchData)object2).getHotWords()) == null) {
            object3 = CollectionsKt.l();
        }
        super.initHotWordWithData((List)object3);
        object3 = ((BaseFragment)object).getLogViewConfig();
        if (object3 != null) {
            boolean bl2;
            if (object2 != null) {
                bl2 = true;
            }
            ((hj.b)object3).k(bl2);
        }
        object2 = super.getSearchReporter();
        object = ((BaseFragment)object).getLogViewConfig();
        ((g)object2).i((hj.b)object);
        return Unit.a;
    }

    private static final Unit initViewModel$lambda$5$lambda$4(SearchHotFragment searchHotFragment, UGCRankSearchData object) {
        if (object == null || (object = ((UGCRankSearchData)object).getHotRanks()) == null) {
            object = CollectionsKt.l();
        }
        searchHotFragment.rankList = object;
        searchHotFragment.initRankWithData((List)object);
        return Unit.a;
    }

    private static final Unit initViewModel$lambda$7$lambda$6(SearchHotFragment object, UGCSearchResultData object2) {
        boolean bl;
        List list2;
        boolean bl2;
        if (object2 != null && ((bl2 = (list2 = ((UGCSearchResultData)object2).getTabs()).isEmpty()) || (bl = (object2 = ((UGCSearchResultData)object2).getItems()).isEmpty()))) {
            object2 = (rq.n)((BaseFragment)object).getMViewBinding();
            if (object2 != null && (object2 = ((rq.n)object2).c) != null) {
                jg.c.k((View)object2);
            }
            if ((object = (rq.n)((BaseFragment)object).getMViewBinding()) != null && (object = ((rq.n)object).f) != null) {
                jg.c.g((View)object);
            }
        } else {
            object2 = (rq.n)((BaseFragment)object).getMViewBinding();
            if (object2 != null && (object2 = ((rq.n)object2).c) != null) {
                jg.c.g((View)object2);
            }
            if ((object = (rq.n)((BaseFragment)object).getMViewBinding()) != null && (object = ((rq.n)object).f) != null) {
                jg.c.k((View)object);
            }
        }
        return Unit.a;
    }

    private final void initViewPager() {
        int n8;
        Object object;
        Object object2 = (rq.n)this.getMViewBinding();
        if (object2 != null && (object2 = ((rq.n)object2).o) != null) {
            Object object3 = this.requireContext();
            object = new CommonNavigator((Context)object3);
            object3 = new SearchHotFragment$d(this);
            ((CommonNavigator)object).setAdapter((j00.a)object3);
            ((MagicIndicator)object2).setNavigator((h00.a)object);
        }
        if ((object2 = (rq.n)this.getMViewBinding()) != null && (object2 = ((rq.n)object2).r) != null) {
            object = new SearchHotFragment$e(this);
            ((ViewPager2)object2).setAdapter((RecyclerView$Adapter)object);
        }
        object2 = (rq.n)this.getMViewBinding();
        object = null;
        if (object2 != null && (object2 = ((rq.n)object2).r) != null) {
            n8 = 2;
            ((View)object2).setLayerType(n8, null);
        }
        object2 = (rq.n)this.getMViewBinding();
        n8 = 1;
        if (object2 != null && (object2 = ((rq.n)object2).r) != null) {
            SearchHotFragment$b searchHotFragment$b = new SearchHotFragment$b(0, n8, null);
            ((ViewPager2)object2).setPageTransformer(searchHotFragment$b);
        }
        if ((object2 = (rq.n)this.getMViewBinding()) != null && (object2 = ((rq.n)object2).r) != null) {
            ((ViewPager2)object2).setOffscreenPageLimit(n8);
        }
        if ((object2 = (rq.n)this.getMViewBinding()) != null && (object2 = ((rq.n)object2).r) != null) {
            object = new SearchHotFragment$f(this);
            ((ViewPager2)object2).registerOnPageChangeCallback((ViewPager2$OnPageChangeCallback)object);
        }
    }

    public static /* synthetic */ void j0(SearchHotFragment searchHotFragment, boolean bl) {
        SearchHotFragment.expandHistoryLine$lambda$12(searchHotFragment, bl);
    }

    public static /* synthetic */ void k0(SearchHotFragment searchHotFragment, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        SearchHotFragment.initHistory$lambda$10(searchHotFragment, baseQuickAdapter, view, n8);
    }

    public static /* synthetic */ void l0(SearchHotFragment searchHotFragment, View view) {
        SearchHotFragment.initHistory$lambda$8(searchHotFragment, view);
    }

    private final void loadHistoryData() {
        Object object = SearchManager.f.a();
        Object object2 = new SearchHotFragment$g(this);
        int n8 = 3;
        ((SearchManager)object).p(n8, (com.transsion.search_pugc.a)object2);
        object = this.getParentFragment();
        boolean bl = object instanceof SearchSubjectFragment;
        if (bl) {
            object = this.getParentFragment();
            object2 = "null cannot be cast to non-null type com.transsion.search_pugc.fragment.SearchSubjectFragment";
            Intrinsics.f(object, (String)object2);
            object = (SearchSubjectFragment)object;
            ((SearchSubjectFragment)object).V0();
        }
    }

    public static /* synthetic */ Unit m0(SearchHotFragment searchHotFragment, UGCRankSearchData uGCRankSearchData) {
        return SearchHotFragment.initViewModel$lambda$5$lambda$4(searchHotFragment, uGCRankSearchData);
    }

    public static /* synthetic */ Unit n0(SearchHotFragment searchHotFragment, UGCSearchResultData uGCSearchResultData) {
        return SearchHotFragment.initViewModel$lambda$7$lambda$6(searchHotFragment, uGCSearchResultData);
    }

    public static /* synthetic */ void o0(SearchHotFragment searchHotFragment, List list2) {
        SearchHotFragment.initHotWordWithData$lambda$19(searchHotFragment, list2);
    }

    public static /* synthetic */ void p0(View view) {
        SearchHotFragment.initHotWordWithData$lambda$17(view);
    }

    private static final g searchReporter_delegate$lambda$0(SearchHotFragment object) {
        g$b g$b = g.h;
        object = ((Fragment)object).getContext();
        return g$b.a((Context)object);
    }

    private final void showHistoryList() {
        int n8 = this.isAdded();
        if (n8 != 0 && (n8 = this.isDetached()) == 0 && (n8 = this.isRemoving()) == 0) {
            Object object;
            Object object2 = sm.f.c.a();
            int n9 = 0;
            Object object3 = null;
            object2 = ((sm.f)object2).c("sa_history_lines_double", false);
            Object object4 = null;
            if (object2 != null && (object2 = ((ConfigBean)object2).getValue()) != null) {
                object2 = StringsKt.m1((String)object2);
            } else {
                n8 = 0;
                object2 = null;
            }
            Object object5 = Boolean.TRUE;
            n8 = Intrinsics.c(object2, object5);
            if (n8 != 0) {
                this.historyExpandLine = 4;
                this.historyCollapseLine = n8 = 2;
            }
            if ((object2 = this.mSearchHistoryAdapter) != null) {
                object5 = new dr.e(this);
                ((c)object2).Y1((Function0)object5);
            }
            object2 = (rq.n)this.getMViewBinding();
            int n10 = 1;
            if (object2 != null && (object2 = ((rq.n)object2).j) != null) {
                Context context = this.requireContext();
                String string2 = "requireContext(...)";
                Intrinsics.g(context, string2);
                object = new LinesFlexBoxLayoutManager(context);
                ((FlexboxLayoutManager)object).c0(0);
                ((FlexboxLayoutManager)object).d0(n10);
                ((FlexboxLayoutManager)object).e0(0);
                n9 = this.expand ? 1 : 0;
                n9 = n9 != 0 ? this.historyExpandLine : this.historyCollapseLine;
                ((LinesFlexBoxLayoutManager)object).q0(n9);
                ((RecyclerView)object2).setLayoutManager((RecyclerView$m)object);
            }
            if ((object2 = (rq.n)this.getMViewBinding()) != null && (object2 = ((rq.n)object2).j) != null) {
                object3 = this.mSearchHistoryAdapter;
                ((RecyclerView)object2).setAdapter((RecyclerView$Adapter)object3);
            }
            if ((object2 = (rq.n)this.getMViewBinding()) != null && (object2 = ((rq.n)object2).j) != null) {
                ((RecyclerView)object2).setItemAnimator(null);
            }
            object2 = this.mHistoryList;
            n9 = CollectionsKt.v((Iterable)object2, 10);
            object4 = new ArrayList(n9);
            object2 = object2.iterator();
            while ((n9 = (int)(object2.hasNext() ? 1 : 0)) != 0) {
                object3 = (String)object2.next();
                object = new a(n10, (String)object3);
                object4.add(object);
            }
            object2 = CollectionsKt.U0(object4);
            object4 = this.mSearchHistoryAdapter;
            if (object4 != null) {
                ((BaseQuickAdapter)object4).q1((List)object2);
            }
            if ((object2 = (rq.n)this.getMViewBinding()) != null && (object2 = ((rq.n)object2).j) != null) {
                object4 = new f(this);
                ((View)object2).post((Runnable)object4);
            }
        }
    }

    private static final Unit showHistoryList$lambda$13(SearchHotFragment object) {
        boolean bl;
        ((SearchHotFragment)object).expand = bl = ((SearchHotFragment)object).expand ^ true;
        ((SearchHotFragment)object).expandHistoryLine(bl);
        object = (rq.n)((BaseFragment)object).getMViewBinding();
        object = object != null ? ((rq.n)object).j : null;
        np.o.a((View)object);
        return Unit.a;
    }

    private static final void showHistoryList$lambda$16(SearchHotFragment searchHotFragment) {
        boolean bl = searchHotFragment.expand;
        searchHotFragment.expandHistoryLine(bl);
    }

    public final void addHistoryWord(String object) {
        Intrinsics.h(object, "keyword");
        List list2 = this.mHistoryList;
        int n8 = list2.contains(object);
        if (n8 == 0) {
            SearchManager.f.a().g((String)object);
            list2 = this.mHistoryList;
            list2.add(0, object);
            object = this.mHistoryList;
            int n9 = object.size();
            n8 = 30;
            if (n9 > n8) {
                object = this.mHistoryList;
                n8 = object.size() + -1;
                object.remove(n8);
            }
        }
    }

    public rq.n getViewBinding(LayoutInflater object) {
        Intrinsics.h(object, "inflater");
        object = rq.n.c((LayoutInflater)object);
        Intrinsics.g(object, "inflate(...)");
        return object;
    }

    public void initView(View object, Bundle object2) {
        Intrinsics.h(object, "view");
        this.initViewModel();
        this.initHistory();
        this.initEveryoneSearch();
        this.initViewPager();
        object = this.adHelper;
        object2 = (rq.n)this.getMViewBinding();
        object2 = object2 != null ? ((rq.n)object2).b : null;
        ((SearchHotAdHelper)object).m((SearchHotAdContainerView)object2);
        object = (rq.n)this.getMViewBinding();
        if (object != null && (object = ((rq.n)object).s) != null) {
            object2 = new dr.a(this);
            ((NestedScrollView)object).setOnScrollChangeListener((NestedScrollView$e)object2);
        }
        object = this.getSearchReporter();
        object2 = this.getLogViewConfig();
        ((g)object).j((hj.b)object2);
    }

    public void lazyLoadData() {
        int n8;
        String string2;
        Object object = this.mSearchViewModel;
        if (object != null) {
            string2 = this.getSearchReporter().f();
            ((gr.c)object).h(string2);
        }
        if ((object = this.mSearchViewModel) != null) {
            string2 = this.getSearchReporter().f();
            ((gr.c)object).i(string2);
        }
        if ((object = (rq.n)this.getMViewBinding()) != null && (object = ((rq.n)object).h) != null) {
            n8 = 0;
            string2 = null;
            ((View)object).setVisibility(0);
        }
        if ((object = (rq.n)this.getMViewBinding()) != null && (object = ((rq.n)object).n) != null) {
            n8 = 4;
            ((View)object).setVisibility(n8);
        }
    }

    public hj.b newLogViewConfig() {
        g$b g$b = g.h;
        Context context = this.getContext();
        return g$b.a(context).g(PAGE_NAME);
    }

    public final void onConnected() {
        boolean bl;
        Object object = this.everyOneSearchAdapter;
        if (object != null) {
            object = ((BaseQuickAdapter)object).getData();
        } else {
            bl = false;
            object = null;
        }
        object = (Collection)object;
        if (object == null || (bl = object.isEmpty()) || (bl = (object = this.rankList).isEmpty())) {
            this.lazyLoadData();
        }
    }

    public void onDestroyView() {
        super.onDestroyView();
        this.adHelper.p();
    }

    public void onHiddenChanged(boolean bl) {
        super.onHiddenChanged(bl);
        if (!bl) {
            this.loadHistoryData();
        }
    }

    public void onLeftButtonClick(TRDialog tRDialog) {
        Intrinsics.h(tRDialog, "dialog");
    }

    public void onRightButtonClick(TRDialog object) {
        Intrinsics.h(object, "dialog");
        object = ((Fragment)object).getTag();
        Object object2 = "clear_tips";
        boolean bl = TextUtils.equals((CharSequence)object, (CharSequence)object2);
        if (bl) {
            SearchManager.f.a().j();
            this.mHistoryList.clear();
            object = (rq.n)this.getMViewBinding();
            if (object != null && (object = ((rq.n)object).i) != null) {
                int n8 = 8;
                ((View)object).setVisibility(n8);
            }
            if ((object = this.mSearchHistoryAdapter) != null) {
                object2 = new ArrayList();
                ((BaseQuickAdapter)object).q1((List)object2);
            }
            if ((object = (rq.n)this.getMViewBinding()) != null && (object = ((rq.n)object).j) != null) {
                object = ((RecyclerView)object).getLayoutManager();
            } else {
                bl = false;
                object = null;
            }
            object2 = "null cannot be cast to non-null type com.transsion.search_pugc.widget.LinesFlexBoxLayoutManager";
            Intrinsics.f(object, (String)object2);
            ((LinesFlexBoxLayoutManager)object).p0();
            bl = false;
            this.expand = false;
            this.expandHistoryLine(false);
            object = this.getSearchReporter();
            ((g)object).m();
        }
    }
}

