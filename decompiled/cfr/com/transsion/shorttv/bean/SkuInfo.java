/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.bean;

import java.io.Serializable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class SkuInfo
implements Serializable {
    private String countryCode;
    private String currency;
    private String currencySymbol;
    private String description;
    private String price;
    private String skuId;

    public SkuInfo() {
        this(null, null, null, null, null, null, 63, null);
    }

    public SkuInfo(String string2, String string3, String string4, String string5, String string6, String string7) {
        this.skuId = string2;
        this.countryCode = string3;
        this.price = string4;
        this.currency = string5;
        this.description = string6;
        this.currencySymbol = string7;
    }

    public /* synthetic */ SkuInfo(String object, String object2, String string2, String string3, String string4, String string5, int n8, DefaultConstructorMarker object3) {
        String string6;
        int n9 = n8 & 1;
        if (n9 != 0) {
            n9 = 0;
            object3 = null;
        } else {
            object3 = object;
        }
        int n10 = n8 & 2;
        Object object4 = n10 != 0 ? null : object2;
        n10 = n8 & 4;
        String string7 = n10 != 0 ? null : string2;
        n10 = n8 & 8;
        String string8 = n10 != 0 ? null : string3;
        n10 = n8 & 0x10;
        String string9 = n10 != 0 ? null : string4;
        n10 = n8 & 0x20;
        if (n10 != 0) {
            n8 = 0;
            string6 = null;
        } else {
            string6 = string5;
        }
        object = this;
        object2 = object3;
        string2 = object4;
        string3 = string7;
        string4 = string8;
        string5 = string9;
        this((String)object3, (String)object4, string7, string8, string9, string6);
    }

    public static /* synthetic */ SkuInfo copy$default(SkuInfo skuInfo, String string2, String object, String string3, String object2, String string4, String string5, int n8, Object object3) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = skuInfo.skuId;
        }
        if ((n9 = n8 & 2) != 0) {
            object = skuInfo.countryCode;
        }
        object3 = object;
        int n10 = n8 & 4;
        if (n10 != 0) {
            string3 = skuInfo.price;
        }
        String string6 = string3;
        n10 = n8 & 8;
        if (n10 != 0) {
            object2 = skuInfo.currency;
        }
        String string7 = object2;
        n10 = n8 & 0x10;
        if (n10 != 0) {
            string4 = skuInfo.description;
        }
        String string8 = string4;
        n10 = n8 & 0x20;
        if (n10 != 0) {
            string5 = skuInfo.currencySymbol;
        }
        String string9 = string5;
        object = skuInfo;
        string3 = string2;
        object2 = object3;
        string4 = string6;
        string5 = string7;
        object3 = string9;
        return skuInfo.copy(string2, (String)object2, string6, string7, string8, string9);
    }

    public final String component1() {
        return this.skuId;
    }

    public final String component2() {
        return this.countryCode;
    }

    public final String component3() {
        return this.price;
    }

    public final String component4() {
        return this.currency;
    }

    public final String component5() {
        return this.description;
    }

    public final String component6() {
        return this.currencySymbol;
    }

    public final SkuInfo copy(String string2, String string3, String string4, String string5, String string6, String string7) {
        SkuInfo skuInfo = new SkuInfo(string2, string3, string4, string5, string6, string7);
        return skuInfo;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof SkuInfo;
        if (!bl2) {
            return false;
        }
        object = (SkuInfo)object;
        String string2 = this.skuId;
        String string3 = ((SkuInfo)object).skuId;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        string2 = this.countryCode;
        string3 = ((SkuInfo)object).countryCode;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        string2 = this.price;
        string3 = ((SkuInfo)object).price;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        string2 = this.currency;
        string3 = ((SkuInfo)object).currency;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        string2 = this.description;
        string3 = ((SkuInfo)object).description;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        string2 = this.currencySymbol;
        object = ((SkuInfo)object).currencySymbol;
        boolean bl3 = Intrinsics.c(string2, object);
        if (!bl3) {
            return false;
        }
        return bl;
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
        String string3 = this.countryCode;
        if (string3 == null) {
            n8 = 0;
            string3 = null;
        } else {
            n8 = string3.hashCode();
        }
        n9 = (n9 + n8) * 31;
        string3 = this.price;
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
        string3 = this.description;
        if (string3 == null) {
            n8 = 0;
            string3 = null;
        } else {
            n8 = string3.hashCode();
        }
        n9 = (n9 + n8) * 31;
        string3 = this.currencySymbol;
        if (string3 != null) {
            n10 = string3.hashCode();
        }
        return n9 + n10;
    }

    public final void setCountryCode(String string2) {
        this.countryCode = string2;
    }

    public final void setCurrency(String string2) {
        this.currency = string2;
    }

    public final void setCurrencySymbol(String string2) {
        this.currencySymbol = string2;
    }

    public final void setDescription(String string2) {
        this.description = string2;
    }

    public final void setPrice(String string2) {
        this.price = string2;
    }

    public final void setSkuId(String string2) {
        this.skuId = string2;
    }

    public String toString() {
        String string2 = this.skuId;
        String string3 = this.countryCode;
        String string4 = this.price;
        String string5 = this.currency;
        String string6 = this.description;
        String string7 = this.currencySymbol;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SkuInfo(skuId=");
        stringBuilder.append(string2);
        stringBuilder.append(", countryCode=");
        stringBuilder.append(string3);
        stringBuilder.append(", price=");
        stringBuilder.append(string4);
        stringBuilder.append(", currency=");
        stringBuilder.append(string5);
        stringBuilder.append(", description=");
        stringBuilder.append(string6);
        stringBuilder.append(", currencySymbol=");
        stringBuilder.append(string7);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

