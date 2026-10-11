/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.impl;

import com.transsion.transfer.impl.TransferStatusActivity;
import kotlin.jvm.functions.Function2;

public final class i0
implements Function2 {
    public final /* synthetic */ TransferStatusActivity a;

    public /* synthetic */ i0(TransferStatusActivity transferStatusActivity) {
        this.a = transferStatusActivity;
    }

    public final Object invoke(Object object, Object object2) {
        TransferStatusActivity transferStatusActivity = this.a;
        boolean bl = (Boolean)object;
        object2 = (String)object2;
        return TransferStatusActivity.v0(transferStatusActivity, bl, (String)object2);
    }
}

