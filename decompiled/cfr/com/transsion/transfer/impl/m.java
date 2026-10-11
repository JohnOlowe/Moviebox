/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.impl;

import com.transsion.transfer.impl.TransferReceivedFragment;
import kotlin.jvm.functions.Function2;

public final class m
implements Function2 {
    public final /* synthetic */ TransferReceivedFragment a;

    public /* synthetic */ m(TransferReceivedFragment transferReceivedFragment) {
        this.a = transferReceivedFragment;
    }

    public final Object invoke(Object object, Object object2) {
        TransferReceivedFragment transferReceivedFragment = this.a;
        boolean bl = (Boolean)object;
        object2 = (String)object2;
        return TransferReceivedFragment.g0(transferReceivedFragment, bl, (String)object2);
    }
}

