/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.suboperate.provider;

import com.transsion.home.adapter.suboperate.provider.c;
import com.transsion.home.bean.OperateItem;

public final class b
implements Runnable {
    public final /* synthetic */ c a;
    public final /* synthetic */ OperateItem b;

    public /* synthetic */ b(c c9, OperateItem operateItem) {
        this.a = c9;
        this.b = operateItem;
    }

    public final void run() {
        c c9 = this.a;
        OperateItem operateItem = this.b;
        c.y(c9, operateItem);
    }
}

