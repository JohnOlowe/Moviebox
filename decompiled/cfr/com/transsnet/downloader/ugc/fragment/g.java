/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.ugc.fragment;

import com.transsnet.downloader.ugc.fragment.UGCDownloadManagerFragment;
import com.transsnet.flow.event.sync.event.AddToDownloadEvent;
import kotlin.jvm.functions.Function1;

public final class g
implements Function1 {
    public final /* synthetic */ UGCDownloadManagerFragment a;

    public /* synthetic */ g(UGCDownloadManagerFragment uGCDownloadManagerFragment) {
        this.a = uGCDownloadManagerFragment;
    }

    public final Object invoke(Object object) {
        UGCDownloadManagerFragment uGCDownloadManagerFragment = this.a;
        object = (AddToDownloadEvent)object;
        return UGCDownloadManagerFragment.b0(uGCDownloadManagerFragment, (AddToDownloadEvent)object);
    }
}

