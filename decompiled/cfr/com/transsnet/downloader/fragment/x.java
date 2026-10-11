/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment;

import com.transsnet.downloader.fragment.DownloadEpisodesListFragment;
import java.util.List;
import kotlin.jvm.functions.Function1;

public final class x
implements Function1 {
    public final /* synthetic */ DownloadEpisodesListFragment a;

    public /* synthetic */ x(DownloadEpisodesListFragment downloadEpisodesListFragment) {
        this.a = downloadEpisodesListFragment;
    }

    public final Object invoke(Object object) {
        DownloadEpisodesListFragment downloadEpisodesListFragment = this.a;
        object = (List)object;
        return DownloadEpisodesListFragment.i1(downloadEpisodesListFragment, (List)object);
    }
}

