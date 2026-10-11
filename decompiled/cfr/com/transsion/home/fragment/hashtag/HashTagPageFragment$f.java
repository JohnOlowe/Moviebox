/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.fragment.hashtag;

import androidx.recyclerview.widget.GridLayoutManager$c;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import com.transsion.home.hashtag.model.HashTagItemType;

public final class HashTagPageFragment$f
extends GridLayoutManager$c {
    final /* synthetic */ RecyclerView e;

    HashTagPageFragment$f(RecyclerView recyclerView) {
        this.e = recyclerView;
    }

    public int f(int n8) {
        Integer n9;
        Object object = this.e.getAdapter();
        if (object != null) {
            n8 = ((RecyclerView$Adapter)object).getItemViewType(n8);
            n9 = n8;
        } else {
            n8 = 0;
            n9 = null;
        }
        object = HashTagItemType.TAGS;
        int n10 = ((Enum)object).ordinal();
        n8 = n9 != null && (n8 = n9.intValue()) == n10 ? 2 : 1;
        return n8;
    }
}

