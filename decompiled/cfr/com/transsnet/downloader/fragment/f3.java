/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment;

import com.transsion.moviedetailapi.bean.ResourcesSeasonList;
import com.transsnet.downloader.fragment.DownloadReDetectorMultiFragment;
import kotlin.jvm.functions.Function1;

public final class f3
implements Function1 {
    public final /* synthetic */ DownloadReDetectorMultiFragment a;
    public final /* synthetic */ int b;

    public /* synthetic */ f3(DownloadReDetectorMultiFragment downloadReDetectorMultiFragment, int n8) {
        this.a = downloadReDetectorMultiFragment;
        this.b = n8;
    }

    public final Object invoke(Object object) {
        DownloadReDetectorMultiFragment downloadReDetectorMultiFragment = this.a;
        int n8 = this.b;
        object = (ResourcesSeasonList)object;
        return DownloadReDetectorMultiFragment.I0(downloadReDetectorMultiFragment, n8, (ResourcesSeasonList)object);
    }
}

