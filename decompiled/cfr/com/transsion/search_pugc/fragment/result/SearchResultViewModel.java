/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search_pugc.fragment.result;

import android.app.Application;
import androidx.lifecycle.b;
import androidx.lifecycle.b0;
import androidx.lifecycle.u0;
import com.transsion.search_pugc.bean.SecondTab;
import com.transsion.search_pugc.fragment.result.SearchResultViewModel$a;
import com.transsion.search_pugc.fragment.result.SearchResultViewModel$requestUGCSearchResult$1;
import com.transsion.search_pugc.fragment.result.o;
import fr.a;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import zg.c;

public final class SearchResultViewModel
extends b {
    public static final SearchResultViewModel$a i;
    private final Lazy b;
    private final b0 c;
    private final b0 d;
    private final b0 e;
    private String f;
    private final b0 g;
    private int h;

    static {
        SearchResultViewModel$a searchResultViewModel$a;
        i = searchResultViewModel$a = new SearchResultViewModel$a(null);
    }

    public SearchResultViewModel(Application object) {
        Intrinsics.h(object, "application");
        super((Application)object);
        object = new o();
        this.b = object = LazyKt.b((Function0)object);
        this.c = object = new b0();
        this.d = object = new b0();
        this.e = object = new b0();
        Boolean bl = Boolean.FALSE;
        this.g = object = new b0(bl);
        this.h = 1;
    }

    public static /* synthetic */ a c() {
        return SearchResultViewModel.o();
    }

    public static final /* synthetic */ int d(SearchResultViewModel searchResultViewModel) {
        return searchResultViewModel.h;
    }

    public static final /* synthetic */ a e(SearchResultViewModel searchResultViewModel) {
        return searchResultViewModel.j();
    }

    public static final /* synthetic */ void f(SearchResultViewModel searchResultViewModel, int n8) {
        searchResultViewModel.h = n8;
    }

    private final a j() {
        return (a)this.b.getValue();
    }

    public static /* synthetic */ void n(SearchResultViewModel searchResultViewModel, String string2, String string3, String string4, boolean bl, SecondTab secondTab, int n8, Object object) {
        int n9 = n8 & 2;
        String string5 = n9 != 0 ? null : string3;
        int n10 = n8 & 8;
        if (n10 != 0) {
            bl = false;
        }
        boolean bl2 = bl;
        n10 = n8 & 0x10;
        SecondTab secondTab2 = n10 != 0 ? null : secondTab;
        searchResultViewModel.m(string2, string5, string4, bl2, secondTab2);
    }

    private static final a o() {
        return (a)zg.c.e.a().h(a.class);
    }

    public final String g() {
        return this.f;
    }

    public final b0 h() {
        return this.e;
    }

    public final b0 i() {
        return this.g;
    }

    public final b0 k() {
        return this.d;
    }

    public final b0 l() {
        return this.c;
    }

    public final void m(String string2, String string3, String string4, boolean bl, SecondTab secondTab) {
        Intrinsics.h(string2, "keyword");
        Intrinsics.h(string4, "pageFrom");
        n0 n02 = u0.a(this);
        SearchResultViewModel$requestUGCSearchResult$1 searchResultViewModel$requestUGCSearchResult$1 = new SearchResultViewModel$requestUGCSearchResult$1(this, string2, string4, string3, secondTab, bl, null);
        kotlinx.coroutines.i.d(n02, null, null, searchResultViewModel$requestUGCSearchResult$1, 3, null);
    }

    public final void p(String string2) {
        this.f = string2;
    }

    public final void q(int n8) {
        this.h = n8;
    }
}

