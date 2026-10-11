/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment;

import com.transsnet.downloader.bean.DownloadUrlBean;
import com.transsnet.downloader.fragment.DownloadBottomAnalyzeFragment;
import kotlin.jvm.functions.Function1;

public final class r
implements Function1 {
    public final /* synthetic */ DownloadBottomAnalyzeFragment a;

    public /* synthetic */ r(DownloadBottomAnalyzeFragment downloadBottomAnalyzeFragment) {
        this.a = downloadBottomAnalyzeFragment;
    }

    public final Object invoke(Object object) {
        DownloadBottomAnalyzeFragment downloadBottomAnalyzeFragment = this.a;
        object = (DownloadUrlBean)object;
        return DownloadBottomAnalyzeFragment.p0(downloadBottomAnalyzeFragment, (DownloadUrlBean)object);
    }
}

