/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.ui.adapter.provider;

import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.shorttv.R$layout;
import com.transsion.shorttv_pugc.bean.OperateItem;
import com.transsion.shorttv_pugc.bean.ShortTvItemType;
import kotlin.jvm.internal.Intrinsics;

public final class r
extends BaseItemProvider {
    private final String e;
    private final boolean f;

    public r(String string2, boolean bl) {
        Intrinsics.h(string2, "pageName");
        this.e = string2;
        this.f = bl;
    }

    public int l() {
        return ShortTvItemType.TRENDING.ordinal();
    }

    public int m() {
        return R$layout.pugc_short_tv_item_trending;
    }

    public void y(BaseViewHolder baseViewHolder, OperateItem operateItem) {
        Intrinsics.h(baseViewHolder, "holder");
        Intrinsics.h(operateItem, "data");
    }
}

