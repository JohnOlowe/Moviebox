/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenterapi;

import androidx.compose.animation.core.r;
import java.io.Serializable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class SkuPoint
implements Serializable {
    private final String bizType;
    private final String category;
    private final String coin;
    private final String countryCode;
    private final String currency;
    private final String currencySymbol;
    private final String description;
    private final String duration;
    private final String durationCount;
    private final String durationUnitDesc;
    private final String formattedPrice;
    private final double price;
    private final double priceUnit;
    private final String skuId;
    private final String subDescription;

    public SkuPoint() {
        this(null, null, null, 0.0, null, null, null, null, null, null, null, null, null, 0.0, null, Short.MAX_VALUE, null);
    }

    public SkuPoint(String string2, String string3, String string4, double d9, String string5, String string6, String string7, String string8, String string9, String string10, String string11, String string12, String string13, double d10, String string14) {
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
    }

    public /* synthetic */ SkuPoint(String object, String string2, String string3, double d9, String string4, String string5, String string6, String string7, String string8, String string9, String string10, String string11, String string12, double d10, String string13, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        String string14;
        String string15;
        String string16;
        String string17;
        String string18;
        String string19;
        String string20;
        String string21;
        String string22;
        String string23;
        String string24;
        String string25;
        String string26;
        int n9 = n8;
        int n10 = n8 & 1;
        if (n10 != 0) {
            n10 = 0;
            string26 = null;
        } else {
            string26 = object;
        }
        int n11 = n9 & 2;
        if (n11 != 0) {
            n11 = 0;
            string25 = null;
        } else {
            string25 = string2;
        }
        int n12 = n9 & 4;
        if (n12 != 0) {
            n12 = 0;
            string24 = null;
        } else {
            string24 = string3;
        }
        int n13 = n9 & 8;
        double d11 = n13 != 0 ? 0.0 : d9;
        n13 = n9 & 0x10;
        if (n13 != 0) {
            n13 = 0;
            string23 = null;
        } else {
            string23 = string4;
        }
        int n14 = n9 & 0x20;
        if (n14 != 0) {
            n14 = 0;
            string22 = null;
        } else {
            string22 = string5;
        }
        int n15 = n9 & 0x40;
        if (n15 != 0) {
            n15 = 0;
            string21 = null;
        } else {
            string21 = string6;
        }
        int n16 = n9 & 0x80;
        if (n16 != 0) {
            n16 = 0;
            string20 = null;
        } else {
            string20 = string7;
        }
        int n17 = n9 & 0x100;
        if (n17 != 0) {
            n17 = 0;
            string19 = null;
        } else {
            string19 = string8;
        }
        int n18 = n9 & 0x200;
        if (n18 != 0) {
            n18 = 0;
            string18 = null;
        } else {
            string18 = string9;
        }
        int n19 = n9 & 0x400;
        if (n19 != 0) {
            n19 = 0;
            string17 = null;
        } else {
            string17 = string10;
        }
        int n20 = n9 & 0x800;
        if (n20 != 0) {
            n20 = 0;
            string16 = null;
        } else {
            string16 = string11;
        }
        int n21 = n9 & 0x1000;
        if (n21 != 0) {
            n21 = 0;
            string15 = null;
        } else {
            string15 = string12;
        }
        int n22 = n9 & 0x2000;
        double d12 = n22 != 0 ? 0.0 : d10;
        if ((n9 &= 0x4000) != 0) {
            n9 = 0;
            string14 = null;
        } else {
            string14 = string13;
        }
        object = this;
        string2 = string26;
        string3 = string25;
        string5 = string23;
        string6 = string22;
        string7 = string21;
        string8 = string20;
        string9 = string19;
        string10 = string18;
        string11 = string17;
        string12 = string16;
        this(string26, string25, string24, d11, string23, string22, string21, string20, string19, string18, string17, string16, string15, d12, string14);
    }

    public static /* synthetic */ SkuPoint copy$default(SkuPoint skuPoint, String string2, String string3, String string4, double d9, String string5, String string6, String string7, String string8, String string9, String string10, String string11, String string12, String string13, double d10, String string14, int n8, Object object) {
        SkuPoint skuPoint2 = skuPoint;
        int n9 = n8;
        int n10 = n8 & 1;
        String string15 = n10 != 0 ? skuPoint.skuId : string2;
        int n11 = n9 & 2;
        String string16 = n11 != 0 ? skuPoint2.countryCode : string3;
        int n12 = n9 & 4;
        String string17 = n12 != 0 ? skuPoint2.currency : string4;
        int n13 = n9 & 8;
        double d11 = n13 != 0 ? skuPoint2.price : d9;
        int n14 = n9 & 0x10;
        String string18 = n14 != 0 ? skuPoint2.category : string5;
        int n15 = n9 & 0x20;
        String string19 = n15 != 0 ? skuPoint2.coin : string6;
        int n16 = n9 & 0x40;
        String string20 = n16 != 0 ? skuPoint2.duration : string7;
        int n17 = n9 & 0x80;
        String string21 = n17 != 0 ? skuPoint2.formattedPrice : string8;
        int n18 = n9 & 0x100;
        String string22 = n18 != 0 ? skuPoint2.description : string9;
        int n19 = n9 & 0x200;
        String string23 = n19 != 0 ? skuPoint2.subDescription : string10;
        int n20 = n9 & 0x400;
        String string24 = n20 != 0 ? skuPoint2.durationUnitDesc : string11;
        int n21 = n9 & 0x800;
        String string25 = n21 != 0 ? skuPoint2.durationCount : string12;
        int n22 = n9 & 0x1000;
        String string26 = n22 != 0 ? skuPoint2.currencySymbol : string13;
        string13 = string26;
        n22 = n9 & 0x2000;
        string12 = string25;
        double d12 = n22 != 0 ? skuPoint2.priceUnit : d10;
        String string27 = (n9 &= 0x4000) != 0 ? skuPoint2.bizType : string14;
        string2 = string15;
        string3 = string16;
        string4 = string17;
        d9 = d11;
        string5 = string18;
        string6 = string19;
        string7 = string20;
        string8 = string21;
        string9 = string22;
        string10 = string23;
        string11 = string24;
        d10 = d12;
        string14 = string27;
        return skuPoint.copy(string15, string16, string17, d11, string18, string19, string20, string21, string22, string23, string24, string12, string13, d12, string27);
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

    public final double component14() {
        return this.priceUnit;
    }

    public final String component15() {
        return this.bizType;
    }

    public final String component2() {
        return this.countryCode;
    }

    public final String component3() {
        return this.currency;
    }

    public final double component4() {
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

    public final SkuPoint copy(String string2, String string3, String string4, double d9, String string5, String string6, String string7, String string8, String string9, String string10, String string11, String string12, String string13, double d10, String string14) {
        SkuPoint skuPoint = new SkuPoint(string2, string3, string4, d9, string5, string6, string7, string8, string9, string10, string11, string12, string13, d10, string14);
        return skuPoint;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        int n8 = object instanceof SkuPoint;
        if (n8 == 0) {
            return false;
        }
        object = (SkuPoint)object;
        String string2 = this.skuId;
        String string3 = ((SkuPoint)object).skuId;
        n8 = Intrinsics.c(string2, string3);
        if (n8 == 0) {
            return false;
        }
        string2 = this.countryCode;
        string3 = ((SkuPoint)object).countryCode;
        n8 = Intrinsics.c(string2, string3);
        if (n8 == 0) {
            return false;
        }
        string2 = this.currency;
        string3 = ((SkuPoint)object).currency;
        n8 = Intrinsics.c(string2, string3);
        if (n8 == 0) {
            return false;
        }
        double d9 = this.price;
        double d10 = ((SkuPoint)object).price;
        n8 = Double.compare(d9, d10);
        if (n8 != 0) {
            return false;
        }
        string2 = this.category;
        string3 = ((SkuPoint)object).category;
        n8 = Intrinsics.c(string2, string3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        string2 = this.coin;
        string3 = ((SkuPoint)object).coin;
        n8 = Intrinsics.c(string2, string3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        string2 = this.duration;
        string3 = ((SkuPoint)object).duration;
        n8 = Intrinsics.c(string2, string3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        string2 = this.formattedPrice;
        string3 = ((SkuPoint)object).formattedPrice;
        n8 = Intrinsics.c(string2, string3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        string2 = this.description;
        string3 = ((SkuPoint)object).description;
        n8 = Intrinsics.c(string2, string3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        string2 = this.subDescription;
        string3 = ((SkuPoint)object).subDescription;
        n8 = Intrinsics.c(string2, string3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        string2 = this.durationUnitDesc;
        string3 = ((SkuPoint)object).durationUnitDesc;
        n8 = Intrinsics.c(string2, string3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        string2 = this.durationCount;
        string3 = ((SkuPoint)object).durationCount;
        n8 = Intrinsics.c(string2, string3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        string2 = this.currencySymbol;
        string3 = ((SkuPoint)object).currencySymbol;
        n8 = Intrinsics.c(string2, string3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        d9 = this.priceUnit;
        d10 = ((SkuPoint)object).priceUnit;
        n8 = Double.compare(d9, d10);
        if (n8 != 0) {
            return false;
        }
        string2 = this.bizType;
        object = ((SkuPoint)object).bizType;
        boolean bl2 = Intrinsics.c(string2, object);
        if (!bl2) {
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

    public final double getPrice() {
        return this.price;
    }

    public final double getPriceUnit() {
        return this.priceUnit;
    }

    public final String getSkuId() {
        return this.skuId;
    }

    public final String getSubDescription() {
        return this.subDescription;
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
        String string3 = this.countryCode;
        if (string3 == null) {
            n8 = 0;
            string3 = null;
        } else {
            n8 = string3.hashCode();
        }
        n9 = (n9 + n8) * 31;
        string3 = this.currency;
        if (string3 == null) {
            n8 = 0;
            string3 = null;
        } else {
            n8 = string3.hashCode();
        }
        n9 = (n9 + n8) * 31;
        double d9 = this.price;
        n8 = r.a(d9);
        n9 = (n9 + n8) * 31;
        string3 = this.category;
        if (string3 == null) {
            n8 = 0;
            string3 = null;
        } else {
            n8 = string3.hashCode();
        }
        n9 = (n9 + n8) * 31;
        string3 = this.coin;
        if (string3 == null) {
            n8 = 0;
            string3 = null;
        } else {
            n8 = string3.hashCode();
        }
        n9 = (n9 + n8) * 31;
        string3 = this.duration;
        if (string3 == null) {
            n8 = 0;
            string3 = null;
        } else {
            n8 = string3.hashCode();
        }
        n9 = (n9 + n8) * 31;
        string3 = this.formattedPrice;
        if (string3 == null) {
            n8 = 0;
            string3 = null;
        } else {
            n8 = string3.hashCode();
        }
        n9 = (n9 + n8) * 31;
        string3 = this.description;
        if (string3 == null) {
            n8 = 0;
            string3 = null;
        } else {
            n8 = string3.hashCode();
        }
        n9 = (n9 + n8) * 31;
        string3 = this.subDescription;
        if (string3 == null) {
            n8 = 0;
            string3 = null;
        } else {
            n8 = string3.hashCode();
        }
        n9 = (n9 + n8) * 31;
        string3 = this.durationUnitDesc;
        if (string3 == null) {
            n8 = 0;
            string3 = null;
        } else {
            n8 = string3.hashCode();
        }
        n9 = (n9 + n8) * 31;
        string3 = this.durationCount;
        if (string3 == null) {
            n8 = 0;
            string3 = null;
        } else {
            n8 = string3.hashCode();
        }
        n9 = (n9 + n8) * 31;
        string3 = this.currencySymbol;
        if (string3 == null) {
            n8 = 0;
            string3 = null;
        } else {
            n8 = string3.hashCode();
        }
        n9 = (n9 + n8) * 31;
        d9 = this.priceUnit;
        n8 = r.a(d9);
        n9 = (n9 + n8) * 31;
        string3 = this.bizType;
        if (string3 != null) {
            n10 = string3.hashCode();
        }
        return n9 + n10;
    }

    public String toString() {
        String string2 = this.skuId;
        String string3 = this.countryCode;
        String string4 = this.currency;
        double d9 = this.price;
        String string5 = this.category;
        String string6 = this.coin;
        String string7 = this.duration;
        String string8 = this.formattedPrice;
        String string9 = this.description;
        String string10 = this.subDescription;
        String string11 = this.durationUnitDesc;
        String string12 = this.durationCount;
        String string13 = this.currencySymbol;
        double d10 = this.priceUnit;
        String string14 = this.bizType;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SkuPoint(skuId=");
        stringBuilder.append(string2);
        stringBuilder.append(", countryCode=");
        stringBuilder.append(string3);
        stringBuilder.append(", currency=");
        stringBuilder.append(string4);
        stringBuilder.append(", price=");
        stringBuilder.append(d9);
        stringBuilder.append(", category=");
        stringBuilder.append(string5);
        stringBuilder.append(", coin=");
        stringBuilder.append(string6);
        stringBuilder.append(", duration=");
        stringBuilder.append(string7);
        stringBuilder.append(", formattedPrice=");
        stringBuilder.append(string8);
        stringBuilder.append(", description=");
        stringBuilder.append(string9);
        stringBuilder.append(", subDescription=");
        stringBuilder.append(string10);
        stringBuilder.append(", durationUnitDesc=");
        stringBuilder.append(string11);
        stringBuilder.append(", durationCount=");
        stringBuilder.append(string12);
        stringBuilder.append(", currencySymbol=");
        stringBuilder.append(string13);
        stringBuilder.append(", priceUnit=");
        stringBuilder.append(d10);
        stringBuilder.append(", bizType=");
        stringBuilder.append(string14);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

