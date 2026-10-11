package com.transsion.payment.lib.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b%\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001Ba\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\r\u0010\u000eJ\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010.\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0002\u0010\"Jz\u0010/\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\fHÆ\u0001¢\u0006\u0002\u00100J\u0006\u00101\u001a\u000202J\u0013\u00103\u001a\u00020\f2\b\u00104\u001a\u0004\u0018\u000105HÖ\u0003J\t\u00106\u001a\u000202HÖ\u0001J\t\u00107\u001a\u00020\u0003HÖ\u0001J\u0016\u00108\u001a\u0002092\u0006\u0010:\u001a\u00020;2\u0006\u0010<\u001a\u000202R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0010\"\u0004\b\u0014\u0010\u0012R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0010\"\u0004\b\u0016\u0010\u0012R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0010\"\u0004\b\u0018\u0010\u0012R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0010\"\u0004\b\u001a\u0010\u0012R\u001c\u0010\b\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0010\"\u0004\b\u001c\u0010\u0012R\u001c\u0010\t\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0010\"\u0004\b\u001e\u0010\u0012R\u001c\u0010\n\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0010\"\u0004\b \u0010\u0012R\u001e\u0010\u000b\u001a\u0004\u0018\u00010\fX\u000e¢\u0006\u0010\n\u0002\u0010%\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$¨\u0006="}, d2 = {"Lcom/transsion/payment/lib/bean/PrePayInfo;", "Landroid/os/Parcelable;", "orderId", "", "skuId", "currency", "price", "description", "referenceNo", "memo", "cpFrontPage", "payByLocalCurrency", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V", "getOrderId", "()Ljava/lang/String;", "setOrderId", "(Ljava/lang/String;)V", "getSkuId", "setSkuId", "getCurrency", "setCurrency", "getPrice", "setPrice", "getDescription", "setDescription", "getReferenceNo", "setReferenceNo", "getMemo", "setMemo", "getCpFrontPage", "setCpFrontPage", "getPayByLocalCurrency", "()Ljava/lang/Boolean;", "setPayByLocalCurrency", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)Lcom/transsion/payment/lib/bean/PrePayInfo;", "describeContents", "", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "LibPayment_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class PrePayInfo implements Parcelable {
    public static final Parcelable.Creator<PrePayInfo> CREATOR = new a();
    private String cpFrontPage;
    private String currency;
    private String description;
    private String memo;
    private String orderId;
    private Boolean payByLocalCurrency;
    private String price;
    private String referenceNo;
    private String skuId;

    /* compiled from: source */
    public static final class a implements Parcelable.Creator {
        /* renamed from: a */
        public final PrePayInfo createFromParcel(Parcel parcel) {
            boolean z10;
            Boolean valueOf;
            Intrinsics.h(parcel, "parcel");
            String readString = parcel.readString();
            String readString2 = parcel.readString();
            String readString3 = parcel.readString();
            String readString4 = parcel.readString();
            String readString5 = parcel.readString();
            String readString6 = parcel.readString();
            String readString7 = parcel.readString();
            String readString8 = parcel.readString();
            if (parcel.readInt() == 0) {
                valueOf = null;
            } else {
                if (parcel.readInt() != 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                valueOf = Boolean.valueOf(z10);
            }
            return new PrePayInfo(readString, readString2, readString3, readString4, readString5, readString6, readString7, readString8, valueOf);
        }

        /* renamed from: b */
        public final PrePayInfo[] newArray(int i11) {
            return new PrePayInfo[i11];
        }
    }

    public PrePayInfo(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, Boolean bool) {
        this.orderId = str;
        this.skuId = str2;
        this.currency = str3;
        this.price = str4;
        this.description = str5;
        this.referenceNo = str6;
        this.memo = str7;
        this.cpFrontPage = str8;
        this.payByLocalCurrency = bool;
    }

    public static /* synthetic */ PrePayInfo copy$default(PrePayInfo prePayInfo, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, Boolean bool, int i11, Object obj) {
        String str9;
        String str10;
        String str11;
        String str12;
        String str13;
        String str14;
        String str15;
        String str16;
        Boolean bool2;
        PrePayInfo prePayInfo2 = prePayInfo;
        int i12 = i11;
        if ((i12 & 1) != 0) {
            str9 = prePayInfo2.orderId;
        } else {
            str9 = str;
        }
        if ((i12 & 2) != 0) {
            str10 = prePayInfo2.skuId;
        } else {
            str10 = str2;
        }
        if ((i12 & 4) != 0) {
            str11 = prePayInfo2.currency;
        } else {
            str11 = str3;
        }
        if ((i12 & 8) != 0) {
            str12 = prePayInfo2.price;
        } else {
            str12 = str4;
        }
        if ((i12 & 16) != 0) {
            str13 = prePayInfo2.description;
        } else {
            str13 = str5;
        }
        if ((i12 & 32) != 0) {
            str14 = prePayInfo2.referenceNo;
        } else {
            str14 = str6;
        }
        if ((i12 & 64) != 0) {
            str15 = prePayInfo2.memo;
        } else {
            str15 = str7;
        }
        if ((i12 & 128) != 0) {
            str16 = prePayInfo2.cpFrontPage;
        } else {
            str16 = str8;
        }
        if ((i12 & 256) != 0) {
            bool2 = prePayInfo2.payByLocalCurrency;
        } else {
            bool2 = bool;
        }
        return prePayInfo.copy(str9, str10, str11, str12, str13, str14, str15, str16, bool2);
    }

    public final String component1() {
        return this.orderId;
    }

    public final String component2() {
        return this.skuId;
    }

    public final String component3() {
        return this.currency;
    }

    public final String component4() {
        return this.price;
    }

    public final String component5() {
        return this.description;
    }

    public final String component6() {
        return this.referenceNo;
    }

    public final String component7() {
        return this.memo;
    }

    public final String component8() {
        return this.cpFrontPage;
    }

    public final Boolean component9() {
        return this.payByLocalCurrency;
    }

    public final PrePayInfo copy(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, Boolean bool) {
        return new PrePayInfo(str, str2, str3, str4, str5, str6, str7, str8, bool);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PrePayInfo)) {
            return false;
        }
        PrePayInfo prePayInfo = (PrePayInfo) obj;
        if (Intrinsics.c(this.orderId, prePayInfo.orderId) && Intrinsics.c(this.skuId, prePayInfo.skuId) && Intrinsics.c(this.currency, prePayInfo.currency) && Intrinsics.c(this.price, prePayInfo.price) && Intrinsics.c(this.description, prePayInfo.description) && Intrinsics.c(this.referenceNo, prePayInfo.referenceNo) && Intrinsics.c(this.memo, prePayInfo.memo) && Intrinsics.c(this.cpFrontPage, prePayInfo.cpFrontPage) && Intrinsics.c(this.payByLocalCurrency, prePayInfo.payByLocalCurrency)) {
            return true;
        }
        return false;
    }

    public final String getCpFrontPage() {
        return this.cpFrontPage;
    }

    public final String getCurrency() {
        return this.currency;
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getMemo() {
        return this.memo;
    }

    public final String getOrderId() {
        return this.orderId;
    }

    public final Boolean getPayByLocalCurrency() {
        return this.payByLocalCurrency;
    }

    public final String getPrice() {
        return this.price;
    }

    public final String getReferenceNo() {
        return this.referenceNo;
    }

    public final String getSkuId() {
        return this.skuId;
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
        String str = this.orderId;
        int i19 = 0;
        if (str == null) {
            i11 = 0;
        } else {
            i11 = str.hashCode();
        }
        int i20 = i11 * 31;
        String str2 = this.skuId;
        if (str2 == null) {
            i12 = 0;
        } else {
            i12 = str2.hashCode();
        }
        int i21 = (i20 + i12) * 31;
        String str3 = this.currency;
        if (str3 == null) {
            i13 = 0;
        } else {
            i13 = str3.hashCode();
        }
        int i22 = (i21 + i13) * 31;
        String str4 = this.price;
        if (str4 == null) {
            i14 = 0;
        } else {
            i14 = str4.hashCode();
        }
        int i23 = (i22 + i14) * 31;
        String str5 = this.description;
        if (str5 == null) {
            i15 = 0;
        } else {
            i15 = str5.hashCode();
        }
        int i24 = (i23 + i15) * 31;
        String str6 = this.referenceNo;
        if (str6 == null) {
            i16 = 0;
        } else {
            i16 = str6.hashCode();
        }
        int i25 = (i24 + i16) * 31;
        String str7 = this.memo;
        if (str7 == null) {
            i17 = 0;
        } else {
            i17 = str7.hashCode();
        }
        int i26 = (i25 + i17) * 31;
        String str8 = this.cpFrontPage;
        if (str8 == null) {
            i18 = 0;
        } else {
            i18 = str8.hashCode();
        }
        int i27 = (i26 + i18) * 31;
        Boolean bool = this.payByLocalCurrency;
        if (bool != null) {
            i19 = bool.hashCode();
        }
        return i27 + i19;
    }

    public final void setCpFrontPage(String str) {
        this.cpFrontPage = str;
    }

    public final void setCurrency(String str) {
        this.currency = str;
    }

    public final void setDescription(String str) {
        this.description = str;
    }

    public final void setMemo(String str) {
        this.memo = str;
    }

    public final void setOrderId(String str) {
        this.orderId = str;
    }

    public final void setPayByLocalCurrency(Boolean bool) {
        this.payByLocalCurrency = bool;
    }

    public final void setPrice(String str) {
        this.price = str;
    }

    public final void setReferenceNo(String str) {
        this.referenceNo = str;
    }

    public final void setSkuId(String str) {
        this.skuId = str;
    }

    public String toString() {
        String str = this.orderId;
        String str2 = this.skuId;
        String str3 = this.currency;
        String str4 = this.price;
        String str5 = this.description;
        String str6 = this.referenceNo;
        String str7 = this.memo;
        String str8 = this.cpFrontPage;
        Boolean bool = this.payByLocalCurrency;
        return "PrePayInfo(orderId=" + str + ", skuId=" + str2 + ", currency=" + str3 + ", price=" + str4 + ", description=" + str5 + ", referenceNo=" + str6 + ", memo=" + str7 + ", cpFrontPage=" + str8 + ", payByLocalCurrency=" + bool + ")";
    }

    public final void writeToParcel(Parcel parcel, int i11) {
        boolean booleanValue;
        Intrinsics.h(parcel, "dest");
        parcel.writeString(this.orderId);
        parcel.writeString(this.skuId);
        parcel.writeString(this.currency);
        parcel.writeString(this.price);
        parcel.writeString(this.description);
        parcel.writeString(this.referenceNo);
        parcel.writeString(this.memo);
        parcel.writeString(this.cpFrontPage);
        Boolean bool = this.payByLocalCurrency;
        if (bool == null) {
            booleanValue = false;
        } else {
            parcel.writeInt(1);
            booleanValue = bool.booleanValue();
        }
        parcel.writeInt(booleanValue ? 1 : 0);
    }
}
