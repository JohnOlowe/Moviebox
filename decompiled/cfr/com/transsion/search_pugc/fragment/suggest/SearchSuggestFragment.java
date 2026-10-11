/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search_pugc.fragment.suggest;

import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.c0;
import androidx.recyclerview.widget.DiffUtil$e;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$m;
import com.blankj.utilcode.util.Utils;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.transsion.baseui.fragment.BaseFragment;
import com.transsion.search_pugc.bean.SearchSuggestItem;
import com.transsion.search_pugc.bean.UGCSearchSuggestData;
import com.transsion.search_pugc.fragment.BaseSearchMainFragment;
import com.transsion.search_pugc.fragment.suggest.SearchSuggestFragment$a;
import com.transsion.search_pugc.fragment.suggest.SearchSuggestFragment$b;
import com.transsion.search_pugc.fragment.suggest.SearchSuggestFragment$c;
import com.transsion.search_pugc.fragment.suggest.SearchSuggestFragment$d;
import com.transsion.search_pugc.fragment.suggest.SearchSuggestFragment$e;
import com.transsion.search_pugc.fragment.suggest.a;
import com.transsion.search_pugc.fragment.suggest.b;
import com.transsion.search_pugc.fragment.suggest.c;
import com.transsion.search_pugc.fragment.suggest.d;
import com.transsion.search_pugc.fragment.suggest.e;
import com.transsion.search_pugc.g;
import com.transsion.search_pugc.g$b;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import kh.a$b;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import rq.j;

public final class SearchSuggestFragment
extends BaseSearchMainFragment {
    public static final SearchSuggestFragment$a h;
    private SearchSuggestFragment$b a;
    private final Lazy b;
    private e c;
    private String d;
    private String e;
    private final kh.a f;
    private final Lazy g;

    static {
        SearchSuggestFragment$a searchSuggestFragment$a;
        h = searchSuggestFragment$a = new SearchSuggestFragment$a(null);
    }

    public SearchSuggestFragment() {
        Object object = new b();
        this.b = object = LazyKt.b((Function0)object);
        this.d = "";
        this.f = object = new kh.a();
        object = new c(this);
        this.g = object = LazyKt.b((Function0)object);
    }

    public static /* synthetic */ void a0(SearchSuggestFragment searchSuggestFragment, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        SearchSuggestFragment.m0(searchSuggestFragment, baseQuickAdapter, view, n8);
    }

    public static /* synthetic */ gr.c b0() {
        return SearchSuggestFragment.n0();
    }

    public static /* synthetic */ g c0(SearchSuggestFragment searchSuggestFragment) {
        return SearchSuggestFragment.p0(searchSuggestFragment);
    }

    public static /* synthetic */ Unit d0(SearchSuggestFragment searchSuggestFragment, UGCSearchSuggestData uGCSearchSuggestData) {
        return SearchSuggestFragment.l0(searchSuggestFragment, uGCSearchSuggestData);
    }

    public static final /* synthetic */ e e0(SearchSuggestFragment searchSuggestFragment) {
        return searchSuggestFragment.c;
    }

    public static final /* synthetic */ String f0(SearchSuggestFragment searchSuggestFragment) {
        return searchSuggestFragment.d;
    }

    public static final /* synthetic */ String g0(SearchSuggestFragment searchSuggestFragment) {
        return searchSuggestFragment.e;
    }

    private final g getSearchReporter() {
        return (g)this.g.getValue();
    }

    public static final /* synthetic */ g h0(SearchSuggestFragment searchSuggestFragment) {
        return searchSuggestFragment.getSearchReporter();
    }

    private final boolean i0(List list2, List list3) {
        return false;
    }

    private final gr.c j0() {
        return (gr.c)this.b.getValue();
    }

    private static final Unit l0(SearchSuggestFragment object, UGCSearchSuggestData object2) {
        boolean bl;
        Object object3 = ((SearchSuggestFragment)object).getSearchReporter();
        Object object4 = ((BaseFragment)object).getLogViewConfig();
        ((g)object3).i((hj.b)object4);
        if (object2 != null && (object3 = ((UGCSearchSuggestData)object2).getItems()) != null && !(bl = object3.isEmpty())) {
            boolean bl2;
            object3 = ((BaseFragment)object).getLogViewConfig();
            if (object3 != null) {
                bl2 = true;
                ((hj.b)object3).k(bl2);
            }
            ((SearchSuggestFragment)object).e = object3 = ((UGCSearchSuggestData)object2).getOps();
            object3 = ((SearchSuggestFragment)object).c;
            if (object3 != null) {
                object4 = ((SearchSuggestFragment)object).d;
                ((e)object3).R1((String)object4);
            }
            object3 = ((UGCSearchSuggestData)object2).getItems();
            object4 = ((SearchSuggestFragment)object).c;
            if (object4 != null) {
                object4 = ((BaseQuickAdapter)object4).getData();
            } else {
                bl2 = false;
                object4 = null;
            }
            bl = ((SearchSuggestFragment)object).i0((List)object3, (List)object4);
            if (!bl) {
                ((SearchSuggestFragment)object).f.l();
                object3 = ((SearchSuggestFragment)object).c;
                if (object3 != null) {
                    object2 = ((UGCSearchSuggestData)object2).getItems();
                    ((BaseQuickAdapter)object3).n1((Collection)object2);
                }
                object = ((SearchSuggestFragment)object).f;
                ((kh.a)object).k();
            } else {
                object = ((SearchSuggestFragment)object).c;
                if (object != null) {
                    ((RecyclerView$Adapter)object).notifyDataSetChanged();
                }
            }
            return Unit.a;
        }
        return Unit.a;
    }

    private static final void m0(SearchSuggestFragment object, BaseQuickAdapter object2, View object3, int n8) {
        String string2 = "<unused var>";
        Intrinsics.h(object2, string2);
        Intrinsics.h(object3, string2);
        object2 = ((SearchSuggestFragment)object).c;
        object2 = object2 != null && (object2 = ((BaseQuickAdapter)object2).getData()) != null ? (SearchSuggestItem)CollectionsKt.l0((List)object2, n8) : null;
        if (object2 == null || (object3 = ((SearchSuggestItem)object2).getWord()) == null) {
            object3 = ((SearchSuggestFragment)object).d;
        }
        ((SearchSuggestFragment)object).d = object3;
        object3 = ((SearchSuggestFragment)object).getSearchReporter();
        string2 = ((SearchSuggestFragment)object).d;
        String string3 = ((SearchSuggestFragment)object).e;
        ((g)object3).B((SearchSuggestItem)object2, n8, string2, string3);
        object3 = ((SearchSuggestFragment)object).a;
        if (object3 != null) {
            string2 = ((SearchSuggestFragment)object).d;
            object = ((SearchSuggestFragment)object).e;
            if (object == null) {
                object = "";
            }
            object3.a((SearchSuggestItem)object2, n8, string2, (String)object);
        }
    }

    private static final gr.c n0() {
        Application application = Utils.a();
        Intrinsics.g(application, "getApp(...)");
        gr.c c9 = new gr.c(application);
        return c9;
    }

    private static final g p0(SearchSuggestFragment object) {
        g$b g$b = com.transsion.search_pugc.g.h;
        object = ((Fragment)object).getContext();
        return g$b.a((Context)object);
    }

    public void initListener() {
        Object object = this.f;
        Object object2 = (j)this.getMViewBinding();
        object2 = object2 != null ? ((j)object2).b : null;
        Object object3 = new SearchSuggestFragment$c(this);
        ((kh.a)object).n((RecyclerView)object2, (a$b)object3);
        object = this.j0().m();
        object2 = new d(this);
        object3 = new SearchSuggestFragment$e((Function1)object2);
        ((LiveData)object).j(this, (c0)object3);
    }

    public void initView(View object, Bundle object2) {
        object2 = "view";
        Intrinsics.h(object, (String)object2);
        object = (j)this.getMViewBinding();
        if (object != null && (object = ((j)object).b) != null) {
            Object object3 = ((View)object).getContext();
            object2 = new LinearLayoutManager((Context)object3);
            ((RecyclerView)object).setLayoutManager((RecyclerView$m)object2);
            object2 = new e();
            object3 = new SearchSuggestFragment$d();
            ((BaseQuickAdapter)object2).R0((DiffUtil$e)object3);
            this.c = object2;
            ((RecyclerView)object).setAdapter((RecyclerView$Adapter)object2);
            object = this.c;
            if (object != null) {
                object2 = new a(this);
                ((BaseQuickAdapter)object).w1((p6.d)object2);
            }
        }
        object = this.getSearchReporter();
        object2 = this.getLogViewConfig();
        ((g)object).j((hj.b)object2);
    }

    public j k0(LayoutInflater object) {
        Intrinsics.h(object, "inflater");
        object = j.c((LayoutInflater)object);
        Intrinsics.g(object, "inflate(...)");
        return object;
    }

    public void lazyLoadData() {
    }

    public hj.b newLogViewConfig() {
        return this.getSearchReporter().g("/ugc_search/search_suggest");
    }

    public final void o0(String string2) {
        Intrinsics.h(string2, "keyWord");
        this.d = string2;
        Object object = this.j0();
        String string3 = this.getSearchReporter().f();
        int n8 = 10;
        ((gr.c)object).j(string2, n8, string3);
        object = this.getLogViewConfig();
        if (object != null && (object = ((hj.b)object).g()) != null) {
            string3 = "keyword";
            string2 = ((HashMap)object).put(string3, string2);
        }
    }

    public final void q0(SearchSuggestFragment$b searchSuggestFragment$b) {
        Intrinsics.h(searchSuggestFragment$b, "listener");
        this.a = searchSuggestFragment$b;
    }
}

