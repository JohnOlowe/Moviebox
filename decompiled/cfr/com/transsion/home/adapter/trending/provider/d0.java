/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.trending.provider;

import android.view.View;
import com.transsion.home.adapter.trending.provider.h0;
import com.transsion.home.bean.OperateItem;

public final class d0
implements View.OnClickListener {
    public final /* synthetic */ h0 a;
    public final /* synthetic */ OperateItem b;

    public /* synthetic */ d0(h0 h02, OperateItem operateItem) {
        this.a = h02;
        this.b = operateItem;
    }

    public final void onClick(View view) {
        h0 h02 = this.a;
        OperateItem operateItem = this.b;
        h0.C(h02, operateItem, view);
    }
}

