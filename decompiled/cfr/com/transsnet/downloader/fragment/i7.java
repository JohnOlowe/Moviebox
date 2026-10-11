/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment;

import com.transsnet.downloader.fragment.TransferInnerMainFragment;

public final class i7
implements Runnable {
    public final /* synthetic */ TransferInnerMainFragment a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;

    public /* synthetic */ i7(TransferInnerMainFragment transferInnerMainFragment, int n8, int n9) {
        this.a = transferInnerMainFragment;
        this.b = n8;
        this.c = n9;
    }

    public final void run() {
        TransferInnerMainFragment transferInnerMainFragment = this.a;
        int n8 = this.b;
        int n9 = this.c;
        TransferInnerMainFragment.L0(transferInnerMainFragment, n8, n9);
    }
}

