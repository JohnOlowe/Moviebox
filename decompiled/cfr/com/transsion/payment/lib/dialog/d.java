/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.payment.lib.dialog;

import com.transsion.payment.lib.dialog.PaynicornDuringThePaymentDialog;
import kotlin.jvm.functions.Function2;

public final class d
implements Function2 {
    public final /* synthetic */ PaynicornDuringThePaymentDialog a;

    public /* synthetic */ d(PaynicornDuringThePaymentDialog paynicornDuringThePaymentDialog) {
        this.a = paynicornDuringThePaymentDialog;
    }

    public final Object invoke(Object object, Object object2) {
        PaynicornDuringThePaymentDialog paynicornDuringThePaymentDialog = this.a;
        int n8 = (Integer)object;
        object2 = (String)object2;
        return PaynicornDuringThePaymentDialog.s0(paynicornDuringThePaymentDialog, n8, (String)object2);
    }
}

