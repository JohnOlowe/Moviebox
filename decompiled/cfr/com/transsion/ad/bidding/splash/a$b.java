/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.bidding.splash;

import android.app.Activity;
import com.hisavana.common.interfacz.OnSkipListener;
import com.transsion.ad.bidding.splash.BiddingHisavanaSplashActivity;
import com.transsion.ad.bidding.splash.a;
import java.lang.ref.Reference;

public final class a$b
implements OnSkipListener {
    final /* synthetic */ a a;

    a$b(a a9) {
        this.a = a9;
    }

    public void onClick() {
        Object object = oi.a.a;
        int n8 = 12;
        String string2 = "BiddingHisavanaSplashActivity --> onSkipClick()";
        oi.a.o((oi.a)object, "ad_s", string2, 0, false, n8, null);
        object = com.transsion.ad.bidding.splash.a.w(this.a);
        Object object2 = null;
        object = object != null ? (Activity)((Reference)object).get() : null;
        boolean bl = object instanceof BiddingHisavanaSplashActivity;
        if (bl) {
            object2 = object;
            object2 = (BiddingHisavanaSplashActivity)object;
        }
        if (object2 != null) {
            ((BiddingHisavanaSplashActivity)object2).R();
        }
    }

    public void onTimeReach() {
        Object object = oi.a.a;
        int n8 = 12;
        String string2 = "BiddingHisavanaSplashActivity --> onTimeReach()";
        oi.a.o((oi.a)object, "ad_s", string2, 0, false, n8, null);
        object = com.transsion.ad.bidding.splash.a.w(this.a);
        Object object2 = null;
        object = object != null ? (Activity)((Reference)object).get() : null;
        boolean bl = object instanceof BiddingHisavanaSplashActivity;
        if (bl) {
            object2 = object;
            object2 = (BiddingHisavanaSplashActivity)object;
        }
        if (object2 != null) {
            ((BiddingHisavanaSplashActivity)object2).T();
        }
    }
}

