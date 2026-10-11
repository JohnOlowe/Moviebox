/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.impl;

import com.transsion.transfer.impl.TransferSentFragment;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;

public final class w
implements Function1 {
    public final /* synthetic */ TransferSentFragment a;

    public /* synthetic */ w(TransferSentFragment transferSentFragment) {
        this.a = transferSentFragment;
    }

    public final Object invoke(Object object) {
        TransferSentFragment transferSentFragment = this.a;
        object = (Pair)object;
        return TransferSentFragment.f0(transferSentFragment, (Pair)object);
    }
}

