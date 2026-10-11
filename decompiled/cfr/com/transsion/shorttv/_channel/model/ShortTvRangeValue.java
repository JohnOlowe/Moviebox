/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv._channel.model;

import java.io.Serializable;

public final class ShortTvRangeValue
implements Serializable {
    private final float maxVal;
    private final float minVal;

    public ShortTvRangeValue(float f9, float f10) {
        this.minVal = f9;
        this.maxVal = f10;
    }

    public static /* synthetic */ ShortTvRangeValue copy$default(ShortTvRangeValue shortTvRangeValue, float f9, float f10, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            f9 = shortTvRangeValue.minVal;
        }
        if ((n8 &= 2) != 0) {
            f10 = shortTvRangeValue.maxVal;
        }
        return shortTvRangeValue.copy(f9, f10);
    }

    public final float component1() {
        return this.minVal;
    }

    public final float component2() {
        return this.maxVal;
    }

    public final ShortTvRangeValue copy(float f9, float f10) {
        ShortTvRangeValue shortTvRangeValue = new ShortTvRangeValue(f9, f10);
        return shortTvRangeValue;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        int n8 = object instanceof ShortTvRangeValue;
        if (n8 == 0) {
            return false;
        }
        object = (ShortTvRangeValue)object;
        float f9 = this.minVal;
        float f10 = ((ShortTvRangeValue)object).minVal;
        n8 = Float.compare(f9, f10);
        if (n8 != 0) {
            return false;
        }
        f9 = this.maxVal;
        float f11 = ((ShortTvRangeValue)object).maxVal;
        int n9 = Float.compare(f9, f11);
        if (n9 != 0) {
            return false;
        }
        return bl;
    }

    public final float getMaxVal() {
        return this.maxVal;
    }

    public final float getMinVal() {
        return this.minVal;
    }

    public int hashCode() {
        int n8 = Float.floatToIntBits(this.minVal) * 31;
        int n9 = Float.floatToIntBits(this.maxVal);
        return n8 + n9;
    }

    public String toString() {
        float f9 = this.minVal;
        float f10 = this.maxVal;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ShortTvRangeValue(minVal=");
        stringBuilder.append(f9);
        stringBuilder.append(", maxVal=");
        stringBuilder.append(f10);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

