/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.impl.client;

import com.transsion.transfer.impl.client.TransferClient;
import com.transsion.transfer.impl.client.TransferClient$g;
import kotlin.jvm.functions.Function2;

public final class m
implements Function2 {
    public final /* synthetic */ TransferClient a;

    public /* synthetic */ m(TransferClient transferClient) {
        this.a = transferClient;
    }

    public final Object invoke(Object object, Object object2) {
        TransferClient transferClient = this.a;
        boolean bl = (Boolean)object;
        object2 = (String)object2;
        return TransferClient$g.b(transferClient, bl, (String)object2);
    }
}

