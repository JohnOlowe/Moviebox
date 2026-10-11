/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search.fragment.suggest;

import androidx.recyclerview.widget.DiffUtil$e;
import com.transsion.search.bean.SuggestEntity;
import kotlin.jvm.internal.Intrinsics;

public final class SearchSuggestFragment$d
extends DiffUtil$e {
    SearchSuggestFragment$d() {
    }

    public boolean a(SuggestEntity suggestEntity, SuggestEntity suggestEntity2) {
        Intrinsics.h(suggestEntity, "oldItem");
        String string2 = "newItem";
        Intrinsics.h(suggestEntity2, string2);
        int n8 = suggestEntity.hashCode();
        int n9 = suggestEntity2.hashCode();
        if (n8 == n9) {
            n8 = 1;
        } else {
            n8 = 0;
            suggestEntity = null;
        }
        return n8;
    }

    public boolean b(SuggestEntity suggestEntity, SuggestEntity suggestEntity2) {
        Intrinsics.h(suggestEntity, "oldItem");
        String string2 = "newItem";
        Intrinsics.h(suggestEntity2, string2);
        int n8 = suggestEntity.hashCode();
        int n9 = suggestEntity2.hashCode();
        if (n8 == n9) {
            n8 = 1;
        } else {
            n8 = 0;
            suggestEntity = null;
        }
        return n8;
    }
}

