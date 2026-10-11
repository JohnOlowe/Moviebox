/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment;

import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsnet.downloader.fragment.DownloadPanelFragment;
import com.transsnet.downloader.viewmodel.DownloadListManager;
import com.transsnet.downloader.viewmodel.DownloadListManager$a;
import di.a;

public final class DownloadPanelFragment$updateList$1$a
extends a {
    final /* synthetic */ DownloadPanelFragment d;

    DownloadPanelFragment$updateList$1$a(DownloadPanelFragment downloadPanelFragment) {
        this.d = downloadPanelFragment;
    }

    public void j(BiddingIntermediateMaterialBean object) {
        super.j((BiddingIntermediateMaterialBean)object);
        object = DownloadListManager.m;
        DownloadListManager downloadListManager = ((DownloadListManager$a)object).a();
        boolean bl = ((DownloadListManager$a)object).a().V();
        BiddingNativeManager biddingNativeManager = this.d.S0();
        DownloadListManager.I(downloadListManager, bl, false, biddingNativeManager, 2, null);
        DownloadPanelFragment.G0(this.d, true);
    }
}

