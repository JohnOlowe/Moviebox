/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.ui.adapter.provider;

import com.transsion.shorttv.bean.OperateItem;
import com.transsion.shorttv.ui.adapter.provider.i;

public final class h
implements Runnable {
    public final /* synthetic */ i a;
    public final /* synthetic */ OperateItem b;

    public /* synthetic */ h(i i8, OperateItem operateItem) {
        this.a = i8;
        this.b = operateItem;
    }

    public final void run() {
        i i8 = this.a;
        OperateItem operateItem = this.b;
        i.y(i8, operateItem);
    }
}

