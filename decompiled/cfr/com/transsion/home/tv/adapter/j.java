/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.tv.adapter;

import android.view.View;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.home.tv.adapter.k;
import com.transsion.home.tv.bean.TvChannelItem;

public final class j
implements View.OnClickListener {
    public final /* synthetic */ k a;
    public final /* synthetic */ TvChannelItem b;
    public final /* synthetic */ BaseViewHolder c;

    public /* synthetic */ j(k k8, TvChannelItem tvChannelItem, BaseViewHolder baseViewHolder) {
        this.a = k8;
        this.b = tvChannelItem;
        this.c = baseViewHolder;
    }

    public final void onClick(View view) {
        k k8 = this.a;
        TvChannelItem tvChannelItem = this.b;
        BaseViewHolder baseViewHolder = this.c;
        k.y(k8, tvChannelItem, baseViewHolder, view);
    }
}

