/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment;

import com.transsion.moviedetailapi.bean.ResourcesSeasonList;
import com.transsnet.downloader.fragment.DownloadReDetectorGroupMainFragment;
import kotlin.jvm.functions.Function1;

public final class b2
implements Function1 {
    public final /* synthetic */ DownloadReDetectorGroupMainFragment a;
    public final /* synthetic */ int b;

    public /* synthetic */ b2(DownloadReDetectorGroupMainFragment downloadReDetectorGroupMainFragment, int n8) {
        this.a = downloadReDetectorGroupMainFragment;
        this.b = n8;
    }

    public final Object invoke(Object object) {
        DownloadReDetectorGroupMainFragment downloadReDetectorGroupMainFragment = this.a;
        int n8 = this.b;
        object = (ResourcesSeasonList)object;
        return DownloadReDetectorGroupMainFragment.M0(downloadReDetectorGroupMainFragment, n8, (ResourcesSeasonList)object);
    }
}

