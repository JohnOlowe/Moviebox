/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment;

import com.transsnet.downloader.fragment.DownloadReDetectorSingleResFragment;
import java.util.List;
import kotlin.jvm.functions.Function1;

public final class u4
implements Function1 {
    public final /* synthetic */ DownloadReDetectorSingleResFragment a;

    public /* synthetic */ u4(DownloadReDetectorSingleResFragment downloadReDetectorSingleResFragment) {
        this.a = downloadReDetectorSingleResFragment;
    }

    public final Object invoke(Object object) {
        DownloadReDetectorSingleResFragment downloadReDetectorSingleResFragment = this.a;
        object = (List)object;
        return DownloadReDetectorSingleResFragment.W0(downloadReDetectorSingleResFragment, (List)object);
    }
}

