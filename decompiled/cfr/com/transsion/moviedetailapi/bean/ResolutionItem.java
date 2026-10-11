/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetailapi.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.moviedetailapi.bean.ResolutionItem$a;
import kotlin.jvm.internal.Intrinsics;

public final class ResolutionItem
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private final int epNum;
    private final int resolution;

    static {
        ResolutionItem$a resolutionItem$a = new ResolutionItem$a();
        CREATOR = resolutionItem$a;
    }

    public ResolutionItem(int n8, int n9) {
        this.resolution = n8;
        this.epNum = n9;
    }

    public static /* synthetic */ ResolutionItem copy$default(ResolutionItem resolutionItem, int n8, int n9, int n10, Object object) {
        int n11 = n10 & 1;
        if (n11 != 0) {
            n8 = resolutionItem.resolution;
        }
        if ((n10 &= 2) != 0) {
            n9 = resolutionItem.epNum;
        }
        return resolutionItem.copy(n8, n9);
    }

    public final int component1() {
        return this.resolution;
    }

    public final int component2() {
        return this.epNum;
    }

    public final ResolutionItem copy(int n8, int n9) {
        ResolutionItem resolutionItem = new ResolutionItem(n8, n9);
        return resolutionItem;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        int n8 = object instanceof ResolutionItem;
        if (n8 == 0) {
            return false;
        }
        object = (ResolutionItem)object;
        n8 = this.resolution;
        int n9 = ((ResolutionItem)object).resolution;
        if (n8 != n9) {
            return false;
        }
        n8 = this.epNum;
        int n10 = ((ResolutionItem)object).epNum;
        if (n8 != n10) {
            return false;
        }
        return bl;
    }

    public final int getEpNum() {
        return this.epNum;
    }

    public final int getResolution() {
        return this.resolution;
    }

    public int hashCode() {
        int n8 = this.resolution * 31;
        int n9 = this.epNum;
        return n8 + n9;
    }

    public String toString() {
        int n8 = this.resolution;
        int n9 = this.epNum;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ResolutionItem(resolution=");
        stringBuilder.append(n8);
        stringBuilder.append(", epNum=");
        stringBuilder.append(n9);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        n8 = this.resolution;
        parcel.writeInt(n8);
        n8 = this.epNum;
        parcel.writeInt(n8);
    }
}

