/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.tv.adapter;

import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.transsion.home.bean.OperateItem;
import com.transsion.home.tv.adapter.n;
import p6.d;

public final class m
implements d {
    public final /* synthetic */ OperateItem a;
    public final /* synthetic */ n b;

    public /* synthetic */ m(OperateItem operateItem, n n8) {
        this.a = operateItem;
        this.b = n8;
    }

    public final void a(BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        OperateItem operateItem = this.a;
        n n9 = this.b;
        n.y(operateItem, n9, baseQuickAdapter, view, n8);
    }
}

