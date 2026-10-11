/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment;

import com.transsion.moviedetailapi.bean.DubsInfo;
import com.transsnet.downloader.fragment.DownloadReDetectorGroupMainFragment;
import kotlin.jvm.functions.Function1;

public final class c2
implements Function1 {
    public final /* synthetic */ DownloadReDetectorGroupMainFragment a;

    public /* synthetic */ c2(DownloadReDetectorGroupMainFragment downloadReDetectorGroupMainFragment) {
        this.a = downloadReDetectorGroupMainFragment;
    }

    public final Object invoke(Object object) {
        DownloadReDetectorGroupMainFragment downloadReDetectorGroupMainFragment = this.a;
        object = (DubsInfo)object;
        return DownloadReDetectorGroupMainFragment.L0(downloadReDetectorGroupMainFragment, (DubsInfo)object);
    }
}

