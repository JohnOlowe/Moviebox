package com.transsion.payment.lib.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B-\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0007HÆ\u0003J7\u0010\u001a\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0006\u0010\u001b\u001a\u00020\u001cJ\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010 HÖ\u0003J\t\u0010!\u001a\u00020\u001cHÖ\u0001J\t\u0010\"\u001a\u00020\u0003HÖ\u0001J\u0016\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020\u001cR\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000b\"\u0004\b\u000f\u0010\rR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u000b\"\u0004\b\u0011\u0010\rR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006("}, d2 = {"Lcom/transsion/payment/lib/bean/CreateOrderRes;", "Landroid/os/Parcelable;", "tradingOrderId", "", "txnId", "webUrl", "prePayInfo", "Lcom/transsion/payment/lib/bean/PrePayInfo;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/transsion/payment/lib/bean/PrePayInfo;)V", "getTradingOrderId", "()Ljava/lang/String;", "setTradingOrderId", "(Ljava/lang/String;)V", "getTxnId", "setTxnId", "getWebUrl", "setWebUrl", "getPrePayInfo", "()Lcom/transsion/payment/lib/bean/PrePayInfo;", "setPrePayInfo", "(Lcom/transsion/payment/lib/bean/PrePayInfo;)V", "component1", "component2", "component3", "component4", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "LibPayment_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class CreateOrderRes implements Parcelable {
    public static final Parcelable.Creator<CreateOrderRes> CREATOR = new a();
    private PrePayInfo prePayInfo;
    private String tradingOrderId;
    private String txnId;
    private String webUrl;

    /* compiled from: source */
    public static final class a implements Parcelable.Creator {
        /* renamed from: a */
        public final CreateOrderRes createFromParcel(Parcel parcel) {
            PrePayInfo prePayInfo;
            Intrinsics.h(parcel, "parcel");
            String readString = parcel.readString();
            String readString2 = parcel.readString();
            String readString3 = parcel.readString();
            if (parcel.readInt() == 0) {
                prePayInfo = null;
            } else {
                prePayInfo = PrePayInfo.CREATOR.createFromParcel(parcel);
            }
            return new CreateOrderRes(readString, readString2, readString3, prePayInfo);
        }

        /* renamed from: b */
        public final CreateOrderRes[] newArray(int i11) {
            return new CreateOrderRes[i11];
        }
    }

    public CreateOrderRes(String str, String str2, String str3, PrePayInfo prePayInfo2) {
        Intrinsics.h(str2, "txnId");
        this.tradingOrderId = str;
        this.txnId = str2;
        this.webUrl = str3;
        this.prePayInfo = prePayInfo2;
    }

    public static /* synthetic */ CreateOrderRes copy$default(CreateOrderRes createOrderRes, String str, String str2, String str3, PrePayInfo prePayInfo2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = createOrderRes.tradingOrderId;
        }
        if ((i11 & 2) != 0) {
            str2 = createOrderRes.txnId;
        }
        if ((i11 & 4) != 0) {
            str3 = createOrderRes.webUrl;
        }
        if ((i11 & 8) != 0) {
            prePayInfo2 = createOrderRes.prePayInfo;
        }
        return createOrderRes.copy(str, str2, str3, prePayInfo2);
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

    public final PrePayInfo component4() {
        return this.prePayInfo;
    }

    public final CreateOrderRes copy(String str, String str2, String str3, PrePayInfo prePayInfo2) {
        Intrinsics.h(str2, "txnId");
        return new CreateOrderRes(str, str2, str3, prePayInfo2);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CreateOrderRes)) {
            return false;
        }
        CreateOrderRes createOrderRes = (CreateOrderRes) obj;
        if (Intrinsics.c(this.tradingOrderId, createOrderRes.tradingOrderId) && Intrinsics.c(this.txnId, createOrderRes.txnId) && Intrinsics.c(this.webUrl, createOrderRes.webUrl) && Intrinsics.c(this.prePayInfo, createOrderRes.prePayInfo)) {
            return true;
        }
        return false;
    }

    public final PrePayInfo getPrePayInfo() {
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
        String str = this.tradingOrderId;
        int i13 = 0;
        if (str == null) {
            i11 = 0;
        } else {
            i11 = str.hashCode();
        }
        int hashCode = ((i11 * 31) + this.txnId.hashCode()) * 31;
        String str2 = this.webUrl;
        if (str2 == null) {
            i12 = 0;
        } else {
            i12 = str2.hashCode();
        }
        int i14 = (hashCode + i12) * 31;
        PrePayInfo prePayInfo2 = this.prePayInfo;
        if (prePayInfo2 != null) {
            i13 = prePayInfo2.hashCode();
        }
        return i14 + i13;
    }

    public final void setPrePayInfo(PrePayInfo prePayInfo2) {
        this.prePayInfo = prePayInfo2;
    }

    public final void setTradingOrderId(String str) {
        this.tradingOrderId = str;
    }

    public final void setTxnId(String str) {
        Intrinsics.h(str, "<set-?>");
        this.txnId = str;
    }

    public final void setWebUrl(String str) {
        this.webUrl = str;
    }

    public String toString() {
        String str = this.tradingOrderId;
        String str2 = this.txnId;
        String str3 = this.webUrl;
        PrePayInfo prePayInfo2 = this.prePayInfo;
        return "CreateOrderRes(tradingOrderId=" + str + ", txnId=" + str2 + ", webUrl=" + str3 + ", prePayInfo=" + prePayInfo2 + ")";
    }

    public final void writeToParcel(Parcel parcel, int i11) {
        Intrinsics.h(parcel, "dest");
        parcel.writeString(this.tradingOrderId);
        parcel.writeString(this.txnId);
        parcel.writeString(this.webUrl);
        PrePayInfo prePayInfo2 = this.prePayInfo;
        if (prePayInfo2 == null) {
            parcel.writeInt(0);
            return;
        }
        parcel.writeInt(1);
        prePayInfo2.writeToParcel(parcel, i11);
    }
}
