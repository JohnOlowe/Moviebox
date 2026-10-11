/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment;

import android.view.View;
import android.widget.ProgressBar;
import com.transsnet.downloader.fragment.DownloadReDetectorAnalysingFragment;
import py.y;

public final class DownloadReDetectorAnalysingFragment$runnable$1
implements Runnable {
    final /* synthetic */ DownloadReDetectorAnalysingFragment this$0;

    DownloadReDetectorAnalysingFragment$runnable$1(DownloadReDetectorAnalysingFragment downloadReDetectorAnalysingFragment) {
        this.this$0 = downloadReDetectorAnalysingFragment;
    }

    public void run() {
        int n8;
        Object object = this.this$0;
        int n9 = DownloadReDetectorAnalysingFragment.W0((DownloadReDetectorAnalysingFragment)object) + 1;
        DownloadReDetectorAnalysingFragment.Y0((DownloadReDetectorAnalysingFragment)object, n9);
        object = (y)this.this$0.getMViewBinding();
        if (object != null && (object = ((y)object).c) != null) {
            DownloadReDetectorAnalysingFragment downloadReDetectorAnalysingFragment = this.this$0;
            n9 = DownloadReDetectorAnalysingFragment.W0(downloadReDetectorAnalysingFragment);
            ((ProgressBar)object).setProgress(n9);
        }
        if ((n8 = DownloadReDetectorAnalysingFragment.W0((DownloadReDetectorAnalysingFragment)(object = this.this$0))) >= (n9 = 100)) {
            object = (y)this.this$0.getMViewBinding();
            if (object != null && (object = ((y)object).e) != null) {
                ((View)object).removeCallbacks(this);
            }
            if ((n8 = (int)(DownloadReDetectorAnalysingFragment.X0((DownloadReDetectorAnalysingFragment)(object = this.this$0)) ? 1 : 0)) == 0) {
                object = this.this$0;
                n9 = 2;
                DownloadReDetectorAnalysingFragment.d1((DownloadReDetectorAnalysingFragment)object, null, null, n9, null);
            }
        } else {
            object = (y)this.this$0.getMViewBinding();
            if (object != null && (object = ((y)object).e) != null) {
                long l8 = 20;
                ((View)object).postDelayed(this, l8);
            }
        }
    }
}

