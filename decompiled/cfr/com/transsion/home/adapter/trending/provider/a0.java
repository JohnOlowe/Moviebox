/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.trending.provider;

import android.view.View;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.home.adapter.trending.provider.b0;
import com.transsion.home.bean.OperateItem;

public final class a0
implements View.OnClickListener {
    public final /* synthetic */ BaseViewHolder a;
    public final /* synthetic */ OperateItem b;

    public /* synthetic */ a0(BaseViewHolder baseViewHolder, OperateItem operateItem) {
        this.a = baseViewHolder;
        this.b = operateItem;
    }

    public final void onClick(View view) {
        BaseViewHolder baseViewHolder = this.a;
        OperateItem operateItem = this.b;
        b0.A(baseViewHolder, operateItem, view);
    }
}

