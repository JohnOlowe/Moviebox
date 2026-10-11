/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.impl.client;

import com.transsion.transfer.impl.client.TransferClient;
import kotlin.jvm.functions.Function0;

public final class g
implements Function0 {
    public final /* synthetic */ TransferClient a;
    public final /* synthetic */ Function0 b;

    public /* synthetic */ g(TransferClient transferClient, Function0 function0) {
        this.a = transferClient;
        this.b = function0;
    }

    public final Object invoke() {
        TransferClient transferClient = this.a;
        Function0 function0 = this.b;
        return TransferClient.o(transferClient, function0);
    }
}

