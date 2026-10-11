/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.bidding.icon;

import android.content.Context;
import android.text.TextUtils;
import ce.b;
import com.blankj.utilcode.util.Utils;
import com.hisavana.common.bean.AdditionalInfo;
import com.hisavana.common.bean.TAdErrorCode;
import com.hisavana.common.bean.TAdNativeInfo;
import com.hisavana.common.bean.TAdRequestBody;
import com.hisavana.common.bean.TAdRequestBody$AdRequestBodyBuild;
import com.hisavana.common.interfacz.TAdditionalListener;
import com.hisavana.mediation.ad.TNativeAd;
import com.transsion.ad.bidding.base.x;
import com.transsion.ad.bidding.icon.BiddingHiSavanaIconAdManager$enterScene$1;
import com.transsion.ad.hi.HiSavanaAdManager;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;
import oi.a;

public final class BiddingHiSavanaIconAdManager
extends x {
    private boolean d;
    private TNativeAd e;
    private di.a f;
    private String g;

    public static final /* synthetic */ TNativeAd a(BiddingHiSavanaIconAdManager biddingHiSavanaIconAdManager) {
        return biddingHiSavanaIconAdManager.e;
    }

    private final String getClassTag() {
        String string2 = BiddingHiSavanaIconAdManager.class.getSimpleName();
        Intrinsics.g(string2, "getSimpleName(...)");
        return string2;
    }

    public final void b() {
        this.f = null;
        TNativeAd tNativeAd = this.e;
        if (tNativeAd != null) {
            tNativeAd.destroy();
        }
        this.e = null;
    }

    public final void c(String string2) {
        Intrinsics.h(string2, "sceneId");
        n0 n02 = o0.a(y0.c());
        BiddingHiSavanaIconAdManager$enterScene$1 biddingHiSavanaIconAdManager$enterScene$1 = new BiddingHiSavanaIconAdManager$enterScene$1(this, string2, null);
        i.d(n02, null, null, biddingHiSavanaIconAdManager$enterScene$1, 3, null);
    }

    public final TNativeAd d() {
        return this.e;
    }

    public final void e() {
        boolean bl;
        Object object = HiSavanaAdManager.a;
        boolean bl2 = ((HiSavanaAdManager)object).i();
        int n8 = 103;
        if (!bl2) {
            object = this.f;
            if (object != null) {
                String string2 = "\u5e7f\u544aSDK\u6ca1\u6709\u521d\u59cb\u5316";
                TAdErrorCode tAdErrorCode = new TAdErrorCode(n8, string2);
                AdditionalInfo additionalInfo = new AdditionalInfo();
                ((TAdditionalListener)object).onLoadFailure(tAdErrorCode, additionalInfo);
            }
            return;
        }
        object = com.transsion.ad.scene.a.a;
        Object object2 = this.getSceneId();
        if ((object = ((com.transsion.ad.scene.a)object).h((String)object2)) == null) {
            object = "";
        }
        if (bl = TextUtils.isEmpty((CharSequence)object)) {
            object = this.f;
            if (object != null) {
                String string3 = "\u5f53\u524d\u573a\u666f\u914d\u7f6e\u4e0d\u5b58\u5728";
                object2 = new TAdErrorCode(n8, string3);
                AdditionalInfo additionalInfo = new AdditionalInfo();
                ((TAdditionalListener)object).onLoadFailure((TAdErrorCode)object2, additionalInfo);
            }
            return;
        }
        n8 = this.d ? 1 : 0;
        if (n8 != 0) {
            return;
        }
        n8 = 1;
        this.d = n8;
        Object object3 = this.e;
        if (object3 == null) {
            object2 = Utils.a();
            object3 = new TNativeAd((Context)object2, (String)object);
            this.e = object3;
            object2 = new TAdRequestBody$AdRequestBodyBuild();
            object2 = ((TAdRequestBody$AdRequestBodyBuild)object2).setAdditionalListener(this).build();
            ((b)object3).setRequestBody((TAdRequestBody)object2);
            a a9 = a.a;
            object3 = this.getClassTag();
            object2 = new StringBuilder();
            ((StringBuilder)object2).append((String)object3);
            object3 = " --> loadAd() --> ==================== mPlacementId = ";
            ((StringBuilder)object2).append((String)object3);
            ((StringBuilder)object2).append((String)object);
            object = " --> create TNativeAd() =================== ";
            ((StringBuilder)object2).append((String)object);
            String string4 = ((StringBuilder)object2).toString();
            int n9 = 4;
            String string5 = "ad_ic";
            a.o(a9, string5, string4, 0, false, n9, null);
        }
        if ((object = this.e) != null) {
            ((b)object).loadAd();
        }
    }

    public final void f(di.a a9) {
        Intrinsics.h(a9, "listener");
        this.f = a9;
    }

    public final void g(String string2) {
        Intrinsics.h(string2, "sceneId");
        this.g = string2;
    }

    public final String getSceneId() {
        return this.g;
    }

    public void onClick(TAdNativeInfo tAdNativeInfo, AdditionalInfo additionalInfo) {
        Intrinsics.h(additionalInfo, "additionalInfo");
        super.onClick(tAdNativeInfo, additionalInfo);
        di.a a9 = this.f;
        if (a9 != null) {
            a9.onClick(tAdNativeInfo, additionalInfo);
        }
    }

    public void onLoadFailure(TAdErrorCode tAdErrorCode, AdditionalInfo additionalInfo) {
        Intrinsics.h(additionalInfo, "additionalInfo");
        super.onLoadFailure(tAdErrorCode, additionalInfo);
        di.a a9 = this.f;
        if (a9 != null) {
            a9.onLoadFailure(tAdErrorCode, additionalInfo);
        }
    }

    public void onLoadSuccess(AdditionalInfo list2) {
        Object object = "additionalInfo";
        Intrinsics.h(list2, (String)object);
        super.onLoadSuccess((AdditionalInfo)((Object)list2));
        list2 = this.e;
        list2 = list2 != null ? ((TNativeAd)((Object)list2)).getNativeAdInfo() : null;
        if (list2 != null && (object = this.f) != null) {
            ((di.a)object).q(list2);
        }
    }

    public void onShow(TAdNativeInfo tAdNativeInfo, AdditionalInfo additionalInfo) {
        Intrinsics.h(additionalInfo, "additionalInfo");
        super.onShow(tAdNativeInfo, additionalInfo);
        di.a a9 = this.f;
        if (a9 != null) {
            a9.onShow(tAdNativeInfo, additionalInfo);
        }
    }

    public void onShowError(TAdErrorCode tAdErrorCode, AdditionalInfo additionalInfo) {
        Intrinsics.h(additionalInfo, "additionalInfo");
        super.onShowError(tAdErrorCode, additionalInfo);
        di.a a9 = this.f;
        if (a9 != null) {
            a9.onShowError(tAdErrorCode, additionalInfo);
        }
    }
}

