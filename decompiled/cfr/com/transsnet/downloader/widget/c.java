/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.widget;

import android.view.View;
import com.transsnet.downloader.widget.DownloadDialogTransferGuideView;

public final class c
implements View.OnClickListener {
    public final /* synthetic */ DownloadDialogTransferGuideView a;

    public /* synthetic */ c(DownloadDialogTransferGuideView downloadDialogTransferGuideView) {
        this.a = downloadDialogTransferGuideView;
    }

    public final void onClick(View view) {
        DownloadDialogTransferGuideView.b(this.a, view);
    }
}

