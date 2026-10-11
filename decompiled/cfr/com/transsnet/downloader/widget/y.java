/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.widget;

import android.view.View;
import com.transsnet.downloader.widget.DownloadTransferLaterTipsView;

public final class y
implements View.OnClickListener {
    public final /* synthetic */ DownloadTransferLaterTipsView a;

    public /* synthetic */ y(DownloadTransferLaterTipsView downloadTransferLaterTipsView) {
        this.a = downloadTransferLaterTipsView;
    }

    public final void onClick(View view) {
        DownloadTransferLaterTipsView.b(this.a, view);
    }
}

