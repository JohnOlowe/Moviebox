/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.viewmodel;

import androidx.lifecycle.b0;
import androidx.lifecycle.u0;
import com.transsnet.downloader.viewmodel.LocalFileViewModel$getOutsideLocalVideoList$1;
import com.transsnet.downloader.viewmodel.MediaBaseViewModel;
import kotlinx.coroutines.i;
import kotlinx.coroutines.i0;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.y0;

public final class LocalFileViewModel
extends MediaBaseViewModel {
    private final b0 d;

    public LocalFileViewModel() {
        b0 b02;
        this.d = b02 = new b0();
    }

    public static final /* synthetic */ b0 h(LocalFileViewModel localFileViewModel) {
        return localFileViewModel.d;
    }

    public static /* synthetic */ void k(LocalFileViewModel localFileViewModel, boolean bl, int n8, Object object) {
        if ((n8 &= 1) != 0) {
            bl = false;
        }
        localFileViewModel.j(bl);
    }

    public final b0 i() {
        return this.d;
    }

    public final void j(boolean bl) {
        n0 n02 = u0.a(this);
        i0 i02 = y0.b();
        LocalFileViewModel$getOutsideLocalVideoList$1 localFileViewModel$getOutsideLocalVideoList$1 = new LocalFileViewModel$getOutsideLocalVideoList$1(this, bl, null);
        i.d(n02, i02, null, localFileViewModel$getOutsideLocalVideoList$1, 2, null);
    }
}

