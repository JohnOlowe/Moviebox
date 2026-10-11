/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.suboperate.provider;

import com.transsion.home.adapter.suboperate.provider.b0;
import com.transsion.home.bean.OperateItem;
import kotlin.jvm.functions.Function0;

public final class y
implements Function0 {
    public final /* synthetic */ OperateItem a;
    public final /* synthetic */ b0 b;

    public /* synthetic */ y(OperateItem operateItem, b0 b02) {
        this.a = operateItem;
        this.b = b02;
    }

    public final Object invoke() {
        OperateItem operateItem = this.a;
        b0 b02 = this.b;
        return b0.z(operateItem, b02);
    }
}

