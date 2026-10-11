/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.trending;

import com.hisavana.common.bean.TAdErrorCode;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.home.adapter.trending.BannerADDataHelper;
import di.a;
import lg.a$a;

public final class BannerADDataHelper$a
extends a {
    BannerADDataHelper$a() {
    }

    public void i(TAdErrorCode object) {
        super.i((TAdErrorCode)object);
        Object object2 = lg.a.a;
        object = object != null ? ((TAdErrorCode)object).getErrorMessage() : null;
        CharSequence charSequence = new StringBuilder();
        charSequence.append("--> onBiddingError() --> p0 = ");
        charSequence.append((String)object);
        String string2 = charSequence.toString();
        int n8 = 4;
        charSequence = "BannerADDataHelper";
        a$a.f((a$a)object2, (String)charSequence, string2, false, n8, null);
        object = BannerADDataHelper.a();
        if (object != null) {
            int n9 = BannerADDataHelper.b();
            object2 = n9;
            object.invoke(null, object2);
        }
        BannerADDataHelper.f(false);
        BannerADDataHelper.h(true);
    }

    public void j(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        super.j(biddingIntermediateMaterialBean);
        Object object = lg.a.a;
        Object object2 = new StringBuilder();
        ((StringBuilder)object2).append("--> onBiddingLoad() --> ");
        ((StringBuilder)object2).append(biddingIntermediateMaterialBean);
        String string2 = ((StringBuilder)object2).toString();
        int n8 = 4;
        object2 = "BannerADDataHelper";
        a$a.f((a$a)object, (String)object2, string2, false, n8, null);
        object = BannerADDataHelper.a();
        if (object != null) {
            int n9 = BannerADDataHelper.b();
            object2 = n9;
            object.invoke(biddingIntermediateMaterialBean, object2);
        }
        BannerADDataHelper.f(false);
        BannerADDataHelper.h(false);
    }

    public void n(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        super.n(biddingIntermediateMaterialBean);
        BannerADDataHelper.h(true);
    }

    public void p(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        super.p(biddingIntermediateMaterialBean);
        BannerADDataHelper.h(true);
    }
}

