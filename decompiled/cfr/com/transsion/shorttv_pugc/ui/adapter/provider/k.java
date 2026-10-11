/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.ui.adapter.provider;

import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.transsion.shorttv_pugc.bean.OperateItem;
import com.transsion.shorttv_pugc.ui.adapter.provider.m;
import p6.d;

public final class k
implements d {
    public final /* synthetic */ OperateItem a;
    public final /* synthetic */ m b;

    public /* synthetic */ k(OperateItem operateItem, m m8) {
        this.a = operateItem;
        this.b = m8;
    }

    public final void a(BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        OperateItem operateItem = this.a;
        m m8 = this.b;
        m.z(operateItem, m8, baseQuickAdapter, view, n8);
    }
}

