/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.widget;

import android.view.View;
import com.transsnet.downloader.widget.DownloadResolutionTabView;

public final class t
implements View.OnClickListener {
    public final /* synthetic */ DownloadResolutionTabView a;

    public /* synthetic */ t(DownloadResolutionTabView downloadResolutionTabView) {
        this.a = downloadResolutionTabView;
    }

    public final void onClick(View view) {
        DownloadResolutionTabView.i(this.a, view);
    }
}

