/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search_pugc.bean;

import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

public final class SeasonInfoResolution
implements Serializable {
    private final Integer epNum;
    private final Integer resolution;

    public SeasonInfoResolution(Integer n8, Integer n9) {
        this.resolution = n8;
        this.epNum = n9;
    }

    public static /* synthetic */ SeasonInfoResolution copy$default(SeasonInfoResolution seasonInfoResolution, Integer n8, Integer n9, int n10, Object object) {
        int n11 = n10 & 1;
        if (n11 != 0) {
            n8 = seasonInfoResolution.resolution;
        }
        if ((n10 &= 2) != 0) {
            n9 = seasonInfoResolution.epNum;
        }
        return seasonInfoResolution.copy(n8, n9);
    }

    public final Integer component1() {
        return this.resolution;
    }

    public final Integer component2() {
        return this.epNum;
    }

    public final SeasonInfoResolution copy(Integer n8, Integer n9) {
        SeasonInfoResolution seasonInfoResolution = new SeasonInfoResolution(n8, n9);
        return seasonInfoResolution;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof SeasonInfoResolution;
        if (!bl2) {
            return false;
        }
        object = (SeasonInfoResolution)object;
        Integer n8 = this.resolution;
        Integer n9 = ((SeasonInfoResolution)object).resolution;
        bl2 = Intrinsics.c(n8, n9);
        if (!bl2) {
            return false;
        }
        n8 = this.epNum;
        object = ((SeasonInfoResolution)object).epNum;
        boolean bl3 = Intrinsics.c(n8, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final Integer getEpNum() {
        return this.epNum;
    }

    public final Integer getResolution() {
        return this.resolution;
    }

    public int hashCode() {
        int n8;
        Integer n9 = this.resolution;
        int n10 = 0;
        if (n9 == null) {
            n8 = 0;
            n9 = null;
        } else {
            n8 = ((Object)n9).hashCode();
        }
        n8 *= 31;
        Integer n11 = this.epNum;
        if (n11 != null) {
            n10 = ((Object)n11).hashCode();
        }
        return n8 + n10;
    }

    public String toString() {
        Integer n8 = this.resolution;
        Integer n9 = this.epNum;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SeasonInfoResolution(resolution=");
        stringBuilder.append(n8);
        stringBuilder.append(", epNum=");
        stringBuilder.append(n9);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

