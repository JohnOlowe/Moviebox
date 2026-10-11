/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.ui.adapter.provider;

import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.shorttv.R$id;
import com.transsion.shorttv.R$layout;
import com.transsion.shorttv_pugc.bean.OperateItem;
import com.transsion.shorttv_pugc.bean.ShortTvItemType;
import kotlin.jvm.internal.Intrinsics;

public final class s
extends BaseItemProvider {
    public int l() {
        return ShortTvItemType.TRENDING_TITLE.ordinal();
    }

    public int m() {
        return R$layout.short_tv_item_trending_title;
    }

    public void y(BaseViewHolder baseViewHolder, OperateItem object) {
        Intrinsics.h(baseViewHolder, "holder");
        Intrinsics.h(object, "data");
        baseViewHolder.itemView.setTag("TrendingTitle");
        int n8 = R$id.sub_operation_title_text;
        object = ((OperateItem)object).getTitle();
        baseViewHolder.setText(n8, (CharSequence)object);
    }
}

