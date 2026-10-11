/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.order;

import com.transsion.shorttv.order.PurchaseDialog;
import com.transsion.shorttv.order.bean.CenterCreateTradingOrderRespEntity;
import kotlin.jvm.functions.Function1;

public final class j
implements Function1 {
    public final /* synthetic */ PurchaseDialog a;

    public /* synthetic */ j(PurchaseDialog purchaseDialog) {
        this.a = purchaseDialog;
    }

    public final Object invoke(Object object) {
        PurchaseDialog purchaseDialog = this.a;
        object = (CenterCreateTradingOrderRespEntity)object;
        return PurchaseDialog.r0(purchaseDialog, (CenterCreateTradingOrderRespEntity)object);
    }
}

