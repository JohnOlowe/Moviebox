/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.impl.client;

import com.transsion.transfer.impl.client.TransferClient;
import java.util.List;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

public final class TransferClient$b
implements Function2 {
    final /* synthetic */ TransferClient a;

    TransferClient$b(TransferClient transferClient) {
        this.a = transferClient;
    }

    public void a(List list2, boolean bl) {
        Intrinsics.h(list2, "list");
        TransferClient.K(this.a, list2);
    }
}

