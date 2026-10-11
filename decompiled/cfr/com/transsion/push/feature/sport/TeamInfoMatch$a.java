/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.push.feature.sport;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.push.feature.sport.TeamInfoMatch;
import kotlin.jvm.internal.Intrinsics;

public final class TeamInfoMatch$a
implements Parcelable.Creator {
    public final TeamInfoMatch a(Parcel parcel) {
        Intrinsics.h(parcel, "parcel");
        String string2 = parcel.readString();
        String string3 = parcel.readString();
        String string4 = parcel.readString();
        String string5 = parcel.readString();
        String string6 = parcel.readString();
        String string7 = parcel.readString();
        String string8 = parcel.readString();
        TeamInfoMatch teamInfoMatch = new TeamInfoMatch(string2, string3, string4, string5, string6, string7, string8);
        return teamInfoMatch;
    }

    public final TeamInfoMatch[] b(int n8) {
        return new TeamInfoMatch[n8];
    }
}

