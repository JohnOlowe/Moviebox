/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment;

import com.transsion.baselib.db.download.DownloadBean;
import com.transsnet.downloader.fragment.DownloadPanelFragment;
import kotlin.jvm.functions.Function1;

public final class v0
implements Function1 {
    public final /* synthetic */ DownloadPanelFragment a;

    public /* synthetic */ v0(DownloadPanelFragment downloadPanelFragment) {
        this.a = downloadPanelFragment;
    }

    public final Object invoke(Object object) {
        DownloadPanelFragment downloadPanelFragment = this.a;
        object = (DownloadBean)object;
        return DownloadPanelFragment.d0(downloadPanelFragment, (DownloadBean)object);
    }
}

