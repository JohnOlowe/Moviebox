/*
 * Decompiled with CFR 0.152.
 */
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
import com.hisavana.common.bean.TAdRequestBody$AdRequestBodyBuild;
import com.hisavana.mediation.ad.TBannerView;
import com.transsion.ad.bidding.banner.BiddingHiSavanaBannerProvider$enterScene$1;
import com.transsion.ad.bidding.base.x;
import com.transsion.ad.hi.HiSavanaAdManager;
import com.transsion.ad.scene.a;
import com.transsion.ad.scene.c;
import com.transsion.ad.strategy.d;
import java.util.Map;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;

public final class BiddingHiSavanaBannerProvider
extends x {
    private String d;
    private Map e;
    private di.a f;
    private Context g;
    private TBannerView h;

    public static final /* synthetic */ TBannerView a(BiddingHiSavanaBannerProvider biddingHiSavanaBannerProvider) {
        return biddingHiSavanaBannerProvider.h;
    }

    private final Context e() {
        return this.g;
    }

    private final Map f() {
        Map map2 = this.e;
        if (map2 == null) {
            map2 = MapsKt.h();
        }
        return map2;
    }

    private final di.a g() {
        return this.f;
    }

    private final void i(String object) {
        di.a a9 = this.g();
        if (a9 != null) {
            int n8 = 103;
            TAdErrorCode tAdErrorCode = new TAdErrorCode(n8, (String)object);
            object = new AdditionalInfo();
            a9.onLoadFailure(tAdErrorCode, (AdditionalInfo)object);
        }
    }

    public final void b() {
        ViewParent viewParent = this.h;
        viewParent = viewParent != null ? ((View)((Object)viewParent)).getParent() : null;
        boolean bl = viewParent instanceof ViewGroup;
        if ((viewParent = bl ? (ViewGroup)viewParent : null) != null) {
            TBannerView tBannerView = this.h;
            ((ViewGroup)viewParent).removeView(tBannerView);
        }
        if ((viewParent = this.h) != null) {
            ((TBannerView)viewParent).destroy();
        }
        this.h = null;
    }

    public final void c(String string2) {
        Intrinsics.h(string2, "sceneId");
        n0 n02 = o0.a(y0.c());
        BiddingHiSavanaBannerProvider$enterScene$1 biddingHiSavanaBannerProvider$enterScene$1 = new BiddingHiSavanaBannerProvider$enterScene$1(this, string2, null);
        i.d(n02, null, null, biddingHiSavanaBannerProvider$enterScene$1, 3, null);
    }

    public final View d() {
        return this.h;
    }

    public final String getSceneId() {
        String string2 = this.d;
        if (string2 == null) {
            string2 = "";
        }
        return string2;
    }

    public final void h() {
        Object object = HiSavanaAdManager.a;
        boolean bl = ((HiSavanaAdManager)object).i();
        if (!bl) {
            this.i("HiSavana \u5e7f\u544aSDK\u672a\u521d\u59cb\u5316");
            return;
        }
        object = c.a;
        Object object2 = this.getSceneId();
        Object object3 = null;
        String string2 = null;
        int n8 = 2;
        bl = c.b((c)object, (String)object2, false, n8, null);
        if (bl) {
            this.i("\u5e7f\u544a\u4f4d\u5df2\u5173\u95ed");
            return;
        }
        object = this.getSceneId();
        bl = TextUtils.isEmpty((CharSequence)object);
        if (bl) {
            this.i("sceneId is empty");
            return;
        }
        object = this.e();
        if (object == null) {
            this.i("context is null");
            return;
        }
        object = this.h;
        if (object == null) {
            object2 = this.e();
            this.h = object = new TBannerView((Context)object2);
            object = com.transsion.ad.strategy.d.a;
            object2 = this.f();
            bl = ((d)object).d((Map)object2);
            boolean bl2 = true;
            if (bl && (object = this.h) != null) {
                ((TBannerView)object).setContainVulgarContent(bl2);
            }
            if ((object = this.h) != null) {
                ((TBannerView)object).setAdSize(n8);
            }
            if ((object = this.h) != null) {
                object3 = a.a;
                string2 = this.d;
                object3 = ((a)object3).h(string2);
                ((TBannerView)object).setAdUnitId((String)object3);
            }
            if ((object = this.h) != null) {
                ((TBannerView)object).setHideAdCloseView(bl2);
            }
            object = new TAdRequestBody$AdRequestBodyBuild();
            object = ((TAdRequestBody$AdRequestBodyBuild)object).setAdditionalListener(this).build();
            object2 = this.h;
            if (object2 != null) {
                ((TBannerView)object2).setRequestBody((TAdRequestBody)object);
            }
        }
        if ((object = this.h) != null) {
            ((TBannerView)object).loadAd();
        }
    }

    public final void j(Context context) {
        this.g = context;
    }

    public final void k(Map map2) {
        this.e = map2;
    }

    public final void l(di.a a9) {
        this.f = a9;
    }

    public final void m(String string2) {
        this.d = string2;
    }

    public void onClick(TAdNativeInfo tAdNativeInfo, AdditionalInfo additionalInfo) {
        Intrinsics.h(additionalInfo, "additionalInfo");
        super.onClick(tAdNativeInfo, additionalInfo);
        di.a a9 = this.g();
        if (a9 != null) {
            a9.onClick(tAdNativeInfo, additionalInfo);
        }
    }

    public void onLoadFailure(TAdErrorCode tAdErrorCode, AdditionalInfo additionalInfo) {
        Intrinsics.h(additionalInfo, "additionalInfo");
        super.onLoadFailure(tAdErrorCode, additionalInfo);
        di.a a9 = this.g();
        if (a9 != null) {
            a9.onLoadFailure(tAdErrorCode, additionalInfo);
        }
    }

    public void onLoadSuccess(AdditionalInfo additionalInfo) {
        Intrinsics.h(additionalInfo, "additionalInfo");
        super.onLoadSuccess(additionalInfo);
        di.a a9 = this.g();
        if (a9 != null) {
            a9.onLoadSuccess(additionalInfo);
        }
    }

    public void onShow(TAdNativeInfo tAdNativeInfo, AdditionalInfo additionalInfo) {
        Intrinsics.h(additionalInfo, "additionalInfo");
        super.onShow(tAdNativeInfo, additionalInfo);
        di.a a9 = this.g();
        if (a9 != null) {
            a9.onShow(tAdNativeInfo, additionalInfo);
        }
    }

    public void onShowError(TAdErrorCode tAdErrorCode, AdditionalInfo additionalInfo) {
        Intrinsics.h(additionalInfo, "additionalInfo");
        super.onShowError(tAdErrorCode, additionalInfo);
        di.a a9 = this.g();
        if (a9 != null) {
            a9.onShowError(tAdErrorCode, additionalInfo);
        }
    }
}

