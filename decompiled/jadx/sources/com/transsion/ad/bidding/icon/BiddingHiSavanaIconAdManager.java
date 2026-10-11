package com.transsion.ad.bidding.icon;

import android.text.TextUtils;
import com.blankj.utilcode.util.Utils;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.hisavana.common.bean.AdditionalInfo;
import com.hisavana.common.bean.TAdErrorCode;
import com.hisavana.common.bean.TAdNativeInfo;
import com.hisavana.common.bean.TAdRequestBody;
import com.hisavana.mediation.ad.TNativeAd;
import com.transsion.ad.bidding.base.x;
import com.transsion.ad.hi.HiSavanaAdManager;
import di.a;
import java.util.List;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;

/* compiled from: source */
public final class BiddingHiSavanaIconAdManager extends x {

    /* renamed from: d  reason: collision with root package name */
    private boolean f51286d;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public TNativeAd f51287e;

    /* renamed from: f  reason: collision with root package name */
    private a f51288f;

    /* renamed from: g  reason: collision with root package name */
    private String f51289g;

    private final String getClassTag() {
        String simpleName = BiddingHiSavanaIconAdManager.class.getSimpleName();
        Intrinsics.g(simpleName, "getSimpleName(...)");
        return simpleName;
    }

    public final void b() {
        this.f51288f = null;
        TNativeAd tNativeAd = this.f51287e;
        if (tNativeAd != null) {
            tNativeAd.destroy();
        }
        this.f51287e = null;
    }

    public final void c(String str) {
        Intrinsics.h(str, "sceneId");
        t1 unused = k.d(o0.a(y0.c()), (CoroutineContext) null, (CoroutineStart) null, new BiddingHiSavanaIconAdManager$enterScene$1(this, str, (Continuation<? super BiddingHiSavanaIconAdManager$enterScene$1>) null), 3, (Object) null);
    }

    public final TNativeAd d() {
        return this.f51287e;
    }

    public final void e() {
        if (!HiSavanaAdManager.f51475a.i()) {
            a aVar = this.f51288f;
            if (aVar != null) {
                aVar.onLoadFailure(new TAdErrorCode(103, "广告SDK没有初始化"), new AdditionalInfo());
                return;
            }
            return;
        }
        String h11 = com.transsion.ad.scene.a.f51559a.h(getSceneId());
        if (h11 == null) {
            h11 = "";
        }
        if (TextUtils.isEmpty(h11)) {
            a aVar2 = this.f51288f;
            if (aVar2 != null) {
                aVar2.onLoadFailure(new TAdErrorCode(103, "当前场景配置不存在"), new AdditionalInfo());
            }
        } else if (!this.f51286d) {
            this.f51286d = true;
            if (this.f51287e == null) {
                TNativeAd tNativeAd = new TNativeAd(Utils.a(), h11);
                this.f51287e = tNativeAd;
                tNativeAd.setRequestBody(new TAdRequestBody.AdRequestBodyBuild().setAdditionalListener(this).build());
                oi.a aVar3 = oi.a.f62864a;
                String classTag = getClassTag();
                oi.a.o(aVar3, "ad_ic", classTag + " --> loadAd() --> ==================== mPlacementId = " + h11 + " --> create TNativeAd() =================== ", 0, false, 4, (Object) null);
            }
            TNativeAd tNativeAd2 = this.f51287e;
            if (tNativeAd2 != null) {
                tNativeAd2.loadAd();
            }
        }
    }

    public final void f(a aVar) {
        Intrinsics.h(aVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f51288f = aVar;
    }

    public final void g(String str) {
        Intrinsics.h(str, "sceneId");
        this.f51289g = str;
    }

    public final String getSceneId() {
        return this.f51289g;
    }

    public void onClick(TAdNativeInfo tAdNativeInfo, AdditionalInfo additionalInfo) {
        Intrinsics.h(additionalInfo, "additionalInfo");
        super.onClick(tAdNativeInfo, additionalInfo);
        a aVar = this.f51288f;
        if (aVar != null) {
            aVar.onClick(tAdNativeInfo, additionalInfo);
        }
    }

    public void onLoadFailure(TAdErrorCode tAdErrorCode, AdditionalInfo additionalInfo) {
        Intrinsics.h(additionalInfo, "additionalInfo");
        super.onLoadFailure(tAdErrorCode, additionalInfo);
        a aVar = this.f51288f;
        if (aVar != null) {
            aVar.onLoadFailure(tAdErrorCode, additionalInfo);
        }
    }

    public void onLoadSuccess(AdditionalInfo additionalInfo) {
        List<TAdNativeInfo> list;
        a aVar;
        Intrinsics.h(additionalInfo, "additionalInfo");
        super.onLoadSuccess(additionalInfo);
        TNativeAd tNativeAd = this.f51287e;
        if (tNativeAd != null) {
            list = tNativeAd.getNativeAdInfo();
        } else {
            list = null;
        }
        if (list != null && (aVar = this.f51288f) != null) {
            aVar.q(list);
        }
    }

    public void onShow(TAdNativeInfo tAdNativeInfo, AdditionalInfo additionalInfo) {
        Intrinsics.h(additionalInfo, "additionalInfo");
        super.onShow(tAdNativeInfo, additionalInfo);
        a aVar = this.f51288f;
        if (aVar != null) {
            aVar.onShow(tAdNativeInfo, additionalInfo);
        }
    }

    public void onShowError(TAdErrorCode tAdErrorCode, AdditionalInfo additionalInfo) {
        Intrinsics.h(additionalInfo, "additionalInfo");
        super.onShowError(tAdErrorCode, additionalInfo);
        a aVar = this.f51288f;
        if (aVar != null) {
            aVar.onShowError(tAdErrorCode, additionalInfo);
        }
    }
}
