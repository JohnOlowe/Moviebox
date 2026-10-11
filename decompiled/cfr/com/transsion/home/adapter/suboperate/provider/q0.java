/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.suboperate.provider;

import android.view.View;
import com.transsion.home.adapter.suboperate.provider.r0;
import com.transsion.home.bean.OperateItem;

public final class q0
implements View.OnClickListener {
    public final /* synthetic */ OperateItem a;

    public /* synthetic */ q0(OperateItem operateItem) {
        this.a = operateItem;
    }

    public final void onClick(View view) {
        r0.y(this.a, view);
    }
}

