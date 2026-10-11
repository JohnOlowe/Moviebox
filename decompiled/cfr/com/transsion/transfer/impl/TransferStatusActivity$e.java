/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.impl;

import androidx.activity.u;
import com.transsion.baseui.activity.BaseCommonActivity;
import com.transsion.transfer.impl.ClientViewModel;
import com.transsion.transfer.impl.TransferStatusActivity;
import com.transsion.transfer.impl.k;

public final class TransferStatusActivity$e
extends u {
    final /* synthetic */ TransferStatusActivity a;

    TransferStatusActivity$e(TransferStatusActivity transferStatusActivity) {
        this.a = transferStatusActivity;
        super(true);
    }

    public void handleOnBackPressed() {
        Object object = this.a;
        boolean bl = TransferStatusActivity.G0((TransferStatusActivity)object);
        if (bl) {
            object = this.a;
            TransferStatusActivity.F0((TransferStatusActivity)object);
        } else {
            object = TransferStatusActivity.C0(this.a);
            bl = ((k)object).j();
            if (!bl && !(bl = ((ClientViewModel)(object = TransferStatusActivity.z0(this.a))).x())) {
                TransferStatusActivity.H0(this.a);
                object = this.a;
                ((BaseCommonActivity)object).finish();
            } else {
                object = this.a;
                TransferStatusActivity.M0((TransferStatusActivity)object);
            }
        }
    }
}

