/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment;

import com.transsnet.downloader.fragment.DownloadedListFragment;
import java.util.List;
import kotlin.jvm.functions.Function1;

public final class l5
implements Function1 {
    public final /* synthetic */ DownloadedListFragment a;

    public /* synthetic */ l5(DownloadedListFragment downloadedListFragment) {
        this.a = downloadedListFragment;
    }

    public final Object invoke(Object object) {
        DownloadedListFragment downloadedListFragment = this.a;
        object = (List)object;
        return DownloadedListFragment.i1(downloadedListFragment, (List)object);
    }
}

