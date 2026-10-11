/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment;

import com.transsnet.downloader.fragment.DownloadReDetectorGroupFragment;
import com.transsnet.downloader.fragment.DownloadReDetectorGroupMainFragment;
import kotlin.jvm.functions.Function1;

public final class j2
implements Function1 {
    public final /* synthetic */ DownloadReDetectorGroupFragment a;
    public final /* synthetic */ DownloadReDetectorGroupMainFragment b;

    public /* synthetic */ j2(DownloadReDetectorGroupFragment downloadReDetectorGroupFragment, DownloadReDetectorGroupMainFragment downloadReDetectorGroupMainFragment) {
        this.a = downloadReDetectorGroupFragment;
        this.b = downloadReDetectorGroupMainFragment;
    }

    public final Object invoke(Object object) {
        DownloadReDetectorGroupFragment downloadReDetectorGroupFragment = this.a;
        DownloadReDetectorGroupMainFragment downloadReDetectorGroupMainFragment = this.b;
        object = (String)object;
        return DownloadReDetectorGroupMainFragment.b1(downloadReDetectorGroupFragment, downloadReDetectorGroupMainFragment, (String)object);
    }
}

