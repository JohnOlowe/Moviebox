/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment;

import com.transsnet.downloader.fragment.DownloadListBaseFragment;
import com.transsnet.flow.event.sync.event.LocalVideoEvent;
import kotlin.jvm.functions.Function1;

public final class c0
implements Function1 {
    public final /* synthetic */ DownloadListBaseFragment a;

    public /* synthetic */ c0(DownloadListBaseFragment downloadListBaseFragment) {
        this.a = downloadListBaseFragment;
    }

    public final Object invoke(Object object) {
        DownloadListBaseFragment downloadListBaseFragment = this.a;
        object = (LocalVideoEvent)object;
        return DownloadListBaseFragment.k0(downloadListBaseFragment, (LocalVideoEvent)object);
    }
}

