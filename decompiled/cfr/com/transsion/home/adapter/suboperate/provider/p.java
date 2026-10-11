/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.suboperate.provider;

import android.view.View;
import com.transsion.home.adapter.suboperate.provider.q;
import com.transsion.home.bean.OperateItem;

public final class p
implements View.OnClickListener {
    public final /* synthetic */ OperateItem a;
    public final /* synthetic */ q b;

    public /* synthetic */ p(OperateItem operateItem, q q8) {
        this.a = operateItem;
        this.b = q8;
    }

    public final void onClick(View view) {
        OperateItem operateItem = this.a;
        q q8 = this.b;
        q.z(operateItem, q8, view);
    }
}

