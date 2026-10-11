/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment;

import com.transsnet.downloader.bean.DownloadListBean;
import com.transsnet.downloader.fragment.DownloadReDetectorShortTVFragment;
import kotlin.jvm.functions.Function1;

public final class y3
implements Function1 {
    public final /* synthetic */ DownloadReDetectorShortTVFragment a;

    public /* synthetic */ y3(DownloadReDetectorShortTVFragment downloadReDetectorShortTVFragment) {
        this.a = downloadReDetectorShortTVFragment;
    }

    public final Object invoke(Object object) {
        DownloadReDetectorShortTVFragment downloadReDetectorShortTVFragment = this.a;
        object = (DownloadListBean)object;
        return DownloadReDetectorShortTVFragment.Q0(downloadReDetectorShortTVFragment, (DownloadListBean)object);
    }
}

