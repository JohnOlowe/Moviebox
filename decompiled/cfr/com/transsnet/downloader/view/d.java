/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.view;

import android.view.View;
import com.transsnet.downloader.view.DownloadingTipsDialogFragment;

public final class d
implements View.OnClickListener {
    public final /* synthetic */ DownloadingTipsDialogFragment a;

    public /* synthetic */ d(DownloadingTipsDialogFragment downloadingTipsDialogFragment) {
        this.a = downloadingTipsDialogFragment;
    }

    public final void onClick(View view) {
        DownloadingTipsDialogFragment.q0(this.a, view);
    }
}

