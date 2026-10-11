/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment;

import com.transsnet.downloader.bean.DownloadListBean;
import com.transsnet.downloader.fragment.DownloadMultiListFragment;
import kotlin.jvm.functions.Function1;

public final class l0
implements Function1 {
    public final /* synthetic */ DownloadMultiListFragment a;

    public /* synthetic */ l0(DownloadMultiListFragment downloadMultiListFragment) {
        this.a = downloadMultiListFragment;
    }

    public final Object invoke(Object object) {
        DownloadMultiListFragment downloadMultiListFragment = this.a;
        object = (DownloadListBean)object;
        return DownloadMultiListFragment.J0(downloadMultiListFragment, (DownloadListBean)object);
    }
}

