package com.transsion.shorttv.order.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0007HÆ\u0003J9\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0006\u0010\u0015\u001a\u00020\u0016J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÖ\u0003J\t\u0010\u001b\u001a\u00020\u0016HÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001J\u0016\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u0016R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\""}, d2 = {"Lcom/transsion/shorttv/order/bean/CenterCreateTradingOrderRespEntity;", "Landroid/os/Parcelable;", "tradingOrderId", "", "txnId", "webUrl", "prePayInfo", "Lcom/transsion/shorttv/order/bean/PrePayInfoBean;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/transsion/shorttv/order/bean/PrePayInfoBean;)V", "getTradingOrderId", "()Ljava/lang/String;", "getTxnId", "getWebUrl", "getPrePayInfo", "()Lcom/transsion/shorttv/order/bean/PrePayInfoBean;", "component1", "component2", "component3", "component4", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "shortTvLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class CenterCreateTradingOrderRespEntity implements Parcelable {
    public static final Parcelable.Creator<CenterCreateTradingOrderRespEntity> CREATOR = new a();
    private final PrePayInfoBean prePayInfo;
    private final String tradingOrderId;
    private final String txnId;
    private final String webUrl;

    /* compiled from: source */
    public static final class a implements Parcelable.Creator {
        /* renamed from: a */
        public final CenterCreateTradingOrderRespEntity createFromParcel(Parcel parcel) {
            PrePayInfoBean prePayInfoBean;
            Intrinsics.h(parcel, "parcel");
            String readString = parcel.readString();
            String readString2 = parcel.readString();
            String readString3 = parcel.readString();
            if (parcel.readInt() == 0) {
                prePayInfoBean = null;
            } else {
                prePayInfoBean = PrePayInfoBean.CREATOR.createFromParcel(parcel);
            }
            return new CenterCreateTradingOrderRespEntity(readString, readString2, readString3, prePayInfoBean);
        }

        /* renamed from: b */
        public final CenterCreateTradingOrderRespEntity[] newArray(int i11) {
            return new CenterCreateTradingOrderRespEntity[i11];
        }
    }

    public CenterCreateTradingOrderRespEntity(String str, String str2, String str3, PrePayInfoBean prePayInfoBean) {
        this.tradingOrderId = str;
        this.txnId = str2;
        this.webUrl = str3;
        this.prePayInfo = prePayInfoBean;
    }

    public static /* synthetic */ CenterCreateTradingOrderRespEntity copy$default(CenterCreateTradingOrderRespEntity centerCreateTradingOrderRespEntity, String str, String str2, String str3, PrePayInfoBean prePayInfoBean, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = centerCreateTradingOrderRespEntity.tradingOrderId;
        }
        if ((i11 & 2) != 0) {
            str2 = centerCreateTradingOrderRespEntity.txnId;
        }
        if ((i11 & 4) != 0) {
            str3 = centerCreateTradingOrderRespEntity.webUrl;
        }
        if ((i11 & 8) != 0) {
            prePayInfoBean = centerCreateTradingOrderRespEntity.prePayInfo;
        }
        return centerCreateTradingOrderRespEntity.copy(str, str2, str3, prePayInfoBean);
    }

    public final String component1() {
        return this.tradingOrderId;
    }

    public final String component2() {
        return this.txnId;
    }

    public final String component3() {
        return this.webUrl;
    }

    public final PrePayInfoBean component4() {
        return this.prePayInfo;
    }

    public final CenterCreateTradingOrderRespEntity copy(String str, String str2, String str3, PrePayInfoBean prePayInfoBean) {
        return new CenterCreateTradingOrderRespEntity(str, str2, str3, prePayInfoBean);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CenterCreateTradingOrderRespEntity)) {
            return false;
        }
        CenterCreateTradingOrderRespEntity centerCreateTradingOrderRespEntity = (CenterCreateTradingOrderRespEntity) obj;
        if (Intrinsics.c(this.tradingOrderId, centerCreateTradingOrderRespEntity.tradingOrderId) && Intrinsics.c(this.txnId, centerCreateTradingOrderRespEntity.txnId) && Intrinsics.c(this.webUrl, centerCreateTradingOrderRespEntity.webUrl) && Intrinsics.c(this.prePayInfo, centerCreateTradingOrderRespEntity.prePayInfo)) {
            return true;
        }
        return false;
    }

    public final PrePayInfoBean getPrePayInfo() {
        return this.prePayInfo;
    }

    public final String getTradingOrderId() {
        return this.tradingOrderId;
    }

    public final String getTxnId() {
        return this.txnId;
    }

    public final String getWebUrl() {
        return this.webUrl;
    }

    public int hashCode() {
        int i11;
        int i12;
        int i13;
        String str = this.tradingOrderId;
        int i14 = 0;
        if (str == null) {
            i11 = 0;
        } else {
            i11 = str.hashCode();
        }
        int i15 = i11 * 31;
        String str2 = this.txnId;
        if (str2 == null) {
            i12 = 0;
        } else {
            i12 = str2.hashCode();
        }
        int i16 = (i15 + i12) * 31;
        String str3 = this.webUrl;
        if (str3 == null) {
            i13 = 0;
        } else {
            i13 = str3.hashCode();
        }
        int i17 = (i16 + i13) * 31;
        PrePayInfoBean prePayInfoBean = this.prePayInfo;
        if (prePayInfoBean != null) {
            i14 = prePayInfoBean.hashCode();
        }
        return i17 + i14;
    }

    public String toString() {
        String str = this.tradingOrderId;
        String str2 = this.txnId;
        String str3 = this.webUrl;
        PrePayInfoBean prePayInfoBean = this.prePayInfo;
        return "CenterCreateTradingOrderRespEntity(tradingOrderId=" + str + ", txnId=" + str2 + ", webUrl=" + str3 + ", prePayInfo=" + prePayInfoBean + ")";
    }

    public final void writeToParcel(Parcel parcel, int i11) {
        Intrinsics.h(parcel, "dest");
        parcel.writeString(this.tradingOrderId);
        parcel.writeString(this.txnId);
        parcel.writeString(this.webUrl);
        PrePayInfoBean prePayInfoBean = this.prePayInfo;
        if (prePayInfoBean == null) {
            parcel.writeInt(0);
            return;
        }
        parcel.writeInt(1);
        prePayInfoBean.writeToParcel(parcel, i11);
    }
}
