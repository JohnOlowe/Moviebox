package com.transsion.search_pugc.bean;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\bJ\u0010\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\bJ&\u0010\r\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u000eJ\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0004¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0004¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\n\u0010\b¨\u0006\u0016"}, d2 = {"Lcom/transsion/search_pugc/bean/SeasonInfoResolution;", "Ljava/io/Serializable;", "resolution", "", "epNum", "<init>", "(Ljava/lang/Integer;Ljava/lang/Integer;)V", "getResolution", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getEpNum", "component1", "component2", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/transsion/search_pugc/bean/SeasonInfoResolution;", "equals", "", "other", "", "hashCode", "toString", "", "Search_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class SeasonInfoResolution implements Serializable {
    @SerializedName("epNum")
    private final Integer epNum;
    @SerializedName("resolution")
    private final Integer resolution;

    public SeasonInfoResolution(Integer num, Integer num2) {
        this.resolution = num;
        this.epNum = num2;
    }

    public static /* synthetic */ SeasonInfoResolution copy$default(SeasonInfoResolution seasonInfoResolution, Integer num, Integer num2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            num = seasonInfoResolution.resolution;
        }
        if ((i11 & 2) != 0) {
            num2 = seasonInfoResolution.epNum;
        }
        return seasonInfoResolution.copy(num, num2);
    }

    public final Integer component1() {
        return this.resolution;
    }

    public final Integer component2() {
        return this.epNum;
    }

    public final SeasonInfoResolution copy(Integer num, Integer num2) {
        return new SeasonInfoResolution(num, num2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SeasonInfoResolution)) {
            return false;
        }
        SeasonInfoResolution seasonInfoResolution = (SeasonInfoResolution) obj;
        if (Intrinsics.c(this.resolution, seasonInfoResolution.resolution) && Intrinsics.c(this.epNum, seasonInfoResolution.epNum)) {
            return true;
        }
        return false;
    }

    public final Integer getEpNum() {
        return this.epNum;
    }

    public final Integer getResolution() {
        return this.resolution;
    }

    public int hashCode() {
        int i11;
        Integer num = this.resolution;
        int i12 = 0;
        if (num == null) {
            i11 = 0;
        } else {
            i11 = num.hashCode();
        }
        int i13 = i11 * 31;
        Integer num2 = this.epNum;
        if (num2 != null) {
            i12 = num2.hashCode();
        }
        return i13 + i12;
    }

    public String toString() {
        Integer num = this.resolution;
        Integer num2 = this.epNum;
        return "SeasonInfoResolution(resolution=" + num + ", epNum=" + num2 + ")";
    }
}
