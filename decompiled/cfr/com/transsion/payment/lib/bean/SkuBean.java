/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.payment.lib.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.payment.lib.bean.SkuBean$a;
import com.transsion.payment.lib.bean.SkuCategory;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class SkuBean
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
        SkuBean$a skuBean$a = new SkuBean$a();
        CREATOR = skuBean$a;
    }

    public SkuBean(String string2, String string3, String string4, String string5, String string6, String string7, SkuCategory skuCategory, String string8, String string9) {
        this.skuId = string2;
        this.coin = string3;
        this.currency = string4;
        this.formattedPrice = string5;
        this.countryCode = string6;
        this.price = string7;
        this.category = skuCategory;
        this.duration = string8;
        this.description = string9;
    }

    public /* synthetic */ SkuBean(String string2, String string3, String string4, String string5, String string6, String string7, SkuCategory skuCategory, String string8, String string9, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        SkuCategory skuCategory2;
        int n9 = n8;
        int n10 = n8 & 0x10;
        String string10 = n10 != 0 ? null : string6;
        n10 = n9 & 0x20;
        String string11 = n10 != 0 ? null : string7;
        n10 = n9 & 0x40;
        SkuCategory skuCategory3 = n10 != 0 ? (skuCategory2 = SkuCategory.SkuCategoryOnceRecharge) : skuCategory;
        n10 = n9 & 0x80;
        String string12 = n10 != 0 ? null : string8;
        String string13 = (n9 &= 0x100) != 0 ? null : string9;
        this(string2, string3, string4, string5, string10, string11, skuCategory3, string12, string13);
    }

    public static /* synthetic */ SkuBean copy$default(SkuBean skuBean, String string2, String string3, String string4, String string5, String string6, String string7, SkuCategory skuCategory, String string8, String string9, int n8, Object object) {
        SkuBean skuBean2 = skuBean;
        int n9 = n8;
        int n10 = n8 & 1;
        String string10 = n10 != 0 ? skuBean.skuId : string2;
        int n11 = n9 & 2;
        String string11 = n11 != 0 ? skuBean2.coin : string3;
        int n12 = n9 & 4;
        String string12 = n12 != 0 ? skuBean2.currency : string4;
        int n13 = n9 & 8;
        String string13 = n13 != 0 ? skuBean2.formattedPrice : string5;
        int n14 = n9 & 0x10;
        String string14 = n14 != 0 ? skuBean2.countryCode : string6;
        int n15 = n9 & 0x20;
        String string15 = n15 != 0 ? skuBean2.price : string7;
        int n16 = n9 & 0x40;
        SkuCategory skuCategory2 = n16 != 0 ? skuBean2.category : skuCategory;
        int n17 = n9 & 0x80;
        String string16 = n17 != 0 ? skuBean2.duration : string8;
        String string17 = (n9 &= 0x100) != 0 ? skuBean2.description : string9;
        string2 = string10;
        string3 = string11;
        string4 = string12;
        string5 = string13;
        string6 = string14;
        string7 = string15;
        skuCategory = skuCategory2;
        string8 = string16;
        string9 = string17;
        return skuBean.copy(string10, string11, string12, string13, string14, string15, skuCategory2, string16, string17);
    }

    public final String component1() {
        return this.skuId;
    }

    public final String component2() {
        return this.coin;
    }

    public final String component3() {
        return this.currency;
    }

    public final String component4() {
        return this.formattedPrice;
    }

    public final String component5() {
        return this.countryCode;
    }

    public final String component6() {
        return this.price;
    }

    public final SkuCategory component7() {
        return this.category;
    }

    public final String component8() {
        return this.duration;
    }

    public final String component9() {
        return this.description;
    }

    public final SkuBean copy(String string2, String string3, String string4, String string5, String string6, String string7, SkuCategory skuCategory, String string8, String string9) {
        SkuBean skuBean = new SkuBean(string2, string3, string4, string5, string6, string7, skuCategory, string8, string9);
        return skuBean;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof SkuBean;
        if (!bl2) {
            return false;
        }
        object = (SkuBean)object;
        Object object2 = this.skuId;
        Object object3 = ((SkuBean)object).skuId;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.coin;
        object3 = ((SkuBean)object).coin;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.currency;
        object3 = ((SkuBean)object).currency;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.formattedPrice;
        object3 = ((SkuBean)object).formattedPrice;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.countryCode;
        object3 = ((SkuBean)object).countryCode;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.price;
        object3 = ((SkuBean)object).price;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.category;
        object3 = ((SkuBean)object).category;
        if (object2 != object3) {
            return false;
        }
        object2 = this.duration;
        object3 = ((SkuBean)object).duration;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.description;
        object = ((SkuBean)object).description;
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
        object = this.currency;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.formattedPrice;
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
        String string4 = this.currency;
        String string5 = this.formattedPrice;
        String string6 = this.countryCode;
        String string7 = this.price;
        SkuCategory skuCategory = this.category;
        String string8 = this.duration;
        String string9 = this.description;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SkuBean(skuId=");
        stringBuilder.append(string2);
        stringBuilder.append(", coin=");
        stringBuilder.append(string3);
        stringBuilder.append(", currency=");
        stringBuilder.append(string4);
        stringBuilder.append(", formattedPrice=");
        stringBuilder.append(string5);
        stringBuilder.append(", countryCode=");
        stringBuilder.append(string6);
        stringBuilder.append(", price=");
        stringBuilder.append(string7);
        stringBuilder.append(", category=");
        stringBuilder.append((Object)skuCategory);
        stringBuilder.append(", duration=");
        stringBuilder.append(string8);
        stringBuilder.append(", description=");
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
        object = this.currency;
        parcel.writeString((String)object);
        object = this.formattedPrice;
        parcel.writeString((String)object);
        object = this.countryCode;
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
    }
}

