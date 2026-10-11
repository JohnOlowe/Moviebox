/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.ugc.fragment;

import com.transsnet.downloader.ugc.fragment.UGCDownloadManagerFragment;
import com.transsnet.flow.event.sync.event.DownloadRefreshEvent;
import kotlin.jvm.functions.Function1;

public final class f
implements Function1 {
    public final /* synthetic */ UGCDownloadManagerFragment a;

    public /* synthetic */ f(UGCDownloadManagerFragment uGCDownloadManagerFragment) {
        this.a = uGCDownloadManagerFragment;
    }

    public final Object invoke(Object object) {
        UGCDownloadManagerFragment uGCDownloadManagerFragment = this.a;
        object = (DownloadRefreshEvent)object;
        return UGCDownloadManagerFragment.f0(uGCDownloadManagerFragment, (DownloadRefreshEvent)object);
    }
}

