/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.dialog;

import android.view.View;
import com.transsnet.downloader.dialog.DownloadAudioTrackSelectDialog;

public final class c
implements View.OnClickListener {
    public final /* synthetic */ DownloadAudioTrackSelectDialog a;

    public /* synthetic */ c(DownloadAudioTrackSelectDialog downloadAudioTrackSelectDialog) {
        this.a = downloadAudioTrackSelectDialog;
    }

    public final void onClick(View view) {
        DownloadAudioTrackSelectDialog.H0(this.a, view);
    }
}

