/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.order;

import com.transsion.shorttv.order.PurchaseDialog;
import com.transsion.shorttv.order.bean.CenterCreateTradingOrderRespEntity;
import kotlin.jvm.functions.Function0;

public final class n
implements Function0 {
    public final /* synthetic */ PurchaseDialog a;
    public final /* synthetic */ CenterCreateTradingOrderRespEntity b;

    public /* synthetic */ n(PurchaseDialog purchaseDialog, CenterCreateTradingOrderRespEntity centerCreateTradingOrderRespEntity) {
        this.a = purchaseDialog;
        this.b = centerCreateTradingOrderRespEntity;
    }

    public final Object invoke() {
        PurchaseDialog purchaseDialog = this.a;
        CenterCreateTradingOrderRespEntity centerCreateTradingOrderRespEntity = this.b;
        return PurchaseDialog.u0(purchaseDialog, centerCreateTradingOrderRespEntity);
    }
}

