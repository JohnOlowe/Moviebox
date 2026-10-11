package com.transsion.postdetail.layer.local;

import android.app.Activity;
import com.hisavana.common.bean.TAdErrorCode;
import com.tencent.mmkv.MMKV;
import com.transsion.ad.bidding.base.AbsAdBidding;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.ad.bidding.interstitial.BiddingInterstitialManager;
import di.a;
import ii.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;
import ox.e;

/* compiled from: source */
public final class LocalBackAdHelper$createListener$1 extends a {

    /* renamed from: d  reason: collision with root package name */
    final /* synthetic */ LocalBackAdHelper f57829d;

    LocalBackAdHelper$createListener$1(LocalBackAdHelper localBackAdHelper) {
        this.f57829d = localBackAdHelper;
    }

    public void i(TAdErrorCode tAdErrorCode) {
        super.i(tAdErrorCode);
        if (!this.f57829d.f57827h) {
            this.f57829d.f57828i = false;
            this.f57829d.m();
            b.f61994a.e(this.f57829d.f57820a, false);
            this.f57829d.f57823d.invoke();
        }
    }

    public void j(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        BiddingInterstitialManager e11;
        super.j(biddingIntermediateMaterialBean);
        if (!this.f57829d.f57827h) {
            this.f57829d.m();
            b bVar = b.f61994a;
            if (!bVar.a(this.f57829d.f57820a)) {
                this.f57829d.p();
                return;
            }
            Activity activity = (Activity) this.f57829d.f57822c.invoke();
            if (!(activity == null || (e11 = this.f57829d.f57825f) == null)) {
                AbsAdBidding.R0(e11, activity, biddingIntermediateMaterialBean, false, 4, (Object) null);
            }
            b.g(bVar, this.f57829d.f57820a, (Function0) null, 2, (Object) null);
        }
    }

    public void m(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        super.m(biddingIntermediateMaterialBean);
        this.f57829d.f57828i = false;
        MMKV b11 = com.transsion.baselib.report.launch.b.f1681a.b();
        String h11 = this.f57829d.f57820a;
        b11.putLong("show_" + h11 + "_timestamp", System.currentTimeMillis());
        BiddingInterstitialManager e11 = this.f57829d.f57825f;
        if (e11 != null) {
            e11.V();
        }
        b.f61994a.e(this.f57829d.f57820a, true);
        if (!this.f57829d.f57824e || !e.f76209a.b().c()) {
            this.f57829d.f57823d.invoke();
        } else {
            t1 unused = k.d(this.f57829d.f57821b, (CoroutineContext) null, (CoroutineStart) null, new LocalBackAdHelper$createListener$1$onBiddingWrapperAdClose$1(this.f57829d, (Continuation<? super LocalBackAdHelper$createListener$1$onBiddingWrapperAdClose$1>) null), 3, (Object) null);
        }
    }

    public void p(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        super.p(biddingIntermediateMaterialBean);
        if (!this.f57829d.f57827h) {
            this.f57829d.f57828i = false;
            this.f57829d.m();
            b.f61994a.e(this.f57829d.f57820a, false);
            this.f57829d.f57823d.invoke();
        }
    }
}
