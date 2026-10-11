/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.payment.lib.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.payment.lib.bean.PrePayInfo$a;
import kotlin.jvm.internal.Intrinsics;

public final class PrePayInfo
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private String cpFrontPage;
    private String currency;
    private String description;
    private String memo;
    private String orderId;
    private Boolean payByLocalCurrency;
    private String price;
    private String referenceNo;
    private String skuId;

    static {
        PrePayInfo$a prePayInfo$a = new PrePayInfo$a();
        CREATOR = prePayInfo$a;
    }

    public PrePayInfo(String string2, String string3, String string4, String string5, String string6, String string7, String string8, String string9, Boolean bl) {
        this.orderId = string2;
        this.skuId = string3;
        this.currency = string4;
        this.price = string5;
        this.description = string6;
        this.referenceNo = string7;
        this.memo = string8;
        this.cpFrontPage = string9;
        this.payByLocalCurrency = bl;
    }

    public static /* synthetic */ PrePayInfo copy$default(PrePayInfo prePayInfo, String string2, String string3, String string4, String string5, String string6, String string7, String string8, String string9, Boolean bl, int n8, Object object) {
        PrePayInfo prePayInfo2 = prePayInfo;
        int n9 = n8;
        int n10 = n8 & 1;
        String string10 = n10 != 0 ? prePayInfo.orderId : string2;
        int n11 = n9 & 2;
        String string11 = n11 != 0 ? prePayInfo2.skuId : string3;
        int n12 = n9 & 4;
        String string12 = n12 != 0 ? prePayInfo2.currency : string4;
        int n13 = n9 & 8;
        String string13 = n13 != 0 ? prePayInfo2.price : string5;
        int n14 = n9 & 0x10;
        String string14 = n14 != 0 ? prePayInfo2.description : string6;
        int n15 = n9 & 0x20;
        String string15 = n15 != 0 ? prePayInfo2.referenceNo : string7;
        int n16 = n9 & 0x40;
        String string16 = n16 != 0 ? prePayInfo2.memo : string8;
        int n17 = n9 & 0x80;
        String string17 = n17 != 0 ? prePayInfo2.cpFrontPage : string9;
        Boolean bl2 = (n9 &= 0x100) != 0 ? prePayInfo2.payByLocalCurrency : bl;
        string2 = string10;
        string3 = string11;
        string4 = string12;
        string5 = string13;
        string6 = string14;
        string7 = string15;
        string8 = string16;
        string9 = string17;
        bl = bl2;
        return prePayInfo.copy(string10, string11, string12, string13, string14, string15, string16, string17, bl2);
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

    public final PrePayInfo copy(String string2, String string3, String string4, String string5, String string6, String string7, String string8, String string9, Boolean bl) {
        PrePayInfo prePayInfo = new PrePayInfo(string2, string3, string4, string5, string6, string7, string8, string9, bl);
        return prePayInfo;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof PrePayInfo;
        if (!bl2) {
            return false;
        }
        object = (PrePayInfo)object;
        Object object2 = this.orderId;
        String string2 = ((PrePayInfo)object).orderId;
        bl2 = Intrinsics.c(object2, string2);
        if (!bl2) {
            return false;
        }
        object2 = this.skuId;
        string2 = ((PrePayInfo)object).skuId;
        bl2 = Intrinsics.c(object2, string2);
        if (!bl2) {
            return false;
        }
        object2 = this.currency;
        string2 = ((PrePayInfo)object).currency;
        bl2 = Intrinsics.c(object2, string2);
        if (!bl2) {
            return false;
        }
        object2 = this.price;
        string2 = ((PrePayInfo)object).price;
        bl2 = Intrinsics.c(object2, string2);
        if (!bl2) {
            return false;
        }
        object2 = this.description;
        string2 = ((PrePayInfo)object).description;
        bl2 = Intrinsics.c(object2, string2);
        if (!bl2) {
            return false;
        }
        object2 = this.referenceNo;
        string2 = ((PrePayInfo)object).referenceNo;
        bl2 = Intrinsics.c(object2, string2);
        if (!bl2) {
            return false;
        }
        object2 = this.memo;
        string2 = ((PrePayInfo)object).memo;
        bl2 = Intrinsics.c(object2, string2);
        if (!bl2) {
            return false;
        }
        object2 = this.cpFrontPage;
        string2 = ((PrePayInfo)object).cpFrontPage;
        bl2 = Intrinsics.c(object2, string2);
        if (!bl2) {
            return false;
        }
        object2 = this.payByLocalCurrency;
        object = ((PrePayInfo)object).payByLocalCurrency;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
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
        int n8;
        int n9;
        String string2 = this.orderId;
        int n10 = 0;
        if (string2 == null) {
            n9 = 0;
            string2 = null;
        } else {
            n9 = string2.hashCode();
        }
        n9 *= 31;
        Object object = this.skuId;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.currency;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.price;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.description;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.referenceNo;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.memo;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.cpFrontPage;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.payByLocalCurrency;
        if (object != null) {
            n10 = object.hashCode();
        }
        return n9 + n10;
    }

    public final void setCpFrontPage(String string2) {
        this.cpFrontPage = string2;
    }

    public final void setCurrency(String string2) {
        this.currency = string2;
    }

    public final void setDescription(String string2) {
        this.description = string2;
    }

    public final void setMemo(String string2) {
        this.memo = string2;
    }

    public final void setOrderId(String string2) {
        this.orderId = string2;
    }

    public final void setPayByLocalCurrency(Boolean bl) {
        this.payByLocalCurrency = bl;
    }

    public final void setPrice(String string2) {
        this.price = string2;
    }

    public final void setReferenceNo(String string2) {
        this.referenceNo = string2;
    }

    public final void setSkuId(String string2) {
        this.skuId = string2;
    }

    public String toString() {
        String string2 = this.orderId;
        String string3 = this.skuId;
        String string4 = this.currency;
        String string5 = this.price;
        String string6 = this.description;
        String string7 = this.referenceNo;
        String string8 = this.memo;
        String string9 = this.cpFrontPage;
        Boolean bl = this.payByLocalCurrency;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("PrePayInfo(orderId=");
        stringBuilder.append(string2);
        stringBuilder.append(", skuId=");
        stringBuilder.append(string3);
        stringBuilder.append(", currency=");
        stringBuilder.append(string4);
        stringBuilder.append(", price=");
        stringBuilder.append(string5);
        stringBuilder.append(", description=");
        stringBuilder.append(string6);
        stringBuilder.append(", referenceNo=");
        stringBuilder.append(string7);
        stringBuilder.append(", memo=");
        stringBuilder.append(string8);
        stringBuilder.append(", cpFrontPage=");
        stringBuilder.append(string9);
        stringBuilder.append(", payByLocalCurrency=");
        stringBuilder.append(bl);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    /*
     * Enabled aggressive block sorting
     */
    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        Object object = this.orderId;
        parcel.writeString((String)object);
        object = this.skuId;
        parcel.writeString((String)object);
        object = this.currency;
        parcel.writeString((String)object);
        object = this.price;
        parcel.writeString((String)object);
        object = this.description;
        parcel.writeString((String)object);
        object = this.referenceNo;
        parcel.writeString((String)object);
        object = this.memo;
        parcel.writeString((String)object);
        object = this.cpFrontPage;
        parcel.writeString((String)object);
        object = this.payByLocalCurrency;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            int n9 = 1;
            parcel.writeInt(n9);
            n8 = ((Boolean)object).booleanValue() ? 1 : 0;
        }
        parcel.writeInt(n8);
    }
}

