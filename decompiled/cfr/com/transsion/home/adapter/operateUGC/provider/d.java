/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.operateUGC.provider;

import android.view.View;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.home.adapter.operateUGC.provider.FeedsBigUGCProvider;
import com.transsion.home.bean.OperateItem;

public final class d
implements View.OnClickListener {
    public final /* synthetic */ OperateItem a;
    public final /* synthetic */ FeedsBigUGCProvider b;
    public final /* synthetic */ BaseViewHolder c;

    public /* synthetic */ d(OperateItem operateItem, FeedsBigUGCProvider feedsBigUGCProvider, BaseViewHolder baseViewHolder) {
        this.a = operateItem;
        this.b = feedsBigUGCProvider;
        this.c = baseViewHolder;
    }

    public final void onClick(View view) {
        OperateItem operateItem = this.a;
        FeedsBigUGCProvider feedsBigUGCProvider = this.b;
        BaseViewHolder baseViewHolder = this.c;
        FeedsBigUGCProvider.E(operateItem, feedsBigUGCProvider, baseViewHolder, view);
    }
}

