/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.fragment.tab;

import androidx.recyclerview.widget.GridLayoutManager$c;
import com.transsion.home.adapter.trending.b;
import com.transsion.home.bean.OperateItem;
import com.transsion.home.fragment.tab.TrendingFragment;
import com.transsion.moviedetailapi.bean.PostItemType;
import kotlin.jvm.internal.Intrinsics;

public final class TrendingFragment$g
extends GridLayoutManager$c {
    final /* synthetic */ TrendingFragment e;
    final /* synthetic */ int f;

    TrendingFragment$g(TrendingFragment trendingFragment, int n8) {
        this.e = trendingFragment;
        this.f = n8;
    }

    public int f(int n8) {
        boolean bl;
        Object object = TrendingFragment.V0(this.e);
        b b9 = null;
        String string2 = "mAdapter";
        if (object == null) {
            Intrinsics.z(string2);
            bl = false;
            object = null;
        }
        if (!(bl = ((b)object).T1())) {
            return this.f;
        }
        object = TrendingFragment.V0(this.e);
        if (object == null) {
            Intrinsics.z(string2);
        } else {
            b9 = object;
        }
        String string3 = ((OperateItem)b9.getItem(n8)).getType();
        object = PostItemType.SUBJECT.getValue();
        n8 = Intrinsics.c(string3, object) ? 1 : 0;
        n8 = n8 != 0 ? 1 : this.f;
        return n8;
    }
}

