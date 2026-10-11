/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.operateUGC.provider;

import android.view.View;
import com.transsion.home.adapter.operateUGC.provider.p;
import com.transsion.home.bean.OperateItem;

public final class o
implements View.OnClickListener {
    public final /* synthetic */ p a;
    public final /* synthetic */ OperateItem b;

    public /* synthetic */ o(p p8, OperateItem operateItem) {
        this.a = p8;
        this.b = operateItem;
    }

    public final void onClick(View view) {
        p p8 = this.a;
        OperateItem operateItem = this.b;
        p.z(p8, operateItem, view);
    }
}

