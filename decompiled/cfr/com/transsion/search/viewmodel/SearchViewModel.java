/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search.viewmodel;

import android.app.Application;
import androidx.lifecycle.b0;
import androidx.lifecycle.u0;
import com.transsion.mb.config.manager.ConfigBean;
import com.transsion.search.activity.SearchManagerActivity;
import com.transsion.search.bean.SearchSuggestEntity;
import com.transsion.search.fragment.BaseSearchMainFragment;
import com.transsion.search.net.RequestJoinGroupEntity;
import com.transsion.search.net.RequestSearchEntity;
import com.transsion.search.viewmodel.SearchViewModel$a;
import com.transsion.search.viewmodel.SearchViewModel$b;
import com.transsion.search.viewmodel.SearchViewModel$c;
import com.transsion.search.viewmodel.SearchViewModel$d;
import com.transsion.search.viewmodel.SearchViewModel$e;
import com.transsion.search.viewmodel.SearchViewModel$f;
import com.transsion.search.viewmodel.SearchViewModel$searchWork$1;
import com.transsion.search.viewmodel.SearchViewModel$searchWorkV2$1;
import com.transsion.search.viewmodel.a;
import com.transsion.search.viewmodel.b;
import com.transsion.search.widget.BoundaryLinkedHashMap;
import io.reactivex.rxjava3.core.Scheduler;
import io.reactivex.rxjava3.core.o;
import io.reactivex.rxjava3.disposables.c;
import java.util.AbstractMap;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import sm.f;
import yq.j;

public final class SearchViewModel
extends androidx.lifecycle.b {
    private final b0 b;
    private final b0 c;
    private final b0 d;
    private final b0 e;
    private final b0 f;
    private final b0 g;
    private final Lazy h;
    private c i;
    private final BoundaryLinkedHashMap j;
    private final BoundaryLinkedHashMap k;
    private final b0 l;
    private final Lazy m;

    public SearchViewModel(Application object) {
        Intrinsics.h(object, "application");
        super((Application)object);
        this.b = object = new b0();
        this.c = object = new b0();
        this.d = object = new b0();
        this.e = object = new b0();
        this.f = object = new b0();
        this.g = object = new b0();
        object = new a();
        this.h = object = LazyKt.b((Function0)object);
        this.j = object = new BoundaryLinkedHashMap();
        this.k = object = new BoundaryLinkedHashMap();
        this.l = object = new b0();
        object = new b();
        this.m = object = LazyKt.b((Function0)object);
    }

    private final void A(String string2) {
        io.reactivex.rxjava3.core.j j8 = this.n().e(string2);
        Object object = qz.a.c();
        j8 = j8.E((Scheduler)object);
        object = new SearchViewModel$e(this, string2);
        j8.subscribe((o)object);
    }

    private static final j B() {
        j j8 = new j();
        return j8;
    }

    private final boolean F() {
        return this.w();
    }

    public static /* synthetic */ boolean c() {
        return SearchViewModel.x();
    }

    public static /* synthetic */ j d() {
        return SearchViewModel.B();
    }

    public static final /* synthetic */ b0 e(SearchViewModel searchViewModel) {
        return searchViewModel.b;
    }

    public static final /* synthetic */ b0 f(SearchViewModel searchViewModel) {
        return searchViewModel.e;
    }

    public static final /* synthetic */ b0 g(SearchViewModel searchViewModel) {
        return searchViewModel.c;
    }

    public static final /* synthetic */ b0 h(SearchViewModel searchViewModel) {
        return searchViewModel.d;
    }

    public static final /* synthetic */ j i(SearchViewModel searchViewModel) {
        return searchViewModel.n();
    }

    public static final /* synthetic */ void j(SearchViewModel searchViewModel, String string2, SearchSuggestEntity searchSuggestEntity) {
        searchViewModel.v(string2, searchSuggestEntity);
    }

    private final j n() {
        return (j)this.h.getValue();
    }

    private final void v(String hashMap, SearchSuggestEntity object) {
        int n8;
        int n9;
        String string2;
        block9: {
            block8: {
                if (object == null) {
                    return;
                }
                string2 = ((SearchSuggestEntity)object).getKeyword();
                if (string2 == null) break block8;
                n9 = StringsKt.q0(string2);
                if (n9 != 0) {
                    string2 = hashMap;
                }
                if (string2 != null) break block9;
            }
            string2 = hashMap;
        }
        Object object2 = this.j;
        object2.put(hashMap, object);
        n9 = Intrinsics.c(string2, hashMap);
        if (n9 == 0) {
            object2 = this.j;
            object2.put(string2, object);
        }
        object2 = this.l;
        ((b0)object2).n(hashMap);
        hashMap = ((SearchSuggestEntity)object).getItems();
        if (hashMap != null && (n8 = hashMap.isEmpty()) == (n9 = 1) && (n8 = string2.length()) >= (n9 = 2) && (n8 = (int)(((AbstractMap)(hashMap = this.k)).containsKey(string2) ? 1 : 0)) == 0) {
            hashMap = this.k;
            n9 = 0;
            hashMap.put(string2, null);
            SearchManagerActivity.m.a("no associative word results when the user enters query longer than 2 characters");
            hashMap = new HashMap<String, Object>();
            object2 = "key_word";
            hashMap.put((String)object2, string2);
            object = ((SearchSuggestEntity)object).getOps();
            if (object == null) {
                object = "";
            }
            hashMap.put("ops", object);
            string2 = this.s();
            hashMap.put("sug_source", string2);
            object = BaseSearchMainFragment.Companion.a();
            hashMap.put("search_id", object);
            object = hj.i.a;
            string2 = "search_suggest";
            ((hj.i)object).D(string2, hashMap);
        }
    }

    private static final boolean x() {
        boolean bl;
        Object object = sm.f.c.a();
        Object object2 = "sa_search_suggest_use_google";
        boolean bl2 = true;
        if ((object = ((f)object).c((String)object2, bl2)) != null && (object = ((ConfigBean)object).getValue()) != null) {
            object = StringsKt.m1((String)object);
            object2 = Boolean.TRUE;
            bl = Intrinsics.c(object, object2);
        } else {
            bl = false;
            object = null;
        }
        return bl;
    }

    private final void z(String string2) {
        io.reactivex.rxjava3.core.j j8 = this.n().b(string2);
        Object object = qz.a.c();
        j8 = j8.E((Scheduler)object);
        object = new SearchViewModel$c(this, string2);
        SearchViewModel$d searchViewModel$d = new SearchViewModel$d(this, string2);
        j8.B((lz.f)object, searchViewModel$d);
    }

    public final void C(int n8, int n9, String string2) {
        Intrinsics.h(string2, "keyword");
        RequestSearchEntity requestSearchEntity = new RequestSearchEntity(n8, n9, string2);
        io.reactivex.rxjava3.core.j j8 = this.n().h(requestSearchEntity);
        Object object = qz.a.c();
        j8 = j8.E((Scheduler)object);
        object = new SearchViewModel$f(this);
        j8.subscribe((o)object);
    }

    public final void D(int n8, int n9, String string2) {
        Intrinsics.h(string2, "keyword");
        RequestSearchEntity requestSearchEntity = new RequestSearchEntity(n8, n9, string2);
        n0 n02 = u0.a(this);
        SearchViewModel$searchWork$1 searchViewModel$searchWork$1 = new SearchViewModel$searchWork$1(this, requestSearchEntity, null);
        kotlinx.coroutines.i.d(n02, null, null, searchViewModel$searchWork$1, 3, null);
    }

    public final void E(int n8, int n9, String string2, int n10) {
        Intrinsics.h(string2, "keyword");
        RequestSearchEntity requestSearchEntity = new RequestSearchEntity(n8, n9, string2, n10);
        n0 n02 = u0.a(this);
        SearchViewModel$searchWorkV2$1 searchViewModel$searchWorkV2$1 = new SearchViewModel$searchWorkV2$1(this, requestSearchEntity, null);
        kotlinx.coroutines.i.d(n02, null, null, searchViewModel$searchWorkV2$1, 3, null);
    }

    public final void k() {
        io.reactivex.rxjava3.core.j j8 = this.n().d();
        Object object = qz.a.c();
        j8 = j8.E((Scheduler)object);
        object = new SearchViewModel$a(this);
        j8.subscribe((o)object);
    }

    public final b0 l() {
        return this.g;
    }

    public final b0 m() {
        return this.e;
    }

    public final b0 o() {
        return this.b;
    }

    protected void onCleared() {
        boolean bl;
        super.onCleared();
        c c9 = this.i;
        if (c9 != null && !(bl = c9.isDisposed()) && (c9 = this.i) != null) {
            c9.dispose();
        }
    }

    public final void p(String string2) {
        String string3 = "keyword";
        Intrinsics.h(string2, string3);
        boolean bl = this.F();
        if (bl) {
            this.z(string2);
            return;
        }
        this.A(string2);
    }

    public final b0 q() {
        return this.c;
    }

    public final b0 r() {
        return this.d;
    }

    public final String s() {
        boolean bl = this.w();
        String string2 = bl ? "gp_sug" : "mb_sug";
        return string2;
    }

    public final b0 t() {
        return this.l;
    }

    public final BoundaryLinkedHashMap u() {
        return this.j;
    }

    public final boolean w() {
        return (Boolean)this.m.getValue();
    }

    public final void y(String object) {
        Intrinsics.h(object, "groupId");
        Object object2 = new RequestJoinGroupEntity((String)object);
        object = this.n().g((RequestJoinGroupEntity)object2);
        object2 = qz.a.c();
        object = ((io.reactivex.rxjava3.core.j)object).E((Scheduler)object2);
        object2 = new SearchViewModel$b(this);
        ((io.reactivex.rxjava3.core.j)object).subscribe((o)object2);
    }
}

