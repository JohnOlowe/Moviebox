/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.impl;

import com.transsion.transfer.impl.TransferReceivedFragment;
import com.transsion.transfer.impl.entity.FileData;
import kotlin.jvm.functions.Function1;

public final class s
implements Function1 {
    public final /* synthetic */ TransferReceivedFragment a;

    public /* synthetic */ s(TransferReceivedFragment transferReceivedFragment) {
        this.a = transferReceivedFragment;
    }

    public final Object invoke(Object object) {
        TransferReceivedFragment transferReceivedFragment = this.a;
        object = (FileData)object;
        return TransferReceivedFragment.c0(transferReceivedFragment, (FileData)object);
    }
}

