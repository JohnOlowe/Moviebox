/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.view;

import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.transsion.home.bean.OperateItem;
import com.transsion.home.view.OpRankingView;
import java.util.List;
import p6.d;

public final class e
implements d {
    public final /* synthetic */ List a;
    public final /* synthetic */ OpRankingView b;
    public final /* synthetic */ OperateItem c;

    public /* synthetic */ e(List list2, OpRankingView opRankingView, OperateItem operateItem) {
        this.a = list2;
        this.b = opRankingView;
        this.c = operateItem;
    }

    public final void a(BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        List list2 = this.a;
        OpRankingView opRankingView = this.b;
        OperateItem operateItem = this.c;
        OpRankingView.d(list2, opRankingView, operateItem, baseQuickAdapter, view, n8);
    }
}

