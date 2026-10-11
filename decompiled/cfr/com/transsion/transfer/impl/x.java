/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.impl;

import com.transsion.transfer.impl.TransferSentFragment;
import kotlin.Triple;
import kotlin.jvm.functions.Function1;

public final class x
implements Function1 {
    public final /* synthetic */ TransferSentFragment a;

    public /* synthetic */ x(TransferSentFragment transferSentFragment) {
        this.a = transferSentFragment;
    }

    public final Object invoke(Object object) {
        TransferSentFragment transferSentFragment = this.a;
        object = (Triple)object;
        return TransferSentFragment.b0(transferSentFragment, (Triple)object);
    }
}

