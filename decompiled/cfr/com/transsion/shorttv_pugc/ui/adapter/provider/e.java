/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.ui.adapter.provider;

import com.transsion.shorttv_pugc.bean.OperateItem;
import com.transsion.shorttv_pugc.ui.adapter.provider.f;

public final class e
implements Runnable {
    public final /* synthetic */ f a;
    public final /* synthetic */ OperateItem b;

    public /* synthetic */ e(f f9, OperateItem operateItem) {
        this.a = f9;
        this.b = operateItem;
    }

    public final void run() {
        f f9 = this.a;
        OperateItem operateItem = this.b;
        f.y(f9, operateItem);
    }
}

