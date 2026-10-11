/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment;

import com.transsion.moviedetailapi.bean.DubsInfo;
import com.transsnet.downloader.fragment.DownloadReDetectorGroupMainFragment;
import kotlin.jvm.functions.Function2;

public final class d2
implements Function2 {
    public final /* synthetic */ DownloadReDetectorGroupMainFragment a;

    public /* synthetic */ d2(DownloadReDetectorGroupMainFragment downloadReDetectorGroupMainFragment) {
        this.a = downloadReDetectorGroupMainFragment;
    }

    public final Object invoke(Object object, Object object2) {
        DownloadReDetectorGroupMainFragment downloadReDetectorGroupMainFragment = this.a;
        int n8 = (Integer)object;
        object2 = (DubsInfo)object2;
        return DownloadReDetectorGroupMainFragment.N0(downloadReDetectorGroupMainFragment, n8, (DubsInfo)object2);
    }
}

