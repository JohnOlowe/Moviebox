/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.setting.labelsfeedback.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.usercenter.setting.labelsfeedback.model.FbTvData$a;
import kotlin.jvm.internal.Intrinsics;

public final class FbTvData
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private final int episode;
    private final String id;
    private final int season;

    static {
        FbTvData$a fbTvData$a = new FbTvData$a();
        CREATOR = fbTvData$a;
    }

    public FbTvData(String string2, int n8, int n9) {
        Intrinsics.h(string2, "id");
        this.id = string2;
        this.season = n8;
        this.episode = n9;
    }

    public static /* synthetic */ FbTvData copy$default(FbTvData fbTvData, String string2, int n8, int n9, int n10, Object object) {
        int n11 = n10 & 1;
        if (n11 != 0) {
            string2 = fbTvData.id;
        }
        if ((n11 = n10 & 2) != 0) {
            n8 = fbTvData.season;
        }
        if ((n10 &= 4) != 0) {
            n9 = fbTvData.episode;
        }
        return fbTvData.copy(string2, n8, n9);
    }

    public final String component1() {
        return this.id;
    }

    public final int component2() {
        return this.season;
    }

    public final int component3() {
        return this.episode;
    }

    public final FbTvData copy(String string2, int n8, int n9) {
        Intrinsics.h(string2, "id");
        FbTvData fbTvData = new FbTvData(string2, n8, n9);
        return fbTvData;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        int n8 = object instanceof FbTvData;
        if (n8 == 0) {
            return false;
        }
        object = (FbTvData)object;
        String string2 = this.id;
        String string3 = ((FbTvData)object).id;
        n8 = Intrinsics.c(string2, string3);
        if (n8 == 0) {
            return false;
        }
        n8 = this.season;
        int n9 = ((FbTvData)object).season;
        if (n8 != n9) {
            return false;
        }
        n8 = this.episode;
        int n10 = ((FbTvData)object).episode;
        if (n8 != n10) {
            return false;
        }
        return bl;
    }

    public final int getEpisode() {
        return this.episode;
    }

    public final String getId() {
        return this.id;
    }

    public final int getSeason() {
        return this.season;
    }

    public int hashCode() {
        int n8 = this.id.hashCode() * 31;
        int n9 = this.season;
        n8 = (n8 + n9) * 31;
        n9 = this.episode;
        return n8 + n9;
    }

    public String toString() {
        String string2 = this.id;
        int n8 = this.season;
        int n9 = this.episode;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("FbTvData(id=");
        stringBuilder.append(string2);
        stringBuilder.append(", season=");
        stringBuilder.append(n8);
        stringBuilder.append(", episode=");
        stringBuilder.append(n9);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        String string2 = this.id;
        parcel.writeString(string2);
        n8 = this.season;
        parcel.writeInt(n8);
        n8 = this.episode;
        parcel.writeInt(n8);
    }
}

