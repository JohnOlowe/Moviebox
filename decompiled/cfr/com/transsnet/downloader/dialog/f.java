/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.dialog;

import android.view.View;
import com.transsnet.downloader.dialog.DownloadConfirmDialog;

public final class f
implements View.OnClickListener {
    public final /* synthetic */ DownloadConfirmDialog a;

    public /* synthetic */ f(DownloadConfirmDialog downloadConfirmDialog) {
        this.a = downloadConfirmDialog;
    }

    public final void onClick(View view) {
        DownloadConfirmDialog.n0(this.a, view);
    }
}

