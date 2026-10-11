/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search_pugc.ad;

import com.hisavana.common.bean.TAdErrorCode;
import com.transsion.search_pugc.ad.SearchHotAdHelper;
import di.a;
import java.util.List;

public final class SearchHotAdHelper$c
extends a {
    final /* synthetic */ SearchHotAdHelper d;

    SearchHotAdHelper$c(SearchHotAdHelper searchHotAdHelper) {
        this.d = searchHotAdHelper;
    }

    public void i(TAdErrorCode tAdErrorCode) {
        super.i(tAdErrorCode);
        SearchHotAdHelper.h(this.d);
    }

    public void k(List list2) {
        super.k(list2);
        SearchHotAdHelper.c(this.d, list2);
    }
}

