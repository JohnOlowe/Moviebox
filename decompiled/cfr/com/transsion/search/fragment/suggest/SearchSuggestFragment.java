/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search.fragment.suggest;

import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.c0;
import androidx.recyclerview.widget.DiffUtil$e;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$m;
import com.blankj.utilcode.util.Utils;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.search.bean.SearchSuggestEntity;
import com.transsion.search.bean.SuggestEntity;
import com.transsion.search.fragment.BaseSearchMainFragment;
import com.transsion.search.fragment.suggest.SearchSuggestFragment$a;
import com.transsion.search.fragment.suggest.SearchSuggestFragment$b;
import com.transsion.search.fragment.suggest.SearchSuggestFragment$c;
import com.transsion.search.fragment.suggest.SearchSuggestFragment$d;
import com.transsion.search.fragment.suggest.SearchSuggestFragment$e;
import com.transsion.search.fragment.suggest.a;
import com.transsion.search.fragment.suggest.b;
import com.transsion.search.fragment.suggest.c;
import com.transsion.search.fragment.suggest.d;
import com.transsion.search.viewmodel.SearchViewModel;
import com.transsion.search.widget.d$a;
import java.util.AbstractMap;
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
    public static final SearchSuggestFragment$a g;
    private SearchSuggestFragment$b a;
    private final Lazy b;
    private d c;
    private String d;
    private String e;
    private final kh.a f;

    static {
        SearchSuggestFragment$a searchSuggestFragment$a;
        g = searchSuggestFragment$a = new SearchSuggestFragment$a(null);
    }

    public SearchSuggestFragment() {
        Object object = new b();
        this.b = object = LazyKt.b((Function0)object);
        this.d = "";
        this.f = object = new kh.a();
    }

    public static /* synthetic */ Unit a0(SearchSuggestFragment searchSuggestFragment, String string2) {
        return SearchSuggestFragment.k0(searchSuggestFragment, string2);
    }

    public static /* synthetic */ SearchViewModel b0() {
        return SearchSuggestFragment.m0();
    }

    public static /* synthetic */ void c0(SearchSuggestFragment searchSuggestFragment, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        SearchSuggestFragment.l0(searchSuggestFragment, baseQuickAdapter, view, n8);
    }

    public static final /* synthetic */ d d0(SearchSuggestFragment searchSuggestFragment) {
        return searchSuggestFragment.c;
    }

    public static final /* synthetic */ String e0(SearchSuggestFragment searchSuggestFragment) {
        return searchSuggestFragment.d;
    }

    public static final /* synthetic */ String f0(SearchSuggestFragment searchSuggestFragment) {
        return searchSuggestFragment.e;
    }

    public static final /* synthetic */ SearchViewModel g0(SearchSuggestFragment searchSuggestFragment) {
        return searchSuggestFragment.i0();
    }

    private final boolean h0(List object, List list2) {
        Object var5_5;
        int n8;
        int n9 = list2 != null ? list2.size() : 0;
        if (object != null) {
            n8 = object.size();
        } else {
            n8 = 0;
            var5_5 = null;
        }
        if (n8 > 0 && n9 == n8) {
            n9 = 1;
            if (object != null) {
                int n10;
                object = ((Iterable)object).iterator();
                n8 = 0;
                var5_5 = null;
                while ((n10 = object.hasNext()) != 0) {
                    int n11;
                    Object object2 = object.next();
                    int n12 = n8 + 1;
                    if (n8 < 0) {
                        CollectionsKt.u();
                    }
                    object2 = (SuggestEntity)object2;
                    Object object3 = ((SuggestEntity)object2).getType();
                    Object object4 = null;
                    if (object3 != null && (n11 = ((Integer)object3).intValue()) == n9) {
                        Object object5;
                        object3 = ((SuggestEntity)object2).getSubject();
                        if (object3 != null) {
                            object3 = ((Subject)object3).getSubjectId();
                        } else {
                            n11 = 0;
                            object3 = null;
                        }
                        object5 = list2 != null && (object5 = (SuggestEntity)list2.get(n8)) != null && (object5 = ((SuggestEntity)object5).getSubject()) != null ? ((Subject)object5).getSubjectId() : null;
                        n11 = Intrinsics.c(object3, object5) ? 1 : 0;
                        if (n11 == 0) {
                            return false;
                        }
                    }
                    if ((object3 = ((SuggestEntity)object2).getType()) == null || (n11 = ((Integer)object3).intValue()) != n9) {
                        n10 = ((SuggestEntity)object2).hashCode();
                        if (list2 != null) {
                            var5_5 = list2.get(n8);
                            object4 = var5_5;
                            object4 = var5_5;
                        }
                        if (object4 != null) {
                            n8 = object4.hashCode();
                        } else {
                            n8 = 0;
                            var5_5 = null;
                        }
                        if (n10 != n8) {
                            return false;
                        }
                    }
                    n8 = n12;
                }
            }
            return n9 != 0;
        }
        return false;
    }

    private final SearchViewModel i0() {
        return (SearchViewModel)this.b.getValue();
    }

    private static final Unit k0(SearchSuggestFragment object, String object2) {
        boolean bl;
        boolean bl2;
        Object object3 = ((SearchSuggestFragment)object).i0().u();
        object2 = (SearchSuggestEntity)((AbstractMap)object3).get(object2);
        if (object2 != null && ((object3 = ((SearchSuggestEntity)object2).getItems()) == null || (bl2 = object3.isEmpty()) != (bl = true))) {
            Object object4;
            object3 = ((SearchSuggestEntity)object2).getOps();
            if (object3 == null) {
                object3 = "";
            }
            ((SearchSuggestFragment)object).e = object3;
            object3 = ((SearchSuggestFragment)object).c;
            if (object3 != null) {
                object4 = ((SearchSuggestFragment)object).d;
                ((d)object3).R1((String)object4);
            }
            object3 = ((SearchSuggestEntity)object2).getItems();
            object4 = ((SearchSuggestFragment)object).c;
            if (object4 != null) {
                object4 = ((BaseQuickAdapter)object4).getData();
            } else {
                bl = false;
                object4 = null;
            }
            bl2 = ((SearchSuggestFragment)object).h0((List)object3, (List)object4);
            if (!bl2) {
                ((SearchSuggestFragment)object).f.l();
                object3 = ((SearchSuggestFragment)object).c;
                if (object3 != null) {
                    object2 = ((SearchSuggestEntity)object2).getItems();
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
        }
        return Unit.a;
    }

    private static final void l0(SearchSuggestFragment object, BaseQuickAdapter object2, View object3, int n8) {
        Object object4 = "<unused var>";
        Intrinsics.h(object2, (String)object4);
        Intrinsics.h(object3, (String)object4);
        object2 = ((SearchSuggestFragment)object).c;
        object2 = object2 != null && (object2 = ((BaseQuickAdapter)object2).getData()) != null ? (SuggestEntity)object2.get(n8) : null;
        object4 = com.transsion.search.widget.d.a;
        String string2 = ((SearchSuggestFragment)object).d;
        String string3 = ((SearchSuggestFragment)object).e;
        String string4 = ((SearchSuggestFragment)object).i0().s();
        ((d$a)object4).w((SuggestEntity)object2, n8, string2, string3, string4);
        object3 = ((SearchSuggestFragment)object).a;
        if (object3 != null) {
            object4 = ((SearchSuggestFragment)object).d;
            object = ((SearchSuggestFragment)object).e;
            if (object == null) {
                object = "";
            }
            object3.a((SuggestEntity)object2, n8, (String)object4, (String)object);
        }
    }

    private static final SearchViewModel m0() {
        Application application = Utils.a();
        Intrinsics.g(application, "getApp(...)");
        SearchViewModel searchViewModel = new SearchViewModel(application);
        return searchViewModel;
    }

    public void initListener() {
        Object object = this.f;
        Object object2 = (j)this.getMViewBinding();
        object2 = object2 != null ? ((j)object2).b : null;
        Object object3 = new SearchSuggestFragment$c(this);
        ((kh.a)object).n((RecyclerView)object2, (a$b)object3);
        object = this.i0().t();
        object2 = new a(this);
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
            object2 = new d();
            object3 = new SearchSuggestFragment$d();
            ((BaseQuickAdapter)object2).R0((DiffUtil$e)object3);
            this.c = object2;
            ((RecyclerView)object).setAdapter((RecyclerView$Adapter)object2);
            object = this.c;
            if (object != null) {
                object2 = new c(this);
                ((BaseQuickAdapter)object).w1((p6.d)object2);
            }
        }
    }

    public j j0(LayoutInflater object) {
        Intrinsics.h(object, "inflater");
        object = j.c((LayoutInflater)object);
        Intrinsics.g(object, "inflate(...)");
        return object;
    }

    public void lazyLoadData() {
    }

    public final void n0(String string2) {
        Intrinsics.h(string2, "keyWord");
        this.d = string2;
        this.i0().p(string2);
        Object object = this.getLogViewConfig();
        if (object != null && (object = ((hj.b)object).g()) != null) {
            String string3 = "keyword";
            string2 = ((HashMap)object).put(string3, string2);
        }
    }

    public hj.b newLogViewConfig() {
        hj.b b9 = new hj.b("search_suggest", false, 2, null);
        b9.l(true);
        HashMap hashMap = b9.g();
        String string2 = BaseSearchMainFragment.Companion.a();
        hashMap.put("search_id", string2);
        hashMap = b9.g();
        string2 = this.i0().s();
        hashMap.put("sug_source", string2);
        return b9;
    }

    public final void o0(SearchSuggestFragment$b searchSuggestFragment$b) {
        Intrinsics.h(searchSuggestFragment$b, "listener");
        this.a = searchSuggestFragment$b;
    }
}

