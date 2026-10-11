/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.operateUGC.provider;

import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.home.R$layout;
import com.transsion.home.bean.OperateItem;
import com.transsion.moviedetailapi.bean.PostItemType;
import kotlin.jvm.internal.Intrinsics;

public final class c0
extends BaseItemProvider {
    public int l() {
        return PostItemType.TRENDING_MARGIN.ordinal();
    }

    public int m() {
        return R$layout.provider_ugc_trending_margin;
    }

    public void y(BaseViewHolder baseViewHolder, OperateItem operateItem) {
        Intrinsics.h(baseViewHolder, "helper");
        Intrinsics.h(operateItem, "item");
        baseViewHolder.itemView.setTag("TrendingMargin");
    }
}

