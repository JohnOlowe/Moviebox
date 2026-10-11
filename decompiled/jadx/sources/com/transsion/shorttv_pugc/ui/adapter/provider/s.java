package com.transsion.shorttv_pugc.ui.adapter.provider;

import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.shorttv.R$id;
import com.transsion.shorttv.R$layout;
import com.transsion.shorttv_pugc.bean.OperateItem;
import com.transsion.shorttv_pugc.bean.ShortTvItemType;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class s extends BaseItemProvider {
    public int l() {
        return ShortTvItemType.TRENDING_TITLE.ordinal();
    }

    public int m() {
        return R$layout.short_tv_item_trending_title;
    }

    /* renamed from: y */
    public void b(BaseViewHolder baseViewHolder, OperateItem operateItem) {
        Intrinsics.h(baseViewHolder, "holder");
        Intrinsics.h(operateItem, "data");
        baseViewHolder.itemView.setTag("TrendingTitle");
        baseViewHolder.setText(R$id.sub_operation_title_text, (CharSequence) operateItem.getTitle());
    }
}
