/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.trending.provider;

import android.view.View;
import com.transsion.home.adapter.trending.provider.p;
import com.transsion.home.bean.OperateItem;

public final class m
implements View.OnClickListener {
    public final /* synthetic */ p a;
    public final /* synthetic */ OperateItem b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ m(p p8, OperateItem operateItem, boolean bl) {
        this.a = p8;
        this.b = operateItem;
        this.c = bl;
    }

    public final void onClick(View view) {
        p p8 = this.a;
        OperateItem operateItem = this.b;
        boolean bl = this.c;
        p.A(p8, operateItem, bl, view);
    }
}

