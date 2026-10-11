/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment;

import com.transsnet.downloader.fragment.DownloadingListFragment;
import java.util.List;
import kotlin.jvm.functions.Function1;

public final class r5
implements Function1 {
    public final /* synthetic */ DownloadingListFragment a;

    public /* synthetic */ r5(DownloadingListFragment downloadingListFragment) {
        this.a = downloadingListFragment;
    }

    public final Object invoke(Object object) {
        DownloadingListFragment downloadingListFragment = this.a;
        object = (List)object;
        return DownloadingListFragment.M0(downloadingListFragment, (List)object);
    }
}

