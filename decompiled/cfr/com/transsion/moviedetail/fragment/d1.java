/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetail.fragment;

import com.transsion.moviedetail.fragment.ResourceDetectorFragment;
import com.transsnet.downloader.bean.DownloadListBean;
import kotlin.jvm.functions.Function1;

public final class d1
implements Function1 {
    public final /* synthetic */ ResourceDetectorFragment a;

    public /* synthetic */ d1(ResourceDetectorFragment resourceDetectorFragment) {
        this.a = resourceDetectorFragment;
    }

    public final Object invoke(Object object) {
        ResourceDetectorFragment resourceDetectorFragment = this.a;
        object = (DownloadListBean)object;
        return ResourceDetectorFragment.A0(resourceDetectorFragment, (DownloadListBean)object);
    }
}

