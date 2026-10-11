/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.widget;

import android.view.View;
import com.transsnet.downloader.widget.DownloadInfoExtendView;

public final class g
implements View.OnClickListener {
    public final /* synthetic */ DownloadInfoExtendView a;

    public /* synthetic */ g(DownloadInfoExtendView downloadInfoExtendView) {
        this.a = downloadInfoExtendView;
    }

    public final void onClick(View view) {
        DownloadInfoExtendView.j(this.a, view);
    }
}

