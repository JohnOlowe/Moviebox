/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.web;

import android.app.Activity;
import com.blankj.utilcode.util.a;
import com.hisavana.common.bean.TAdErrorCode;
import com.transsion.ad.bidding.base.AbsAdBidding;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.ad.bidding.video.BiddingVideoManager;
import com.transsion.ad.web.H5AdStateEnum;
import com.transsion.ad.web.H5VideoAdProvider;
import com.transsion.ad.web.b;

public final class H5VideoAdProvider$a
extends di.a {
    H5VideoAdProvider$a() {
    }

    public void i(TAdErrorCode object) {
        super.i((TAdErrorCode)object);
        b b9 = H5VideoAdProvider.b();
        if (b9 != null) {
            String string2 = H5AdStateEnum.MB_H5_AD_STATE_ON_FAIL.getValue();
            object = object != null ? ((TAdErrorCode)object).getErrorMessage() : null;
            b9.onAdStateCallback(string2, (String)object);
        }
        H5VideoAdProvider.a(H5VideoAdProvider.a);
    }

    public void j(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        BiddingVideoManager biddingVideoManager;
        super.j(biddingIntermediateMaterialBean);
        Activity activity = a.b();
        if (activity != null && (biddingVideoManager = H5VideoAdProvider.d()) != null) {
            int n8 = 4;
            AbsAdBidding.R0(biddingVideoManager, activity, biddingIntermediateMaterialBean, false, n8, null);
        }
    }

    public void m(BiddingIntermediateMaterialBean object) {
        super.m((BiddingIntermediateMaterialBean)object);
        boolean bl = H5VideoAdProvider.e();
        if (bl) {
            object = H5VideoAdProvider.b();
            if (object != null) {
                String string2 = H5AdStateEnum.MB_H5_AD_STATE_ON_REWARDED.getValue();
                String string3 = "\u5c55\u793a\u6210\u529f\u4e14\u6709\u5956\u52b1";
                object.onAdStateCallback(string2, string3);
            }
        } else {
            object = H5VideoAdProvider.b();
            if (object != null) {
                String string4 = H5AdStateEnum.MB_H5_AD_STATE_ON_FAIL.getValue();
                String string5 = "\u5c55\u793a\u6210\u529f\u65e0\u5956\u52b1";
                object.onAdStateCallback(string4, string5);
            }
        }
        H5VideoAdProvider.a(H5VideoAdProvider.a);
    }

    public void o(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        super.o(biddingIntermediateMaterialBean);
        H5VideoAdProvider.f(true);
    }

    public void p(BiddingIntermediateMaterialBean object) {
        super.p((BiddingIntermediateMaterialBean)object);
        object = H5VideoAdProvider.b();
        if (object != null) {
            String string2 = H5AdStateEnum.MB_H5_AD_STATE_ON_FAIL.getValue();
            String string3 = "\u5c55\u793a\u5931\u8d25";
            object.onAdStateCallback(string2, string3);
        }
        H5VideoAdProvider.a(H5VideoAdProvider.a);
    }
}

