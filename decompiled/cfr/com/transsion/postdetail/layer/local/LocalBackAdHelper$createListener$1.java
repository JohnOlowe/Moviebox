/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.layer.local;

import android.app.Activity;
import com.hisavana.common.bean.TAdErrorCode;
import com.tencent.mmkv.MMKV;
import com.transsion.ad.bidding.base.AbsAdBidding;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.ad.bidding.interstitial.BiddingInterstitialManager;
import com.transsion.postdetail.layer.local.LocalBackAdHelper;
import com.transsion.postdetail.layer.local.LocalBackAdHelper$createListener$1$onBiddingWrapperAdClose$1;
import di.a;
import ii.b;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import ox.e;

public final class LocalBackAdHelper$createListener$1
extends a {
    final /* synthetic */ LocalBackAdHelper d;

    LocalBackAdHelper$createListener$1(LocalBackAdHelper localBackAdHelper) {
        this.d = localBackAdHelper;
    }

    public void i(TAdErrorCode object) {
        super.i((TAdErrorCode)object);
        object = this.d;
        boolean bl = LocalBackAdHelper.j((LocalBackAdHelper)object);
        if (bl) {
            return;
        }
        LocalBackAdHelper.l(this.d, false);
        LocalBackAdHelper.a(this.d);
        object = b.a;
        String string2 = LocalBackAdHelper.h(this.d);
        ((b)object).e(string2, false);
        LocalBackAdHelper.g(this.d).invoke();
    }

    public void j(BiddingIntermediateMaterialBean object) {
        BiddingInterstitialManager biddingInterstitialManager;
        super.j((BiddingIntermediateMaterialBean)object);
        Object object2 = this.d;
        boolean bl = LocalBackAdHelper.j((LocalBackAdHelper)object2);
        if (bl) {
            return;
        }
        LocalBackAdHelper.a(this.d);
        object2 = b.a;
        Object object3 = LocalBackAdHelper.h(this.d);
        boolean bl2 = ((b)object2).a((String)object3);
        if (!bl2) {
            LocalBackAdHelper.c(this.d);
            return;
        }
        Object object4 = object3 = LocalBackAdHelper.d(this.d).invoke();
        object4 = (Activity)object3;
        if (object4 != null && (biddingInterstitialManager = LocalBackAdHelper.e((LocalBackAdHelper)(object3 = this.d))) != null) {
            int n8 = 4;
            AbsAdBidding.R0(biddingInterstitialManager, (Activity)object4, (BiddingIntermediateMaterialBean)object, false, n8, null);
        }
        object = LocalBackAdHelper.h(this.d);
        b.g((b)object2, (String)object, null, 2, null);
    }

    public void m(BiddingIntermediateMaterialBean object) {
        super.m((BiddingIntermediateMaterialBean)object);
        LocalBackAdHelper.l(this.d, false);
        object = com.transsion.baselib.report.launch.b.a.b();
        Object object2 = LocalBackAdHelper.h(this.d);
        StringBuilder stringBuilder = new StringBuilder();
        String string2 = "show_";
        stringBuilder.append(string2);
        stringBuilder.append((String)object2);
        stringBuilder.append("_timestamp");
        object2 = stringBuilder.toString();
        long l8 = System.currentTimeMillis();
        ((MMKV)object).putLong((String)object2, l8);
        object = LocalBackAdHelper.e(this.d);
        if (object != null) {
            ((AbsAdBidding)object).V();
        }
        object = b.a;
        object2 = LocalBackAdHelper.h(this.d);
        boolean bl = true;
        ((b)object).e((String)object2, bl);
        object = this.d;
        boolean bl2 = LocalBackAdHelper.f((LocalBackAdHelper)object);
        if (bl2 && (bl2 = (object = e.a.b()).c())) {
            object2 = LocalBackAdHelper.i(this.d);
            object = this.d;
            bl = false;
            stringBuilder = null;
            LocalBackAdHelper$createListener$1$onBiddingWrapperAdClose$1 localBackAdHelper$createListener$1$onBiddingWrapperAdClose$1 = new LocalBackAdHelper$createListener$1$onBiddingWrapperAdClose$1((LocalBackAdHelper)object, null);
            int n8 = 3;
            string2 = null;
            i.d((n0)object2, null, null, localBackAdHelper$createListener$1$onBiddingWrapperAdClose$1, n8, null);
        } else {
            object = LocalBackAdHelper.g(this.d);
            object.invoke();
        }
    }

    public void p(BiddingIntermediateMaterialBean object) {
        super.p((BiddingIntermediateMaterialBean)object);
        object = this.d;
        boolean bl = LocalBackAdHelper.j((LocalBackAdHelper)object);
        if (bl) {
            return;
        }
        LocalBackAdHelper.l(this.d, false);
        LocalBackAdHelper.a(this.d);
        object = b.a;
        String string2 = LocalBackAdHelper.h(this.d);
        ((b)object).e(string2, false);
        LocalBackAdHelper.g(this.d).invoke();
    }
}

