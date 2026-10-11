/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment;

import com.transsion.baselib.db.download.DownloadBean;
import com.transsnet.downloader.fragment.DownloadReDetectorSingleResBaseFragment;
import kotlin.jvm.functions.Function1;

public final class r4
implements Function1 {
    public final /* synthetic */ DownloadReDetectorSingleResBaseFragment a;

    public /* synthetic */ r4(DownloadReDetectorSingleResBaseFragment downloadReDetectorSingleResBaseFragment) {
        this.a = downloadReDetectorSingleResBaseFragment;
    }

    public final Object invoke(Object object) {
        DownloadReDetectorSingleResBaseFragment downloadReDetectorSingleResBaseFragment = this.a;
        object = (DownloadBean)object;
        return DownloadReDetectorSingleResBaseFragment.H0(downloadReDetectorSingleResBaseFragment, (DownloadBean)object);
    }
}

