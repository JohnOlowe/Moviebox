/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment;

import com.transsnet.downloader.bean.DownloadUrlBean;
import com.transsnet.downloader.fragment.DownloadReDetectorAnalysingFragment;
import kotlin.jvm.functions.Function1;

public final class o1
implements Function1 {
    public final /* synthetic */ DownloadReDetectorAnalysingFragment a;

    public /* synthetic */ o1(DownloadReDetectorAnalysingFragment downloadReDetectorAnalysingFragment) {
        this.a = downloadReDetectorAnalysingFragment;
    }

    public final Object invoke(Object object) {
        DownloadReDetectorAnalysingFragment downloadReDetectorAnalysingFragment = this.a;
        object = (DownloadUrlBean)object;
        return DownloadReDetectorAnalysingFragment.V0(downloadReDetectorAnalysingFragment, (DownloadUrlBean)object);
    }
}

