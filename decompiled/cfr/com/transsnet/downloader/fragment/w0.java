/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment;

import com.tn.lib.net.bean.BaseDto;
import com.transsnet.downloader.fragment.DownloadPanelFragment;
import kotlin.jvm.functions.Function1;

public final class w0
implements Function1 {
    public final /* synthetic */ DownloadPanelFragment a;

    public /* synthetic */ w0(DownloadPanelFragment downloadPanelFragment) {
        this.a = downloadPanelFragment;
    }

    public final Object invoke(Object object) {
        DownloadPanelFragment downloadPanelFragment = this.a;
        object = (BaseDto)object;
        return DownloadPanelFragment.v0(downloadPanelFragment, (BaseDto)object);
    }
}

