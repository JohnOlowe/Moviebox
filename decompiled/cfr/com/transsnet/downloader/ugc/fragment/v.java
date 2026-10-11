/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.ugc.fragment;

import com.transsnet.downloader.ugc.fragment.UGCDownloadedListFragment;
import java.util.Map;
import kotlin.jvm.functions.Function1;

public final class v
implements Function1 {
    public final /* synthetic */ UGCDownloadedListFragment a;

    public /* synthetic */ v(UGCDownloadedListFragment uGCDownloadedListFragment) {
        this.a = uGCDownloadedListFragment;
    }

    public final Object invoke(Object object) {
        UGCDownloadedListFragment uGCDownloadedListFragment = this.a;
        object = (Map)object;
        return UGCDownloadedListFragment.o1(uGCDownloadedListFragment, (Map)object);
    }
}

