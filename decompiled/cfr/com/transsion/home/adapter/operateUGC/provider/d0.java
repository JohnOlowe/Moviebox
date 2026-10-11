/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.operateUGC.provider;

import android.view.View;
import com.transsion.home.adapter.operateUGC.provider.f0;
import com.transsion.home.bean.OperateItem;

public final class d0
implements View.OnClickListener {
    public final /* synthetic */ f0 a;
    public final /* synthetic */ OperateItem b;

    public /* synthetic */ d0(f0 f02, OperateItem operateItem) {
        this.a = f02;
        this.b = operateItem;
    }

    public final void onClick(View view) {
        f0 f02 = this.a;
        OperateItem operateItem = this.b;
        f0.y(f02, operateItem, view);
    }
}

