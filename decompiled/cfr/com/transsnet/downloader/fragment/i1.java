/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment;

import com.transsnet.downloader.fragment.DownloadPanelFragment;
import com.transsnet.flow.event.sync.event.DownloadRefreshEvent;
import kotlin.jvm.functions.Function1;

public final class i1
implements Function1 {
    public final /* synthetic */ DownloadPanelFragment a;

    public /* synthetic */ i1(DownloadPanelFragment downloadPanelFragment) {
        this.a = downloadPanelFragment;
    }

    public final Object invoke(Object object) {
        DownloadPanelFragment downloadPanelFragment = this.a;
        object = (DownloadRefreshEvent)object;
        return DownloadPanelFragment.i0(downloadPanelFragment, (DownloadRefreshEvent)object);
    }
}

