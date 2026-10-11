/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment;

import com.transsnet.downloader.fragment.TransferInnerMainFragment;
import com.transsnet.downloader.fragment.TransferInnerMainFragment$onStatusChange$1;

public final class j7
implements Runnable {
    public final /* synthetic */ TransferInnerMainFragment a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;

    public /* synthetic */ j7(TransferInnerMainFragment transferInnerMainFragment, int n8, int n9) {
        this.a = transferInnerMainFragment;
        this.b = n8;
        this.c = n9;
    }

    public final void run() {
        TransferInnerMainFragment transferInnerMainFragment = this.a;
        int n8 = this.b;
        int n9 = this.c;
        TransferInnerMainFragment$onStatusChange$1.a(transferInnerMainFragment, n8, n9);
    }
}

