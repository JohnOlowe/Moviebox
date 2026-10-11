/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.impl.client;

import bv.a;
import com.transsion.transfer.androidasync.http.b0;
import com.transsion.transfer.impl.client.TransferClient;

public final class j
implements a {
    public final /* synthetic */ TransferClient a;
    public final /* synthetic */ b0 b;

    public /* synthetic */ j(TransferClient transferClient, b0 b02) {
        this.a = transferClient;
        this.b = b02;
    }

    public final void g(Exception exception) {
        TransferClient transferClient = this.a;
        b0 b02 = this.b;
        TransferClient.q(transferClient, b02, exception);
    }
}

