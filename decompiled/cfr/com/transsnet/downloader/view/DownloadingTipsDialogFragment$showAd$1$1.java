/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.view;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.v;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsnet.downloader.view.DownloadingTipsDialogFragment;
import com.transsnet.downloader.view.DownloadingTipsDialogFragment$showAd$1$1$onBiddingLoad$1$1;
import di.a;
import kotlinx.coroutines.i;

public final class DownloadingTipsDialogFragment$showAd$1$1
extends a {
    final /* synthetic */ DownloadingTipsDialogFragment d;

    DownloadingTipsDialogFragment$showAd$1$1(DownloadingTipsDialogFragment downloadingTipsDialogFragment) {
        this.d = downloadingTipsDialogFragment;
    }

    public void j(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        super.j(biddingIntermediateMaterialBean);
        FragmentActivity fragmentActivity = this.d.getActivity();
        if (fragmentActivity != null) {
            DownloadingTipsDialogFragment downloadingTipsDialogFragment = this.d;
            LifecycleCoroutineScope lifecycleCoroutineScope = v.a(fragmentActivity);
            DownloadingTipsDialogFragment$showAd$1$1$onBiddingLoad$1$1 downloadingTipsDialogFragment$showAd$1$1$onBiddingLoad$1$1 = new DownloadingTipsDialogFragment$showAd$1$1$onBiddingLoad$1$1(downloadingTipsDialogFragment, fragmentActivity, biddingIntermediateMaterialBean, null);
            int n8 = 3;
            i.d(lifecycleCoroutineScope, null, null, downloadingTipsDialogFragment$showAd$1$1$onBiddingLoad$1$1, n8, null);
        }
    }
}

