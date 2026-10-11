/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.bidding.base;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import com.cloud.hisavana.sdk.common.bean.TaNativeInfo;
import com.hisavana.common.bean.TAdNativeInfo;
import com.transsion.ad.bidding.banner.BiddingHiSavanaBannerProvider;
import com.transsion.ad.bidding.base.AbsBiddingInterceptHiSavanaAdManager;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean$a;
import com.transsion.ad.monopoly.model.AdPlans;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class BiddingIntermediateMaterialBean
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private int adSource;
    private View bannerView;
    private final Double ecpm;
    private String errorMsg;
    private final BiddingHiSavanaBannerProvider hiSavanaBannerProvider;
    private final AbsBiddingInterceptHiSavanaAdManager hiSavanaInterceptProvider;
    private Boolean isExpend;
    private final TAdNativeInfo nativeInfo;
    private final AdPlans plans;
    private String sceneId;
    private String sceneSubId;
    private final TaNativeInfo sspNativeInfo;

    static {
        BiddingIntermediateMaterialBean$a biddingIntermediateMaterialBean$a = new BiddingIntermediateMaterialBean$a();
        CREATOR = biddingIntermediateMaterialBean$a;
    }

    public BiddingIntermediateMaterialBean(Double d9, AdPlans adPlans2, TAdNativeInfo tAdNativeInfo, TaNativeInfo taNativeInfo, BiddingHiSavanaBannerProvider biddingHiSavanaBannerProvider, View view, AbsBiddingInterceptHiSavanaAdManager absBiddingInterceptHiSavanaAdManager, Boolean bl, String string2, String string3, String string4, int n8) {
        this.ecpm = d9;
        this.plans = adPlans2;
        this.nativeInfo = tAdNativeInfo;
        this.sspNativeInfo = taNativeInfo;
        this.hiSavanaBannerProvider = biddingHiSavanaBannerProvider;
        this.bannerView = view;
        this.hiSavanaInterceptProvider = absBiddingInterceptHiSavanaAdManager;
        this.isExpend = bl;
        this.sceneId = string2;
        this.sceneSubId = string3;
        this.errorMsg = string4;
        this.adSource = n8;
    }

    public /* synthetic */ BiddingIntermediateMaterialBean(Double d9, AdPlans adPlans2, TAdNativeInfo tAdNativeInfo, TaNativeInfo taNativeInfo, BiddingHiSavanaBannerProvider biddingHiSavanaBannerProvider, View view, AbsBiddingInterceptHiSavanaAdManager absBiddingInterceptHiSavanaAdManager, Boolean bl, String string2, String string3, String string4, int n8, int n9, DefaultConstructorMarker defaultConstructorMarker) {
        Boolean bl2;
        int n10 = n9;
        int n11 = n9 & 1;
        Double d10 = n11 != 0 ? null : d9;
        n11 = n10 & 2;
        AdPlans adPlans3 = n11 != 0 ? null : adPlans2;
        n11 = n10 & 4;
        TAdNativeInfo tAdNativeInfo2 = n11 != 0 ? null : tAdNativeInfo;
        n11 = n10 & 8;
        TaNativeInfo taNativeInfo2 = n11 != 0 ? null : taNativeInfo;
        n11 = n10 & 0x10;
        BiddingHiSavanaBannerProvider biddingHiSavanaBannerProvider2 = n11 != 0 ? null : biddingHiSavanaBannerProvider;
        n11 = n10 & 0x20;
        View view2 = n11 != 0 ? null : view;
        n11 = n10 & 0x40;
        AbsBiddingInterceptHiSavanaAdManager absBiddingInterceptHiSavanaAdManager2 = n11 != 0 ? null : absBiddingInterceptHiSavanaAdManager;
        n11 = n10 & 0x80;
        Boolean bl3 = n11 != 0 ? (bl2 = Boolean.FALSE) : bl;
        n11 = n10 & 0x100;
        String string5 = n11 != 0 ? null : string2;
        n11 = n10 & 0x200;
        String string6 = n11 != 0 ? null : string3;
        String string7 = (n10 &= 0x400) != 0 ? null : string4;
        this(d10, adPlans3, tAdNativeInfo2, taNativeInfo2, biddingHiSavanaBannerProvider2, view2, absBiddingInterceptHiSavanaAdManager2, bl3, string5, string6, string7, n8);
    }

    public static /* synthetic */ BiddingIntermediateMaterialBean copy$default(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean, Double d9, AdPlans adPlans2, TAdNativeInfo tAdNativeInfo, TaNativeInfo taNativeInfo, BiddingHiSavanaBannerProvider biddingHiSavanaBannerProvider, View view, AbsBiddingInterceptHiSavanaAdManager absBiddingInterceptHiSavanaAdManager, Boolean bl, String string2, String string3, String string4, int n8, int n9, Object object) {
        BiddingIntermediateMaterialBean biddingIntermediateMaterialBean2 = biddingIntermediateMaterialBean;
        int n10 = n9;
        int n11 = n9 & 1;
        Double d10 = n11 != 0 ? biddingIntermediateMaterialBean.ecpm : d9;
        int n12 = n10 & 2;
        AdPlans adPlans3 = n12 != 0 ? biddingIntermediateMaterialBean2.plans : adPlans2;
        int n13 = n10 & 4;
        TAdNativeInfo tAdNativeInfo2 = n13 != 0 ? biddingIntermediateMaterialBean2.nativeInfo : tAdNativeInfo;
        int n14 = n10 & 8;
        TaNativeInfo taNativeInfo2 = n14 != 0 ? biddingIntermediateMaterialBean2.sspNativeInfo : taNativeInfo;
        int n15 = n10 & 0x10;
        BiddingHiSavanaBannerProvider biddingHiSavanaBannerProvider2 = n15 != 0 ? biddingIntermediateMaterialBean2.hiSavanaBannerProvider : biddingHiSavanaBannerProvider;
        int n16 = n10 & 0x20;
        View view2 = n16 != 0 ? biddingIntermediateMaterialBean2.bannerView : view;
        int n17 = n10 & 0x40;
        AbsBiddingInterceptHiSavanaAdManager absBiddingInterceptHiSavanaAdManager2 = n17 != 0 ? biddingIntermediateMaterialBean2.hiSavanaInterceptProvider : absBiddingInterceptHiSavanaAdManager;
        int n18 = n10 & 0x80;
        Boolean bl2 = n18 != 0 ? biddingIntermediateMaterialBean2.isExpend : bl;
        int n19 = n10 & 0x100;
        String string5 = n19 != 0 ? biddingIntermediateMaterialBean2.sceneId : string2;
        int n20 = n10 & 0x200;
        String string6 = n20 != 0 ? biddingIntermediateMaterialBean2.sceneSubId : string3;
        int n21 = n10 & 0x400;
        String string7 = n21 != 0 ? biddingIntermediateMaterialBean2.errorMsg : string4;
        n10 = (n10 &= 0x800) != 0 ? biddingIntermediateMaterialBean2.adSource : n8;
        d9 = d10;
        adPlans2 = adPlans3;
        tAdNativeInfo = tAdNativeInfo2;
        taNativeInfo = taNativeInfo2;
        biddingHiSavanaBannerProvider = biddingHiSavanaBannerProvider2;
        view = view2;
        absBiddingInterceptHiSavanaAdManager = absBiddingInterceptHiSavanaAdManager2;
        bl = bl2;
        string2 = string5;
        string3 = string6;
        string4 = string7;
        n8 = n10;
        return biddingIntermediateMaterialBean.copy(d10, adPlans3, tAdNativeInfo2, taNativeInfo2, biddingHiSavanaBannerProvider2, view2, absBiddingInterceptHiSavanaAdManager2, bl2, string5, string6, string7, n10);
    }

    public static /* synthetic */ void getBannerView$annotations() {
    }

    public static /* synthetic */ void getHiSavanaBannerProvider$annotations() {
    }

    public static /* synthetic */ void getHiSavanaInterceptProvider$annotations() {
    }

    public static /* synthetic */ void getNativeInfo$annotations() {
    }

    public static /* synthetic */ void getSspNativeInfo$annotations() {
    }

    public final Double component1() {
        return this.ecpm;
    }

    public final String component10() {
        return this.sceneSubId;
    }

    public final String component11() {
        return this.errorMsg;
    }

    public final int component12() {
        return this.adSource;
    }

    public final AdPlans component2() {
        return this.plans;
    }

    public final TAdNativeInfo component3() {
        return this.nativeInfo;
    }

    public final TaNativeInfo component4() {
        return this.sspNativeInfo;
    }

    public final BiddingHiSavanaBannerProvider component5() {
        return this.hiSavanaBannerProvider;
    }

    public final View component6() {
        return this.bannerView;
    }

    public final AbsBiddingInterceptHiSavanaAdManager component7() {
        return this.hiSavanaInterceptProvider;
    }

    public final Boolean component8() {
        return this.isExpend;
    }

    public final String component9() {
        return this.sceneId;
    }

    public final BiddingIntermediateMaterialBean copy(Double d9, AdPlans adPlans2, TAdNativeInfo tAdNativeInfo, TaNativeInfo taNativeInfo, BiddingHiSavanaBannerProvider biddingHiSavanaBannerProvider, View view, AbsBiddingInterceptHiSavanaAdManager absBiddingInterceptHiSavanaAdManager, Boolean bl, String string2, String string3, String string4, int n8) {
        BiddingIntermediateMaterialBean biddingIntermediateMaterialBean = new BiddingIntermediateMaterialBean(d9, adPlans2, tAdNativeInfo, taNativeInfo, biddingHiSavanaBannerProvider, view, absBiddingInterceptHiSavanaAdManager, bl, string2, string3, string4, n8);
        return biddingIntermediateMaterialBean;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        int n8 = object instanceof BiddingIntermediateMaterialBean;
        if (n8 == 0) {
            return false;
        }
        object = (BiddingIntermediateMaterialBean)object;
        Object object2 = this.ecpm;
        Object object3 = ((BiddingIntermediateMaterialBean)object).ecpm;
        n8 = Intrinsics.c(object2, object3);
        if (n8 == 0) {
            return false;
        }
        object2 = this.plans;
        object3 = ((BiddingIntermediateMaterialBean)object).plans;
        n8 = Intrinsics.c(object2, object3);
        if (n8 == 0) {
            return false;
        }
        object2 = this.nativeInfo;
        object3 = ((BiddingIntermediateMaterialBean)object).nativeInfo;
        n8 = Intrinsics.c(object2, object3);
        if (n8 == 0) {
            return false;
        }
        object2 = this.sspNativeInfo;
        object3 = ((BiddingIntermediateMaterialBean)object).sspNativeInfo;
        n8 = Intrinsics.c(object2, object3);
        if (n8 == 0) {
            return false;
        }
        object2 = this.hiSavanaBannerProvider;
        object3 = ((BiddingIntermediateMaterialBean)object).hiSavanaBannerProvider;
        n8 = Intrinsics.c(object2, object3);
        if (n8 == 0) {
            return false;
        }
        object2 = this.bannerView;
        object3 = ((BiddingIntermediateMaterialBean)object).bannerView;
        n8 = Intrinsics.c(object2, object3);
        if (n8 == 0) {
            return false;
        }
        object2 = this.hiSavanaInterceptProvider;
        object3 = ((BiddingIntermediateMaterialBean)object).hiSavanaInterceptProvider;
        n8 = Intrinsics.c(object2, object3);
        if (n8 == 0) {
            return false;
        }
        object2 = this.isExpend;
        object3 = ((BiddingIntermediateMaterialBean)object).isExpend;
        n8 = Intrinsics.c(object2, object3);
        if (n8 == 0) {
            return false;
        }
        object2 = this.sceneId;
        object3 = ((BiddingIntermediateMaterialBean)object).sceneId;
        n8 = Intrinsics.c(object2, object3);
        if (n8 == 0) {
            return false;
        }
        object2 = this.sceneSubId;
        object3 = ((BiddingIntermediateMaterialBean)object).sceneSubId;
        n8 = Intrinsics.c(object2, object3);
        if (n8 == 0) {
            return false;
        }
        object2 = this.errorMsg;
        object3 = ((BiddingIntermediateMaterialBean)object).errorMsg;
        n8 = Intrinsics.c(object2, object3);
        if (n8 == 0) {
            return false;
        }
        n8 = this.adSource;
        int n9 = ((BiddingIntermediateMaterialBean)object).adSource;
        if (n8 != n9) {
            return false;
        }
        return bl;
    }

    public final int getAdSource() {
        return this.adSource;
    }

    public final View getBannerView() {
        return this.bannerView;
    }

    public final Double getEcpm() {
        return this.ecpm;
    }

    public final String getErrorMsg() {
        return this.errorMsg;
    }

    public final BiddingHiSavanaBannerProvider getHiSavanaBannerProvider() {
        return this.hiSavanaBannerProvider;
    }

    public final AbsBiddingInterceptHiSavanaAdManager getHiSavanaInterceptProvider() {
        return this.hiSavanaInterceptProvider;
    }

    public final TAdNativeInfo getNativeInfo() {
        return this.nativeInfo;
    }

    public final AdPlans getPlans() {
        return this.plans;
    }

    public final String getSceneId() {
        return this.sceneId;
    }

    public final String getSceneSubId() {
        return this.sceneSubId;
    }

    public final TaNativeInfo getSspNativeInfo() {
        return this.sspNativeInfo;
    }

    public int hashCode() {
        int n8;
        int n9;
        Double d9 = this.ecpm;
        int n10 = 0;
        if (d9 == null) {
            n9 = 0;
            d9 = null;
        } else {
            n9 = ((Object)d9).hashCode();
        }
        n9 *= 31;
        Object object = this.plans;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((AdPlans)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.nativeInfo;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.sspNativeInfo;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.hiSavanaBannerProvider;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.bannerView;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.hiSavanaInterceptProvider;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.isExpend;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.sceneId;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.sceneSubId;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.errorMsg;
        if (object != null) {
            n10 = ((String)object).hashCode();
        }
        n9 = (n9 + n10) * 31;
        n10 = this.adSource;
        return n9 + n10;
    }

    public final Boolean isExpend() {
        return this.isExpend;
    }

    public final void setAdSource(int n8) {
        this.adSource = n8;
    }

    public final void setBannerView(View view) {
        this.bannerView = view;
    }

    public final void setErrorMsg(String string2) {
        this.errorMsg = string2;
    }

    public final void setExpend(Boolean bl) {
        this.isExpend = bl;
    }

    public final void setSceneId(String string2) {
        this.sceneId = string2;
    }

    public final void setSceneSubId(String string2) {
        this.sceneSubId = string2;
    }

    public String toString() {
        Double d9 = this.ecpm;
        AdPlans adPlans2 = this.plans;
        TAdNativeInfo tAdNativeInfo = this.nativeInfo;
        TaNativeInfo taNativeInfo = this.sspNativeInfo;
        BiddingHiSavanaBannerProvider biddingHiSavanaBannerProvider = this.hiSavanaBannerProvider;
        View view = this.bannerView;
        AbsBiddingInterceptHiSavanaAdManager absBiddingInterceptHiSavanaAdManager = this.hiSavanaInterceptProvider;
        Boolean bl = this.isExpend;
        String string2 = this.sceneId;
        String string3 = this.sceneSubId;
        String string4 = this.errorMsg;
        int n8 = this.adSource;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("BiddingIntermediateMaterialBean(ecpm=");
        stringBuilder.append(d9);
        stringBuilder.append(", plans=");
        stringBuilder.append(adPlans2);
        stringBuilder.append(", nativeInfo=");
        stringBuilder.append(tAdNativeInfo);
        stringBuilder.append(", sspNativeInfo=");
        stringBuilder.append(taNativeInfo);
        stringBuilder.append(", hiSavanaBannerProvider=");
        stringBuilder.append(biddingHiSavanaBannerProvider);
        stringBuilder.append(", bannerView=");
        stringBuilder.append(view);
        stringBuilder.append(", hiSavanaInterceptProvider=");
        stringBuilder.append(absBiddingInterceptHiSavanaAdManager);
        stringBuilder.append(", isExpend=");
        stringBuilder.append(bl);
        stringBuilder.append(", sceneId=");
        stringBuilder.append(string2);
        stringBuilder.append(", sceneSubId=");
        stringBuilder.append(string3);
        stringBuilder.append(", errorMsg=");
        stringBuilder.append(string4);
        stringBuilder.append(", adSource=");
        stringBuilder.append(n8);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        Object object = this.ecpm;
        int n9 = 1;
        if (object == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            double d9 = (Double)object;
            parcel.writeDouble(d9);
        }
        object = this.plans;
        parcel.writeParcelable((Parcelable)object, n8);
        Object object2 = this.isExpend;
        if (object2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            n8 = ((Boolean)object2).booleanValue() ? 1 : 0;
            parcel.writeInt(n8);
        }
        object2 = this.sceneId;
        parcel.writeString((String)object2);
        object2 = this.sceneSubId;
        parcel.writeString((String)object2);
        object2 = this.errorMsg;
        parcel.writeString((String)object2);
        n8 = this.adSource;
        parcel.writeInt(n8);
    }
}

