/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.order;

import com.transsion.shorttv.order.PurchaseDialog;
import kotlin.jvm.functions.Function2;

public final class m
implements Function2 {
    public final /* synthetic */ PurchaseDialog a;

    public /* synthetic */ m(PurchaseDialog purchaseDialog) {
        this.a = purchaseDialog;
    }

    public final Object invoke(Object object, Object object2) {
        PurchaseDialog purchaseDialog = this.a;
        int n8 = (Integer)object;
        object2 = (String)object2;
        return PurchaseDialog.t0(purchaseDialog, n8, (String)object2);
    }
}

