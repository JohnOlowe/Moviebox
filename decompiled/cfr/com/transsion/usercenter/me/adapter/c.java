/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.me.adapter;

import android.view.View;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.usercenter.me.adapter.HistoryMineItemProvider;
import com.transsion.usercenter.profile.bean.MeItemInfo;
import kotlin.jvm.functions.Function1;

public final class c
implements Function1 {
    public final /* synthetic */ BaseViewHolder a;
    public final /* synthetic */ HistoryMineItemProvider b;
    public final /* synthetic */ MeItemInfo c;

    public /* synthetic */ c(BaseViewHolder baseViewHolder, HistoryMineItemProvider historyMineItemProvider, MeItemInfo meItemInfo) {
        this.a = baseViewHolder;
        this.b = historyMineItemProvider;
        this.c = meItemInfo;
    }

    public final Object invoke(Object object) {
        BaseViewHolder baseViewHolder = this.a;
        HistoryMineItemProvider historyMineItemProvider = this.b;
        MeItemInfo meItemInfo = this.c;
        object = (View)object;
        return HistoryMineItemProvider.y(baseViewHolder, historyMineItemProvider, meItemInfo, (View)object);
    }
}

