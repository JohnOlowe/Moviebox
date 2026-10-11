/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.memberapi;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class MemberPriceItem {
    private final String currencySymbol;
    private final String description;
    private final Double discountPrice;
    private final Integer discountRate;
    private final String duration;
    private final Integer memberType;
    private final Double price;
    private final Double priceUnit;
    private final String skuId;

    public MemberPriceItem() {
        this(null, null, null, null, null, null, null, null, null, 511, null);
    }

    public MemberPriceItem(Integer n8, String string2, String string3, String string4, Integer n9, Double d9, Double d10, Double d11, String string5) {
        this.memberType = n8;
        this.description = string2;
        this.duration = string3;
        this.currencySymbol = string4;
        this.discountRate = n9;
        this.discountPrice = d9;
        this.priceUnit = d10;
        this.price = d11;
        this.skuId = string5;
    }

    public /* synthetic */ MemberPriceItem(Integer object, String object2, String string2, String string3, Integer object3, Double number, Double d9, Double d10, String object4, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        Double d11;
        Double d12;
        Double d13;
        Integer n9;
        String string4;
        String string5;
        String string6;
        Integer n10;
        int n11 = n8;
        int n12 = n8 & 1;
        String string7 = null;
        if (n12 != 0) {
            n12 = 0;
            n10 = null;
        } else {
            n10 = object;
        }
        int n13 = n11 & 2;
        if (n13 != 0) {
            n13 = 0;
            string6 = null;
        } else {
            string6 = object2;
        }
        int n14 = n11 & 4;
        if (n14 != 0) {
            n14 = 0;
            string5 = null;
        } else {
            string5 = string2;
        }
        int n15 = n11 & 8;
        if (n15 != 0) {
            n15 = 0;
            string4 = null;
        } else {
            string4 = string3;
        }
        int n16 = n11 & 0x10;
        if (n16 != 0) {
            n16 = 0;
            n9 = null;
        } else {
            n9 = object3;
        }
        int n17 = n11 & 0x20;
        if (n17 != 0) {
            n17 = 0;
            d13 = null;
        } else {
            d13 = number;
        }
        int n18 = n11 & 0x40;
        if (n18 != 0) {
            n18 = 0;
            d12 = null;
        } else {
            d12 = d9;
        }
        int n19 = n11 & 0x80;
        if (n19 != 0) {
            n19 = 0;
            d11 = null;
        } else {
            d11 = d10;
        }
        if ((n11 &= 0x100) == 0) {
            string7 = object4;
        }
        object = this;
        object2 = n10;
        string2 = string6;
        string3 = string5;
        object3 = string4;
        number = n9;
        d9 = d13;
        d10 = d12;
        object4 = d11;
        this(n10, string6, string5, string4, n9, d13, d12, d11, string7);
    }

    public static /* synthetic */ MemberPriceItem copy$default(MemberPriceItem memberPriceItem, Integer n8, String string2, String string3, String string4, Integer n9, Double d9, Double d10, Double d11, String string5, int n10, Object object) {
        MemberPriceItem memberPriceItem2 = memberPriceItem;
        int n11 = n10;
        int n12 = n10 & 1;
        Integer n13 = n12 != 0 ? memberPriceItem.memberType : n8;
        int n14 = n11 & 2;
        String string6 = n14 != 0 ? memberPriceItem2.description : string2;
        int n15 = n11 & 4;
        String string7 = n15 != 0 ? memberPriceItem2.duration : string3;
        int n16 = n11 & 8;
        String string8 = n16 != 0 ? memberPriceItem2.currencySymbol : string4;
        int n17 = n11 & 0x10;
        Integer n18 = n17 != 0 ? memberPriceItem2.discountRate : n9;
        int n19 = n11 & 0x20;
        Double d12 = n19 != 0 ? memberPriceItem2.discountPrice : d9;
        int n20 = n11 & 0x40;
        Double d13 = n20 != 0 ? memberPriceItem2.priceUnit : d10;
        int n21 = n11 & 0x80;
        Double d14 = n21 != 0 ? memberPriceItem2.price : d11;
        String string9 = (n11 &= 0x100) != 0 ? memberPriceItem2.skuId : string5;
        n8 = n13;
        string2 = string6;
        string3 = string7;
        string4 = string8;
        n9 = n18;
        d9 = d12;
        d10 = d13;
        d11 = d14;
        string5 = string9;
        return memberPriceItem.copy(n13, string6, string7, string8, n18, d12, d13, d14, string9);
    }

    public final Integer component1() {
        return this.memberType;
    }

    public final String component2() {
        return this.description;
    }

    public final String component3() {
        return this.duration;
    }

    public final String component4() {
        return this.currencySymbol;
    }

    public final Integer component5() {
        return this.discountRate;
    }

    public final Double component6() {
        return this.discountPrice;
    }

    public final Double component7() {
        return this.priceUnit;
    }

    public final Double component8() {
        return this.price;
    }

    public final String component9() {
        return this.skuId;
    }

    public final MemberPriceItem copy(Integer n8, String string2, String string3, String string4, Integer n9, Double d9, Double d10, Double d11, String string5) {
        MemberPriceItem memberPriceItem = new MemberPriceItem(n8, string2, string3, string4, n9, d9, d10, d11, string5);
        return memberPriceItem;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof MemberPriceItem;
        if (!bl2) {
            return false;
        }
        object = (MemberPriceItem)object;
        Object object2 = this.memberType;
        Object object3 = ((MemberPriceItem)object).memberType;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.description;
        object3 = ((MemberPriceItem)object).description;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.duration;
        object3 = ((MemberPriceItem)object).duration;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.currencySymbol;
        object3 = ((MemberPriceItem)object).currencySymbol;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.discountRate;
        object3 = ((MemberPriceItem)object).discountRate;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.discountPrice;
        object3 = ((MemberPriceItem)object).discountPrice;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.priceUnit;
        object3 = ((MemberPriceItem)object).priceUnit;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.price;
        object3 = ((MemberPriceItem)object).price;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.skuId;
        object = ((MemberPriceItem)object).skuId;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final String getCurrencySymbol() {
        return this.currencySymbol;
    }

    public final String getDescription() {
        return this.description;
    }

    public final Double getDiscountPrice() {
        return this.discountPrice;
    }

    public final Integer getDiscountRate() {
        return this.discountRate;
    }

    public final String getDuration() {
        return this.duration;
    }

    public final Integer getMemberType() {
        return this.memberType;
    }

    public final Double getPrice() {
        return this.price;
    }

    public final Double getPriceUnit() {
        return this.priceUnit;
    }

    public final String getSkuId() {
        return this.skuId;
    }

    public int hashCode() {
        int n8;
        int n9;
        Integer n10 = this.memberType;
        int n11 = 0;
        if (n10 == null) {
            n9 = 0;
            n10 = null;
        } else {
            n9 = ((Object)n10).hashCode();
        }
        n9 *= 31;
        Object object = this.description;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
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
        object = this.currencySymbol;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.discountRate;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.discountPrice;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.priceUnit;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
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
        object = this.skuId;
        if (object != null) {
            n11 = ((String)object).hashCode();
        }
        return n9 + n11;
    }

    public String toString() {
        Integer n8 = this.memberType;
        String string2 = this.description;
        String string3 = this.duration;
        String string4 = this.currencySymbol;
        Integer n9 = this.discountRate;
        Double d9 = this.discountPrice;
        Double d10 = this.priceUnit;
        Double d11 = this.price;
        String string5 = this.skuId;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("MemberPriceItem(memberType=");
        stringBuilder.append(n8);
        stringBuilder.append(", description=");
        stringBuilder.append(string2);
        stringBuilder.append(", duration=");
        stringBuilder.append(string3);
        stringBuilder.append(", currencySymbol=");
        stringBuilder.append(string4);
        stringBuilder.append(", discountRate=");
        stringBuilder.append(n9);
        stringBuilder.append(", discountPrice=");
        stringBuilder.append(d9);
        stringBuilder.append(", priceUnit=");
        stringBuilder.append(d10);
        stringBuilder.append(", price=");
        stringBuilder.append(d11);
        stringBuilder.append(", skuId=");
        stringBuilder.append(string5);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

