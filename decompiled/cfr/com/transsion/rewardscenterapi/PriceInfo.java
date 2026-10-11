/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenterapi;

import java.io.Serializable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class PriceInfo
implements Serializable {
    private final int count;
    private final String countryCode;
    private final String id;
    private final String imgUrl;
    private final String name;
    private final String priceType;
    private final int value;

    public PriceInfo() {
        this(null, null, null, 0, 0, null, null, 127, null);
    }

    public PriceInfo(String string2, String string3, String string4, int n8, int n9, String string5, String string6) {
        this.id = string2;
        this.name = string3;
        this.priceType = string4;
        this.value = n8;
        this.count = n9;
        this.countryCode = string5;
        this.imgUrl = string6;
    }

    public /* synthetic */ PriceInfo(String object, String object2, String string2, int n8, int n9, String string3, String string4, int n10, DefaultConstructorMarker object3) {
        String string5;
        int n11 = n10 & 1;
        if (n11 != 0) {
            n11 = 0;
            object3 = null;
        } else {
            object3 = object;
        }
        int n12 = n10 & 2;
        Object object4 = n12 != 0 ? null : object2;
        n12 = n10 & 4;
        String string6 = n12 != 0 ? null : string2;
        n12 = n10 & 8;
        object2 = null;
        int n13 = n12 != 0 ? 0 : n8;
        n12 = n10 & 0x10;
        int n14 = n12 != 0 ? 0 : n9;
        n12 = n10 & 0x20;
        String string7 = n12 != 0 ? null : string3;
        n12 = n10 & 0x40;
        if (n12 != 0) {
            n10 = 0;
            string5 = null;
        } else {
            string5 = string4;
        }
        object = this;
        object2 = object3;
        string2 = object4;
        n9 = n13;
        string4 = string7;
        this((String)object3, (String)object4, string6, n13, n14, string7, string5);
    }

    public static /* synthetic */ PriceInfo copy$default(PriceInfo priceInfo, String string2, String object, String string3, int n8, int n9, String string4, String string5, int n10, Object object2) {
        int n11 = n10 & 1;
        if (n11 != 0) {
            string2 = priceInfo.id;
        }
        if ((n11 = n10 & 2) != 0) {
            object = priceInfo.name;
        }
        object2 = object;
        int n12 = n10 & 4;
        if (n12 != 0) {
            string3 = priceInfo.priceType;
        }
        String string6 = string3;
        n12 = n10 & 8;
        if (n12 != 0) {
            n8 = priceInfo.value;
        }
        int n13 = n8;
        n12 = n10 & 0x10;
        if (n12 != 0) {
            n9 = priceInfo.count;
        }
        int n14 = n9;
        n12 = n10 & 0x20;
        if (n12 != 0) {
            string4 = priceInfo.countryCode;
        }
        String string7 = string4;
        n12 = n10 & 0x40;
        if (n12 != 0) {
            string5 = priceInfo.imgUrl;
        }
        object = priceInfo;
        string3 = string2;
        Object object3 = object2;
        object2 = string5;
        return priceInfo.copy(string2, (String)object3, string6, n13, n14, string7, string5);
    }

    public final String component1() {
        return this.id;
    }

    public final String component2() {
        return this.name;
    }

    public final String component3() {
        return this.priceType;
    }

    public final int component4() {
        return this.value;
    }

    public final int component5() {
        return this.count;
    }

    public final String component6() {
        return this.countryCode;
    }

    public final String component7() {
        return this.imgUrl;
    }

    public final PriceInfo copy(String string2, String string3, String string4, int n8, int n9, String string5, String string6) {
        PriceInfo priceInfo = new PriceInfo(string2, string3, string4, n8, n9, string5, string6);
        return priceInfo;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        int n8 = object instanceof PriceInfo;
        if (n8 == 0) {
            return false;
        }
        object = (PriceInfo)object;
        String string2 = this.id;
        String string3 = ((PriceInfo)object).id;
        n8 = Intrinsics.c(string2, string3);
        if (n8 == 0) {
            return false;
        }
        string2 = this.name;
        string3 = ((PriceInfo)object).name;
        n8 = Intrinsics.c(string2, string3);
        if (n8 == 0) {
            return false;
        }
        string2 = this.priceType;
        string3 = ((PriceInfo)object).priceType;
        n8 = Intrinsics.c(string2, string3);
        if (n8 == 0) {
            return false;
        }
        n8 = this.value;
        int n9 = ((PriceInfo)object).value;
        if (n8 != n9) {
            return false;
        }
        n8 = this.count;
        n9 = ((PriceInfo)object).count;
        if (n8 != n9) {
            return false;
        }
        string2 = this.countryCode;
        string3 = ((PriceInfo)object).countryCode;
        n8 = Intrinsics.c(string2, string3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        string2 = this.imgUrl;
        object = ((PriceInfo)object).imgUrl;
        boolean bl2 = Intrinsics.c(string2, object);
        if (!bl2) {
            return false;
        }
        return bl;
    }

    public final int getCount() {
        return this.count;
    }

    public final String getCountryCode() {
        return this.countryCode;
    }

    public final String getId() {
        return this.id;
    }

    public final String getImgUrl() {
        return this.imgUrl;
    }

    public final String getName() {
        return this.name;
    }

    public final String getPriceType() {
        return this.priceType;
    }

    public final int getValue() {
        return this.value;
    }

    public int hashCode() {
        int n8;
        int n9;
        String string2 = this.id;
        int n10 = 0;
        if (string2 == null) {
            n9 = 0;
            string2 = null;
        } else {
            n9 = string2.hashCode();
        }
        n9 *= 31;
        String string3 = this.name;
        if (string3 == null) {
            n8 = 0;
            string3 = null;
        } else {
            n8 = string3.hashCode();
        }
        n9 = (n9 + n8) * 31;
        string3 = this.priceType;
        if (string3 == null) {
            n8 = 0;
            string3 = null;
        } else {
            n8 = string3.hashCode();
        }
        n9 = (n9 + n8) * 31;
        n8 = this.value;
        n9 = (n9 + n8) * 31;
        n8 = this.count;
        n9 = (n9 + n8) * 31;
        string3 = this.countryCode;
        if (string3 == null) {
            n8 = 0;
            string3 = null;
        } else {
            n8 = string3.hashCode();
        }
        n9 = (n9 + n8) * 31;
        string3 = this.imgUrl;
        if (string3 != null) {
            n10 = string3.hashCode();
        }
        return n9 + n10;
    }

    public String toString() {
        String string2 = this.id;
        String string3 = this.name;
        String string4 = this.priceType;
        int n8 = this.value;
        int n9 = this.count;
        String string5 = this.countryCode;
        String string6 = this.imgUrl;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("PriceInfo(id=");
        stringBuilder.append(string2);
        stringBuilder.append(", name=");
        stringBuilder.append(string3);
        stringBuilder.append(", priceType=");
        stringBuilder.append(string4);
        stringBuilder.append(", value=");
        stringBuilder.append(n8);
        stringBuilder.append(", count=");
        stringBuilder.append(n9);
        stringBuilder.append(", countryCode=");
        stringBuilder.append(string5);
        stringBuilder.append(", imgUrl=");
        stringBuilder.append(string6);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

