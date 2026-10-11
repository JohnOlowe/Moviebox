/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.fragment.tab;

import androidx.recyclerview.widget.GridLayoutManager$c;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.transsion.home.bean.OperateItem;
import com.transsion.home.fragment.tab.TrendingUGCFragment;
import com.transsion.moviedetailapi.bean.PostItemType;
import kotlin.jvm.internal.Intrinsics;

public final class TrendingUGCFragment$e
extends GridLayoutManager$c {
    final /* synthetic */ TrendingUGCFragment e;
    final /* synthetic */ int f;

    TrendingUGCFragment$e(TrendingUGCFragment trendingUGCFragment, int n8) {
        this.e = trendingUGCFragment;
        this.f = n8;
    }

    public int f(int n8) {
        String string2;
        boolean bl;
        Object object = TrendingUGCFragment.K0(this.e);
        if (object == null) {
            Intrinsics.z("mainAdapter");
            bl = false;
            object = null;
        }
        n8 = (bl = Intrinsics.c(string2 = ((OperateItem)((BaseQuickAdapter)object).getItem(n8)).getType(), object = PostItemType.PREFERENCES.getValue())) ? this.f : ((n8 = (int)(Intrinsics.c(string2, object = PostItemType.TRENDING_FEES_GRID.getValue()) ? 1 : 0)) != 0 ? 1 : this.f);
        return n8;
    }
}

