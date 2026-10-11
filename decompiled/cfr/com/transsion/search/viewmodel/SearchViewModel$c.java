/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search.viewmodel;

import com.transsion.search.bean.SearchSuggestEntity;
import com.transsion.search.viewmodel.SearchViewModel;
import kotlin.jvm.internal.Intrinsics;
import lz.f;

final class SearchViewModel$c
implements f {
    final /* synthetic */ SearchViewModel a;
    final /* synthetic */ String b;

    SearchViewModel$c(SearchViewModel searchViewModel, String string2) {
        this.a = searchViewModel;
        this.b = string2;
    }

    public final void a(SearchSuggestEntity searchSuggestEntity) {
        Intrinsics.h(searchSuggestEntity, "data");
        SearchViewModel searchViewModel = this.a;
        String string2 = this.b;
        SearchViewModel.j(searchViewModel, string2, searchSuggestEntity);
    }
}

