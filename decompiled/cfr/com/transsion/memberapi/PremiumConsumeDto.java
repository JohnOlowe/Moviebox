/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.memberapi;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class PremiumConsumeDto {
    private final Integer remaining;
    private final Boolean success;

    public PremiumConsumeDto() {
        this(null, null, 3, null);
    }

    public PremiumConsumeDto(Boolean bl, Integer n8) {
        this.success = bl;
        this.remaining = n8;
    }

    public /* synthetic */ PremiumConsumeDto(Boolean bl, Integer n8, int n9, DefaultConstructorMarker defaultConstructorMarker) {
        int n10 = n9 & 1;
        if (n10 != 0) {
            bl = null;
        }
        if ((n9 &= 2) != 0) {
            n8 = null;
        }
        this(bl, n8);
    }

    public static /* synthetic */ PremiumConsumeDto copy$default(PremiumConsumeDto premiumConsumeDto, Boolean bl, Integer n8, int n9, Object object) {
        int n10 = n9 & 1;
        if (n10 != 0) {
            bl = premiumConsumeDto.success;
        }
        if ((n9 &= 2) != 0) {
            n8 = premiumConsumeDto.remaining;
        }
        return premiumConsumeDto.copy(bl, n8);
    }

    public final Boolean component1() {
        return this.success;
    }

    public final Integer component2() {
        return this.remaining;
    }

    public final PremiumConsumeDto copy(Boolean bl, Integer n8) {
        PremiumConsumeDto premiumConsumeDto = new PremiumConsumeDto(bl, n8);
        return premiumConsumeDto;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof PremiumConsumeDto;
        if (!bl2) {
            return false;
        }
        object = (PremiumConsumeDto)object;
        Comparable<Boolean> comparable = this.success;
        Boolean bl3 = ((PremiumConsumeDto)object).success;
        bl2 = Intrinsics.c(comparable, bl3);
        if (!bl2) {
            return false;
        }
        comparable = this.remaining;
        object = ((PremiumConsumeDto)object).remaining;
        boolean bl4 = Intrinsics.c(comparable, object);
        if (!bl4) {
            return false;
        }
        return bl;
    }

    public final Integer getRemaining() {
        return this.remaining;
    }

    public final Boolean getSuccess() {
        return this.success;
    }

    public int hashCode() {
        int n8;
        Boolean bl = this.success;
        int n9 = 0;
        if (bl == null) {
            n8 = 0;
            bl = null;
        } else {
            n8 = ((Object)bl).hashCode();
        }
        n8 *= 31;
        Integer n10 = this.remaining;
        if (n10 != null) {
            n9 = ((Object)n10).hashCode();
        }
        return n8 + n9;
    }

    public String toString() {
        Boolean bl = this.success;
        Integer n8 = this.remaining;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("PremiumConsumeDto(success=");
        stringBuilder.append(bl);
        stringBuilder.append(", remaining=");
        stringBuilder.append(n8);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

