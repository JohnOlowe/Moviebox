/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search_pugc.fragment.suggest;

import androidx.recyclerview.widget.DiffUtil$e;
import com.transsion.search_pugc.bean.SearchSuggestItem;
import kotlin.jvm.internal.Intrinsics;

public final class SearchSuggestFragment$d
extends DiffUtil$e {
    SearchSuggestFragment$d() {
    }

    public boolean a(SearchSuggestItem searchSuggestItem, SearchSuggestItem searchSuggestItem2) {
        Intrinsics.h(searchSuggestItem, "oldItem");
        String string2 = "newItem";
        Intrinsics.h(searchSuggestItem2, string2);
        int n8 = searchSuggestItem.hashCode();
        int n9 = searchSuggestItem2.hashCode();
        if (n8 == n9) {
            n8 = 1;
        } else {
            n8 = 0;
            searchSuggestItem = null;
        }
        return n8;
    }

    public boolean b(SearchSuggestItem searchSuggestItem, SearchSuggestItem searchSuggestItem2) {
        Intrinsics.h(searchSuggestItem, "oldItem");
        String string2 = "newItem";
        Intrinsics.h(searchSuggestItem2, string2);
        int n8 = searchSuggestItem.hashCode();
        int n9 = searchSuggestItem2.hashCode();
        if (n8 == n9) {
            n8 = 1;
        } else {
            n8 = 0;
            searchSuggestItem = null;
        }
        return n8;
    }
}

