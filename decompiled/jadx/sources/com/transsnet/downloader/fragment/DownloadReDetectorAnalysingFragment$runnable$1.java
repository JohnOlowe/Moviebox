package com.transsnet.downloader.fragment;

import android.widget.ProgressBar;
import androidx.appcompat.widget.AppCompatTextView;
import com.transsnet.downloader.bean.DownloadUrlBean;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import py.y;

@Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016¨\u0006\u0004"}, d2 = {"com/transsnet/downloader/fragment/DownloadReDetectorAnalysingFragment$runnable$1", "Ljava/lang/Runnable;", "run", "", "Downloader_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class DownloadReDetectorAnalysingFragment$runnable$1 implements Runnable {
    final /* synthetic */ DownloadReDetectorAnalysingFragment this$0;

    DownloadReDetectorAnalysingFragment$runnable$1(DownloadReDetectorAnalysingFragment downloadReDetectorAnalysingFragment) {
        this.this$0 = downloadReDetectorAnalysingFragment;
    }

    public void run() {
        AppCompatTextView appCompatTextView;
        AppCompatTextView appCompatTextView2;
        ProgressBar progressBar;
        DownloadReDetectorAnalysingFragment downloadReDetectorAnalysingFragment = this.this$0;
        downloadReDetectorAnalysingFragment.f70949w = downloadReDetectorAnalysingFragment.f70949w + 1;
        y yVar = (y) this.this$0.getMViewBinding();
        if (!(yVar == null || (progressBar = yVar.f76697c) == null)) {
            progressBar.setProgress(this.this$0.f70949w);
        }
        if (this.this$0.f70949w >= 100) {
            y yVar2 = (y) this.this$0.getMViewBinding();
            if (!(yVar2 == null || (appCompatTextView2 = yVar2.f76699e) == null)) {
                appCompatTextView2.removeCallbacks(this);
            }
            if (!this.this$0.f70944r) {
                DownloadReDetectorAnalysingFragment.d1(this.this$0, (DownloadUrlBean) null, (Function0) null, 2, (Object) null);
                return;
            }
            return;
        }
        y yVar3 = (y) this.this$0.getMViewBinding();
        if (yVar3 != null && (appCompatTextView = yVar3.f76699e) != null) {
            appCompatTextView.postDelayed(this, 20);
        }
    }
}
