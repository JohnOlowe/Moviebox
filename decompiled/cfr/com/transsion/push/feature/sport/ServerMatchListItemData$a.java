/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.push.feature.sport;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.push.feature.sport.ServerMatchListItemData;
import com.transsion.push.feature.sport.TeamInfoMatch;
import kotlin.jvm.internal.Intrinsics;

public final class ServerMatchListItemData$a
implements Parcelable.Creator {
    public final ServerMatchListItemData a(Parcel parcel) {
        ServerMatchListItemData serverMatchListItemData;
        Object object;
        Parcel parcel2 = parcel;
        Intrinsics.h(parcel, "parcel");
        String string2 = parcel.readString();
        int n8 = parcel.readInt();
        TeamInfoMatch teamInfoMatch = null;
        if (n8 == 0) {
            n8 = 0;
            object = null;
        } else {
            object = TeamInfoMatch.CREATOR.createFromParcel(parcel);
        }
        TeamInfoMatch teamInfoMatch2 = object;
        teamInfoMatch2 = (TeamInfoMatch)object;
        n8 = parcel.readInt();
        if (n8 != 0) {
            object = TeamInfoMatch.CREATOR;
            teamInfoMatch = object.createFromParcel(parcel2);
        }
        Object object2 = teamInfoMatch;
        object2 = teamInfoMatch;
        String string3 = parcel.readString();
        String string4 = parcel.readString();
        String string5 = parcel.readString();
        String string6 = parcel.readString();
        String string7 = parcel.readString();
        String string8 = parcel.readString();
        String string9 = parcel.readString();
        String string10 = parcel.readString();
        String string11 = parcel.readString();
        String string12 = parcel.readString();
        String string13 = parcel.readString();
        String string14 = parcel.readString();
        int n9 = parcel.readInt();
        String string15 = parcel.readString();
        String string16 = parcel.readString();
        String string17 = parcel.readString();
        n8 = parcel.readInt();
        teamInfoMatch = null;
        boolean bl = true;
        float f9 = Float.MIN_VALUE;
        boolean bl2 = n8 != 0 ? bl : false;
        n8 = parcel.readInt();
        if (n8 == 0) {
            bl = false;
            f9 = 0.0f;
        }
        String string18 = parcel.readString();
        String string19 = parcel.readString();
        object = serverMatchListItemData;
        teamInfoMatch = teamInfoMatch2;
        teamInfoMatch2 = object2;
        object2 = string3;
        string3 = string4;
        string4 = string5;
        string5 = string6;
        string6 = string7;
        string7 = string8;
        string8 = string9;
        string9 = string10;
        string10 = string11;
        string11 = string12;
        string12 = string13;
        string13 = string14;
        String string20 = string15;
        string15 = string16;
        string16 = string17;
        serverMatchListItemData = new ServerMatchListItemData(string2, teamInfoMatch, teamInfoMatch2, (String)object2, string3, string4, string5, string6, string7, string8, string9, string10, string11, string12, string14, n9, string20, string15, string17, bl2, bl, string18, string19);
        return serverMatchListItemData;
    }

    public final ServerMatchListItemData[] b(int n8) {
        return new ServerMatchListItemData[n8];
    }
}

