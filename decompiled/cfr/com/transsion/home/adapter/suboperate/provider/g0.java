/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.suboperate.provider;

import android.view.View;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.home.adapter.suboperate.provider.SubMyCourseProvider;
import com.transsion.home.bean.OperateItem;

public final class g0
implements View.OnClickListener {
    public final /* synthetic */ SubMyCourseProvider a;
    public final /* synthetic */ BaseViewHolder b;
    public final /* synthetic */ OperateItem c;

    public /* synthetic */ g0(SubMyCourseProvider subMyCourseProvider, BaseViewHolder baseViewHolder, OperateItem operateItem) {
        this.a = subMyCourseProvider;
        this.b = baseViewHolder;
        this.c = operateItem;
    }

    public final void onClick(View view) {
        SubMyCourseProvider subMyCourseProvider = this.a;
        BaseViewHolder baseViewHolder = this.b;
        OperateItem operateItem = this.c;
        SubMyCourseProvider.B(subMyCourseProvider, baseViewHolder, operateItem, view);
    }
}

