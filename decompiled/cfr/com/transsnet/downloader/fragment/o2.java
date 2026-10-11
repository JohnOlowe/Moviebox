/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment;

import com.transsnet.downloader.bean.DownloadListBean;
import com.transsnet.downloader.fragment.DownloadReDetectorGroupMainFragment;
import kotlin.jvm.functions.Function1;

public final class o2
implements Function1 {
    public final /* synthetic */ DownloadReDetectorGroupMainFragment a;

    public /* synthetic */ o2(DownloadReDetectorGroupMainFragment downloadReDetectorGroupMainFragment) {
        this.a = downloadReDetectorGroupMainFragment;
    }

    public final Object invoke(Object object) {
        DownloadReDetectorGroupMainFragment downloadReDetectorGroupMainFragment = this.a;
        object = (DownloadListBean)object;
        return DownloadReDetectorGroupMainFragment.Z0(downloadReDetectorGroupMainFragment, (DownloadListBean)object);
    }
}

