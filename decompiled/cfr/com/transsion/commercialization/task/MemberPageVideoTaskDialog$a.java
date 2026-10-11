/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.commercialization.task;

import androidx.fragment.app.FragmentActivity;
import com.hisavana.common.bean.TAdErrorCode;
import com.transsion.ad.bidding.base.AbsAdBidding;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.ad.bidding.video.BiddingVideoManager;
import com.transsion.commercialization.task.MemberPageVideoTaskDialog;
import di.a;

public final class MemberPageVideoTaskDialog$a
extends a {
    final /* synthetic */ MemberPageVideoTaskDialog d;

    MemberPageVideoTaskDialog$a(MemberPageVideoTaskDialog memberPageVideoTaskDialog) {
        this.d = memberPageVideoTaskDialog;
    }

    public void i(TAdErrorCode tAdErrorCode) {
        super.i(tAdErrorCode);
        this.d.dismissAllowingStateLoss();
    }

    public void j(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        BiddingVideoManager biddingVideoManager;
        super.j(biddingIntermediateMaterialBean);
        MemberPageVideoTaskDialog memberPageVideoTaskDialog = this.d;
        FragmentActivity fragmentActivity = memberPageVideoTaskDialog.getActivity();
        if (fragmentActivity != null && (biddingVideoManager = MemberPageVideoTaskDialog.q0(memberPageVideoTaskDialog = this.d)) != null) {
            int n8 = 4;
            AbsAdBidding.R0(biddingVideoManager, fragmentActivity, biddingIntermediateMaterialBean, false, n8, null);
        }
    }

    public void m(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        super.m(biddingIntermediateMaterialBean);
        this.d.dismissAllowingStateLoss();
    }

    public void o(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        super.o(biddingIntermediateMaterialBean);
        MemberPageVideoTaskDialog.r0(this.d, true);
    }

    public void p(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        super.p(biddingIntermediateMaterialBean);
        this.d.dismissAllowingStateLoss();
    }
}

