package com.transsnet.downloader.viewmodel;

import androidx.lifecycle.b0;
import androidx.lifecycle.u0;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;

/* compiled from: source */
public final class TransferReceivedViewModel extends MediaBaseViewModel {

    /* renamed from: d  reason: collision with root package name */
    private final b0 f72041d = new b0();

    public static /* synthetic */ void i(TransferReceivedViewModel transferReceivedViewModel, boolean z10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z10 = false;
        }
        transferReceivedViewModel.h(z10);
    }

    public final void h(boolean z10) {
        t1 unused = k.d(u0.a(this), y0.b(), (CoroutineStart) null, new TransferReceivedViewModel$getTransferReceivedList$1(z10, this, (Continuation<? super TransferReceivedViewModel$getTransferReceivedList$1>) null), 2, (Object) null);
    }

    public final b0 j() {
        return this.f72041d;
    }
}
