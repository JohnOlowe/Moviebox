/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.order.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.shorttv.order.bean.PrePayInfoBean$a;
import kotlin.jvm.internal.Intrinsics;

public final class PrePayInfoBean
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private final String cpFrontPage;
    private final String currency;
    private final String description;
    private final String memo;
    private final String orderId;
    private final Boolean payByLocalCurrency;
    private final Double price;
    private final String referenceNo;
    private final String skuId;

    static {
        PrePayInfoBean$a prePayInfoBean$a = new PrePayInfoBean$a();
        CREATOR = prePayInfoBean$a;
    }

    public PrePayInfoBean(String string2, String string3, String string4, Double d9, String string5, String string6, Boolean bl, String string7, String string8) {
        this.orderId = string2;
        this.skuId = string3;
        this.currency = string4;
        this.price = d9;
        this.description = string5;
        this.cpFrontPage = string6;
        this.payByLocalCurrency = bl;
        this.referenceNo = string7;
        this.memo = string8;
    }

    public static /* synthetic */ PrePayInfoBean copy$default(PrePayInfoBean prePayInfoBean, String string2, String string3, String string4, Double d9, String string5, String string6, Boolean bl, String string7, String string8, int n8, Object object) {
        PrePayInfoBean prePayInfoBean2 = prePayInfoBean;
        int n9 = n8;
        int n10 = n8 & 1;
        String string9 = n10 != 0 ? prePayInfoBean.orderId : string2;
        int n11 = n9 & 2;
        String string10 = n11 != 0 ? prePayInfoBean2.skuId : string3;
        int n12 = n9 & 4;
        String string11 = n12 != 0 ? prePayInfoBean2.currency : string4;
        int n13 = n9 & 8;
        Double d10 = n13 != 0 ? prePayInfoBean2.price : d9;
        int n14 = n9 & 0x10;
        String string12 = n14 != 0 ? prePayInfoBean2.description : string5;
        int n15 = n9 & 0x20;
        String string13 = n15 != 0 ? prePayInfoBean2.cpFrontPage : string6;
        int n16 = n9 & 0x40;
        Boolean bl2 = n16 != 0 ? prePayInfoBean2.payByLocalCurrency : bl;
        int n17 = n9 & 0x80;
        String string14 = n17 != 0 ? prePayInfoBean2.referenceNo : string7;
        String string15 = (n9 &= 0x100) != 0 ? prePayInfoBean2.memo : string8;
        string2 = string9;
        string3 = string10;
        string4 = string11;
        d9 = d10;
        string5 = string12;
        string6 = string13;
        bl = bl2;
        string7 = string14;
        string8 = string15;
        return prePayInfoBean.copy(string9, string10, string11, d10, string12, string13, bl2, string14, string15);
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

    public final PrePayInfoBean copy(String string2, String string3, String string4, Double d9, String string5, String string6, Boolean bl, String string7, String string8) {
        PrePayInfoBean prePayInfoBean = new PrePayInfoBean(string2, string3, string4, d9, string5, string6, bl, string7, string8);
        return prePayInfoBean;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof PrePayInfoBean;
        if (!bl2) {
            return false;
        }
        object = (PrePayInfoBean)object;
        Object object2 = this.orderId;
        Object object3 = ((PrePayInfoBean)object).orderId;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.skuId;
        object3 = ((PrePayInfoBean)object).skuId;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.currency;
        object3 = ((PrePayInfoBean)object).currency;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.price;
        object3 = ((PrePayInfoBean)object).price;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.description;
        object3 = ((PrePayInfoBean)object).description;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.cpFrontPage;
        object3 = ((PrePayInfoBean)object).cpFrontPage;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.payByLocalCurrency;
        object3 = ((PrePayInfoBean)object).payByLocalCurrency;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.referenceNo;
        object3 = ((PrePayInfoBean)object).referenceNo;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.memo;
        object = ((PrePayInfoBean)object).memo;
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
            n8 = object.hashCode();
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
        object = this.cpFrontPage;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.payByLocalCurrency;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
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
        if (object != null) {
            n10 = ((String)object).hashCode();
        }
        return n9 + n10;
    }

    public String toString() {
        String string2 = this.orderId;
        String string3 = this.skuId;
        String string4 = this.currency;
        Double d9 = this.price;
        String string5 = this.description;
        String string6 = this.cpFrontPage;
        Boolean bl = this.payByLocalCurrency;
        String string7 = this.referenceNo;
        String string8 = this.memo;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("PrePayInfoBean(orderId=");
        stringBuilder.append(string2);
        stringBuilder.append(", skuId=");
        stringBuilder.append(string3);
        stringBuilder.append(", currency=");
        stringBuilder.append(string4);
        stringBuilder.append(", price=");
        stringBuilder.append(d9);
        stringBuilder.append(", description=");
        stringBuilder.append(string5);
        stringBuilder.append(", cpFrontPage=");
        stringBuilder.append(string6);
        stringBuilder.append(", payByLocalCurrency=");
        stringBuilder.append(bl);
        stringBuilder.append(", referenceNo=");
        stringBuilder.append(string7);
        stringBuilder.append(", memo=");
        stringBuilder.append(string8);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        Object object = this.orderId;
        parcel.writeString((String)object);
        object = this.skuId;
        parcel.writeString((String)object);
        object = this.currency;
        parcel.writeString((String)object);
        object = this.price;
        int n9 = 1;
        if (object == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            double d9 = (Double)object;
            parcel.writeDouble(d9);
        }
        object = this.description;
        parcel.writeString((String)object);
        object = this.cpFrontPage;
        parcel.writeString((String)object);
        object = this.payByLocalCurrency;
        if (object == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            n8 = ((Boolean)object).booleanValue() ? 1 : 0;
            parcel.writeInt(n8);
        }
        object = this.referenceNo;
        parcel.writeString((String)object);
        object = this.memo;
        parcel.writeString((String)object);
    }
}

