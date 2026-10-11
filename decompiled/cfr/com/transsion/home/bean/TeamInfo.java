/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.home.bean.TeamInfo$a;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class TeamInfo
implements Parcelable {
    public static final int $stable;
    public static final Parcelable.Creator CREATOR;
    private String avatar;
    private String id;
    private String name;
    private String score;

    static {
        TeamInfo$a teamInfo$a = new TeamInfo$a();
        CREATOR = teamInfo$a;
        $stable = 8;
    }

    public TeamInfo() {
        this(null, null, null, null, 15, null);
    }

    public TeamInfo(String string2, String string3, String string4, String string5) {
        this.id = string2;
        this.name = string3;
        this.avatar = string4;
        this.score = string5;
    }

    public /* synthetic */ TeamInfo(String string2, String string3, String string4, String string5, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = null;
        }
        if ((n9 = n8 & 2) != 0) {
            string3 = null;
        }
        if ((n9 = n8 & 4) != 0) {
            string4 = null;
        }
        if ((n8 &= 8) != 0) {
            string5 = null;
        }
        this(string2, string3, string4, string5);
    }

    public static /* synthetic */ TeamInfo copy$default(TeamInfo teamInfo, String string2, String string3, String string4, String string5, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = teamInfo.id;
        }
        if ((n9 = n8 & 2) != 0) {
            string3 = teamInfo.name;
        }
        if ((n9 = n8 & 4) != 0) {
            string4 = teamInfo.avatar;
        }
        if ((n8 &= 8) != 0) {
            string5 = teamInfo.score;
        }
        return teamInfo.copy(string2, string3, string4, string5);
    }

    public final String component1() {
        return this.id;
    }

    public final String component2() {
        return this.name;
    }

    public final String component3() {
        return this.avatar;
    }

    public final String component4() {
        return this.score;
    }

    public final TeamInfo copy(String string2, String string3, String string4, String string5) {
        TeamInfo teamInfo = new TeamInfo(string2, string3, string4, string5);
        return teamInfo;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof TeamInfo;
        if (!bl2) {
            return false;
        }
        object = (TeamInfo)object;
        String string2 = this.id;
        String string3 = ((TeamInfo)object).id;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        string2 = this.name;
        string3 = ((TeamInfo)object).name;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        string2 = this.avatar;
        string3 = ((TeamInfo)object).avatar;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        string2 = this.score;
        object = ((TeamInfo)object).score;
        boolean bl3 = Intrinsics.c(string2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final String getAvatar() {
        return this.avatar;
    }

    public final String getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final String getScore() {
        return this.score;
    }

    public int hashCode() {
        int n8;
        int n9;
        String string2 = this.id;
        int n10 = 0;
        if (string2 == null) {
            n9 = 0;
            string2 = null;
        } else {
            n9 = string2.hashCode();
        }
        n9 *= 31;
        String string3 = this.name;
        if (string3 == null) {
            n8 = 0;
            string3 = null;
        } else {
            n8 = string3.hashCode();
        }
        n9 = (n9 + n8) * 31;
        string3 = this.avatar;
        if (string3 == null) {
            n8 = 0;
            string3 = null;
        } else {
            n8 = string3.hashCode();
        }
        n9 = (n9 + n8) * 31;
        string3 = this.score;
        if (string3 != null) {
            n10 = string3.hashCode();
        }
        return n9 + n10;
    }

    public final void setAvatar(String string2) {
        this.avatar = string2;
    }

    public final void setId(String string2) {
        this.id = string2;
    }

    public final void setName(String string2) {
        this.name = string2;
    }

    public final void setScore(String string2) {
        this.score = string2;
    }

    public String toString() {
        String string2 = this.id;
        String string3 = this.name;
        String string4 = this.avatar;
        String string5 = this.score;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("TeamInfo(id=");
        stringBuilder.append(string2);
        stringBuilder.append(", name=");
        stringBuilder.append(string3);
        stringBuilder.append(", avatar=");
        stringBuilder.append(string4);
        stringBuilder.append(", score=");
        stringBuilder.append(string5);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        String string2 = this.id;
        parcel.writeString(string2);
        string2 = this.name;
        parcel.writeString(string2);
        string2 = this.avatar;
        parcel.writeString(string2);
        string2 = this.score;
        parcel.writeString(string2);
    }
}

