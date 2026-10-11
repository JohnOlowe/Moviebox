/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.suboperate.provider;

import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.transsion.home.adapter.suboperate.provider.k0;
import com.transsion.home.bean.OperateItem;
import java.util.List;
import p6.d;

public final class j0
implements d {
    public final /* synthetic */ List a;
    public final /* synthetic */ k0 b;
    public final /* synthetic */ OperateItem c;

    public /* synthetic */ j0(List list2, k0 k02, OperateItem operateItem) {
        this.a = list2;
        this.b = k02;
        this.c = operateItem;
    }

    public final void a(BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        List list2 = this.a;
        k0 k02 = this.b;
        OperateItem operateItem = this.c;
        k0.y(list2, k02, operateItem, baseQuickAdapter, view, n8);
    }
}

