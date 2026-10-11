/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.push.feature.sport;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.push.feature.sport.TeamInfoMatch$a;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class TeamInfoMatch
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private String abbreviation;
    private String avatar;
    private String id;
    private String name;
    private String score;
    private String type;
    private String voteCount;

    static {
        TeamInfoMatch$a teamInfoMatch$a = new TeamInfoMatch$a();
        CREATOR = teamInfoMatch$a;
    }

    public TeamInfoMatch() {
        this(null, null, null, null, null, null, null, 127, null);
    }

    public TeamInfoMatch(String string2, String string3, String string4, String string5, String string6, String string7, String string8) {
        this.id = string2;
        this.name = string3;
        this.score = string4;
        this.avatar = string5;
        this.voteCount = string6;
        this.type = string7;
        this.abbreviation = string8;
    }

    public /* synthetic */ TeamInfoMatch(String object, String object2, String string2, String string3, String string4, String string5, String string6, int n8, DefaultConstructorMarker object3) {
        String string7;
        int n9 = n8 & 1;
        if (n9 != 0) {
            n9 = 0;
            object3 = null;
        } else {
            object3 = object;
        }
        int n10 = n8 & 2;
        Object object4 = n10 != 0 ? null : object2;
        n10 = n8 & 4;
        String string8 = n10 != 0 ? null : string2;
        n10 = n8 & 8;
        String string9 = n10 != 0 ? null : string3;
        n10 = n8 & 0x10;
        String string10 = n10 != 0 ? null : string4;
        n10 = n8 & 0x20;
        String string11 = n10 != 0 ? null : string5;
        n10 = n8 & 0x40;
        if (n10 != 0) {
            n8 = 0;
            string7 = null;
        } else {
            string7 = string6;
        }
        object = this;
        object2 = object3;
        string2 = object4;
        string3 = string8;
        string4 = string9;
        string5 = string10;
        string6 = string11;
        this((String)object3, (String)object4, string8, string9, string10, string11, string7);
    }

    public static /* synthetic */ TeamInfoMatch copy$default(TeamInfoMatch teamInfoMatch, String string2, String object, String string3, String object2, String string4, String string5, String string6, int n8, Object object3) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = teamInfoMatch.id;
        }
        if ((n9 = n8 & 2) != 0) {
            object = teamInfoMatch.name;
        }
        object3 = object;
        int n10 = n8 & 4;
        if (n10 != 0) {
            string3 = teamInfoMatch.score;
        }
        String string7 = string3;
        n10 = n8 & 8;
        if (n10 != 0) {
            object2 = teamInfoMatch.avatar;
        }
        String string8 = object2;
        n10 = n8 & 0x10;
        if (n10 != 0) {
            string4 = teamInfoMatch.voteCount;
        }
        String string9 = string4;
        n10 = n8 & 0x20;
        if (n10 != 0) {
            string5 = teamInfoMatch.type;
        }
        String string10 = string5;
        n10 = n8 & 0x40;
        if (n10 != 0) {
            string6 = teamInfoMatch.abbreviation;
        }
        String string11 = string6;
        object = teamInfoMatch;
        string3 = string2;
        object2 = object3;
        string4 = string7;
        string5 = string8;
        string6 = string9;
        object3 = string11;
        return teamInfoMatch.copy(string2, (String)object2, string7, string8, string9, string10, string11);
    }

    public final String component1() {
        return this.id;
    }

    public final String component2() {
        return this.name;
    }

    public final String component3() {
        return this.score;
    }

    public final String component4() {
        return this.avatar;
    }

    public final String component5() {
        return this.voteCount;
    }

    public final String component6() {
        return this.type;
    }

    public final String component7() {
        return this.abbreviation;
    }

    public final TeamInfoMatch copy(String string2, String string3, String string4, String string5, String string6, String string7, String string8) {
        TeamInfoMatch teamInfoMatch = new TeamInfoMatch(string2, string3, string4, string5, string6, string7, string8);
        return teamInfoMatch;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof TeamInfoMatch;
        if (!bl2) {
            return false;
        }
        object = (TeamInfoMatch)object;
        String string2 = this.id;
        String string3 = ((TeamInfoMatch)object).id;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        string2 = this.name;
        string3 = ((TeamInfoMatch)object).name;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        string2 = this.score;
        string3 = ((TeamInfoMatch)object).score;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        string2 = this.avatar;
        string3 = ((TeamInfoMatch)object).avatar;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        string2 = this.voteCount;
        string3 = ((TeamInfoMatch)object).voteCount;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        string2 = this.type;
        string3 = ((TeamInfoMatch)object).type;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        string2 = this.abbreviation;
        object = ((TeamInfoMatch)object).abbreviation;
        boolean bl3 = Intrinsics.c(string2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final String getAbbreviation() {
        return this.abbreviation;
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

    public final String getType() {
        return this.type;
    }

    public final String getVoteCount() {
        return this.voteCount;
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
        string3 = this.score;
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
        string3 = this.voteCount;
        if (string3 == null) {
            n8 = 0;
            string3 = null;
        } else {
            n8 = string3.hashCode();
        }
        n9 = (n9 + n8) * 31;
        string3 = this.type;
        if (string3 == null) {
            n8 = 0;
            string3 = null;
        } else {
            n8 = string3.hashCode();
        }
        n9 = (n9 + n8) * 31;
        string3 = this.abbreviation;
        if (string3 != null) {
            n10 = string3.hashCode();
        }
        return n9 + n10;
    }

    public final void setAbbreviation(String string2) {
        this.abbreviation = string2;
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

    public final void setType(String string2) {
        this.type = string2;
    }

    public final void setVoteCount(String string2) {
        this.voteCount = string2;
    }

    public String toString() {
        String string2 = this.id;
        String string3 = this.name;
        String string4 = this.score;
        String string5 = this.avatar;
        String string6 = this.voteCount;
        String string7 = this.type;
        String string8 = this.abbreviation;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("TeamInfoMatch(id=");
        stringBuilder.append(string2);
        stringBuilder.append(", name=");
        stringBuilder.append(string3);
        stringBuilder.append(", score=");
        stringBuilder.append(string4);
        stringBuilder.append(", avatar=");
        stringBuilder.append(string5);
        stringBuilder.append(", voteCount=");
        stringBuilder.append(string6);
        stringBuilder.append(", type=");
        stringBuilder.append(string7);
        stringBuilder.append(", abbreviation=");
        stringBuilder.append(string8);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        String string2 = this.id;
        parcel.writeString(string2);
        string2 = this.name;
        parcel.writeString(string2);
        string2 = this.score;
        parcel.writeString(string2);
        string2 = this.avatar;
        parcel.writeString(string2);
        string2 = this.voteCount;
        parcel.writeString(string2);
        string2 = this.type;
        parcel.writeString(string2);
        string2 = this.abbreviation;
        parcel.writeString(string2);
    }
}

