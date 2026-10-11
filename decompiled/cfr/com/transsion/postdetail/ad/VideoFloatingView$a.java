/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ad;

import com.hisavana.common.bean.TAdErrorCode;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.postdetail.ad.VideoFloatingView;
import di.a;

public final class VideoFloatingView$a
extends a {
    final /* synthetic */ VideoFloatingView d;

    VideoFloatingView$a(VideoFloatingView videoFloatingView) {
        this.d = videoFloatingView;
    }

    public void i(TAdErrorCode tAdErrorCode) {
        super.i(tAdErrorCode);
        VideoFloatingView.access$destroy(this.d);
    }

    public void j(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        super.j(biddingIntermediateMaterialBean);
        VideoFloatingView.access$setMMaxEcpmObject$p(this.d, biddingIntermediateMaterialBean);
        VideoFloatingView.access$showAd(this.d);
    }

    public void p(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        super.p(biddingIntermediateMaterialBean);
        VideoFloatingView.access$destroy(this.d);
    }
}

