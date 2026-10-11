/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.order;

import com.transsion.shorttv.order.PurchaseDialog;
import com.transsion.shorttv.order.bean.GetPaynicornOrderStatusRespEntity;
import kotlin.jvm.functions.Function1;

public final class k
implements Function1 {
    public final /* synthetic */ PurchaseDialog a;

    public /* synthetic */ k(PurchaseDialog purchaseDialog) {
        this.a = purchaseDialog;
    }

    public final Object invoke(Object object) {
        PurchaseDialog purchaseDialog = this.a;
        object = (GetPaynicornOrderStatusRespEntity)object;
        return PurchaseDialog.v0(purchaseDialog, (GetPaynicornOrderStatusRespEntity)object);
    }
}

