/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.tv.adapter;

import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.home.R$id;
import com.transsion.home.R$layout;
import com.transsion.home.bean.OperateItem;
import com.transsion.moviedetailapi.bean.PostItemType;
import kotlin.jvm.internal.Intrinsics;

public final class i
extends BaseItemProvider {
    public int l() {
        return PostItemType.TV_CHANNEL_HEADER.ordinal();
    }

    public int m() {
        return R$layout.item_tv_channel_header;
    }

    public void y(BaseViewHolder baseViewHolder, OperateItem object) {
        Intrinsics.h(baseViewHolder, "helper");
        Intrinsics.h(object, "item");
        int n8 = R$id.tvChannelListTitle;
        object = ((OperateItem)object).getTitle();
        baseViewHolder.setText(n8, (CharSequence)object);
    }
}

