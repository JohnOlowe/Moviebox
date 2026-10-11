package com.transsnet.downloader.viewmodel;

import androidx.lifecycle.b0;
import androidx.lifecycle.u0;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;

/* compiled from: source */
public final class LocalFileViewModel extends MediaBaseViewModel {
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public final b0 f72037d = new b0();

    public static /* synthetic */ void k(LocalFileViewModel localFileViewModel, boolean z10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z10 = false;
        }
        localFileViewModel.j(z10);
    }

    public final b0 i() {
        return this.f72037d;
    }

    public final void j(boolean z10) {
        t1 unused = k.d(u0.a(this), y0.b(), (CoroutineStart) null, new LocalFileViewModel$getOutsideLocalVideoList$1(this, z10, (Continuation<? super LocalFileViewModel$getOutsideLocalVideoList$1>) null), 2, (Object) null);
    }
}
