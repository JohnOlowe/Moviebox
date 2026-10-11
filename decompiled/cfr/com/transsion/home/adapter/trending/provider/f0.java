/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.trending.provider;

import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.transsion.home.adapter.trending.provider.h0;
import com.transsion.home.bean.OperateItem;
import java.util.List;
import p6.d;

public final class f0
implements d {
    public final /* synthetic */ List a;
    public final /* synthetic */ h0 b;
    public final /* synthetic */ OperateItem c;

    public /* synthetic */ f0(List list2, h0 h02, OperateItem operateItem) {
        this.a = list2;
        this.b = h02;
        this.c = operateItem;
    }

    public final void a(BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        List list2 = this.a;
        h0 h02 = this.b;
        OperateItem operateItem = this.c;
        h0.A(list2, h02, operateItem, baseQuickAdapter, view, n8);
    }
}

