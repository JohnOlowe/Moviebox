/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment;

import com.tn.lib.net.bean.BaseDto;
import com.transsnet.downloader.fragment.DownloadedBaseFragment;
import kotlin.jvm.functions.Function1;

public final class c5
implements Function1 {
    public final /* synthetic */ DownloadedBaseFragment a;

    public /* synthetic */ c5(DownloadedBaseFragment downloadedBaseFragment) {
        this.a = downloadedBaseFragment;
    }

    public final Object invoke(Object object) {
        DownloadedBaseFragment downloadedBaseFragment = this.a;
        object = (BaseDto)object;
        return DownloadedBaseFragment.J0(downloadedBaseFragment, (BaseDto)object);
    }
}

