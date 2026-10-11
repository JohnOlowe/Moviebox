/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.ugc.dialog;

import com.transsnet.downloader.ugc.dialog.UGCDownloadDialog;

public final class k
implements Runnable {
    public final /* synthetic */ UGCDownloadDialog a;
    public final /* synthetic */ int b;

    public /* synthetic */ k(UGCDownloadDialog uGCDownloadDialog, int n8) {
        this.a = uGCDownloadDialog;
        this.b = n8;
    }

    public final void run() {
        UGCDownloadDialog uGCDownloadDialog = this.a;
        int n8 = this.b;
        UGCDownloadDialog.C0(uGCDownloadDialog, n8);
    }
}

