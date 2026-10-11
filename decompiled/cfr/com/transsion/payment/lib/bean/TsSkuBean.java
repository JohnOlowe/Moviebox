/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.payment.lib.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.payment.lib.bean.SkuCategory;
import com.transsion.payment.lib.bean.TsSkuBean$a;
import kotlin.jvm.internal.Intrinsics;

public final class TsSkuBean
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private SkuCategory category;
    private String coin;
    private String countryCode;
    private String currency;
    private String description;
    private String duration;
    private String formattedPrice;
    private String price;
    private String skuId;

    static {
        TsSkuBean$a tsSkuBean$a = new TsSkuBean$a();
        CREATOR = tsSkuBean$a;
    }

    public TsSkuBean(String string2, String string3, String string4, String string5, String string6, SkuCategory skuCategory, String string7, String string8, String string9) {
        this.skuId = string2;
        this.coin = string3;
        this.countryCode = string4;
        this.currency = string5;
        this.price = string6;
        this.category = skuCategory;
        this.duration = string7;
        this.description = string8;
        this.formattedPrice = string9;
    }

    public static /* synthetic */ TsSkuBean copy$default(TsSkuBean tsSkuBean, String string2, String string3, String string4, String string5, String string6, SkuCategory skuCategory, String string7, String string8, String string9, int n8, Object object) {
        TsSkuBean tsSkuBean2 = tsSkuBean;
        int n9 = n8;
        int n10 = n8 & 1;
        String string10 = n10 != 0 ? tsSkuBean.skuId : string2;
        int n11 = n9 & 2;
        String string11 = n11 != 0 ? tsSkuBean2.coin : string3;
        int n12 = n9 & 4;
        String string12 = n12 != 0 ? tsSkuBean2.countryCode : string4;
        int n13 = n9 & 8;
        String string13 = n13 != 0 ? tsSkuBean2.currency : string5;
        int n14 = n9 & 0x10;
        String string14 = n14 != 0 ? tsSkuBean2.price : string6;
        int n15 = n9 & 0x20;
        SkuCategory skuCategory2 = n15 != 0 ? tsSkuBean2.category : skuCategory;
        int n16 = n9 & 0x40;
        String string15 = n16 != 0 ? tsSkuBean2.duration : string7;
        int n17 = n9 & 0x80;
        String string16 = n17 != 0 ? tsSkuBean2.description : string8;
        String string17 = (n9 &= 0x100) != 0 ? tsSkuBean2.formattedPrice : string9;
        string2 = string10;
        string3 = string11;
        string4 = string12;
        string5 = string13;
        string6 = string14;
        skuCategory = skuCategory2;
        string7 = string15;
        string8 = string16;
        string9 = string17;
        return tsSkuBean.copy(string10, string11, string12, string13, string14, skuCategory2, string15, string16, string17);
    }

    public final String component1() {
        return this.skuId;
    }

    public final String component2() {
        return this.coin;
    }

    public final String component3() {
        return this.countryCode;
    }

    public final String component4() {
        return this.currency;
    }

    public final String component5() {
        return this.price;
    }

    public final SkuCategory component6() {
        return this.category;
    }

    public final String component7() {
        return this.duration;
    }

    public final String component8() {
        return this.description;
    }

    public final String component9() {
        return this.formattedPrice;
    }

    public final TsSkuBean copy(String string2, String string3, String string4, String string5, String string6, SkuCategory skuCategory, String string7, String string8, String string9) {
        TsSkuBean tsSkuBean = new TsSkuBean(string2, string3, string4, string5, string6, skuCategory, string7, string8, string9);
        return tsSkuBean;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof TsSkuBean;
        if (!bl2) {
            return false;
        }
        object = (TsSkuBean)object;
        Object object2 = this.skuId;
        Object object3 = ((TsSkuBean)object).skuId;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.coin;
        object3 = ((TsSkuBean)object).coin;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.countryCode;
        object3 = ((TsSkuBean)object).countryCode;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.currency;
        object3 = ((TsSkuBean)object).currency;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.price;
        object3 = ((TsSkuBean)object).price;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.category;
        object3 = ((TsSkuBean)object).category;
        if (object2 != object3) {
            return false;
        }
        object2 = this.duration;
        object3 = ((TsSkuBean)object).duration;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.description;
        object3 = ((TsSkuBean)object).description;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.formattedPrice;
        object = ((TsSkuBean)object).formattedPrice;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final SkuCategory getCategory() {
        return this.category;
    }

    public final String getCoin() {
        return this.coin;
    }

    public final String getCountryCode() {
        return this.countryCode;
    }

    public final String getCurrency() {
        return this.currency;
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getDuration() {
        return this.duration;
    }

    public final String getFormattedPrice() {
        return this.formattedPrice;
    }

    public final String getPrice() {
        return this.price;
    }

    public final String getSkuId() {
        return this.skuId;
    }

    public int hashCode() {
        int n8;
        int n9;
        String string2 = this.skuId;
        int n10 = 0;
        if (string2 == null) {
            n9 = 0;
            string2 = null;
        } else {
            n9 = string2.hashCode();
        }
        n9 *= 31;
        Object object = this.coin;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.countryCode;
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
        object = this.category;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.duration;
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
        object = this.formattedPrice;
        if (object != null) {
            n10 = ((String)object).hashCode();
        }
        return n9 + n10;
    }

    public final void setCategory(SkuCategory skuCategory) {
        this.category = skuCategory;
    }

    public final void setCoin(String string2) {
        this.coin = string2;
    }

    public final void setCountryCode(String string2) {
        this.countryCode = string2;
    }

    public final void setCurrency(String string2) {
        this.currency = string2;
    }

    public final void setDescription(String string2) {
        this.description = string2;
    }

    public final void setDuration(String string2) {
        this.duration = string2;
    }

    public final void setFormattedPrice(String string2) {
        this.formattedPrice = string2;
    }

    public final void setPrice(String string2) {
        this.price = string2;
    }

    public final void setSkuId(String string2) {
        this.skuId = string2;
    }

    public String toString() {
        String string2 = this.skuId;
        String string3 = this.coin;
        String string4 = this.countryCode;
        String string5 = this.currency;
        String string6 = this.price;
        SkuCategory skuCategory = this.category;
        String string7 = this.duration;
        String string8 = this.description;
        String string9 = this.formattedPrice;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("TsSkuBean(skuId=");
        stringBuilder.append(string2);
        stringBuilder.append(", coin=");
        stringBuilder.append(string3);
        stringBuilder.append(", countryCode=");
        stringBuilder.append(string4);
        stringBuilder.append(", currency=");
        stringBuilder.append(string5);
        stringBuilder.append(", price=");
        stringBuilder.append(string6);
        stringBuilder.append(", category=");
        stringBuilder.append((Object)skuCategory);
        stringBuilder.append(", duration=");
        stringBuilder.append(string7);
        stringBuilder.append(", description=");
        stringBuilder.append(string8);
        stringBuilder.append(", formattedPrice=");
        stringBuilder.append(string9);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        Object object = this.skuId;
        parcel.writeString((String)object);
        object = this.coin;
        parcel.writeString((String)object);
        object = this.countryCode;
        parcel.writeString((String)object);
        object = this.currency;
        parcel.writeString((String)object);
        object = this.price;
        parcel.writeString((String)object);
        object = this.category;
        if (object == null) {
            object = null;
            parcel.writeInt(0);
        } else {
            int n9 = 1;
            parcel.writeInt(n9);
            object = ((Enum)object).name();
            parcel.writeString((String)object);
        }
        object = this.duration;
        parcel.writeString((String)object);
        object = this.description;
        parcel.writeString((String)object);
        object = this.formattedPrice;
        parcel.writeString((String)object);
    }
}

