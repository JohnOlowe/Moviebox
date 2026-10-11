/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.operateUGC.provider;

import android.view.View;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.home.adapter.operateUGC.provider.FeedsGridUGCProvider;
import com.transsion.home.bean.OperateItem;

public final class g
implements View.OnClickListener {
    public final /* synthetic */ OperateItem a;
    public final /* synthetic */ FeedsGridUGCProvider b;
    public final /* synthetic */ BaseViewHolder c;

    public /* synthetic */ g(OperateItem operateItem, FeedsGridUGCProvider feedsGridUGCProvider, BaseViewHolder baseViewHolder) {
        this.a = operateItem;
        this.b = feedsGridUGCProvider;
        this.c = baseViewHolder;
    }

    public final void onClick(View view) {
        OperateItem operateItem = this.a;
        FeedsGridUGCProvider feedsGridUGCProvider = this.b;
        BaseViewHolder baseViewHolder = this.c;
        FeedsGridUGCProvider.E(operateItem, feedsGridUGCProvider, baseViewHolder, view);
    }
}

