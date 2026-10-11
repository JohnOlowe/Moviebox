package com.transsion.ad.bidding.base;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import androidx.annotation.Keep;
import com.cloud.hisavana.sdk.common.bean.TaNativeInfo;
import com.hisavana.common.bean.TAdNativeInfo;
import com.transsion.ad.bidding.banner.BiddingHiSavanaBannerProvider;
import com.transsion.ad.monopoly.model.AdPlans;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b:\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0013\u0012\u0006\u0010\u0016\u001a\u00020\u0017¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010A\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001bJ\u000b\u0010B\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010C\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010D\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010E\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010F\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010G\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u0010\u0010H\u001a\u0004\u0018\u00010\u0011HÆ\u0003¢\u0006\u0002\u00101J\u000b\u0010I\u001a\u0004\u0018\u00010\u0013HÆ\u0003J\u000b\u0010J\u001a\u0004\u0018\u00010\u0013HÆ\u0003J\u000b\u0010K\u001a\u0004\u0018\u00010\u0013HÆ\u0003J\t\u0010L\u001a\u00020\u0017HÆ\u0003J\u0001\u0010M\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00132\b\b\u0002\u0010\u0016\u001a\u00020\u0017HÆ\u0001¢\u0006\u0002\u0010NJ\u0006\u0010O\u001a\u00020\u0017J\u0013\u0010P\u001a\u00020\u00112\b\u0010Q\u001a\u0004\u0018\u00010RHÖ\u0003J\t\u0010S\u001a\u00020\u0017HÖ\u0001J\t\u0010T\u001a\u00020\u0013HÖ\u0001J\u0016\u0010U\u001a\u00020V2\u0006\u0010W\u001a\u00020X2\u0006\u0010Y\u001a\u00020\u0017R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u001c\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u000e\n\u0000\u0012\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0019\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u000e\n\u0000\u0012\u0004\b#\u0010 \u001a\u0004\b$\u0010%R\u0019\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u000e\n\u0000\u0012\u0004\b&\u0010 \u001a\u0004\b'\u0010(R\"\u0010\f\u001a\u0004\u0018\u00010\rX\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b)\u0010 \u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\u000e\n\u0000\u0012\u0004\b.\u0010 \u001a\u0004\b/\u00100R\u001e\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u000e¢\u0006\u0010\n\u0002\u00104\u001a\u0004\b\u0010\u00101\"\u0004\b2\u00103R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u00106\"\u0004\b7\u00108R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u0013X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b9\u00106\"\u0004\b:\u00108R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u0013X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b;\u00106\"\u0004\b<\u00108R\u001a\u0010\u0016\u001a\u00020\u0017X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@¨\u0006Z"}, d2 = {"Lcom/transsion/ad/bidding/base/BiddingIntermediateMaterialBean;", "Landroid/os/Parcelable;", "ecpm", "", "plans", "Lcom/transsion/ad/monopoly/model/AdPlans;", "nativeInfo", "Lcom/hisavana/common/bean/TAdNativeInfo;", "sspNativeInfo", "Lcom/cloud/hisavana/sdk/common/bean/TaNativeInfo;", "hiSavanaBannerProvider", "Lcom/transsion/ad/bidding/banner/BiddingHiSavanaBannerProvider;", "bannerView", "Landroid/view/View;", "hiSavanaInterceptProvider", "Lcom/transsion/ad/bidding/base/AbsBiddingInterceptHiSavanaAdManager;", "isExpend", "", "sceneId", "", "sceneSubId", "errorMsg", "adSource", "", "<init>", "(Ljava/lang/Double;Lcom/transsion/ad/monopoly/model/AdPlans;Lcom/hisavana/common/bean/TAdNativeInfo;Lcom/cloud/hisavana/sdk/common/bean/TaNativeInfo;Lcom/transsion/ad/bidding/banner/BiddingHiSavanaBannerProvider;Landroid/view/View;Lcom/transsion/ad/bidding/base/AbsBiddingInterceptHiSavanaAdManager;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "getEcpm", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getPlans", "()Lcom/transsion/ad/monopoly/model/AdPlans;", "getNativeInfo$annotations", "()V", "getNativeInfo", "()Lcom/hisavana/common/bean/TAdNativeInfo;", "getSspNativeInfo$annotations", "getSspNativeInfo", "()Lcom/cloud/hisavana/sdk/common/bean/TaNativeInfo;", "getHiSavanaBannerProvider$annotations", "getHiSavanaBannerProvider", "()Lcom/transsion/ad/bidding/banner/BiddingHiSavanaBannerProvider;", "getBannerView$annotations", "getBannerView", "()Landroid/view/View;", "setBannerView", "(Landroid/view/View;)V", "getHiSavanaInterceptProvider$annotations", "getHiSavanaInterceptProvider", "()Lcom/transsion/ad/bidding/base/AbsBiddingInterceptHiSavanaAdManager;", "()Ljava/lang/Boolean;", "setExpend", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "getSceneId", "()Ljava/lang/String;", "setSceneId", "(Ljava/lang/String;)V", "getSceneSubId", "setSceneSubId", "getErrorMsg", "setErrorMsg", "getAdSource", "()I", "setAdSource", "(I)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "(Ljava/lang/Double;Lcom/transsion/ad/monopoly/model/AdPlans;Lcom/hisavana/common/bean/TAdNativeInfo;Lcom/cloud/hisavana/sdk/common/bean/TaNativeInfo;Lcom/transsion/ad/bidding/banner/BiddingHiSavanaBannerProvider;Landroid/view/View;Lcom/transsion/ad/bidding/base/AbsBiddingInterceptHiSavanaAdManager;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)Lcom/transsion/ad/bidding/base/BiddingIntermediateMaterialBean;", "describeContents", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "lib_ad_gpRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class BiddingIntermediateMaterialBean implements Parcelable {
    public static final Parcelable.Creator<BiddingIntermediateMaterialBean> CREATOR = new a();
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

    /* compiled from: source */
    public static final class a implements Parcelable.Creator {
        /* renamed from: a */
        public final BiddingIntermediateMaterialBean createFromParcel(Parcel parcel) {
            Double d11;
            Boolean bool;
            boolean z10;
            Parcel parcel2 = parcel;
            Intrinsics.h(parcel2, "parcel");
            if (parcel.readInt() == 0) {
                d11 = null;
            } else {
                d11 = Double.valueOf(parcel.readDouble());
            }
            AdPlans adPlans = (AdPlans) parcel2.readParcelable(BiddingIntermediateMaterialBean.class.getClassLoader());
            if (parcel.readInt() == 0) {
                bool = null;
            } else {
                if (parcel.readInt() != 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                bool = Boolean.valueOf(z10);
            }
            return new BiddingIntermediateMaterialBean(d11, adPlans, (TAdNativeInfo) null, (TaNativeInfo) null, (BiddingHiSavanaBannerProvider) null, (View) null, (AbsBiddingInterceptHiSavanaAdManager) null, bool, parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt(), Sdk$SDKError.Reason.INVALID_LOG_ERROR_ENDPOINT_VALUE, (DefaultConstructorMarker) null);
        }

        /* renamed from: b */
        public final BiddingIntermediateMaterialBean[] newArray(int i11) {
            return new BiddingIntermediateMaterialBean[i11];
        }
    }

    public BiddingIntermediateMaterialBean(Double d11, AdPlans adPlans, TAdNativeInfo tAdNativeInfo, TaNativeInfo taNativeInfo, BiddingHiSavanaBannerProvider biddingHiSavanaBannerProvider, View view, AbsBiddingInterceptHiSavanaAdManager absBiddingInterceptHiSavanaAdManager, Boolean bool, String str, String str2, String str3, int i11) {
        this.ecpm = d11;
        this.plans = adPlans;
        this.nativeInfo = tAdNativeInfo;
        this.sspNativeInfo = taNativeInfo;
        this.hiSavanaBannerProvider = biddingHiSavanaBannerProvider;
        this.bannerView = view;
        this.hiSavanaInterceptProvider = absBiddingInterceptHiSavanaAdManager;
        this.isExpend = bool;
        this.sceneId = str;
        this.sceneSubId = str2;
        this.errorMsg = str3;
        this.adSource = i11;
    }

    public static /* synthetic */ BiddingIntermediateMaterialBean copy$default(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean, Double d11, AdPlans adPlans, TAdNativeInfo tAdNativeInfo, TaNativeInfo taNativeInfo, BiddingHiSavanaBannerProvider biddingHiSavanaBannerProvider, View view, AbsBiddingInterceptHiSavanaAdManager absBiddingInterceptHiSavanaAdManager, Boolean bool, String str, String str2, String str3, int i11, int i12, Object obj) {
        Double d12;
        AdPlans adPlans2;
        TAdNativeInfo tAdNativeInfo2;
        TaNativeInfo taNativeInfo2;
        BiddingHiSavanaBannerProvider biddingHiSavanaBannerProvider2;
        View view2;
        AbsBiddingInterceptHiSavanaAdManager absBiddingInterceptHiSavanaAdManager2;
        Boolean bool2;
        String str4;
        String str5;
        String str6;
        int i13;
        BiddingIntermediateMaterialBean biddingIntermediateMaterialBean2 = biddingIntermediateMaterialBean;
        int i14 = i12;
        if ((i14 & 1) != 0) {
            d12 = biddingIntermediateMaterialBean2.ecpm;
        } else {
            d12 = d11;
        }
        if ((i14 & 2) != 0) {
            adPlans2 = biddingIntermediateMaterialBean2.plans;
        } else {
            adPlans2 = adPlans;
        }
        if ((i14 & 4) != 0) {
            tAdNativeInfo2 = biddingIntermediateMaterialBean2.nativeInfo;
        } else {
            tAdNativeInfo2 = tAdNativeInfo;
        }
        if ((i14 & 8) != 0) {
            taNativeInfo2 = biddingIntermediateMaterialBean2.sspNativeInfo;
        } else {
            taNativeInfo2 = taNativeInfo;
        }
        if ((i14 & 16) != 0) {
            biddingHiSavanaBannerProvider2 = biddingIntermediateMaterialBean2.hiSavanaBannerProvider;
        } else {
            biddingHiSavanaBannerProvider2 = biddingHiSavanaBannerProvider;
        }
        if ((i14 & 32) != 0) {
            view2 = biddingIntermediateMaterialBean2.bannerView;
        } else {
            view2 = view;
        }
        if ((i14 & 64) != 0) {
            absBiddingInterceptHiSavanaAdManager2 = biddingIntermediateMaterialBean2.hiSavanaInterceptProvider;
        } else {
            absBiddingInterceptHiSavanaAdManager2 = absBiddingInterceptHiSavanaAdManager;
        }
        if ((i14 & 128) != 0) {
            bool2 = biddingIntermediateMaterialBean2.isExpend;
        } else {
            bool2 = bool;
        }
        if ((i14 & 256) != 0) {
            str4 = biddingIntermediateMaterialBean2.sceneId;
        } else {
            str4 = str;
        }
        if ((i14 & 512) != 0) {
            str5 = biddingIntermediateMaterialBean2.sceneSubId;
        } else {
            str5 = str2;
        }
        if ((i14 & 1024) != 0) {
            str6 = biddingIntermediateMaterialBean2.errorMsg;
        } else {
            str6 = str3;
        }
        if ((i14 & 2048) != 0) {
            i13 = biddingIntermediateMaterialBean2.adSource;
        } else {
            i13 = i11;
        }
        return biddingIntermediateMaterialBean.copy(d12, adPlans2, tAdNativeInfo2, taNativeInfo2, biddingHiSavanaBannerProvider2, view2, absBiddingInterceptHiSavanaAdManager2, bool2, str4, str5, str6, i13);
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

    public final BiddingIntermediateMaterialBean copy(Double d11, AdPlans adPlans, TAdNativeInfo tAdNativeInfo, TaNativeInfo taNativeInfo, BiddingHiSavanaBannerProvider biddingHiSavanaBannerProvider, View view, AbsBiddingInterceptHiSavanaAdManager absBiddingInterceptHiSavanaAdManager, Boolean bool, String str, String str2, String str3, int i11) {
        return new BiddingIntermediateMaterialBean(d11, adPlans, tAdNativeInfo, taNativeInfo, biddingHiSavanaBannerProvider, view, absBiddingInterceptHiSavanaAdManager, bool, str, str2, str3, i11);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BiddingIntermediateMaterialBean)) {
            return false;
        }
        BiddingIntermediateMaterialBean biddingIntermediateMaterialBean = (BiddingIntermediateMaterialBean) obj;
        if (Intrinsics.c(this.ecpm, biddingIntermediateMaterialBean.ecpm) && Intrinsics.c(this.plans, biddingIntermediateMaterialBean.plans) && Intrinsics.c(this.nativeInfo, biddingIntermediateMaterialBean.nativeInfo) && Intrinsics.c(this.sspNativeInfo, biddingIntermediateMaterialBean.sspNativeInfo) && Intrinsics.c(this.hiSavanaBannerProvider, biddingIntermediateMaterialBean.hiSavanaBannerProvider) && Intrinsics.c(this.bannerView, biddingIntermediateMaterialBean.bannerView) && Intrinsics.c(this.hiSavanaInterceptProvider, biddingIntermediateMaterialBean.hiSavanaInterceptProvider) && Intrinsics.c(this.isExpend, biddingIntermediateMaterialBean.isExpend) && Intrinsics.c(this.sceneId, biddingIntermediateMaterialBean.sceneId) && Intrinsics.c(this.sceneSubId, biddingIntermediateMaterialBean.sceneSubId) && Intrinsics.c(this.errorMsg, biddingIntermediateMaterialBean.errorMsg) && this.adSource == biddingIntermediateMaterialBean.adSource) {
            return true;
        }
        return false;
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
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        Double d11 = this.ecpm;
        int i21 = 0;
        if (d11 == null) {
            i11 = 0;
        } else {
            i11 = d11.hashCode();
        }
        int i22 = i11 * 31;
        AdPlans adPlans = this.plans;
        if (adPlans == null) {
            i12 = 0;
        } else {
            i12 = adPlans.hashCode();
        }
        int i23 = (i22 + i12) * 31;
        TAdNativeInfo tAdNativeInfo = this.nativeInfo;
        if (tAdNativeInfo == null) {
            i13 = 0;
        } else {
            i13 = tAdNativeInfo.hashCode();
        }
        int i24 = (i23 + i13) * 31;
        TaNativeInfo taNativeInfo = this.sspNativeInfo;
        if (taNativeInfo == null) {
            i14 = 0;
        } else {
            i14 = taNativeInfo.hashCode();
        }
        int i25 = (i24 + i14) * 31;
        BiddingHiSavanaBannerProvider biddingHiSavanaBannerProvider = this.hiSavanaBannerProvider;
        if (biddingHiSavanaBannerProvider == null) {
            i15 = 0;
        } else {
            i15 = biddingHiSavanaBannerProvider.hashCode();
        }
        int i26 = (i25 + i15) * 31;
        View view = this.bannerView;
        if (view == null) {
            i16 = 0;
        } else {
            i16 = view.hashCode();
        }
        int i27 = (i26 + i16) * 31;
        AbsBiddingInterceptHiSavanaAdManager absBiddingInterceptHiSavanaAdManager = this.hiSavanaInterceptProvider;
        if (absBiddingInterceptHiSavanaAdManager == null) {
            i17 = 0;
        } else {
            i17 = absBiddingInterceptHiSavanaAdManager.hashCode();
        }
        int i28 = (i27 + i17) * 31;
        Boolean bool = this.isExpend;
        if (bool == null) {
            i18 = 0;
        } else {
            i18 = bool.hashCode();
        }
        int i29 = (i28 + i18) * 31;
        String str = this.sceneId;
        if (str == null) {
            i19 = 0;
        } else {
            i19 = str.hashCode();
        }
        int i30 = (i29 + i19) * 31;
        String str2 = this.sceneSubId;
        if (str2 == null) {
            i20 = 0;
        } else {
            i20 = str2.hashCode();
        }
        int i31 = (i30 + i20) * 31;
        String str3 = this.errorMsg;
        if (str3 != null) {
            i21 = str3.hashCode();
        }
        return ((i31 + i21) * 31) + this.adSource;
    }

    public final Boolean isExpend() {
        return this.isExpend;
    }

    public final void setAdSource(int i11) {
        this.adSource = i11;
    }

    public final void setBannerView(View view) {
        this.bannerView = view;
    }

    public final void setErrorMsg(String str) {
        this.errorMsg = str;
    }

    public final void setExpend(Boolean bool) {
        this.isExpend = bool;
    }

    public final void setSceneId(String str) {
        this.sceneId = str;
    }

    public final void setSceneSubId(String str) {
        this.sceneSubId = str;
    }

    public String toString() {
        Double d11 = this.ecpm;
        AdPlans adPlans = this.plans;
        TAdNativeInfo tAdNativeInfo = this.nativeInfo;
        TaNativeInfo taNativeInfo = this.sspNativeInfo;
        BiddingHiSavanaBannerProvider biddingHiSavanaBannerProvider = this.hiSavanaBannerProvider;
        View view = this.bannerView;
        AbsBiddingInterceptHiSavanaAdManager absBiddingInterceptHiSavanaAdManager = this.hiSavanaInterceptProvider;
        Boolean bool = this.isExpend;
        String str = this.sceneId;
        String str2 = this.sceneSubId;
        String str3 = this.errorMsg;
        int i11 = this.adSource;
        return "BiddingIntermediateMaterialBean(ecpm=" + d11 + ", plans=" + adPlans + ", nativeInfo=" + tAdNativeInfo + ", sspNativeInfo=" + taNativeInfo + ", hiSavanaBannerProvider=" + biddingHiSavanaBannerProvider + ", bannerView=" + view + ", hiSavanaInterceptProvider=" + absBiddingInterceptHiSavanaAdManager + ", isExpend=" + bool + ", sceneId=" + str + ", sceneSubId=" + str2 + ", errorMsg=" + str3 + ", adSource=" + i11 + ")";
    }

    public final void writeToParcel(Parcel parcel, int i11) {
        Intrinsics.h(parcel, "dest");
        Double d11 = this.ecpm;
        if (d11 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeDouble(d11.doubleValue());
        }
        parcel.writeParcelable(this.plans, i11);
        Boolean bool = this.isExpend;
        if (bool == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(bool.booleanValue() ? 1 : 0);
        }
        parcel.writeString(this.sceneId);
        parcel.writeString(this.sceneSubId);
        parcel.writeString(this.errorMsg);
        parcel.writeInt(this.adSource);
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ BiddingIntermediateMaterialBean(java.lang.Double r17, com.transsion.ad.monopoly.model.AdPlans r18, com.hisavana.common.bean.TAdNativeInfo r19, com.cloud.hisavana.sdk.common.bean.TaNativeInfo r20, com.transsion.ad.bidding.banner.BiddingHiSavanaBannerProvider r21, android.view.View r22, com.transsion.ad.bidding.base.AbsBiddingInterceptHiSavanaAdManager r23, java.lang.Boolean r24, java.lang.String r25, java.lang.String r26, java.lang.String r27, int r28, int r29, kotlin.jvm.internal.DefaultConstructorMarker r30) {
        /*
            r16 = this;
            r0 = r29
            r1 = r0 & 1
            r2 = 0
            if (r1 == 0) goto L_0x0009
            r4 = r2
            goto L_0x000b
        L_0x0009:
            r4 = r17
        L_0x000b:
            r1 = r0 & 2
            if (r1 == 0) goto L_0x0011
            r5 = r2
            goto L_0x0013
        L_0x0011:
            r5 = r18
        L_0x0013:
            r1 = r0 & 4
            if (r1 == 0) goto L_0x0019
            r6 = r2
            goto L_0x001b
        L_0x0019:
            r6 = r19
        L_0x001b:
            r1 = r0 & 8
            if (r1 == 0) goto L_0x0021
            r7 = r2
            goto L_0x0023
        L_0x0021:
            r7 = r20
        L_0x0023:
            r1 = r0 & 16
            if (r1 == 0) goto L_0x0029
            r8 = r2
            goto L_0x002b
        L_0x0029:
            r8 = r21
        L_0x002b:
            r1 = r0 & 32
            if (r1 == 0) goto L_0x0031
            r9 = r2
            goto L_0x0033
        L_0x0031:
            r9 = r22
        L_0x0033:
            r1 = r0 & 64
            if (r1 == 0) goto L_0x0039
            r10 = r2
            goto L_0x003b
        L_0x0039:
            r10 = r23
        L_0x003b:
            r1 = r0 & 128(0x80, float:1.8E-43)
            if (r1 == 0) goto L_0x0043
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            r11 = r1
            goto L_0x0045
        L_0x0043:
            r11 = r24
        L_0x0045:
            r1 = r0 & 256(0x100, float:3.59E-43)
            if (r1 == 0) goto L_0x004b
            r12 = r2
            goto L_0x004d
        L_0x004b:
            r12 = r25
        L_0x004d:
            r1 = r0 & 512(0x200, float:7.17E-43)
            if (r1 == 0) goto L_0x0053
            r13 = r2
            goto L_0x0055
        L_0x0053:
            r13 = r26
        L_0x0055:
            r0 = r0 & 1024(0x400, float:1.435E-42)
            if (r0 == 0) goto L_0x005b
            r14 = r2
            goto L_0x005d
        L_0x005b:
            r14 = r27
        L_0x005d:
            r3 = r16
            r15 = r28
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean.<init>(java.lang.Double, com.transsion.ad.monopoly.model.AdPlans, com.hisavana.common.bean.TAdNativeInfo, com.cloud.hisavana.sdk.common.bean.TaNativeInfo, com.transsion.ad.bidding.banner.BiddingHiSavanaBannerProvider, android.view.View, com.transsion.ad.bidding.base.AbsBiddingInterceptHiSavanaAdManager, java.lang.Boolean, java.lang.String, java.lang.String, java.lang.String, int, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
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
}
