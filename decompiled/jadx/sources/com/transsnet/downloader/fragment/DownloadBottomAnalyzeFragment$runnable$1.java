package com.transsnet.downloader.fragment;

import android.widget.ProgressBar;
import androidx.appcompat.widget.AppCompatTextView;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import py.y;

@Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016¨\u0006\u0004"}, d2 = {"com/transsnet/downloader/fragment/DownloadBottomAnalyzeFragment$runnable$1", "Ljava/lang/Runnable;", "run", "", "Downloader_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class DownloadBottomAnalyzeFragment$runnable$1 implements Runnable {
    final /* synthetic */ DownloadBottomAnalyzeFragment this$0;

    DownloadBottomAnalyzeFragment$runnable$1(DownloadBottomAnalyzeFragment downloadBottomAnalyzeFragment) {
        this.this$0 = downloadBottomAnalyzeFragment;
    }

    public void run() {
        AppCompatTextView appCompatTextView;
        AppCompatTextView appCompatTextView2;
        ProgressBar progressBar;
        DownloadBottomAnalyzeFragment downloadBottomAnalyzeFragment = this.this$0;
        downloadBottomAnalyzeFragment.f70867o = downloadBottomAnalyzeFragment.f70867o + 1;
        y D0 = this.this$0.f70855c;
        if (!(D0 == null || (progressBar = D0.f76697c) == null)) {
            progressBar.setProgress(this.this$0.f70867o);
        }
        if (this.this$0.f70867o >= 100) {
            y D02 = this.this$0.f70855c;
            if (!(D02 == null || (appCompatTextView2 = D02.f76699e) == null)) {
                appCompatTextView2.removeCallbacks(this);
            }
            if (!this.this$0.f70862j) {
                DownloadBottomAnalyzeFragment.R0(this.this$0, (Function0) null, 1, (Object) null);
                return;
            }
            return;
        }
        y D03 = this.this$0.f70855c;
        if (D03 != null && (appCompatTextView = D03.f76699e) != null) {
            appCompatTextView.postDelayed(this, 20);
        }
    }
}
