/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment;

import android.view.View;
import android.widget.ProgressBar;
import com.transsnet.downloader.fragment.DownloadBottomAnalyzeFragment;
import py.y;

public final class DownloadBottomAnalyzeFragment$runnable$1
implements Runnable {
    final /* synthetic */ DownloadBottomAnalyzeFragment this$0;

    DownloadBottomAnalyzeFragment$runnable$1(DownloadBottomAnalyzeFragment downloadBottomAnalyzeFragment) {
        this.this$0 = downloadBottomAnalyzeFragment;
    }

    public void run() {
        int n8;
        DownloadBottomAnalyzeFragment downloadBottomAnalyzeFragment;
        Object object = this.this$0;
        int n9 = DownloadBottomAnalyzeFragment.y0((DownloadBottomAnalyzeFragment)object);
        int n10 = 1;
        DownloadBottomAnalyzeFragment.H0((DownloadBottomAnalyzeFragment)object, n9 += n10);
        object = DownloadBottomAnalyzeFragment.D0(this.this$0);
        if (object != null && (object = ((y)object).c) != null) {
            downloadBottomAnalyzeFragment = this.this$0;
            n9 = DownloadBottomAnalyzeFragment.y0(downloadBottomAnalyzeFragment);
            ((ProgressBar)object).setProgress(n9);
        }
        if ((n8 = DownloadBottomAnalyzeFragment.y0((DownloadBottomAnalyzeFragment)(object = this.this$0))) >= (n9 = 100)) {
            object = DownloadBottomAnalyzeFragment.D0(this.this$0);
            if (object != null && (object = ((y)object).e) != null) {
                ((View)object).removeCallbacks(this);
            }
            if ((n8 = (int)(DownloadBottomAnalyzeFragment.E0((DownloadBottomAnalyzeFragment)(object = this.this$0)) ? 1 : 0)) == 0) {
                object = this.this$0;
                n9 = 0;
                downloadBottomAnalyzeFragment = null;
                DownloadBottomAnalyzeFragment.R0((DownloadBottomAnalyzeFragment)object, null, n10, null);
            }
        } else {
            object = DownloadBottomAnalyzeFragment.D0(this.this$0);
            if (object != null && (object = ((y)object).e) != null) {
                long l8 = 20;
                ((View)object).postDelayed(this, l8);
            }
        }
    }
}

