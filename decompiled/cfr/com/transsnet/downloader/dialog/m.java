/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.dialog;

import android.view.View;
import com.transsnet.downloader.dialog.DownloadPermissionDialog;

public final class m
implements View.OnClickListener {
    public final /* synthetic */ DownloadPermissionDialog a;

    public /* synthetic */ m(DownloadPermissionDialog downloadPermissionDialog) {
        this.a = downloadPermissionDialog;
    }

    public final void onClick(View view) {
        DownloadPermissionDialog.o0(this.a, view);
    }
}

