/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment;

import com.transsnet.downloader.bean.DownloadListBean;
import com.transsnet.downloader.fragment.DownloadReDetectorMultiFragment;
import kotlin.jvm.functions.Function1;

public final class g3
implements Function1 {
    public final /* synthetic */ DownloadReDetectorMultiFragment a;

    public /* synthetic */ g3(DownloadReDetectorMultiFragment downloadReDetectorMultiFragment) {
        this.a = downloadReDetectorMultiFragment;
    }

    public final Object invoke(Object object) {
        DownloadReDetectorMultiFragment downloadReDetectorMultiFragment = this.a;
        object = (DownloadListBean)object;
        return DownloadReDetectorMultiFragment.J0(downloadReDetectorMultiFragment, (DownloadListBean)object);
    }
}

