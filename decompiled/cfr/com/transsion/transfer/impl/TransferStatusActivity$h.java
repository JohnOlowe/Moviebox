/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.impl;

import com.transsion.transfer.impl.TransferSentFragment;
import com.transsion.transfer.impl.TransferStatusActivity;
import com.transsion.transfer.impl.k;
import hv.b;

public final class TransferStatusActivity$h
implements b {
    final /* synthetic */ TransferStatusActivity a;

    TransferStatusActivity$h(TransferStatusActivity transferStatusActivity) {
        this.a = transferStatusActivity;
    }

    public void a() {
        TransferStatusActivity.F0(this.a);
        TransferSentFragment transferSentFragment = TransferStatusActivity.B0(this.a);
        if (transferSentFragment != null) {
            transferSentFragment.p0();
        }
    }

    public void b() {
        TransferStatusActivity.F0(this.a);
        Object object = TransferStatusActivity.C0(this.a);
        boolean bl = true;
        ((k)object).z(bl ? 1 : 0);
        ((gv.b)this.a.getMViewBinding()).m.setCurrentItem(bl ? 1 : 0, bl);
        object = TransferStatusActivity.B0(this.a);
        if (object != null) {
            ((TransferSentFragment)object).p0();
        }
    }

    public void c() {
        TransferStatusActivity.M0(this.a);
    }
}

