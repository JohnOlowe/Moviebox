/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment;

import android.view.View;
import com.tn.lib.view.DefaultView;
import com.transsnet.downloader.fragment.DownloadReDetectorGroupFragment;

public final class a2
implements View.OnClickListener {
    public final /* synthetic */ DownloadReDetectorGroupFragment a;
    public final /* synthetic */ DefaultView b;

    public /* synthetic */ a2(DownloadReDetectorGroupFragment downloadReDetectorGroupFragment, DefaultView defaultView) {
        this.a = downloadReDetectorGroupFragment;
        this.b = defaultView;
    }

    public final void onClick(View view) {
        DownloadReDetectorGroupFragment downloadReDetectorGroupFragment = this.a;
        DefaultView defaultView = this.b;
        DownloadReDetectorGroupFragment.H0(downloadReDetectorGroupFragment, defaultView, view);
    }
}

