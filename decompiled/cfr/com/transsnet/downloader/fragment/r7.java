/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment;

import com.transsion.baselib.db.download.DownloadBean;
import com.transsnet.downloader.fragment.TransferReceivedFragment;
import kotlin.jvm.functions.Function1;

public final class r7
implements Function1 {
    public final /* synthetic */ TransferReceivedFragment a;
    public final /* synthetic */ DownloadBean b;

    public /* synthetic */ r7(TransferReceivedFragment transferReceivedFragment, DownloadBean downloadBean) {
        this.a = transferReceivedFragment;
        this.b = downloadBean;
    }

    public final Object invoke(Object object) {
        TransferReceivedFragment transferReceivedFragment = this.a;
        DownloadBean downloadBean = this.b;
        boolean bl = (Boolean)object;
        return TransferReceivedFragment.k1(transferReceivedFragment, downloadBean, bl);
    }
}

