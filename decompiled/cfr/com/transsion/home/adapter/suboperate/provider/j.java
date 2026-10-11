/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.suboperate.provider;

import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.transsion.home.adapter.suboperate.provider.k;
import com.transsion.home.bean.OperateItem;
import p6.d;

public final class j
implements d {
    public final /* synthetic */ OperateItem a;
    public final /* synthetic */ k b;

    public /* synthetic */ j(OperateItem operateItem, k k8) {
        this.a = operateItem;
        this.b = k8;
    }

    public final void a(BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        OperateItem operateItem = this.a;
        k k8 = this.b;
        k.y(operateItem, k8, baseQuickAdapter, view, n8);
    }
}

