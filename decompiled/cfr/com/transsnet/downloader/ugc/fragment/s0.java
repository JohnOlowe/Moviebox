/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.ugc.fragment;

import com.transsnet.downloader.ugc.fragment.UGCStaggeredListBaseFragment;
import com.transsnet.flow.event.sync.event.DownloadRefreshEvent;
import kotlin.jvm.functions.Function1;

public final class s0
implements Function1 {
    public final /* synthetic */ UGCStaggeredListBaseFragment a;

    public /* synthetic */ s0(UGCStaggeredListBaseFragment uGCStaggeredListBaseFragment) {
        this.a = uGCStaggeredListBaseFragment;
    }

    public final Object invoke(Object object) {
        UGCStaggeredListBaseFragment uGCStaggeredListBaseFragment = this.a;
        object = (DownloadRefreshEvent)object;
        return UGCStaggeredListBaseFragment.o0(uGCStaggeredListBaseFragment, (DownloadRefreshEvent)object);
    }
}

