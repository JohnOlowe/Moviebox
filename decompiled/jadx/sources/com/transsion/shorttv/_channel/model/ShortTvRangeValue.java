package com.transsion.shorttv._channel.model;

import java.io.Serializable;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/transsion/shorttv/_channel/model/ShortTvRangeValue;", "Ljava/io/Serializable;", "minVal", "", "maxVal", "<init>", "(FF)V", "getMinVal", "()F", "getMaxVal", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "shortTvLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class ShortTvRangeValue implements Serializable {
    private final float maxVal;
    private final float minVal;

    public ShortTvRangeValue(float f11, float f12) {
        this.minVal = f11;
        this.maxVal = f12;
    }

    public static /* synthetic */ ShortTvRangeValue copy$default(ShortTvRangeValue shortTvRangeValue, float f11, float f12, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            f11 = shortTvRangeValue.minVal;
        }
        if ((i11 & 2) != 0) {
            f12 = shortTvRangeValue.maxVal;
        }
        return shortTvRangeValue.copy(f11, f12);
    }

    public final float component1() {
        return this.minVal;
    }

    public final float component2() {
        return this.maxVal;
    }

    public final ShortTvRangeValue copy(float f11, float f12) {
        return new ShortTvRangeValue(f11, f12);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShortTvRangeValue)) {
            return false;
        }
        ShortTvRangeValue shortTvRangeValue = (ShortTvRangeValue) obj;
        if (Float.compare(this.minVal, shortTvRangeValue.minVal) == 0 && Float.compare(this.maxVal, shortTvRangeValue.maxVal) == 0) {
            return true;
        }
        return false;
    }

    public final float getMaxVal() {
        return this.maxVal;
    }

    public final float getMinVal() {
        return this.minVal;
    }

    public int hashCode() {
        return (Float.floatToIntBits(this.minVal) * 31) + Float.floatToIntBits(this.maxVal);
    }

    public String toString() {
        float f11 = this.minVal;
        float f12 = this.maxVal;
        return "ShortTvRangeValue(minVal=" + f11 + ", maxVal=" + f12 + ")";
    }
}
