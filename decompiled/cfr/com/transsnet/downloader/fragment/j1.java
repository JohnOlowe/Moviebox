/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment;

import com.transsnet.downloader.fragment.DownloadPanelFragment;
import com.transsnet.flow.event.sync.event.AddToDownloadEvent;
import kotlin.jvm.functions.Function1;

public final class j1
implements Function1 {
    public final /* synthetic */ DownloadPanelFragment a;

    public /* synthetic */ j1(DownloadPanelFragment downloadPanelFragment) {
        this.a = downloadPanelFragment;
    }

    public final Object invoke(Object object) {
        DownloadPanelFragment downloadPanelFragment = this.a;
        object = (AddToDownloadEvent)object;
        return DownloadPanelFragment.s0(downloadPanelFragment, (AddToDownloadEvent)object);
    }
}

