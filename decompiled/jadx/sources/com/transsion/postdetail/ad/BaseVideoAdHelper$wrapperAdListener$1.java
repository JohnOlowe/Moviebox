package com.transsion.postdetail.ad;

import androidx.lifecycle.LifecycleCoroutineScope;
import com.hisavana.common.bean.TAdErrorCode;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import di.a;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;

/* compiled from: source */
public final class BaseVideoAdHelper$wrapperAdListener$1 extends a {

    /* renamed from: d  reason: collision with root package name */
    final /* synthetic */ BaseVideoAdHelper f57516d;

    /* renamed from: e  reason: collision with root package name */
    final /* synthetic */ Function0 f57517e;

    /* renamed from: f  reason: collision with root package name */
    final /* synthetic */ String f57518f;

    /* renamed from: g  reason: collision with root package name */
    final /* synthetic */ Function0 f57519g;

    BaseVideoAdHelper$wrapperAdListener$1(BaseVideoAdHelper baseVideoAdHelper, Function0 function0, String str, Function0 function02) {
        this.f57516d = baseVideoAdHelper;
        this.f57517e = function0;
        this.f57518f = str;
        this.f57519g = function02;
    }

    public void i(TAdErrorCode tAdErrorCode) {
        LifecycleCoroutineScope v02 = this.f57516d.v0();
        if (v02 != null) {
            t1 unused = k.d(v02, (CoroutineContext) null, (CoroutineStart) null, new BaseVideoAdHelper$wrapperAdListener$1$onBiddingError$1(this.f57519g, (Continuation<? super BaseVideoAdHelper$wrapperAdListener$1$onBiddingError$1>) null), 3, (Object) null);
        }
    }

    public void j(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        LifecycleCoroutineScope v02 = this.f57516d.v0();
        if (v02 != null) {
            t1 unused = k.d(v02, (CoroutineContext) null, (CoroutineStart) null, new BaseVideoAdHelper$wrapperAdListener$1$onBiddingLoad$1(this.f57517e, this.f57516d, this.f57518f, biddingIntermediateMaterialBean, (Continuation<? super BaseVideoAdHelper$wrapperAdListener$1$onBiddingLoad$1>) null), 3, (Object) null);
        }
    }

    public void l(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        super.l(biddingIntermediateMaterialBean);
        this.f57516d.P();
        BaseVideoAdHelper baseVideoAdHelper = this.f57516d;
        baseVideoAdHelper.Z1(baseVideoAdHelper.P);
    }

    public void m(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        LifecycleCoroutineScope v02 = this.f57516d.v0();
        if (v02 != null) {
            t1 unused = k.d(v02, (CoroutineContext) null, (CoroutineStart) null, new BaseVideoAdHelper$wrapperAdListener$1$onBiddingWrapperAdClose$1(this.f57516d, (Continuation<? super BaseVideoAdHelper$wrapperAdListener$1$onBiddingWrapperAdClose$1>) null), 3, (Object) null);
        }
    }

    public void p(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        super.p(biddingIntermediateMaterialBean);
        LifecycleCoroutineScope v02 = this.f57516d.v0();
        if (v02 != null) {
            t1 unused = k.d(v02, (CoroutineContext) null, (CoroutineStart) null, new BaseVideoAdHelper$wrapperAdListener$1$onBiddingWrapperAdShowError$1(this.f57519g, (Continuation<? super BaseVideoAdHelper$wrapperAdListener$1$onBiddingWrapperAdShowError$1>) null), 3, (Object) null);
        }
    }
}
