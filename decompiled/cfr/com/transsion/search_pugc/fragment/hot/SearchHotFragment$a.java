/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search_pugc.fragment.hot;

import android.os.Bundle;
import androidx.core.os.d;
import com.transsion.search_pugc.fragment.hot.SearchHotFragment;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

public final class SearchHotFragment$a {
    private SearchHotFragment$a() {
    }

    public /* synthetic */ SearchHotFragment$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final SearchHotFragment a(String object) {
        SearchHotFragment searchHotFragment = new SearchHotFragment();
        object = TuplesKt.a("hot_search_word", object);
        Pair[] pairArray = new Pair[]{object};
        object = d.b(pairArray);
        searchHotFragment.setArguments((Bundle)object);
        return searchHotFragment;
    }
}

