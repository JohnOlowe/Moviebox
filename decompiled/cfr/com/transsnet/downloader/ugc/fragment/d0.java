/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.ugc.fragment;

import com.transsnet.downloader.ugc.fragment.UGCDownloadingListFragment;
import java.util.List;
import kotlin.jvm.functions.Function1;

public final class d0
implements Function1 {
    public final /* synthetic */ UGCDownloadingListFragment a;

    public /* synthetic */ d0(UGCDownloadingListFragment uGCDownloadingListFragment) {
        this.a = uGCDownloadingListFragment;
    }

    public final Object invoke(Object object) {
        UGCDownloadingListFragment uGCDownloadingListFragment = this.a;
        object = (List)object;
        return UGCDownloadingListFragment.n1(uGCDownloadingListFragment, (List)object);
    }
}

