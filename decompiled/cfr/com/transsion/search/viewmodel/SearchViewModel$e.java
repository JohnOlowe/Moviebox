/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search.viewmodel;

import androidx.lifecycle.b0;
import com.transsion.search.bean.SearchSuggestEntity;
import com.transsion.search.viewmodel.SearchViewModel;
import sg.a;

public final class SearchViewModel$e
extends a {
    final /* synthetic */ SearchViewModel d;
    final /* synthetic */ String e;

    SearchViewModel$e(SearchViewModel searchViewModel, String string2) {
        this.d = searchViewModel;
        this.e = string2;
    }

    public void a(String object, String string2) {
        object = this.d.t();
        string2 = this.e;
        ((b0)object).n(string2);
    }

    public void e(SearchSuggestEntity searchSuggestEntity) {
        SearchViewModel searchViewModel = this.d;
        String string2 = this.e;
        SearchViewModel.j(searchViewModel, string2, searchSuggestEntity);
    }
}

