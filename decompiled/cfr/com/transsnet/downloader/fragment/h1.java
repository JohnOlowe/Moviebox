/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment;

import com.transsnet.downloader.fragment.DownloadPanelFragment;
import com.transsnet.flow.event.sync.event.LocalVideoEvent;
import kotlin.jvm.functions.Function1;

public final class h1
implements Function1 {
    public final /* synthetic */ DownloadPanelFragment a;

    public /* synthetic */ h1(DownloadPanelFragment downloadPanelFragment) {
        this.a = downloadPanelFragment;
    }

    public final Object invoke(Object object) {
        DownloadPanelFragment downloadPanelFragment = this.a;
        object = (LocalVideoEvent)object;
        return DownloadPanelFragment.r0(downloadPanelFragment, (LocalVideoEvent)object);
    }
}

