/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment;

import com.transsnet.downloader.bean.DownloadListBean;
import com.transsnet.downloader.fragment.DownloadReDetectorGroupFragment;
import kotlin.jvm.functions.Function1;

public final class y1
implements Function1 {
    public final /* synthetic */ DownloadReDetectorGroupFragment a;

    public /* synthetic */ y1(DownloadReDetectorGroupFragment downloadReDetectorGroupFragment) {
        this.a = downloadReDetectorGroupFragment;
    }

    public final Object invoke(Object object) {
        DownloadReDetectorGroupFragment downloadReDetectorGroupFragment = this.a;
        object = (DownloadListBean)object;
        return DownloadReDetectorGroupFragment.J0(downloadReDetectorGroupFragment, (DownloadListBean)object);
    }
}

