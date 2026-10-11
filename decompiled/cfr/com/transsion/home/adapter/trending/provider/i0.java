/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.trending.provider;

import android.view.View;
import com.transsion.home.adapter.trending.provider.l0;
import com.transsion.home.bean.OperateItem;

public final class i0
implements View.OnClickListener {
    public final /* synthetic */ l0 a;
    public final /* synthetic */ OperateItem b;

    public /* synthetic */ i0(l0 l02, OperateItem operateItem) {
        this.a = l02;
        this.b = operateItem;
    }

    public final void onClick(View view) {
        l0 l02 = this.a;
        OperateItem operateItem = this.b;
        l0.z(l02, operateItem, view);
    }
}

