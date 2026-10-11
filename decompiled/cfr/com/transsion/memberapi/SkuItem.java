/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.memberapi;

import androidx.compose.animation.core.r;
import com.transsion.memberapi.MemberDetail;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

public final class SkuItem
implements Serializable {
    private String category;
    private String coin;
    private String countryCode;
    private String currency;
    private String currencySymbol;
    private String description;
    private String duration;
    private String durationCount;
    private String durationUnitDesc;
    private String formattedPrice;
    private String hotIcon;
    private MemberDetail memberDetail;
    private double price;
    private double priceUnit;
    private String skuId;
    private String subDescription;
    private Integer userPoints;

    public SkuItem(String string2, String string3, String string4, double d9, String string5, String string6, String string7, String string8, String string9, String string10, String string11, String string12, String string13, double d10, Integer n8, String string14, MemberDetail memberDetail) {
        Intrinsics.h(string2, "skuId");
        Intrinsics.h(string3, "countryCode");
        Intrinsics.h(string4, "currency");
        Intrinsics.h(string5, "category");
        Intrinsics.h(string6, "coin");
        Intrinsics.h(string7, "duration");
        Intrinsics.h(string8, "description");
        Intrinsics.h(string10, "formattedPrice");
        Intrinsics.h(string11, "durationUnitDesc");
        Intrinsics.h(string12, "durationCount");
        Intrinsics.h(string13, "currencySymbol");
        this.skuId = string2;
        this.countryCode = string3;
        this.currency = string4;
        this.price = d9;
        this.category = string5;
        this.coin = string6;
        this.duration = string7;
        this.description = string8;
        this.subDescription = string9;
        this.formattedPrice = string10;
        this.durationUnitDesc = string11;
        this.durationCount = string12;
        this.currencySymbol = string13;
        this.priceUnit = d10;
        this.userPoints = n8;
        this.hotIcon = string14;
        this.memberDetail = memberDetail;
    }

    public static /* synthetic */ SkuItem copy$default(SkuItem skuItem, String string2, String string3, String string4, double d9, String string5, String string6, String string7, String string8, String string9, String string10, String string11, String string12, String string13, double d10, Integer object, String string14, MemberDetail memberDetail, int n8, Object object2) {
        SkuItem skuItem2 = skuItem;
        int n9 = n8;
        int n10 = n8 & 1;
        String string15 = n10 != 0 ? skuItem.skuId : string2;
        int n11 = n9 & 2;
        String string16 = n11 != 0 ? skuItem2.countryCode : string3;
        int n12 = n9 & 4;
        String string17 = n12 != 0 ? skuItem2.currency : string4;
        int n13 = n9 & 8;
        double d11 = n13 != 0 ? skuItem2.price : d9;
        int n14 = n9 & 0x10;
        String string18 = n14 != 0 ? skuItem2.category : string5;
        int n15 = n9 & 0x20;
        String string19 = n15 != 0 ? skuItem2.coin : string6;
        int n16 = n9 & 0x40;
        String string20 = n16 != 0 ? skuItem2.duration : string7;
        int n17 = n9 & 0x80;
        String string21 = n17 != 0 ? skuItem2.description : string8;
        int n18 = n9 & 0x100;
        String string22 = n18 != 0 ? skuItem2.subDescription : string9;
        int n19 = n9 & 0x200;
        String string23 = n19 != 0 ? skuItem2.formattedPrice : string10;
        int n20 = n9 & 0x400;
        String string24 = n20 != 0 ? skuItem2.durationUnitDesc : string11;
        int n21 = n9 & 0x800;
        Object object3 = n21 != 0 ? skuItem2.durationCount : string12;
        int n22 = n9 & 0x1000;
        String string25 = n22 != 0 ? skuItem2.currencySymbol : string13;
        string13 = string25;
        n22 = n9 & 0x2000;
        string12 = object3;
        double d12 = n22 != 0 ? skuItem2.priceUnit : d10;
        d10 = d12;
        n21 = n9 & 0x4000;
        object3 = n21 != 0 ? skuItem2.userPoints : object;
        n22 = 0x8000 & n9;
        string25 = n22 != 0 ? skuItem2.hotIcon : string14;
        int n23 = 65536;
        MemberDetail memberDetail2 = (n9 &= n23) != 0 ? skuItem2.memberDetail : memberDetail;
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
        object = object3;
        string14 = string25;
        memberDetail = memberDetail2;
        return skuItem.copy(string15, string16, string17, d11, string18, string19, string20, string21, string22, string23, string24, string12, string13, d10, (Integer)object3, string25, memberDetail2);
    }

    public final String component1() {
        return this.skuId;
    }

    public final String component10() {
        return this.formattedPrice;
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

    public final Integer component15() {
        return this.userPoints;
    }

    public final String component16() {
        return this.hotIcon;
    }

    public final MemberDetail component17() {
        return this.memberDetail;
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
        return this.description;
    }

    public final String component9() {
        return this.subDescription;
    }

    public final SkuItem copy(String string2, String string3, String string4, double d9, String string5, String string6, String string7, String string8, String string9, String string10, String string11, String string12, String string13, double d10, Integer n8, String string14, MemberDetail memberDetail) {
        Intrinsics.h(string2, "skuId");
        Intrinsics.h(string3, "countryCode");
        Intrinsics.h(string4, "currency");
        Intrinsics.h(string5, "category");
        Intrinsics.h(string6, "coin");
        Intrinsics.h(string7, "duration");
        Intrinsics.h(string8, "description");
        Intrinsics.h(string10, "formattedPrice");
        Intrinsics.h(string11, "durationUnitDesc");
        Intrinsics.h(string12, "durationCount");
        Intrinsics.h(string13, "currencySymbol");
        SkuItem skuItem = new SkuItem(string2, string3, string4, d9, string5, string6, string7, string8, string9, string10, string11, string12, string13, d10, n8, string14, memberDetail);
        return skuItem;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        int n8 = object instanceof SkuItem;
        if (n8 == 0) {
            return false;
        }
        object = (SkuItem)object;
        Object object2 = this.skuId;
        Object object3 = ((SkuItem)object).skuId;
        n8 = Intrinsics.c(object2, object3);
        if (n8 == 0) {
            return false;
        }
        object2 = this.countryCode;
        object3 = ((SkuItem)object).countryCode;
        n8 = Intrinsics.c(object2, object3);
        if (n8 == 0) {
            return false;
        }
        object2 = this.currency;
        object3 = ((SkuItem)object).currency;
        n8 = Intrinsics.c(object2, object3);
        if (n8 == 0) {
            return false;
        }
        double d9 = this.price;
        double d10 = ((SkuItem)object).price;
        n8 = Double.compare(d9, d10);
        if (n8 != 0) {
            return false;
        }
        object2 = this.category;
        object3 = ((SkuItem)object).category;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.coin;
        object3 = ((SkuItem)object).coin;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.duration;
        object3 = ((SkuItem)object).duration;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.description;
        object3 = ((SkuItem)object).description;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.subDescription;
        object3 = ((SkuItem)object).subDescription;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.formattedPrice;
        object3 = ((SkuItem)object).formattedPrice;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.durationUnitDesc;
        object3 = ((SkuItem)object).durationUnitDesc;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.durationCount;
        object3 = ((SkuItem)object).durationCount;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.currencySymbol;
        object3 = ((SkuItem)object).currencySymbol;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        d9 = this.priceUnit;
        d10 = ((SkuItem)object).priceUnit;
        n8 = Double.compare(d9, d10);
        if (n8 != 0) {
            return false;
        }
        object2 = this.userPoints;
        object3 = ((SkuItem)object).userPoints;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.hotIcon;
        object3 = ((SkuItem)object).hotIcon;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.memberDetail;
        object = ((SkuItem)object).memberDetail;
        boolean bl2 = Intrinsics.c(object2, object);
        if (!bl2) {
            return false;
        }
        return bl;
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

    public final String getHotIcon() {
        return this.hotIcon;
    }

    public final MemberDetail getMemberDetail() {
        return this.memberDetail;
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

    public final Integer getUserPoints() {
        return this.userPoints;
    }

    public int hashCode() {
        String string2 = this.skuId;
        int n8 = string2.hashCode() * 31;
        int n9 = this.countryCode.hashCode();
        n8 = (n8 + n9) * 31;
        n9 = this.currency.hashCode();
        n8 = (n8 + n9) * 31;
        double d9 = this.price;
        n9 = r.a(d9);
        n8 = (n8 + n9) * 31;
        n9 = this.category.hashCode();
        n8 = (n8 + n9) * 31;
        n9 = this.coin.hashCode();
        n8 = (n8 + n9) * 31;
        n9 = this.duration.hashCode();
        n8 = (n8 + n9) * 31;
        n9 = this.description.hashCode();
        n8 = (n8 + n9) * 31;
        Object object = this.subDescription;
        int n10 = 0;
        if (object == null) {
            n9 = 0;
            object = null;
        } else {
            n9 = ((String)object).hashCode();
        }
        n8 = (n8 + n9) * 31;
        n9 = this.formattedPrice.hashCode();
        n8 = (n8 + n9) * 31;
        n9 = this.durationUnitDesc.hashCode();
        n8 = (n8 + n9) * 31;
        n9 = this.durationCount.hashCode();
        n8 = (n8 + n9) * 31;
        n9 = this.currencySymbol.hashCode();
        n8 = (n8 + n9) * 31;
        double d10 = this.priceUnit;
        n9 = r.a(d10);
        n8 = (n8 + n9) * 31;
        object = this.userPoints;
        if (object == null) {
            n9 = 0;
            object = null;
        } else {
            n9 = object.hashCode();
        }
        n8 = (n8 + n9) * 31;
        object = this.hotIcon;
        if (object == null) {
            n9 = 0;
            object = null;
        } else {
            n9 = ((String)object).hashCode();
        }
        n8 = (n8 + n9) * 31;
        object = this.memberDetail;
        if (object != null) {
            n10 = ((MemberDetail)object).hashCode();
        }
        return n8 + n10;
    }

    public final void setCategory(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.category = string2;
    }

    public final void setCoin(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.coin = string2;
    }

    public final void setCountryCode(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.countryCode = string2;
    }

    public final void setCurrency(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.currency = string2;
    }

    public final void setCurrencySymbol(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.currencySymbol = string2;
    }

    public final void setDescription(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.description = string2;
    }

    public final void setDuration(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.duration = string2;
    }

    public final void setDurationCount(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.durationCount = string2;
    }

    public final void setDurationUnitDesc(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.durationUnitDesc = string2;
    }

    public final void setFormattedPrice(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.formattedPrice = string2;
    }

    public final void setHotIcon(String string2) {
        this.hotIcon = string2;
    }

    public final void setMemberDetail(MemberDetail memberDetail) {
        this.memberDetail = memberDetail;
    }

    public final void setPrice(double d9) {
        this.price = d9;
    }

    public final void setPriceUnit(double d9) {
        this.priceUnit = d9;
    }

    public final void setSkuId(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.skuId = string2;
    }

    public final void setSubDescription(String string2) {
        this.subDescription = string2;
    }

    public final void setUserPoints(Integer n8) {
        this.userPoints = n8;
    }

    public String toString() {
        Serializable serializable = this;
        Object object = this.skuId;
        String string2 = this.countryCode;
        String string3 = this.currency;
        double d9 = this.price;
        String string4 = this.category;
        String string5 = this.coin;
        String string6 = this.duration;
        String string7 = this.description;
        String string8 = this.subDescription;
        String string9 = this.formattedPrice;
        String string10 = this.durationUnitDesc;
        String string11 = this.durationCount;
        String string12 = this.currencySymbol;
        double d10 = this.priceUnit;
        Integer n8 = this.userPoints;
        String string13 = this.hotIcon;
        MemberDetail memberDetail = this.memberDetail;
        serializable = new StringBuilder();
        ((StringBuilder)serializable).append("SkuItem(skuId=");
        ((StringBuilder)serializable).append((String)object);
        ((StringBuilder)serializable).append(", countryCode=");
        ((StringBuilder)serializable).append(string2);
        ((StringBuilder)serializable).append(", currency=");
        ((StringBuilder)serializable).append(string3);
        ((StringBuilder)serializable).append(", price=");
        ((StringBuilder)serializable).append(d9);
        ((StringBuilder)serializable).append(", category=");
        ((StringBuilder)serializable).append(string4);
        ((StringBuilder)serializable).append(", coin=");
        ((StringBuilder)serializable).append(string5);
        ((StringBuilder)serializable).append(", duration=");
        ((StringBuilder)serializable).append(string6);
        ((StringBuilder)serializable).append(", description=");
        ((StringBuilder)serializable).append(string7);
        ((StringBuilder)serializable).append(", subDescription=");
        ((StringBuilder)serializable).append(string8);
        ((StringBuilder)serializable).append(", formattedPrice=");
        ((StringBuilder)serializable).append(string9);
        ((StringBuilder)serializable).append(", durationUnitDesc=");
        ((StringBuilder)serializable).append(string10);
        ((StringBuilder)serializable).append(", durationCount=");
        ((StringBuilder)serializable).append(string11);
        ((StringBuilder)serializable).append(", currencySymbol=");
        object = string12;
        ((StringBuilder)serializable).append(string12);
        ((StringBuilder)serializable).append(", priceUnit=");
        ((StringBuilder)serializable).append(d10);
        ((StringBuilder)serializable).append(", userPoints=");
        ((StringBuilder)serializable).append(n8);
        ((StringBuilder)serializable).append(", hotIcon=");
        object = string13;
        ((StringBuilder)serializable).append(string13);
        ((StringBuilder)serializable).append(", memberDetail=");
        object = memberDetail;
        ((StringBuilder)serializable).append(memberDetail);
        ((StringBuilder)serializable).append(")");
        return ((StringBuilder)serializable).toString();
    }
}

