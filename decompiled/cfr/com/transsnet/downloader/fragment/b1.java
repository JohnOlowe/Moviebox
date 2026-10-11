/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment;

import com.tn.lib.view.NoNetworkSmallView;
import com.transsnet.downloader.fragment.DownloadPanelFragment;
import kotlin.jvm.functions.Function0;

public final class b1
implements Function0 {
    public final /* synthetic */ NoNetworkSmallView a;
    public final /* synthetic */ DownloadPanelFragment b;

    public /* synthetic */ b1(NoNetworkSmallView noNetworkSmallView, DownloadPanelFragment downloadPanelFragment) {
        this.a = noNetworkSmallView;
        this.b = downloadPanelFragment;
    }

    public final Object invoke() {
        NoNetworkSmallView noNetworkSmallView = this.a;
        DownloadPanelFragment downloadPanelFragment = this.b;
        return DownloadPanelFragment.a0(noNetworkSmallView, downloadPanelFragment);
    }
}

