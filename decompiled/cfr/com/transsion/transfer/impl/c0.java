/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.impl;

import com.transsion.transfer.impl.TransferStatusActivity;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;

public final class c0
implements Function1 {
    public final /* synthetic */ TransferStatusActivity a;

    public /* synthetic */ c0(TransferStatusActivity transferStatusActivity) {
        this.a = transferStatusActivity;
    }

    public final Object invoke(Object object) {
        TransferStatusActivity transferStatusActivity = this.a;
        object = (Pair)object;
        return TransferStatusActivity.u0(transferStatusActivity, (Pair)object);
    }
}

