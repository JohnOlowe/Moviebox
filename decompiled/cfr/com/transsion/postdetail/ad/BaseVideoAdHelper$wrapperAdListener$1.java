/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ad;

import androidx.lifecycle.LifecycleCoroutineScope;
import com.hisavana.common.bean.TAdErrorCode;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.postdetail.ad.BaseVideoAdHelper;
import com.transsion.postdetail.ad.BaseVideoAdHelper$wrapperAdListener$1$onBiddingError$1;
import com.transsion.postdetail.ad.BaseVideoAdHelper$wrapperAdListener$1$onBiddingLoad$1;
import com.transsion.postdetail.ad.BaseVideoAdHelper$wrapperAdListener$1$onBiddingWrapperAdClose$1;
import com.transsion.postdetail.ad.BaseVideoAdHelper$wrapperAdListener$1$onBiddingWrapperAdShowError$1;
import di.a;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.i;

public final class BaseVideoAdHelper$wrapperAdListener$1
extends a {
    final /* synthetic */ BaseVideoAdHelper d;
    final /* synthetic */ Function0 e;
    final /* synthetic */ String f;
    final /* synthetic */ Function0 g;

    BaseVideoAdHelper$wrapperAdListener$1(BaseVideoAdHelper baseVideoAdHelper, Function0 function0, String string2, Function0 function02) {
        this.d = baseVideoAdHelper;
        this.e = function0;
        this.f = string2;
        this.g = function02;
    }

    public void i(TAdErrorCode object) {
        object = this.d;
        LifecycleCoroutineScope lifecycleCoroutineScope = ((BaseVideoAdHelper)object).v0();
        if (lifecycleCoroutineScope != null) {
            object = this.g;
            BaseVideoAdHelper$wrapperAdListener$1$onBiddingError$1 baseVideoAdHelper$wrapperAdListener$1$onBiddingError$1 = new BaseVideoAdHelper$wrapperAdListener$1$onBiddingError$1((Function0)object, null);
            int n8 = 3;
            i.d(lifecycleCoroutineScope, null, null, baseVideoAdHelper$wrapperAdListener$1$onBiddingError$1, n8, null);
        }
    }

    public void j(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        Object object = this.d;
        LifecycleCoroutineScope lifecycleCoroutineScope = ((BaseVideoAdHelper)object).v0();
        if (lifecycleCoroutineScope != null) {
            Function0 function0 = this.e;
            Object object2 = this.d;
            String string2 = this.f;
            object = new BaseVideoAdHelper$wrapperAdListener$1$onBiddingLoad$1(function0, (BaseVideoAdHelper)object2, string2, biddingIntermediateMaterialBean, null);
            int n8 = 3;
            function0 = null;
            object2 = object;
            i.d(lifecycleCoroutineScope, null, null, (Function2)object, n8, null);
        }
    }

    public void l(BiddingIntermediateMaterialBean object) {
        super.l((BiddingIntermediateMaterialBean)object);
        this.d.P();
        object = this.d;
        String string2 = BaseVideoAdHelper.x((BaseVideoAdHelper)object);
        BaseVideoAdHelper.E((BaseVideoAdHelper)object, string2);
    }

    public void m(BiddingIntermediateMaterialBean object) {
        object = this.d;
        LifecycleCoroutineScope lifecycleCoroutineScope = ((BaseVideoAdHelper)object).v0();
        if (lifecycleCoroutineScope != null) {
            object = this.d;
            BaseVideoAdHelper$wrapperAdListener$1$onBiddingWrapperAdClose$1 baseVideoAdHelper$wrapperAdListener$1$onBiddingWrapperAdClose$1 = new BaseVideoAdHelper$wrapperAdListener$1$onBiddingWrapperAdClose$1((BaseVideoAdHelper)object, null);
            int n8 = 3;
            i.d(lifecycleCoroutineScope, null, null, baseVideoAdHelper$wrapperAdListener$1$onBiddingWrapperAdClose$1, n8, null);
        }
    }

    public void p(BiddingIntermediateMaterialBean object) {
        super.p((BiddingIntermediateMaterialBean)object);
        object = this.d;
        LifecycleCoroutineScope lifecycleCoroutineScope = ((BaseVideoAdHelper)object).v0();
        if (lifecycleCoroutineScope != null) {
            object = this.g;
            BaseVideoAdHelper$wrapperAdListener$1$onBiddingWrapperAdShowError$1 baseVideoAdHelper$wrapperAdListener$1$onBiddingWrapperAdShowError$1 = new BaseVideoAdHelper$wrapperAdListener$1$onBiddingWrapperAdShowError$1((Function0)object, null);
            int n8 = 3;
            i.d(lifecycleCoroutineScope, null, null, baseVideoAdHelper$wrapperAdListener$1$onBiddingWrapperAdShowError$1, n8, null);
        }
    }
}

