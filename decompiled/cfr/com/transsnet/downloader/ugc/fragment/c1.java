/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.ugc.fragment;

import com.transsion.baselib.db.download.DownloadBean;
import com.transsnet.downloader.ugc.fragment.UGCTransferReceivedFragment;
import kotlin.jvm.functions.Function1;

public final class c1
implements Function1 {
    public final /* synthetic */ UGCTransferReceivedFragment a;
    public final /* synthetic */ DownloadBean b;

    public /* synthetic */ c1(UGCTransferReceivedFragment uGCTransferReceivedFragment, DownloadBean downloadBean) {
        this.a = uGCTransferReceivedFragment;
        this.b = downloadBean;
    }

    public final Object invoke(Object object) {
        UGCTransferReceivedFragment uGCTransferReceivedFragment = this.a;
        DownloadBean downloadBean = this.b;
        boolean bl = (Boolean)object;
        return UGCTransferReceivedFragment.l1(uGCTransferReceivedFragment, downloadBean, bl);
    }
}

