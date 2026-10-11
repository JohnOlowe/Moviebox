/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment;

import com.transsnet.downloader.bean.DownloadUrlBean;
import com.transsnet.downloader.fragment.DownloadReDetectorAnalysingFragment;
import kotlin.jvm.functions.Function0;

public final class q1
implements Function0 {
    public final /* synthetic */ DownloadUrlBean a;
    public final /* synthetic */ DownloadReDetectorAnalysingFragment b;

    public /* synthetic */ q1(DownloadUrlBean downloadUrlBean, DownloadReDetectorAnalysingFragment downloadReDetectorAnalysingFragment) {
        this.a = downloadUrlBean;
        this.b = downloadReDetectorAnalysingFragment;
    }

    public final Object invoke() {
        DownloadUrlBean downloadUrlBean = this.a;
        DownloadReDetectorAnalysingFragment downloadReDetectorAnalysingFragment = this.b;
        return DownloadReDetectorAnalysingFragment.U0(downloadUrlBean, downloadReDetectorAnalysingFragment);
    }
}

