/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.dialog;

import android.view.View;
import com.transsnet.downloader.dialog.DownloadConfirmDialog;

public final class e
implements View.OnClickListener {
    public final /* synthetic */ DownloadConfirmDialog a;

    public /* synthetic */ e(DownloadConfirmDialog downloadConfirmDialog) {
        this.a = downloadConfirmDialog;
    }

    public final void onClick(View view) {
        DownloadConfirmDialog.o0(this.a, view);
    }
}

