/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.fragment.tab;

import androidx.recyclerview.widget.GridLayoutManager$c;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.transsion.home.fragment.tab.SubTabFragment;
import com.transsion.moviedetailapi.bean.PostItemType;

public final class SubTabFragment$c
extends GridLayoutManager$c {
    final /* synthetic */ SubTabFragment e;
    final /* synthetic */ int f;

    SubTabFragment$c(SubTabFragment subTabFragment, int n8) {
        this.e = subTabFragment;
        this.f = n8;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public int f(int n8) {
        int n9;
        Integer n10;
        Object object = SubTabFragment.R0(this.e);
        if (object != null) {
            n8 = ((BaseQuickAdapter)object).getItemViewType(n8);
            n10 = n8;
        } else {
            n8 = 0;
            n10 = null;
        }
        object = PostItemType.PREFERENCES;
        int n11 = ((Enum)object).ordinal();
        if (n10 != null && (n9 = n10.intValue()) == n11) {
            return this.f;
        }
        object = PostItemType.SUBJECT;
        n11 = ((Enum)object).ordinal();
        if (n10 != null) {
            n9 = n10;
            if (n9 == n11) return 1;
        }
        object = PostItemType.SINGLE_SUBJECT;
        n11 = ((Enum)object).ordinal();
        if (n10 != null) {
            n9 = n10;
            if (n9 == n11) return 1;
        }
        object = PostItemType.TRENDING_FEES_GRID;
        n11 = ((Enum)object).ordinal();
        if (n10 == null) {
            return this.f;
        }
        n8 = n10;
        if (n8 != n11) return this.f;
        return 1;
    }
}

