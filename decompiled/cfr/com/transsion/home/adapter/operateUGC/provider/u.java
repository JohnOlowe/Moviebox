/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.operateUGC.provider;

import android.view.View;
import com.transsion.home.adapter.operateUGC.provider.w;
import com.transsion.home.bean.OperateItem;

public final class u
implements View.OnClickListener {
    public final /* synthetic */ OperateItem a;
    public final /* synthetic */ w b;

    public /* synthetic */ u(OperateItem operateItem, w w8) {
        this.a = operateItem;
        this.b = w8;
    }

    public final void onClick(View view) {
        OperateItem operateItem = this.a;
        w w8 = this.b;
        w.z(operateItem, w8, view);
    }
}

