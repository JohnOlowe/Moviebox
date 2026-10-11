/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment;

import android.view.View;
import com.tn.lib.view.DefaultView;
import com.transsnet.downloader.fragment.DownloadReDetectorShortTVFragment;

public final class i4
implements View.OnClickListener {
    public final /* synthetic */ DownloadReDetectorShortTVFragment a;
    public final /* synthetic */ DefaultView b;

    public /* synthetic */ i4(DownloadReDetectorShortTVFragment downloadReDetectorShortTVFragment, DefaultView defaultView) {
        this.a = downloadReDetectorShortTVFragment;
        this.b = defaultView;
    }

    public final void onClick(View view) {
        DownloadReDetectorShortTVFragment downloadReDetectorShortTVFragment = this.a;
        DefaultView defaultView = this.b;
        DownloadReDetectorShortTVFragment.S0(downloadReDetectorShortTVFragment, defaultView, view);
    }
}

