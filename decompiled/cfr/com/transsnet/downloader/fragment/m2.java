/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment;

import com.transsion.moviedetailapi.bean.DubsInfoData;
import com.transsnet.downloader.fragment.DownloadReDetectorGroupMainFragment;
import kotlin.jvm.functions.Function1;

public final class m2
implements Function1 {
    public final /* synthetic */ DownloadReDetectorGroupMainFragment a;

    public /* synthetic */ m2(DownloadReDetectorGroupMainFragment downloadReDetectorGroupMainFragment) {
        this.a = downloadReDetectorGroupMainFragment;
    }

    public final Object invoke(Object object) {
        DownloadReDetectorGroupMainFragment downloadReDetectorGroupMainFragment = this.a;
        object = (DubsInfoData)object;
        return DownloadReDetectorGroupMainFragment.H0(downloadReDetectorGroupMainFragment, (DubsInfoData)object);
    }
}

