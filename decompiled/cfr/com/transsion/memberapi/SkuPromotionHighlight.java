/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.memberapi;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class SkuPromotionHighlight {
    private final String description;
    private final String icon;
    private final String value;

    public SkuPromotionHighlight() {
        this(null, null, null, 7, null);
    }

    public SkuPromotionHighlight(String string2, String string3, String string4) {
        this.icon = string2;
        this.description = string3;
        this.value = string4;
    }

    public /* synthetic */ SkuPromotionHighlight(String string2, String string3, String string4, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = null;
        }
        if ((n9 = n8 & 2) != 0) {
            string3 = null;
        }
        if ((n8 &= 4) != 0) {
            string4 = null;
        }
        this(string2, string3, string4);
    }

    public static /* synthetic */ SkuPromotionHighlight copy$default(SkuPromotionHighlight skuPromotionHighlight, String string2, String string3, String string4, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = skuPromotionHighlight.icon;
        }
        if ((n9 = n8 & 2) != 0) {
            string3 = skuPromotionHighlight.description;
        }
        if ((n8 &= 4) != 0) {
            string4 = skuPromotionHighlight.value;
        }
        return skuPromotionHighlight.copy(string2, string3, string4);
    }

    public final String component1() {
        return this.icon;
    }

    public final String component2() {
        return this.description;
    }

    public final String component3() {
        return this.value;
    }

    public final SkuPromotionHighlight copy(String string2, String string3, String string4) {
        SkuPromotionHighlight skuPromotionHighlight = new SkuPromotionHighlight(string2, string3, string4);
        return skuPromotionHighlight;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof SkuPromotionHighlight;
        if (!bl2) {
            return false;
        }
        object = (SkuPromotionHighlight)object;
        String string2 = this.icon;
        String string3 = ((SkuPromotionHighlight)object).icon;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        string2 = this.description;
        string3 = ((SkuPromotionHighlight)object).description;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        string2 = this.value;
        object = ((SkuPromotionHighlight)object).value;
        boolean bl3 = Intrinsics.c(string2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getIcon() {
        return this.icon;
    }

    public final String getValue() {
        return this.value;
    }

    public int hashCode() {
        int n8;
        int n9;
        String string2 = this.icon;
        int n10 = 0;
        if (string2 == null) {
            n9 = 0;
            string2 = null;
        } else {
            n9 = string2.hashCode();
        }
        n9 *= 31;
        String string3 = this.description;
        if (string3 == null) {
            n8 = 0;
            string3 = null;
        } else {
            n8 = string3.hashCode();
        }
        n9 = (n9 + n8) * 31;
        string3 = this.value;
        if (string3 != null) {
            n10 = string3.hashCode();
        }
        return n9 + n10;
    }

    public String toString() {
        String string2 = this.icon;
        String string3 = this.description;
        String string4 = this.value;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SkuPromotionHighlight(icon=");
        stringBuilder.append(string2);
        stringBuilder.append(", description=");
        stringBuilder.append(string3);
        stringBuilder.append(", value=");
        stringBuilder.append(string4);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

