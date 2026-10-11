package com.transsion.ad.bidding.banner;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.hisavana.common.bean.AdditionalInfo;
import com.hisavana.common.bean.TAdErrorCode;
import com.hisavana.common.bean.TAdNativeInfo;
import com.hisavana.common.bean.TAdRequestBody;
import com.hisavana.mediation.ad.TBannerView;
import com.transsion.ad.bidding.base.x;
import com.transsion.ad.hi.HiSavanaAdManager;
import com.transsion.ad.scene.c;
import com.transsion.ad.strategy.d;
import di.a;
import java.util.Map;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;

/* compiled from: source */
public final class BiddingHiSavanaBannerProvider extends x {

    /* renamed from: d  reason: collision with root package name */
    private String f51143d;

    /* renamed from: e  reason: collision with root package name */
    private Map f51144e;

    /* renamed from: f  reason: collision with root package name */
    private a f51145f;

    /* renamed from: g  reason: collision with root package name */
    private Context f51146g;
    /* access modifiers changed from: private */

    /* renamed from: h  reason: collision with root package name */
    public TBannerView f51147h;

    private final Context e() {
        return this.f51146g;
    }

    private final Map f() {
        Map map = this.f51144e;
        if (map == null) {
            return MapsKt.h();
        }
        return map;
    }

    private final a g() {
        return this.f51145f;
    }

    private final void i(String str) {
        a g11 = g();
        if (g11 != null) {
            g11.onLoadFailure(new TAdErrorCode(103, str), new AdditionalInfo());
        }
    }

    public final void b() {
        ViewParent viewParent;
        ViewGroup viewGroup;
        TBannerView tBannerView = this.f51147h;
        if (tBannerView != null) {
            viewParent = tBannerView.getParent();
        } else {
            viewParent = null;
        }
        if (viewParent instanceof ViewGroup) {
            viewGroup = (ViewGroup) viewParent;
        } else {
            viewGroup = null;
        }
        if (viewGroup != null) {
            viewGroup.removeView(this.f51147h);
        }
        TBannerView tBannerView2 = this.f51147h;
        if (tBannerView2 != null) {
            tBannerView2.destroy();
        }
        this.f51147h = null;
    }

    public final void c(String str) {
        Intrinsics.h(str, "sceneId");
        t1 unused = k.d(o0.a(y0.c()), (CoroutineContext) null, (CoroutineStart) null, new BiddingHiSavanaBannerProvider$enterScene$1(this, str, (Continuation<? super BiddingHiSavanaBannerProvider$enterScene$1>) null), 3, (Object) null);
    }

    public final View d() {
        return this.f51147h;
    }

    public final String getSceneId() {
        String str = this.f51143d;
        if (str == null) {
            return "";
        }
        return str;
    }

    public final void h() {
        TBannerView tBannerView;
        if (!HiSavanaAdManager.f51475a.i()) {
            i("HiSavana 广告SDK未初始化");
        } else if (c.b(c.f51561a, getSceneId(), false, 2, (Object) null)) {
            i("广告位已关闭");
        } else if (TextUtils.isEmpty(getSceneId())) {
            i("sceneId is empty");
        } else if (e() == null) {
            i("context is null");
        } else {
            if (this.f51147h == null) {
                this.f51147h = new TBannerView(e());
                if (d.f51589a.d(f()) && (tBannerView = this.f51147h) != null) {
                    tBannerView.setContainVulgarContent(true);
                }
                TBannerView tBannerView2 = this.f51147h;
                if (tBannerView2 != null) {
                    tBannerView2.setAdSize(2);
                }
                TBannerView tBannerView3 = this.f51147h;
                if (tBannerView3 != null) {
                    tBannerView3.setAdUnitId(com.transsion.ad.scene.a.f51559a.h(this.f51143d));
                }
                TBannerView tBannerView4 = this.f51147h;
                if (tBannerView4 != null) {
                    tBannerView4.setHideAdCloseView(true);
                }
                TAdRequestBody build = new TAdRequestBody.AdRequestBodyBuild().setAdditionalListener(this).build();
                TBannerView tBannerView5 = this.f51147h;
                if (tBannerView5 != null) {
                    tBannerView5.setRequestBody(build);
                }
            }
            TBannerView tBannerView6 = this.f51147h;
            if (tBannerView6 != null) {
                tBannerView6.loadAd();
            }
        }
    }

    public final void j(Context context) {
        this.f51146g = context;
    }

    public final void k(Map map) {
        this.f51144e = map;
    }

    public final void l(a aVar) {
        this.f51145f = aVar;
    }

    public final void m(String str) {
        this.f51143d = str;
    }

    public void onClick(TAdNativeInfo tAdNativeInfo, AdditionalInfo additionalInfo) {
        Intrinsics.h(additionalInfo, "additionalInfo");
        super.onClick(tAdNativeInfo, additionalInfo);
        a g11 = g();
        if (g11 != null) {
            g11.onClick(tAdNativeInfo, additionalInfo);
        }
    }

    public void onLoadFailure(TAdErrorCode tAdErrorCode, AdditionalInfo additionalInfo) {
        Intrinsics.h(additionalInfo, "additionalInfo");
        super.onLoadFailure(tAdErrorCode, additionalInfo);
        a g11 = g();
        if (g11 != null) {
            g11.onLoadFailure(tAdErrorCode, additionalInfo);
        }
    }

    public void onLoadSuccess(AdditionalInfo additionalInfo) {
        Intrinsics.h(additionalInfo, "additionalInfo");
        super.onLoadSuccess(additionalInfo);
        a g11 = g();
        if (g11 != null) {
            g11.onLoadSuccess(additionalInfo);
        }
    }

    public void onShow(TAdNativeInfo tAdNativeInfo, AdditionalInfo additionalInfo) {
        Intrinsics.h(additionalInfo, "additionalInfo");
        super.onShow(tAdNativeInfo, additionalInfo);
        a g11 = g();
        if (g11 != null) {
            g11.onShow(tAdNativeInfo, additionalInfo);
        }
    }

    public void onShowError(TAdErrorCode tAdErrorCode, AdditionalInfo additionalInfo) {
        Intrinsics.h(additionalInfo, "additionalInfo");
        super.onShowError(tAdErrorCode, additionalInfo);
        a g11 = g();
        if (g11 != null) {
            g11.onShowError(tAdErrorCode, additionalInfo);
        }
    }
}
