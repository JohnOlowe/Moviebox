/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment;

import com.transsnet.downloader.fragment.DownloadedBaseFragment;
import kotlin.jvm.functions.Function1;

public final class d5
implements Function1 {
    public final /* synthetic */ DownloadedBaseFragment a;

    public /* synthetic */ d5(DownloadedBaseFragment downloadedBaseFragment) {
        this.a = downloadedBaseFragment;
    }

    public final Object invoke(Object object) {
        DownloadedBaseFragment downloadedBaseFragment = this.a;
        object = (String)object;
        return DownloadedBaseFragment.G0(downloadedBaseFragment, (String)object);
    }
}

