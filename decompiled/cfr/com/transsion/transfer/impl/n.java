/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.impl;

import com.transsion.transfer.impl.TransferReceivedFragment;
import java.util.List;
import kotlin.jvm.functions.Function1;

public final class n
implements Function1 {
    public final /* synthetic */ TransferReceivedFragment a;

    public /* synthetic */ n(TransferReceivedFragment transferReceivedFragment) {
        this.a = transferReceivedFragment;
    }

    public final Object invoke(Object object) {
        TransferReceivedFragment transferReceivedFragment = this.a;
        object = (List)object;
        return TransferReceivedFragment.b0(transferReceivedFragment, (List)object);
    }
}

