/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.widget;

import android.view.View;
import com.transsnet.downloader.widget.DownloadPathEntranceView;

public final class q
implements View.OnClickListener {
    public final /* synthetic */ DownloadPathEntranceView a;

    public /* synthetic */ q(DownloadPathEntranceView downloadPathEntranceView) {
        this.a = downloadPathEntranceView;
    }

    public final void onClick(View view) {
        DownloadPathEntranceView.i(this.a, view);
    }
}

