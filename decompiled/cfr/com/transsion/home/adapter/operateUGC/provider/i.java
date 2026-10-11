/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.operateUGC.provider;

import android.view.View;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.home.adapter.operateUGC.provider.j$a;
import com.transsion.home.bean.FilterItem;

public final class i
implements View.OnClickListener {
    public final /* synthetic */ FilterItem a;
    public final /* synthetic */ j$a b;
    public final /* synthetic */ BaseViewHolder c;

    public /* synthetic */ i(FilterItem filterItem, j$a a9, BaseViewHolder baseViewHolder) {
        this.a = filterItem;
        this.b = a9;
        this.c = baseViewHolder;
    }

    public final void onClick(View view) {
        FilterItem filterItem = this.a;
        j$a j$a = this.b;
        BaseViewHolder baseViewHolder = this.c;
        j$a.B1(filterItem, j$a, baseViewHolder, view);
    }
}

