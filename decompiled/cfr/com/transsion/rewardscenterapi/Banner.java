/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenterapi;

import androidx.compose.foundation.e;
import com.transsion.rewardscenterapi.SkuPoint;
import java.io.Serializable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class Banner
implements Serializable {
    private final boolean enable;
    private final String imageUrl;
    private final SkuPoint sku;
    private final String skuId;

    public Banner() {
        this(false, null, null, null, 15, null);
    }

    public Banner(boolean bl, String string2, String string3, SkuPoint skuPoint) {
        this.enable = bl;
        this.imageUrl = string2;
        this.skuId = string3;
        this.sku = skuPoint;
    }

    public /* synthetic */ Banner(boolean bl, String string2, String string3, SkuPoint skuPoint, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            bl = false;
        }
        if ((n9 = n8 & 2) != 0) {
            string2 = null;
        }
        if ((n9 = n8 & 4) != 0) {
            string3 = null;
        }
        if ((n8 &= 8) != 0) {
            skuPoint = null;
        }
        this(bl, string2, string3, skuPoint);
    }

    public static /* synthetic */ Banner copy$default(Banner banner, boolean bl, String string2, String string3, SkuPoint skuPoint, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            bl = banner.enable;
        }
        if ((n9 = n8 & 2) != 0) {
            string2 = banner.imageUrl;
        }
        if ((n9 = n8 & 4) != 0) {
            string3 = banner.skuId;
        }
        if ((n8 &= 8) != 0) {
            skuPoint = banner.sku;
        }
        return banner.copy(bl, string2, string3, skuPoint);
    }

    public final boolean component1() {
        return this.enable;
    }

    public final String component2() {
        return this.imageUrl;
    }

    public final String component3() {
        return this.skuId;
    }

    public final SkuPoint component4() {
        return this.sku;
    }

    public final Banner copy(boolean bl, String string2, String string3, SkuPoint skuPoint) {
        Banner banner = new Banner(bl, string2, string3, skuPoint);
        return banner;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof Banner;
        if (!bl2) {
            return false;
        }
        object = (Banner)object;
        bl2 = this.enable;
        boolean bl3 = ((Banner)object).enable;
        if (bl2 != bl3) {
            return false;
        }
        Object object2 = this.imageUrl;
        String string2 = ((Banner)object).imageUrl;
        bl2 = Intrinsics.c(object2, string2);
        if (!bl2) {
            return false;
        }
        object2 = this.skuId;
        string2 = ((Banner)object).skuId;
        bl2 = Intrinsics.c(object2, string2);
        if (!bl2) {
            return false;
        }
        object2 = this.sku;
        object = ((Banner)object).sku;
        boolean bl4 = Intrinsics.c(object2, object);
        if (!bl4) {
            return false;
        }
        return bl;
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public final String getImageUrl() {
        return this.imageUrl;
    }

    public final SkuPoint getSku() {
        return this.sku;
    }

    public final String getSkuId() {
        return this.skuId;
    }

    public int hashCode() {
        int n8;
        int n9 = e.a(this.enable) * 31;
        Object object = this.imageUrl;
        int n10 = 0;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.skuId;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.sku;
        if (object != null) {
            n10 = ((SkuPoint)object).hashCode();
        }
        return n9 + n10;
    }

    public String toString() {
        boolean bl = this.enable;
        String string2 = this.imageUrl;
        String string3 = this.skuId;
        SkuPoint skuPoint = this.sku;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Banner(enable=");
        stringBuilder.append(bl);
        stringBuilder.append(", imageUrl=");
        stringBuilder.append(string2);
        stringBuilder.append(", skuId=");
        stringBuilder.append(string3);
        stringBuilder.append(", sku=");
        stringBuilder.append(skuPoint);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

