/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment;

import com.transsion.baselib.db.download.DownloadBean;
import com.transsnet.downloader.dialog.DownloadMoreDialog;
import com.transsnet.downloader.fragment.TransferReceivedFragment;
import kotlin.jvm.functions.Function3;

public final class q7
implements Function3 {
    public final /* synthetic */ DownloadMoreDialog a;
    public final /* synthetic */ DownloadBean b;
    public final /* synthetic */ TransferReceivedFragment c;

    public /* synthetic */ q7(DownloadMoreDialog downloadMoreDialog, DownloadBean downloadBean, TransferReceivedFragment transferReceivedFragment) {
        this.a = downloadMoreDialog;
        this.b = downloadBean;
        this.c = transferReceivedFragment;
    }

    public final Object invoke(Object object, Object object2, Object object3) {
        DownloadMoreDialog downloadMoreDialog = this.a;
        DownloadBean downloadBean = this.b;
        TransferReceivedFragment transferReceivedFragment = this.c;
        int n8 = (Integer)object;
        Object object4 = object2;
        object4 = (String)object2;
        Object object5 = object3;
        object5 = (String)object3;
        return TransferReceivedFragment.l1(downloadMoreDialog, downloadBean, transferReceivedFragment, n8, (String)object4, (String)object5);
    }
}

