/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.widget;

import android.view.View;
import com.transsnet.downloader.widget.DownloadPanelForYouFootView;

public final class l
implements View.OnClickListener {
    public final /* synthetic */ DownloadPanelForYouFootView a;

    public /* synthetic */ l(DownloadPanelForYouFootView downloadPanelForYouFootView) {
        this.a = downloadPanelForYouFootView;
    }

    public final void onClick(View view) {
        DownloadPanelForYouFootView.k(this.a, view);
    }
}

