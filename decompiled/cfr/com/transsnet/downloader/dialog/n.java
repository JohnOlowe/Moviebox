/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.dialog;

import android.view.View;
import com.transsnet.downloader.dialog.DownloadPermissionDialog;

public final class n
implements View.OnClickListener {
    public final /* synthetic */ DownloadPermissionDialog a;

    public /* synthetic */ n(DownloadPermissionDialog downloadPermissionDialog) {
        this.a = downloadPermissionDialog;
    }

    public final void onClick(View view) {
        DownloadPermissionDialog.n0(this.a, view);
    }
}

