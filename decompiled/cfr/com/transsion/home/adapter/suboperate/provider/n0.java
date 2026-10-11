/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.suboperate.provider;

import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.transsion.home.adapter.suboperate.provider.SubRankingProvider;
import com.transsion.home.bean.OperateItem;
import p6.d;

public final class n0
implements d {
    public final /* synthetic */ OperateItem a;
    public final /* synthetic */ SubRankingProvider b;

    public /* synthetic */ n0(OperateItem operateItem, SubRankingProvider subRankingProvider) {
        this.a = operateItem;
        this.b = subRankingProvider;
    }

    public final void a(BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        OperateItem operateItem = this.a;
        SubRankingProvider subRankingProvider = this.b;
        SubRankingProvider.y(operateItem, subRankingProvider, baseQuickAdapter, view, n8);
    }
}

