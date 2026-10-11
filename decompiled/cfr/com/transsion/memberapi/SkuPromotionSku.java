/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.memberapi;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class SkuPromotionSku {
    private final String bizType;
    private final String category;
    private final String coin;
    private final String countryCode;
    private final String currency;
    private final String currencySymbol;
    private final String description;
    private final Double discountPrice;
    private final Integer discountRate;
    private final String duration;
    private final String durationCount;
    private final String durationUnitDesc;
    private final String formattedPrice;
    private final String hotIcon;
    private final Double price;
    private final Double priceUnit;
    private final String skuId;
    private final String subDescription;
    private final String title;
    private final Integer vipLevel;

    public SkuPromotionSku() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048575, null);
    }

    public SkuPromotionSku(String string2, String string3, String string4, Double d9, String string5, String string6, String string7, String string8, String string9, String string10, String string11, String string12, String string13, Double d10, String string14, String string15, String string16, Double d11, Integer n8, Integer n9) {
        this.skuId = string2;
        this.countryCode = string3;
        this.currency = string4;
        this.price = d9;
        this.category = string5;
        this.coin = string6;
        this.duration = string7;
        this.formattedPrice = string8;
        this.description = string9;
        this.subDescription = string10;
        this.durationUnitDesc = string11;
        this.durationCount = string12;
        this.currencySymbol = string13;
        this.priceUnit = d10;
        this.bizType = string14;
        this.title = string15;
        this.hotIcon = string16;
        this.discountPrice = d11;
        this.discountRate = n8;
        this.vipLevel = n9;
    }

    public /* synthetic */ SkuPromotionSku(String object, String string2, String string3, Double object2, String object3, String string4, String string5, String string6, String string7, String string8, String string9, String string10, String string11, Double object4, String object5, String string12, String string13, Double object6, Integer number, Integer n8, int n9, DefaultConstructorMarker defaultConstructorMarker) {
        Integer n10;
        Integer n11;
        Double d9;
        String string14;
        String string15;
        String string16;
        Double d10;
        String string17;
        String string18;
        String string19;
        String string20;
        String string21;
        String string22;
        String string23;
        String string24;
        String string25;
        Double d11;
        String string26;
        String string27;
        String string28;
        int n12 = n9;
        int n13 = n9 & 1;
        if (n13 != 0) {
            n13 = 0;
            string28 = null;
        } else {
            string28 = object;
        }
        int n14 = n12 & 2;
        if (n14 != 0) {
            n14 = 0;
            string27 = null;
        } else {
            string27 = string2;
        }
        int n15 = n12 & 4;
        if (n15 != 0) {
            n15 = 0;
            string26 = null;
        } else {
            string26 = string3;
        }
        int n16 = n12 & 8;
        if (n16 != 0) {
            n16 = 0;
            d11 = null;
        } else {
            d11 = object2;
        }
        int n17 = n12 & 0x10;
        if (n17 != 0) {
            n17 = 0;
            string25 = null;
        } else {
            string25 = object3;
        }
        int n18 = n12 & 0x20;
        if (n18 != 0) {
            n18 = 0;
            string24 = null;
        } else {
            string24 = string4;
        }
        int n19 = n12 & 0x40;
        if (n19 != 0) {
            n19 = 0;
            string23 = null;
        } else {
            string23 = string5;
        }
        int n20 = n12 & 0x80;
        if (n20 != 0) {
            n20 = 0;
            string22 = null;
        } else {
            string22 = string6;
        }
        int n21 = n12 & 0x100;
        if (n21 != 0) {
            n21 = 0;
            string21 = null;
        } else {
            string21 = string7;
        }
        int n22 = n12 & 0x200;
        if (n22 != 0) {
            n22 = 0;
            string20 = null;
        } else {
            string20 = string8;
        }
        int n23 = n12 & 0x400;
        if (n23 != 0) {
            n23 = 0;
            string19 = null;
        } else {
            string19 = string9;
        }
        int n24 = n12 & 0x800;
        if (n24 != 0) {
            n24 = 0;
            string18 = null;
        } else {
            string18 = string10;
        }
        int n25 = n12 & 0x1000;
        if (n25 != 0) {
            n25 = 0;
            string17 = null;
        } else {
            string17 = string11;
        }
        int n26 = n12 & 0x2000;
        if (n26 != 0) {
            n26 = 0;
            d10 = null;
        } else {
            d10 = object4;
        }
        int n27 = n12 & 0x4000;
        if (n27 != 0) {
            n27 = 0;
            string16 = null;
        } else {
            string16 = object5;
        }
        int n28 = n12 & 0x8000;
        if (n28 != 0) {
            n28 = 0;
            string15 = null;
        } else {
            string15 = string12;
        }
        int n29 = n12 & 0x10000;
        if (n29 != 0) {
            n29 = 0;
            string14 = null;
        } else {
            string14 = string13;
        }
        int n30 = n12 & 0x20000;
        if (n30 != 0) {
            n30 = 0;
            d9 = null;
        } else {
            d9 = object6;
        }
        int n31 = n12 & 0x40000;
        if (n31 != 0) {
            n31 = 0;
            n11 = null;
        } else {
            n11 = number;
        }
        int n32 = 524288;
        if ((n12 &= n32) != 0) {
            n12 = 0;
            n10 = null;
        } else {
            n10 = n8;
        }
        object = this;
        string2 = string28;
        string3 = string27;
        object2 = string26;
        object3 = d11;
        string4 = string25;
        string5 = string24;
        string6 = string23;
        string7 = string22;
        string8 = string21;
        string9 = string20;
        string10 = string19;
        string11 = string18;
        object4 = string17;
        object5 = d10;
        string12 = string16;
        string13 = string15;
        object6 = string14;
        number = d9;
        n8 = n11;
        this(string28, string27, string26, d11, string25, string24, string23, string22, string21, string20, string19, string18, string17, d10, string16, string15, string14, d9, n11, n10);
    }

    public static /* synthetic */ SkuPromotionSku copy$default(SkuPromotionSku skuPromotionSku, String string2, String string3, String string4, Double d9, String string5, String string6, String string7, String string8, String string9, String string10, String string11, String string12, String string13, Double d10, String object, String object2, String object3, Double object4, Integer object5, Integer n8, int n9, Object object6) {
        SkuPromotionSku skuPromotionSku2 = skuPromotionSku;
        int n10 = n9;
        int n11 = n9 & 1;
        String string14 = n11 != 0 ? skuPromotionSku.skuId : string2;
        int n12 = n10 & 2;
        String string15 = n12 != 0 ? skuPromotionSku2.countryCode : string3;
        int n13 = n10 & 4;
        String string16 = n13 != 0 ? skuPromotionSku2.currency : string4;
        int n14 = n10 & 8;
        Double d11 = n14 != 0 ? skuPromotionSku2.price : d9;
        int n15 = n10 & 0x10;
        String string17 = n15 != 0 ? skuPromotionSku2.category : string5;
        int n16 = n10 & 0x20;
        String string18 = n16 != 0 ? skuPromotionSku2.coin : string6;
        int n17 = n10 & 0x40;
        String string19 = n17 != 0 ? skuPromotionSku2.duration : string7;
        int n18 = n10 & 0x80;
        String string20 = n18 != 0 ? skuPromotionSku2.formattedPrice : string8;
        int n19 = n10 & 0x100;
        String string21 = n19 != 0 ? skuPromotionSku2.description : string9;
        int n20 = n10 & 0x200;
        String string22 = n20 != 0 ? skuPromotionSku2.subDescription : string10;
        int n21 = n10 & 0x400;
        String string23 = n21 != 0 ? skuPromotionSku2.durationUnitDesc : string11;
        int n22 = n10 & 0x800;
        String string24 = n22 != 0 ? skuPromotionSku2.durationCount : string12;
        int n23 = n10 & 0x1000;
        String string25 = n23 != 0 ? skuPromotionSku2.currencySymbol : string13;
        int n24 = n10 & 0x2000;
        Object object7 = n24 != 0 ? skuPromotionSku2.priceUnit : d10;
        d10 = object7;
        n24 = n10 & 0x4000;
        object7 = n24 != 0 ? skuPromotionSku2.bizType : object;
        int n25 = n10 & 0x8000;
        object = object7;
        object7 = n25 != 0 ? skuPromotionSku2.title : object2;
        n25 = n10 & 0x10000;
        object2 = object7;
        object7 = n25 != 0 ? skuPromotionSku2.hotIcon : object3;
        n25 = n10 & 0x20000;
        object3 = object7;
        object7 = n25 != 0 ? skuPromotionSku2.discountPrice : object4;
        n25 = n10 & 0x40000;
        object4 = object7;
        object7 = n25 != 0 ? skuPromotionSku2.discountRate : object5;
        n25 = 524288;
        Integer n26 = (n10 &= n25) != 0 ? skuPromotionSku2.vipLevel : n8;
        string2 = string14;
        string3 = string15;
        string4 = string16;
        d9 = d11;
        string5 = string17;
        string6 = string18;
        string7 = string19;
        string8 = string20;
        string9 = string21;
        string10 = string22;
        string11 = string23;
        string12 = string24;
        string13 = string25;
        object5 = object7;
        n8 = n26;
        return skuPromotionSku.copy(string14, string15, string16, d11, string17, string18, string19, string20, string21, string22, string23, string24, string25, d10, (String)object, (String)object2, (String)object3, (Double)object4, (Integer)object7, n26);
    }

    public final String component1() {
        return this.skuId;
    }

    public final String component10() {
        return this.subDescription;
    }

    public final String component11() {
        return this.durationUnitDesc;
    }

    public final String component12() {
        return this.durationCount;
    }

    public final String component13() {
        return this.currencySymbol;
    }

    public final Double component14() {
        return this.priceUnit;
    }

    public final String component15() {
        return this.bizType;
    }

    public final String component16() {
        return this.title;
    }

    public final String component17() {
        return this.hotIcon;
    }

    public final Double component18() {
        return this.discountPrice;
    }

    public final Integer component19() {
        return this.discountRate;
    }

    public final String component2() {
        return this.countryCode;
    }

    public final Integer component20() {
        return this.vipLevel;
    }

    public final String component3() {
        return this.currency;
    }

    public final Double component4() {
        return this.price;
    }

    public final String component5() {
        return this.category;
    }

    public final String component6() {
        return this.coin;
    }

    public final String component7() {
        return this.duration;
    }

    public final String component8() {
        return this.formattedPrice;
    }

    public final String component9() {
        return this.description;
    }

    public final SkuPromotionSku copy(String string2, String string3, String string4, Double d9, String string5, String string6, String string7, String string8, String string9, String string10, String string11, String string12, String string13, Double d10, String string14, String string15, String string16, Double d11, Integer n8, Integer n9) {
        SkuPromotionSku skuPromotionSku = new SkuPromotionSku(string2, string3, string4, d9, string5, string6, string7, string8, string9, string10, string11, string12, string13, d10, string14, string15, string16, d11, n8, n9);
        return skuPromotionSku;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof SkuPromotionSku;
        if (!bl2) {
            return false;
        }
        object = (SkuPromotionSku)object;
        Object object2 = this.skuId;
        Object object3 = ((SkuPromotionSku)object).skuId;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.countryCode;
        object3 = ((SkuPromotionSku)object).countryCode;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.currency;
        object3 = ((SkuPromotionSku)object).currency;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.price;
        object3 = ((SkuPromotionSku)object).price;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.category;
        object3 = ((SkuPromotionSku)object).category;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.coin;
        object3 = ((SkuPromotionSku)object).coin;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.duration;
        object3 = ((SkuPromotionSku)object).duration;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.formattedPrice;
        object3 = ((SkuPromotionSku)object).formattedPrice;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.description;
        object3 = ((SkuPromotionSku)object).description;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.subDescription;
        object3 = ((SkuPromotionSku)object).subDescription;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.durationUnitDesc;
        object3 = ((SkuPromotionSku)object).durationUnitDesc;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.durationCount;
        object3 = ((SkuPromotionSku)object).durationCount;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.currencySymbol;
        object3 = ((SkuPromotionSku)object).currencySymbol;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.priceUnit;
        object3 = ((SkuPromotionSku)object).priceUnit;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.bizType;
        object3 = ((SkuPromotionSku)object).bizType;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.title;
        object3 = ((SkuPromotionSku)object).title;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.hotIcon;
        object3 = ((SkuPromotionSku)object).hotIcon;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.discountPrice;
        object3 = ((SkuPromotionSku)object).discountPrice;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.discountRate;
        object3 = ((SkuPromotionSku)object).discountRate;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.vipLevel;
        object = ((SkuPromotionSku)object).vipLevel;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final String getBizType() {
        return this.bizType;
    }

    public final String getCategory() {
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

    public final String getDurationCount() {
        return this.durationCount;
    }

    public final String getDurationUnitDesc() {
        return this.durationUnitDesc;
    }

    public final String getFormattedPrice() {
        return this.formattedPrice;
    }

    public final String getHotIcon() {
        return this.hotIcon;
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

    public final String getSubDescription() {
        return this.subDescription;
    }

    public final String getTitle() {
        return this.title;
    }

    public final Integer getVipLevel() {
        return this.vipLevel;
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
        Object object = this.countryCode;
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
        object = this.category;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.coin;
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
        object = this.formattedPrice;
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
        object = this.subDescription;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.durationUnitDesc;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.durationCount;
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
        object = this.priceUnit;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.bizType;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.title;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.hotIcon;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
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
        object = this.discountRate;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.vipLevel;
        if (object != null) {
            n10 = object.hashCode();
        }
        return n9 + n10;
    }

    public String toString() {
        Object object = this;
        Object object2 = this.skuId;
        String string2 = this.countryCode;
        String string3 = this.currency;
        Double d9 = this.price;
        String string4 = this.category;
        String string5 = this.coin;
        String string6 = this.duration;
        String string7 = this.formattedPrice;
        String string8 = this.description;
        String string9 = this.subDescription;
        String string10 = this.durationUnitDesc;
        String string11 = this.durationCount;
        String string12 = this.currencySymbol;
        Double d10 = this.priceUnit;
        String string13 = this.bizType;
        String string14 = this.title;
        String string15 = this.hotIcon;
        Double d11 = this.discountPrice;
        Integer n8 = this.discountRate;
        Integer n9 = this.vipLevel;
        object = new StringBuilder();
        ((StringBuilder)object).append("SkuPromotionSku(skuId=");
        ((StringBuilder)object).append((String)object2);
        ((StringBuilder)object).append(", countryCode=");
        ((StringBuilder)object).append(string2);
        ((StringBuilder)object).append(", currency=");
        ((StringBuilder)object).append(string3);
        ((StringBuilder)object).append(", price=");
        ((StringBuilder)object).append(d9);
        ((StringBuilder)object).append(", category=");
        ((StringBuilder)object).append(string4);
        ((StringBuilder)object).append(", coin=");
        ((StringBuilder)object).append(string5);
        ((StringBuilder)object).append(", duration=");
        ((StringBuilder)object).append(string6);
        ((StringBuilder)object).append(", formattedPrice=");
        ((StringBuilder)object).append(string7);
        ((StringBuilder)object).append(", description=");
        ((StringBuilder)object).append(string8);
        ((StringBuilder)object).append(", subDescription=");
        ((StringBuilder)object).append(string9);
        ((StringBuilder)object).append(", durationUnitDesc=");
        ((StringBuilder)object).append(string10);
        ((StringBuilder)object).append(", durationCount=");
        ((StringBuilder)object).append(string11);
        ((StringBuilder)object).append(", currencySymbol=");
        ((StringBuilder)object).append(string12);
        ((StringBuilder)object).append(", priceUnit=");
        ((StringBuilder)object).append(d10);
        ((StringBuilder)object).append(", bizType=");
        object2 = string13;
        ((StringBuilder)object).append(string13);
        ((StringBuilder)object).append(", title=");
        object2 = string14;
        ((StringBuilder)object).append(string14);
        ((StringBuilder)object).append(", hotIcon=");
        object2 = string15;
        ((StringBuilder)object).append(string15);
        ((StringBuilder)object).append(", discountPrice=");
        object2 = d11;
        ((StringBuilder)object).append(d11);
        ((StringBuilder)object).append(", discountRate=");
        object2 = n8;
        ((StringBuilder)object).append(n8);
        ((StringBuilder)object).append(", vipLevel=");
        object2 = n9;
        ((StringBuilder)object).append(n9);
        ((StringBuilder)object).append(")");
        return ((StringBuilder)object).toString();
    }
}

