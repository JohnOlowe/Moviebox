/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search.fragment.hot;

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
import com.transsion.search.SearchManager;
import com.transsion.search.a;
import com.transsion.search.ad.SearchHotAdContainerView;
import com.transsion.search.ad.SearchHotAdHelper;
import com.transsion.search.bean.HotSearchKeyWord;
import com.transsion.search.bean.HotSubjectEntity;
import com.transsion.search.fragment.BaseSearchMainFragment;
import com.transsion.search.fragment.SearchSubjectFragment;
import com.transsion.search.fragment.hot.SearchHotFragment$a;
import com.transsion.search.fragment.hot.SearchHotFragment$b;
import com.transsion.search.fragment.hot.SearchHotFragment$c;
import com.transsion.search.fragment.hot.SearchHotFragment$d;
import com.transsion.search.fragment.hot.SearchHotFragment$e;
import com.transsion.search.fragment.hot.SearchHotFragment$f;
import com.transsion.search.fragment.hot.SearchHotFragment$g;
import com.transsion.search.fragment.hot.SearchHotFragment$h;
import com.transsion.search.fragment.hot.adapter.d;
import com.transsion.search.fragment.hot.adapter.f;
import com.transsion.search.viewmodel.SearchViewModel;
import com.transsion.search.widget.LinesFlexBoxLayoutManager;
import com.transsion.search.widget.d$a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import jg.c;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import lg.a$a;
import net.lucode.hackware.magicindicator.MagicIndicator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator;
import np.o;
import p6.b;
import uq.e;
import uq.g;
import uq.h;
import uq.i;
import uq.j;
import uq.k;
import uq.l;
import uq.m;

public final class SearchHotFragment
extends BaseSearchMainFragment
implements TRDialogListener {
    public static final SearchHotFragment$a Companion;
    public static final String PAGE_NAME = "search_hot_subject";
    private SearchHotAdHelper adHelper;
    private f everyOneSearchAdapter;
    private boolean expand;
    private int historyCollapseLine = 1;
    private int historyExpandLine = 2;
    private String hotSearchWord;
    private List mHistoryList;
    private HotSubjectEntity mHotSubjectEntity;
    private d mSearchHistoryAdapter;
    private SearchViewModel mSearchViewModel;

    static {
        SearchHotFragment$a searchHotFragment$a;
        Companion = searchHotFragment$a = new SearchHotFragment$a(null);
    }

    public SearchHotFragment() {
        ArrayList arrayList;
        this.mHistoryList = arrayList = new ArrayList();
    }

    public static /* synthetic */ Unit a0(SearchHotFragment searchHotFragment, boolean bl) {
        return SearchHotFragment.initViewModel$lambda$6$lambda$5$lambda$4(searchHotFragment, bl);
    }

    public static final /* synthetic */ j00.d access$getIndicatorText(SearchHotFragment searchHotFragment, Context context, int n8, String string2) {
        return searchHotFragment.getIndicatorText(context, n8, string2);
    }

    public static final /* synthetic */ j00.c access$getIndicatorView(SearchHotFragment searchHotFragment, Context context) {
        return searchHotFragment.getIndicatorView(context);
    }

    public static final /* synthetic */ HotSubjectEntity access$getMHotSubjectEntity$p(SearchHotFragment searchHotFragment) {
        return searchHotFragment.mHotSubjectEntity;
    }

    public static final /* synthetic */ void access$setMHistoryList$p(SearchHotFragment searchHotFragment, List list2) {
        searchHotFragment.mHistoryList = list2;
    }

    public static final /* synthetic */ void access$showHistoryList(SearchHotFragment searchHotFragment) {
        searchHotFragment.showHistoryList();
    }

    public static /* synthetic */ Unit b0(SearchHotFragment searchHotFragment, HotSubjectEntity hotSubjectEntity) {
        return SearchHotFragment.initViewModel$lambda$6$lambda$5(searchHotFragment, hotSubjectEntity);
    }

    public static /* synthetic */ void c0(SearchHotFragment searchHotFragment, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        SearchHotFragment.initHistory$lambda$10(searchHotFragment, baseQuickAdapter, view, n8);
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

    public static /* synthetic */ Unit d0(SearchHotFragment searchHotFragment) {
        return SearchHotFragment.showHistoryList$lambda$13(searchHotFragment);
    }

    public static /* synthetic */ void e0(SearchHotFragment searchHotFragment, List list2) {
        SearchHotFragment.initHotWordWithData$lambda$19$lambda$18(searchHotFragment, list2);
    }

    private final void expandHistoryLine(boolean bl) {
        Object object = (rq.c)this.getMViewBinding();
        if (object != null && (object = ((rq.c)object).g) != null) {
            g g9 = new g(this, bl);
            ((View)object).post(g9);
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    private static final void expandHistoryLine$lambda$12(SearchHotFragment searchHotFragment, boolean bl) {
        int n8;
        int n9;
        Object object = (rq.c)searchHotFragment.getMViewBinding();
        RecyclerView$m recyclerView$m = null;
        if (object != null && (object = ((rq.c)object).g) != null) {
            object = ((RecyclerView)object).getLayoutManager();
        } else {
            n9 = 0;
            object = null;
        }
        n9 = object instanceof LinesFlexBoxLayoutManager;
        if (!n9) {
            return;
        }
        object = (rq.c)searchHotFragment.getMViewBinding();
        if (object != null && (object = ((rq.c)object).g) != null) {
            recyclerView$m = ((RecyclerView)object).getLayoutManager();
        }
        object = "null cannot be cast to non-null type com.transsion.search.widget.LinesFlexBoxLayoutManager";
        Intrinsics.f(recyclerView$m, (String)object);
        recyclerView$m = (LinesFlexBoxLayoutManager)recyclerView$m;
        n9 = ((LinesFlexBoxLayoutManager)recyclerView$m).n0();
        if (n9 <= 0) {
            return;
        }
        int n10 = bl ? searchHotFragment.historyExpandLine : searchHotFragment.historyCollapseLine;
        ((LinesFlexBoxLayoutManager)recyclerView$m).q0(n10);
        n10 = 1;
        if (bl || n9 > (n8 = searchHotFragment.historyCollapseLine)) {
            n9 = n10;
        } else {
            n9 = 0;
            object = null;
        }
        n8 = ((LinesFlexBoxLayoutManager)recyclerView$m).o0() - n10;
        Object object2 = searchHotFragment.mSearchHistoryAdapter;
        if (object2 != null) {
            ((d)object2).W1(n9 != 0, bl, n8);
        }
        if ((object2 = searchHotFragment.mSearchHistoryAdapter) != null) {
            ((RecyclerView$Adapter)object2).notifyDataSetChanged();
        }
        if (n9 && (object = (rq.c)searchHotFragment.getMViewBinding()) != null && (object = ((rq.c)object).g) != null) {
            object2 = new k((LinesFlexBoxLayoutManager)recyclerView$m, n8, searchHotFragment, bl);
            ((View)object).post((Runnable)object2);
        }
    }

    private static final void expandHistoryLine$lambda$12$lambda$11(LinesFlexBoxLayoutManager object, int n8, SearchHotFragment searchHotFragment, boolean bl) {
        int n9 = ((RecyclerView$m)object).getChildCount();
        if (n9 <= n8 && (object = searchHotFragment.mSearchHistoryAdapter) != null) {
            int n10 = 1;
            ((d)object).W1(n10 != 0, bl, n8 -= n10);
        }
        if ((object = searchHotFragment.mSearchHistoryAdapter) != null) {
            ((RecyclerView$Adapter)object).notifyDataSetChanged();
        }
    }

    public static /* synthetic */ Unit f0(SearchHotFragment searchHotFragment, String string2) {
        return SearchHotFragment.initHistory$lambda$10$lambda$9(searchHotFragment, string2);
    }

    public static /* synthetic */ void g0(LinesFlexBoxLayoutManager linesFlexBoxLayoutManager, int n8, SearchHotFragment searchHotFragment, boolean bl) {
        SearchHotFragment.expandHistoryLine$lambda$12$lambda$11(linesFlexBoxLayoutManager, n8, searchHotFragment, bl);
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

    public static /* synthetic */ void h0(SearchHotFragment searchHotFragment, boolean bl) {
        SearchHotFragment.expandHistoryLine$lambda$12(searchHotFragment, bl);
    }

    public static /* synthetic */ void i0(SearchHotFragment searchHotFragment, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        SearchHotFragment.initEveryoneSearch$lambda$23$lambda$22(searchHotFragment, baseQuickAdapter, view, n8);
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
        object = new f(0, n10, null);
        n8 = R$id.tv_keyword;
        object2 = new int[]{n8};
        ((BaseQuickAdapter)object).l((int[])object2);
        object2 = new i;
        ((i)object2)(this);
        ((BaseQuickAdapter)object).s1((b)object2);
        this.everyOneSearchAdapter = object;
        object = (rq.c)this.getMViewBinding();
        if (object != null && (object = ((rq.c)object).c) != null) {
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

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static final void initEveryoneSearch$lambda$23$lambda$22(SearchHotFragment object, BaseQuickAdapter object2, View object3, int n8) {
        block8: {
            Object object4;
            Object object5;
            block9: {
                Throwable throwable2;
                block7: {
                    block6: {
                        block5: {
                            object5 = "<unused var>";
                            Intrinsics.h(object2, (String)object5);
                            Intrinsics.h(object3, (String)object5);
                            object2 = ((Fragment)object).getParentFragment();
                            boolean bl = object2 instanceof SearchSubjectFragment;
                            if (!bl) break block8;
                            bl = false;
                            object3 = null;
                            try {
                                object5 = Result.Companion;
                                object5 = ((SearchHotFragment)object).everyOneSearchAdapter;
                                if (object5 == null) break block5;
                                object5 = ((BaseQuickAdapter)object5).getItem(n8);
                                if ((object5 = (HotSearchKeyWord)object5) == null) break block5;
                                object5 = ((HotSearchKeyWord)object5).getTitle();
                                break block6;
                            }
                            catch (Throwable throwable2) {
                                break block7;
                            }
                        }
                        object5 = null;
                    }
                    object5 = Result.constructor-impl(object5);
                    break block9;
                }
                object4 = Result.Companion;
                object5 = Result.constructor-impl(ResultKt.a(throwable2));
            }
            boolean bl = Result.isFailure-impl(object5);
            if (!bl) {
                object3 = object5;
            }
            object3 = (String)object3;
            if (object3 == null) {
                return;
            }
            object2 = (SearchSubjectFragment)object2;
            object5 = new j((SearchHotFragment)object);
            object4 = "hot";
            ((SearchSubjectFragment)object2).v0((String)object3, (String)object4, (Function1)object5);
            object2 = com.transsion.search.widget.d.a;
            object = ((SearchHotFragment)object).mSearchViewModel;
            if (object == null || (object = ((SearchViewModel)object).s()) == null) {
                object = "mb_sug";
            }
            ((d$a)object2).h((String)object3, n8, (String)object);
        }
    }

    private static final Unit initEveryoneSearch$lambda$23$lambda$22$lambda$21(SearchHotFragment object, String string2) {
        Object object2 = "it";
        Intrinsics.h(string2, (String)object2);
        object = ((SearchHotFragment)object).mSearchHistoryAdapter;
        if (object != null) {
            int n8 = 1;
            object2 = new com.transsion.search.fragment.hot.adapter.a(n8, string2);
            ((BaseQuickAdapter)object).p(object2);
        }
        return Unit.a;
    }

    private final void initHistory() {
        Object object;
        Object object2 = (rq.c)this.getMViewBinding();
        if (object2 != null && (object2 = ((rq.c)object2).q) != null) {
            object = new e(this);
            ((View)object2).setOnClickListener((View.OnClickListener)object);
        }
        this.mSearchHistoryAdapter = object2 = new d();
        object = this.mSearchViewModel;
        if (object == null || (object = ((SearchViewModel)object).s()) == null) {
            object = "mb_sug";
        }
        ((d)object2).Y1((String)object);
        object2 = this.mSearchHistoryAdapter;
        if (object2 != null) {
            int n8 = R$id.search_history_text;
            object = new int[]{n8};
            ((BaseQuickAdapter)object2).l((int[])object);
        }
        if ((object2 = this.mSearchHistoryAdapter) != null) {
            object = new uq.f(this);
            ((BaseQuickAdapter)object2).s1((b)object);
        }
        this.loadHistoryData();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static final void initHistory$lambda$10(SearchHotFragment object, BaseQuickAdapter object2, View object3, int n8) {
        block8: {
            Object object4;
            Object object5;
            block9: {
                Throwable throwable2;
                block7: {
                    block6: {
                        block5: {
                            object5 = "<unused var>";
                            Intrinsics.h(object2, (String)object5);
                            Intrinsics.h(object3, (String)object5);
                            object2 = ((Fragment)object).getParentFragment();
                            boolean bl = object2 instanceof SearchSubjectFragment;
                            if (!bl) break block8;
                            bl = false;
                            object3 = null;
                            try {
                                object5 = Result.Companion;
                                object5 = ((SearchHotFragment)object).mSearchHistoryAdapter;
                                if (object5 == null) break block5;
                                object5 = ((BaseQuickAdapter)object5).getItem(n8);
                                if ((object5 = (com.transsion.search.fragment.hot.adapter.a)object5) == null) break block5;
                                object5 = ((com.transsion.search.fragment.hot.adapter.a)object5).a();
                                break block6;
                            }
                            catch (Throwable throwable2) {
                                break block7;
                            }
                        }
                        object5 = null;
                    }
                    object5 = Result.constructor-impl(object5);
                    break block9;
                }
                object4 = Result.Companion;
                object5 = Result.constructor-impl(ResultKt.a(throwable2));
            }
            boolean bl = Result.isFailure-impl(object5);
            if (!bl) {
                object3 = object5;
            }
            object3 = (String)object3;
            if (object3 == null) {
                return;
            }
            object2 = (SearchSubjectFragment)object2;
            object5 = new h((SearchHotFragment)object);
            object4 = "history";
            ((SearchSubjectFragment)object2).v0((String)object3, (String)object4, (Function1)object5);
            object2 = com.transsion.search.widget.d.a;
            object = ((SearchHotFragment)object).mSearchViewModel;
            if (object == null || (object = ((SearchViewModel)object).s()) == null) {
                object = "mb_sug";
            }
            ((d$a)object2).f((String)object3, n8, (String)object);
        }
    }

    private static final Unit initHistory$lambda$10$lambda$9(SearchHotFragment object, String string2) {
        Object object2 = "it";
        Intrinsics.h(string2, (String)object2);
        object = ((SearchHotFragment)object).mSearchHistoryAdapter;
        if (object != null) {
            int n8 = 1;
            object2 = new com.transsion.search.fragment.hot.adapter.a(n8, string2);
            ((BaseQuickAdapter)object).p(object2);
        }
        return Unit.a;
    }

    private static final void initHistory$lambda$7(SearchHotFragment object, View view) {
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

    private final void initHotWordWithData(HotSubjectEntity object) {
        Object object2 = (rq.c)this.getMViewBinding();
        if (object2 != null && (object2 = ((rq.c)object2).h) != null) {
            int n8;
            Object object3;
            if (object != null && (object3 = ((HotSubjectEntity)object).getEveryoneSearch()) != null) {
                n8 = object3.size();
            } else {
                n8 = 0;
                object3 = null;
            }
            if (n8 > 0) {
                c.k((View)object2);
                object2 = new Object();
                if (object != null && (object = ((HotSubjectEntity)object).getEveryoneSearch()) != null) {
                    object = ((Iterable)object).iterator();
                    while ((n8 = (int)(object.hasNext() ? 1 : 0)) != 0) {
                        String string2;
                        object3 = (HotSearchKeyWord)object.next();
                        String string3 = ((HotSearchKeyWord)object3).getTitle();
                        boolean bl = Intrinsics.c(string3, string2 = this.hotSearchWord);
                        if (bl) continue;
                        object2.add(object3);
                    }
                }
                if ((object = this.everyOneSearchAdapter) != null) {
                    ((BaseQuickAdapter)object).n1((Collection)object2);
                }
                if ((object = (rq.c)this.getMViewBinding()) != null && (object = ((rq.c)object).c) != null) {
                    object3 = new uq.d(this, (List)object2);
                    ((View)object).post((Runnable)object3);
                }
            } else {
                c.g((View)object2);
            }
        }
    }

    private static final void initHotWordWithData$lambda$19$lambda$18(SearchHotFragment searchHotFragment, List list2) {
        int n8;
        Object object = (rq.c)searchHotFragment.getMViewBinding();
        if (object != null && (object = ((rq.c)object).c) != null) {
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
                d$a d$a = com.transsion.search.widget.d.a;
                String string2 = ((HotSearchKeyWord)list2.get(n9)).getTitle();
                Object object2 = searchHotFragment.mSearchViewModel;
                if (object2 == null || (object2 = ((SearchViewModel)object2).s()) == null) {
                    object2 = "mb_sug";
                }
                d$a.g(string2, n9, (String)object2);
            }
        }
    }

    private final void initRankWithData(HotSubjectEntity object) {
        boolean bl;
        Object object2;
        if (object != null) {
            object2 = ((HotSubjectEntity)object).getHot();
        } else {
            bl = false;
            object2 = null;
        }
        object2 = (Collection)object2;
        if (object2 != null && !(bl = object2.isEmpty())) {
            object2 = (rq.c)this.getMViewBinding();
            if (object2 != null && (object2 = ((rq.c)object2).n) != null) {
                c.k((View)object2);
            }
            this.mHotSubjectEntity = object;
            object = (rq.c)this.getMViewBinding();
            if (object != null && (object = ((rq.c)object).l) != null && (object = ((MagicIndicator)object).getNavigator()) != null) {
                object.notifyDataSetChanged();
            }
            if ((object = (rq.c)this.getMViewBinding()) != null && (object = ((rq.c)object).o) != null && (object = ((ViewPager2)object).getAdapter()) != null) {
                ((RecyclerView$Adapter)object).notifyDataSetChanged();
            }
        } else {
            object = (rq.c)this.getMViewBinding();
            if (object != null && (object = ((rq.c)object).n) != null) {
                c.h((View)object);
            }
        }
    }

    private static final void initView$lambda$2(SearchHotFragment object, NestedScrollView callback, int n8, int n9, int n10, int n11) {
        boolean bl;
        String string2 = "<unused var>";
        Intrinsics.h(callback, string2);
        callback = ((Fragment)object).getActivity();
        if (callback != null && (bl = KeyboardUtils.g((Activity)callback))) {
            object = (object = (rq.c)((BaseFragment)object).getMViewBinding()) != null ? ((rq.c)object).p : null;
            o.a((View)object);
        }
    }

    private final void initViewModel() {
        Object object;
        Object object2 = this.requireActivity();
        Object object3 = "requireActivity(...)";
        Intrinsics.g(object2, (String)object3);
        Object object4 = new v0((y0)object2);
        object4 = (SearchViewModel)((v0)object4).a(SearchViewModel.class);
        object2 = this.getLogViewConfig();
        if (object2 != null && (object2 = ((hj.b)object2).g()) != null) {
            object3 = "sug_source";
            object = ((SearchViewModel)object4).s();
            object2 = (String)((HashMap)object2).put(object3, object);
        }
        object2 = ((SearchViewModel)object4).l();
        object3 = new uq.c(this);
        object = new SearchHotFragment$h((Function1)object3);
        ((LiveData)object2).j(this, (c0)object);
        this.mSearchViewModel = object4;
    }

    private static final Unit initViewModel$lambda$6$lambda$5(SearchHotFragment searchHotFragment, HotSubjectEntity hotSubjectEntity) {
        uq.a a9;
        Object object = (rq.c)searchHotFragment.getMViewBinding();
        if (object != null && (object = ((rq.c)object).e) != null) {
            int bl = 8;
            ((View)object).setVisibility(bl);
        }
        if ((object = (rq.c)searchHotFragment.getMViewBinding()) != null && (object = ((rq.c)object).k) != null) {
            boolean bl = false;
            a9 = null;
            ((View)object).setVisibility(0);
        }
        if ((object = searchHotFragment.adHelper) != null) {
            a9 = new uq.a(searchHotFragment);
            ((SearchHotAdHelper)object).y(a9);
        }
        if ((object = searchHotFragment.getLogViewConfig()) != null) {
            boolean bl = true;
            ((hj.b)object).k(bl);
        }
        searchHotFragment.initHotWordWithData(hotSubjectEntity);
        searchHotFragment.initRankWithData(hotSubjectEntity);
        return Unit.a;
    }

    private static final Unit initViewModel$lambda$6$lambda$5$lambda$4(SearchHotFragment object, boolean bl) {
        if (bl && (object = (rq.c)((BaseFragment)object).getMViewBinding()) != null && (object = ((rq.c)object).d) != null) {
            c.k((View)object);
        }
        return Unit.a;
    }

    private final void initViewPager() {
        int n8;
        Object object;
        Object object2 = (rq.c)this.getMViewBinding();
        if (object2 != null && (object2 = ((rq.c)object2).l) != null) {
            Object object3 = this.requireContext();
            object = new CommonNavigator((Context)object3);
            object3 = new SearchHotFragment$d(this);
            ((CommonNavigator)object).setAdapter((j00.a)object3);
            ((MagicIndicator)object2).setNavigator((h00.a)object);
        }
        if ((object2 = (rq.c)this.getMViewBinding()) != null && (object2 = ((rq.c)object2).o) != null) {
            object = new SearchHotFragment$e(this);
            ((ViewPager2)object2).setAdapter((RecyclerView$Adapter)object);
        }
        object2 = (rq.c)this.getMViewBinding();
        object = null;
        if (object2 != null && (object2 = ((rq.c)object2).o) != null) {
            n8 = 2;
            ((View)object2).setLayerType(n8, null);
        }
        object2 = (rq.c)this.getMViewBinding();
        n8 = 1;
        if (object2 != null && (object2 = ((rq.c)object2).o) != null) {
            SearchHotFragment$b searchHotFragment$b = new SearchHotFragment$b(0, n8, null);
            ((ViewPager2)object2).setPageTransformer(searchHotFragment$b);
        }
        if ((object2 = (rq.c)this.getMViewBinding()) != null && (object2 = ((rq.c)object2).o) != null) {
            ((ViewPager2)object2).setOffscreenPageLimit(n8);
        }
        if ((object2 = (rq.c)this.getMViewBinding()) != null && (object2 = ((rq.c)object2).o) != null) {
            object = new SearchHotFragment$f(this);
            ((ViewPager2)object2).registerOnPageChangeCallback((ViewPager2$OnPageChangeCallback)object);
        }
    }

    public static /* synthetic */ void j0(SearchHotFragment searchHotFragment, NestedScrollView nestedScrollView, int n8, int n9, int n10, int n11) {
        SearchHotFragment.initView$lambda$2(searchHotFragment, nestedScrollView, n8, n9, n10, n11);
    }

    public static /* synthetic */ Unit k0(SearchHotFragment searchHotFragment, String string2) {
        return SearchHotFragment.initEveryoneSearch$lambda$23$lambda$22$lambda$21(searchHotFragment, string2);
    }

    public static /* synthetic */ void l0(SearchHotFragment searchHotFragment) {
        SearchHotFragment.showHistoryList$lambda$16(searchHotFragment);
    }

    private final void loadHistoryData() {
        Object object = SearchManager.f.a();
        Object object2 = new SearchHotFragment$g(this);
        int n8 = 3;
        ((SearchManager)object).m(n8, (a)object2);
        object = this.getParentFragment();
        boolean bl = object instanceof SearchSubjectFragment;
        if (bl) {
            object = this.getParentFragment();
            object2 = "null cannot be cast to non-null type com.transsion.search.fragment.SearchSubjectFragment";
            Intrinsics.f(object, (String)object2);
            object = (SearchSubjectFragment)object;
            ((SearchSubjectFragment)object).N0();
        }
    }

    public static /* synthetic */ void m0(SearchHotFragment searchHotFragment, View view) {
        SearchHotFragment.initHistory$lambda$7(searchHotFragment, view);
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
                object5 = new m(this);
                ((d)object2).V1((Function0)object5);
            }
            object2 = (rq.c)this.getMViewBinding();
            int n10 = 1;
            if (object2 != null && (object2 = ((rq.c)object2).g) != null) {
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
            if ((object2 = (rq.c)this.getMViewBinding()) != null && (object2 = ((rq.c)object2).g) != null) {
                object3 = this.mSearchHistoryAdapter;
                ((RecyclerView)object2).setAdapter((RecyclerView$Adapter)object3);
            }
            if ((object2 = (rq.c)this.getMViewBinding()) != null && (object2 = ((rq.c)object2).g) != null) {
                ((RecyclerView)object2).setItemAnimator(null);
            }
            object2 = this.mHistoryList;
            n9 = CollectionsKt.v((Iterable)object2, 10);
            object4 = new ArrayList(n9);
            object2 = object2.iterator();
            while ((n9 = (int)(object2.hasNext() ? 1 : 0)) != 0) {
                object3 = (String)object2.next();
                object = new com.transsion.search.fragment.hot.adapter.a(n10, (String)object3);
                object4.add(object);
            }
            object2 = CollectionsKt.U0(object4);
            object4 = this.mSearchHistoryAdapter;
            if (object4 != null) {
                ((BaseQuickAdapter)object4).q1((List)object2);
            }
            if ((object2 = (rq.c)this.getMViewBinding()) != null && (object2 = ((rq.c)object2).g) != null) {
                object4 = new uq.b(this);
                ((View)object2).post((Runnable)object4);
            }
        }
    }

    private static final Unit showHistoryList$lambda$13(SearchHotFragment object) {
        boolean bl;
        ((SearchHotFragment)object).expand = bl = ((SearchHotFragment)object).expand ^ true;
        ((SearchHotFragment)object).expandHistoryLine(bl);
        object = (rq.c)((BaseFragment)object).getMViewBinding();
        object = object != null ? ((rq.c)object).g : null;
        o.a((View)object);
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

    public rq.c getViewBinding(LayoutInflater object) {
        Intrinsics.h(object, "inflater");
        object = rq.c.c((LayoutInflater)object);
        Intrinsics.g(object, "inflate(...)");
        return object;
    }

    public void initView(View object, Bundle object2) {
        Intrinsics.h(object, "view");
        this.initViewModel();
        this.initHistory();
        this.initEveryoneSearch();
        this.initViewPager();
        object2 = v.a(this);
        this.adHelper = object = new SearchHotAdHelper((LifecycleCoroutineScope)object2);
        object = (rq.c)this.getMViewBinding();
        if (object != null && (object = ((rq.c)object).b) != null && (object2 = this.adHelper) != null) {
            ((SearchHotAdHelper)object2).m((SearchHotAdContainerView)object);
        }
        if ((object = (rq.c)this.getMViewBinding()) != null && (object = ((rq.c)object).p) != null) {
            object2 = new l(this);
            ((NestedScrollView)object).setOnScrollChangeListener((NestedScrollView$e)object2);
        }
    }

    public void lazyLoadData() {
        int n8;
        Object object = this.mSearchViewModel;
        if (object != null) {
            ((SearchViewModel)object).k();
        }
        if ((object = (rq.c)this.getMViewBinding()) != null && (object = ((rq.c)object).e) != null) {
            n8 = 0;
            ((View)object).setVisibility(0);
        }
        if ((object = (rq.c)this.getMViewBinding()) != null && (object = ((rq.c)object).k) != null) {
            n8 = 4;
            ((View)object).setVisibility(n8);
        }
    }

    public hj.b newLogViewConfig() {
        hj.b b9 = new hj.b(PAGE_NAME, false, 2, null);
        b9.l(true);
        HashMap hashMap = b9.g();
        String string2 = BaseSearchMainFragment.Companion.a();
        hashMap.put("search_id", string2);
        return b9;
    }

    public final void onConnected() {
        HotSubjectEntity hotSubjectEntity = this.mHotSubjectEntity;
        if (hotSubjectEntity == null) {
            this.lazyLoadData();
        }
    }

    public void onDestroyView() {
        super.onDestroyView();
        Object object = (rq.c)this.getMViewBinding();
        if (object != null && (object = ((rq.c)object).g) != null) {
            ((RecyclerView)object).setAdapter(null);
        }
        this.mSearchHistoryAdapter = null;
        object = this.adHelper;
        if (object != null) {
            ((SearchHotAdHelper)object).p();
        }
        this.adHelper = null;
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
            object = (rq.c)this.getMViewBinding();
            if (object != null && (object = ((rq.c)object).f) != null) {
                int n8 = 8;
                ((View)object).setVisibility(n8);
            }
            if ((object = this.mSearchHistoryAdapter) != null) {
                object2 = new ArrayList();
                ((BaseQuickAdapter)object).q1((List)object2);
            }
            if ((object = (rq.c)this.getMViewBinding()) != null && (object = ((rq.c)object).g) != null) {
                object = ((RecyclerView)object).getLayoutManager();
            } else {
                bl = false;
                object = null;
            }
            Intrinsics.f(object, "null cannot be cast to non-null type com.transsion.search.widget.LinesFlexBoxLayoutManager");
            ((LinesFlexBoxLayoutManager)object).p0();
            bl = false;
            this.expand = false;
            this.expandHistoryLine(false);
            object = com.transsion.search.widget.d.a;
            object2 = this.mSearchViewModel;
            if (object2 == null || (object2 = ((SearchViewModel)object2).s()) == null) {
                object2 = "mb_sug";
            }
            ((d$a)object).c((String)object2);
        }
    }
}

