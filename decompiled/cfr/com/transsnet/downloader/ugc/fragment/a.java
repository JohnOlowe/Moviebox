/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.ugc.fragment;

import com.transsnet.downloader.ugc.fragment.UGCCollectionDownloadedListFragment;
import java.util.List;
import kotlin.jvm.functions.Function1;

public final class a
implements Function1 {
    public final /* synthetic */ UGCCollectionDownloadedListFragment a;

    public /* synthetic */ a(UGCCollectionDownloadedListFragment uGCCollectionDownloadedListFragment) {
        this.a = uGCCollectionDownloadedListFragment;
    }

    public final Object invoke(Object object) {
        UGCCollectionDownloadedListFragment uGCCollectionDownloadedListFragment = this.a;
        object = (List)object;
        return UGCCollectionDownloadedListFragment.n1(uGCCollectionDownloadedListFragment, (List)object);
    }
}

