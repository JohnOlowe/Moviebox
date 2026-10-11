/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.impl;

import com.transsion.transfer.impl.TransferStatusActivity;
import com.transsion.transfer.impl.TransferStatusActivity$g;

public final class t0
implements Runnable {
    public final /* synthetic */ TransferStatusActivity a;
    public final /* synthetic */ String b;

    public /* synthetic */ t0(TransferStatusActivity transferStatusActivity, String string2) {
        this.a = transferStatusActivity;
        this.b = string2;
    }

    public final void run() {
        TransferStatusActivity transferStatusActivity = this.a;
        String string2 = this.b;
        TransferStatusActivity$g.c(transferStatusActivity, string2);
    }
}

