/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.order;

import com.transsion.shorttv.order.PurchaseDialog;
import com.transsion.shorttv.order.bean.HttpErrorBodyBean;
import kotlin.jvm.functions.Function1;

public final class i
implements Function1 {
    public final /* synthetic */ PurchaseDialog a;

    public /* synthetic */ i(PurchaseDialog purchaseDialog) {
        this.a = purchaseDialog;
    }

    public final Object invoke(Object object) {
        PurchaseDialog purchaseDialog = this.a;
        object = (HttpErrorBodyBean)object;
        return PurchaseDialog.s0(purchaseDialog, (HttpErrorBodyBean)object);
    }
}

