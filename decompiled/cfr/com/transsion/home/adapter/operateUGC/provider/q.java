/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.operateUGC.provider;

import android.view.View;
import com.transsion.home.adapter.operateUGC.provider.s;
import com.transsion.home.bean.OperateItem;

public final class q
implements View.OnClickListener {
    public final /* synthetic */ OperateItem a;
    public final /* synthetic */ s b;

    public /* synthetic */ q(OperateItem operateItem, s s8) {
        this.a = operateItem;
        this.b = s8;
    }

    public final void onClick(View view) {
        OperateItem operateItem = this.a;
        s s8 = this.b;
        s.y(operateItem, s8, view);
    }
}

