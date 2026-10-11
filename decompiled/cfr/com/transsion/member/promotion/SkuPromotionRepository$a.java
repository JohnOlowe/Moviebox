/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member.promotion;

import androidx.collection.s;
import com.transsion.memberapi.SkuPromotionDto;
import kotlin.jvm.internal.Intrinsics;

final class SkuPromotionRepository$a {
    private final String a;
    private final SkuPromotionDto b;
    private final long c;

    public SkuPromotionRepository$a(String string2, SkuPromotionDto skuPromotionDto, long l8) {
        Intrinsics.h(string2, "host");
        Intrinsics.h(skuPromotionDto, "promotion");
        this.a = string2;
        this.b = skuPromotionDto;
        this.c = l8;
    }

    public final long a() {
        return this.c;
    }

    public final String b() {
        return this.a;
    }

    public final SkuPromotionDto c() {
        return this.b;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof SkuPromotionRepository$a;
        if (!bl2) {
            return false;
        }
        object = (SkuPromotionRepository$a)object;
        Object object2 = this.a;
        Object object3 = ((SkuPromotionRepository$a)object).a;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.b;
        object3 = ((SkuPromotionRepository$a)object).b;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        long l8 = this.c;
        long l9 = ((SkuPromotionRepository$a)object).c;
        long l10 = l8 - l9;
        long l11 = l10 == 0L ? 0 : (l10 < 0L ? -1 : 1);
        if (l11 != false) {
            return false;
        }
        return bl;
    }

    public int hashCode() {
        int n8 = this.a.hashCode() * 31;
        int n9 = this.b.hashCode();
        n8 = (n8 + n9) * 31;
        n9 = s.a(this.c);
        return n8 + n9;
    }

    public String toString() {
        String string2 = this.a;
        SkuPromotionDto skuPromotionDto = this.b;
        long l8 = this.c;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("CacheEntry(host=");
        stringBuilder.append(string2);
        stringBuilder.append(", promotion=");
        stringBuilder.append(skuPromotionDto);
        stringBuilder.append(", cachedAtElapsedRealtime=");
        stringBuilder.append(l8);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

