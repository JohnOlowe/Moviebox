/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment;

import com.transsnet.downloader.fragment.DownloadListBaseFragment;
import com.transsnet.flow.event.sync.event.DownloadRefreshEvent;
import kotlin.jvm.functions.Function1;

public final class d0
implements Function1 {
    public final /* synthetic */ DownloadListBaseFragment a;

    public /* synthetic */ d0(DownloadListBaseFragment downloadListBaseFragment) {
        this.a = downloadListBaseFragment;
    }

    public final Object invoke(Object object) {
        DownloadListBaseFragment downloadListBaseFragment = this.a;
        object = (DownloadRefreshEvent)object;
        return DownloadListBaseFragment.n0(downloadListBaseFragment, (DownloadRefreshEvent)object);
    }
}

