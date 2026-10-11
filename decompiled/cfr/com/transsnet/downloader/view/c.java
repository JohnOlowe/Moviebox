/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.view;

import android.view.View;
import com.transsnet.downloader.view.DownloadingTipsDialogFragment;

public final class c
implements View.OnClickListener {
    public final /* synthetic */ DownloadingTipsDialogFragment a;

    public /* synthetic */ c(DownloadingTipsDialogFragment downloadingTipsDialogFragment) {
        this.a = downloadingTipsDialogFragment;
    }

    public final void onClick(View view) {
        DownloadingTipsDialogFragment.t0(this.a, view);
    }
}

