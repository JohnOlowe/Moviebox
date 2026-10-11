package com.transsion.shorttv.order.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u001e\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001Ba\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010!\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0015J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010$\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010\u001aJ\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003Jz\u0010'\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010(J\u0006\u0010)\u001a\u00020*J\u0013\u0010+\u001a\u00020\u000b2\b\u0010,\u001a\u0004\u0018\u00010-HÖ\u0003J\t\u0010.\u001a\u00020*HÖ\u0001J\t\u0010/\u001a\u00020\u0003HÖ\u0001J\u0016\u00100\u001a\u0002012\u0006\u00102\u001a\u0002032\u0006\u00104\u001a\u00020*R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0011R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0011R\u0015\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\n\n\u0002\u0010\u001b\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0011R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0011¨\u00065"}, d2 = {"Lcom/transsion/shorttv/order/bean/PrePayInfoBean;", "Landroid/os/Parcelable;", "orderId", "", "skuId", "currency", "price", "", "description", "cpFrontPage", "payByLocalCurrency", "", "referenceNo", "memo", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;)V", "getOrderId", "()Ljava/lang/String;", "getSkuId", "getCurrency", "getPrice", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getDescription", "getCpFrontPage", "getPayByLocalCurrency", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getReferenceNo", "getMemo", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;)Lcom/transsion/shorttv/order/bean/PrePayInfoBean;", "describeContents", "", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "shortTvLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class PrePayInfoBean implements Parcelable {
    public static final Parcelable.Creator<PrePayInfoBean> CREATOR = new a();
    private final String cpFrontPage;
    private final String currency;
    private final String description;
    private final String memo;
    private final String orderId;
    private final Boolean payByLocalCurrency;
    private final Double price;
    private final String referenceNo;
    private final String skuId;

    /* compiled from: source */
    public static final class a implements Parcelable.Creator {
        /* renamed from: a */
        public final PrePayInfoBean createFromParcel(Parcel parcel) {
            Double d11;
            Boolean bool;
            boolean z10;
            Intrinsics.h(parcel, "parcel");
            String readString = parcel.readString();
            String readString2 = parcel.readString();
            String readString3 = parcel.readString();
            if (parcel.readInt() == 0) {
                d11 = null;
            } else {
                d11 = Double.valueOf(parcel.readDouble());
            }
            String readString4 = parcel.readString();
            String readString5 = parcel.readString();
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
            return new PrePayInfoBean(readString, readString2, readString3, d11, readString4, readString5, bool, parcel.readString(), parcel.readString());
        }

        /* renamed from: b */
        public final PrePayInfoBean[] newArray(int i11) {
            return new PrePayInfoBean[i11];
        }
    }

    public PrePayInfoBean(String str, String str2, String str3, Double d11, String str4, String str5, Boolean bool, String str6, String str7) {
        this.orderId = str;
        this.skuId = str2;
        this.currency = str3;
        this.price = d11;
        this.description = str4;
        this.cpFrontPage = str5;
        this.payByLocalCurrency = bool;
        this.referenceNo = str6;
        this.memo = str7;
    }

    public static /* synthetic */ PrePayInfoBean copy$default(PrePayInfoBean prePayInfoBean, String str, String str2, String str3, Double d11, String str4, String str5, Boolean bool, String str6, String str7, int i11, Object obj) {
        String str8;
        String str9;
        String str10;
        Double d12;
        String str11;
        String str12;
        Boolean bool2;
        String str13;
        String str14;
        PrePayInfoBean prePayInfoBean2 = prePayInfoBean;
        int i12 = i11;
        if ((i12 & 1) != 0) {
            str8 = prePayInfoBean2.orderId;
        } else {
            str8 = str;
        }
        if ((i12 & 2) != 0) {
            str9 = prePayInfoBean2.skuId;
        } else {
            str9 = str2;
        }
        if ((i12 & 4) != 0) {
            str10 = prePayInfoBean2.currency;
        } else {
            str10 = str3;
        }
        if ((i12 & 8) != 0) {
            d12 = prePayInfoBean2.price;
        } else {
            d12 = d11;
        }
        if ((i12 & 16) != 0) {
            str11 = prePayInfoBean2.description;
        } else {
            str11 = str4;
        }
        if ((i12 & 32) != 0) {
            str12 = prePayInfoBean2.cpFrontPage;
        } else {
            str12 = str5;
        }
        if ((i12 & 64) != 0) {
            bool2 = prePayInfoBean2.payByLocalCurrency;
        } else {
            bool2 = bool;
        }
        if ((i12 & 128) != 0) {
            str13 = prePayInfoBean2.referenceNo;
        } else {
            str13 = str6;
        }
        if ((i12 & 256) != 0) {
            str14 = prePayInfoBean2.memo;
        } else {
            str14 = str7;
        }
        return prePayInfoBean.copy(str8, str9, str10, d12, str11, str12, bool2, str13, str14);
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

    public final Double component4() {
        return this.price;
    }

    public final String component5() {
        return this.description;
    }

    public final String component6() {
        return this.cpFrontPage;
    }

    public final Boolean component7() {
        return this.payByLocalCurrency;
    }

    public final String component8() {
        return this.referenceNo;
    }

    public final String component9() {
        return this.memo;
    }

    public final PrePayInfoBean copy(String str, String str2, String str3, Double d11, String str4, String str5, Boolean bool, String str6, String str7) {
        return new PrePayInfoBean(str, str2, str3, d11, str4, str5, bool, str6, str7);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PrePayInfoBean)) {
            return false;
        }
        PrePayInfoBean prePayInfoBean = (PrePayInfoBean) obj;
        if (Intrinsics.c(this.orderId, prePayInfoBean.orderId) && Intrinsics.c(this.skuId, prePayInfoBean.skuId) && Intrinsics.c(this.currency, prePayInfoBean.currency) && Intrinsics.c(this.price, prePayInfoBean.price) && Intrinsics.c(this.description, prePayInfoBean.description) && Intrinsics.c(this.cpFrontPage, prePayInfoBean.cpFrontPage) && Intrinsics.c(this.payByLocalCurrency, prePayInfoBean.payByLocalCurrency) && Intrinsics.c(this.referenceNo, prePayInfoBean.referenceNo) && Intrinsics.c(this.memo, prePayInfoBean.memo)) {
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

    public final Double getPrice() {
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
        Double d11 = this.price;
        if (d11 == null) {
            i14 = 0;
        } else {
            i14 = d11.hashCode();
        }
        int i23 = (i22 + i14) * 31;
        String str4 = this.description;
        if (str4 == null) {
            i15 = 0;
        } else {
            i15 = str4.hashCode();
        }
        int i24 = (i23 + i15) * 31;
        String str5 = this.cpFrontPage;
        if (str5 == null) {
            i16 = 0;
        } else {
            i16 = str5.hashCode();
        }
        int i25 = (i24 + i16) * 31;
        Boolean bool = this.payByLocalCurrency;
        if (bool == null) {
            i17 = 0;
        } else {
            i17 = bool.hashCode();
        }
        int i26 = (i25 + i17) * 31;
        String str6 = this.referenceNo;
        if (str6 == null) {
            i18 = 0;
        } else {
            i18 = str6.hashCode();
        }
        int i27 = (i26 + i18) * 31;
        String str7 = this.memo;
        if (str7 != null) {
            i19 = str7.hashCode();
        }
        return i27 + i19;
    }

    public String toString() {
        String str = this.orderId;
        String str2 = this.skuId;
        String str3 = this.currency;
        Double d11 = this.price;
        String str4 = this.description;
        String str5 = this.cpFrontPage;
        Boolean bool = this.payByLocalCurrency;
        String str6 = this.referenceNo;
        String str7 = this.memo;
        return "PrePayInfoBean(orderId=" + str + ", skuId=" + str2 + ", currency=" + str3 + ", price=" + d11 + ", description=" + str4 + ", cpFrontPage=" + str5 + ", payByLocalCurrency=" + bool + ", referenceNo=" + str6 + ", memo=" + str7 + ")";
    }

    public final void writeToParcel(Parcel parcel, int i11) {
        Intrinsics.h(parcel, "dest");
        parcel.writeString(this.orderId);
        parcel.writeString(this.skuId);
        parcel.writeString(this.currency);
        Double d11 = this.price;
        if (d11 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeDouble(d11.doubleValue());
        }
        parcel.writeString(this.description);
        parcel.writeString(this.cpFrontPage);
        Boolean bool = this.payByLocalCurrency;
        if (bool == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(bool.booleanValue() ? 1 : 0);
        }
        parcel.writeString(this.referenceNo);
        parcel.writeString(this.memo);
    }
}
