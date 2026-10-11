/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.shorttv_pugc.bean.TeamInfo;
import kotlin.jvm.internal.Intrinsics;

public final class TeamInfo$a
implements Parcelable.Creator {
    public final TeamInfo a(Parcel object) {
        Intrinsics.h(object, "parcel");
        String string2 = ((Parcel)object).readString();
        String string3 = ((Parcel)object).readString();
        String string4 = ((Parcel)object).readString();
        object = ((Parcel)object).readString();
        TeamInfo teamInfo = new TeamInfo(string2, string3, string4, (String)object);
        return teamInfo;
    }

    public final TeamInfo[] b(int n8) {
        return new TeamInfo[n8];
    }
}

