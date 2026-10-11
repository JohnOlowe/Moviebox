package com.transsion.home.tv.adapter;

import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.home.R$id;
import com.transsion.home.R$layout;
import com.transsion.home.bean.OperateItem;
import com.transsion.moviedetailapi.bean.PostItemType;
import com.transsion.web.api.WebConstants;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class i extends BaseItemProvider {
    public int l() {
        return PostItemType.TV_CHANNEL_HEADER.ordinal();
    }

    public int m() {
        return R$layout.item_tv_channel_header;
    }

    /* renamed from: y */
    public void b(BaseViewHolder baseViewHolder, OperateItem operateItem) {
        Intrinsics.h(baseViewHolder, "helper");
        Intrinsics.h(operateItem, WebConstants.FIELD_ITEM);
        baseViewHolder.setText(R$id.tvChannelListTitle, (CharSequence) operateItem.getTitle());
    }
}
