/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.impl;

import com.transsion.transfer.impl.TransferReceivedFragment;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;

public final class o
implements Function1 {
    public final /* synthetic */ TransferReceivedFragment a;

    public /* synthetic */ o(TransferReceivedFragment transferReceivedFragment) {
        this.a = transferReceivedFragment;
    }

    public final Object invoke(Object object) {
        TransferReceivedFragment transferReceivedFragment = this.a;
        object = (Pair)object;
        return TransferReceivedFragment.f0(transferReceivedFragment, (Pair)object);
    }
}

