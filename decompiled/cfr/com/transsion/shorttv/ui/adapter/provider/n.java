/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.ui.adapter.provider;

import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.transsion.shorttv.bean.OperateItem;
import com.transsion.shorttv.ui.adapter.provider.p;
import p6.d;

public final class n
implements d {
    public final /* synthetic */ OperateItem a;
    public final /* synthetic */ p b;

    public /* synthetic */ n(OperateItem operateItem, p p8) {
        this.a = operateItem;
        this.b = p8;
    }

    public final void a(BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        OperateItem operateItem = this.a;
        p p8 = this.b;
        p.z(operateItem, p8, baseQuickAdapter, view, n8);
    }
}

