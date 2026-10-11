/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.viewmodel;

import androidx.lifecycle.b0;
import androidx.lifecycle.u0;
import com.transsnet.downloader.viewmodel.MediaBaseViewModel;
import com.transsnet.downloader.viewmodel.TransferReceivedViewModel$getTransferReceivedList$1;
import kotlinx.coroutines.i;
import kotlinx.coroutines.i0;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.y0;

public final class TransferReceivedViewModel
extends MediaBaseViewModel {
    private final b0 d;

    public TransferReceivedViewModel() {
        b0 b02;
        this.d = b02 = new b0();
    }

    public static /* synthetic */ void i(TransferReceivedViewModel transferReceivedViewModel, boolean bl, int n8, Object object) {
        if ((n8 &= 1) != 0) {
            bl = false;
        }
        transferReceivedViewModel.h(bl);
    }

    public final void h(boolean bl) {
        n0 n02 = u0.a(this);
        i0 i02 = y0.b();
        TransferReceivedViewModel$getTransferReceivedList$1 transferReceivedViewModel$getTransferReceivedList$1 = new TransferReceivedViewModel$getTransferReceivedList$1(bl, this, null);
        i.d(n02, i02, null, transferReceivedViewModel$getTransferReceivedList$1, 2, null);
    }

    public final b0 j() {
        return this.d;
    }
}

