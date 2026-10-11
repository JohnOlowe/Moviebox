/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.mbwidget.data;

import androidx.collection.s;
import com.transsion.mbwidget.data.MatchStatus;
import com.transsion.mbwidget.data.SportType;
import java.io.Serializable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class SportMatch
implements Serializable {
    private final String deeplink;
    private final String matchId;
    private final long matchTime;
    private final SportType sportType;
    private final MatchStatus status;
    private final String team1Logo;
    private final String team1Name;
    private final String team2Logo;
    private final String team2Name;

    public SportMatch(String string2, SportType sportType, String string3, String string4, String string5, String string6, long l8, String string7, MatchStatus matchStatus) {
        Intrinsics.h(string2, "matchId");
        Intrinsics.h((Object)sportType, "sportType");
        Intrinsics.h(string3, "team1Name");
        Intrinsics.h(string5, "team2Name");
        Intrinsics.h((Object)matchStatus, "status");
        this.matchId = string2;
        this.sportType = sportType;
        this.team1Name = string3;
        this.team1Logo = string4;
        this.team2Name = string5;
        this.team2Logo = string6;
        this.matchTime = l8;
        this.deeplink = string7;
        this.status = matchStatus;
    }

    public /* synthetic */ SportMatch(String string2, SportType sportType, String string3, String string4, String string5, String string6, long l8, String string7, MatchStatus matchStatus, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        MatchStatus matchStatus2;
        int n9 = n8;
        int n10 = n8 & 8;
        String string8 = n10 != 0 ? null : string4;
        n10 = n9 & 0x20;
        String string9 = n10 != 0 ? null : string6;
        n10 = n9 & 0x80;
        String string10 = n10 != 0 ? null : string7;
        MatchStatus matchStatus3 = (n9 &= 0x100) != 0 ? (matchStatus2 = MatchStatus.UNKNOWN) : matchStatus;
        this(string2, sportType, string3, string8, string5, string9, l8, string10, matchStatus3);
    }

    public static /* synthetic */ SportMatch copy$default(SportMatch sportMatch, String string2, SportType sportType, String string3, String string4, String string5, String string6, long l8, String string7, MatchStatus matchStatus, int n8, Object object) {
        SportMatch sportMatch2 = sportMatch;
        int n9 = n8;
        int n10 = n8 & 1;
        String string8 = n10 != 0 ? sportMatch.matchId : string2;
        int n11 = n9 & 2;
        SportType sportType2 = n11 != 0 ? sportMatch2.sportType : sportType;
        int n12 = n9 & 4;
        String string9 = n12 != 0 ? sportMatch2.team1Name : string3;
        int n13 = n9 & 8;
        String string10 = n13 != 0 ? sportMatch2.team1Logo : string4;
        int n14 = n9 & 0x10;
        String string11 = n14 != 0 ? sportMatch2.team2Name : string5;
        int n15 = n9 & 0x20;
        String string12 = n15 != 0 ? sportMatch2.team2Logo : string6;
        int n16 = n9 & 0x40;
        long l9 = n16 != 0 ? sportMatch2.matchTime : l8;
        int n17 = n9 & 0x80;
        String string13 = n17 != 0 ? sportMatch2.deeplink : string7;
        MatchStatus matchStatus2 = (n9 &= 0x100) != 0 ? sportMatch2.status : matchStatus;
        string2 = string8;
        sportType = sportType2;
        string3 = string9;
        string4 = string10;
        string5 = string11;
        string6 = string12;
        l8 = l9;
        string7 = string13;
        matchStatus = matchStatus2;
        return sportMatch.copy(string8, sportType2, string9, string10, string11, string12, l9, string13, matchStatus2);
    }

    public final String component1() {
        return this.matchId;
    }

    public final SportType component2() {
        return this.sportType;
    }

    public final String component3() {
        return this.team1Name;
    }

    public final String component4() {
        return this.team1Logo;
    }

    public final String component5() {
        return this.team2Name;
    }

    public final String component6() {
        return this.team2Logo;
    }

    public final long component7() {
        return this.matchTime;
    }

    public final String component8() {
        return this.deeplink;
    }

    public final MatchStatus component9() {
        return this.status;
    }

    public final SportMatch copy(String string2, SportType sportType, String string3, String string4, String string5, String string6, long l8, String string7, MatchStatus matchStatus) {
        Intrinsics.h(string2, "matchId");
        Intrinsics.h((Object)sportType, "sportType");
        Intrinsics.h(string3, "team1Name");
        Intrinsics.h(string5, "team2Name");
        Intrinsics.h((Object)matchStatus, "status");
        SportMatch sportMatch = new SportMatch(string2, sportType, string3, string4, string5, string6, l8, string7, matchStatus);
        return sportMatch;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        int n8 = object instanceof SportMatch;
        if (!n8) {
            return false;
        }
        object = (SportMatch)object;
        Object object2 = this.matchId;
        Object object3 = ((SportMatch)object).matchId;
        n8 = Intrinsics.c(object2, object3);
        if (!n8) {
            return false;
        }
        object2 = this.sportType;
        object3 = ((SportMatch)object).sportType;
        if (object2 != object3) {
            return false;
        }
        object2 = this.team1Name;
        object3 = ((SportMatch)object).team1Name;
        n8 = Intrinsics.c(object2, object3);
        if (!n8) {
            return false;
        }
        object2 = this.team1Logo;
        object3 = ((SportMatch)object).team1Logo;
        n8 = Intrinsics.c(object2, object3);
        if (!n8) {
            return false;
        }
        object2 = this.team2Name;
        object3 = ((SportMatch)object).team2Name;
        n8 = Intrinsics.c(object2, object3);
        if (!n8) {
            return false;
        }
        object2 = this.team2Logo;
        object3 = ((SportMatch)object).team2Logo;
        n8 = Intrinsics.c(object2, object3);
        if (!n8) {
            return false;
        }
        long l8 = this.matchTime;
        long l9 = ((SportMatch)object).matchTime;
        long l10 = l8 - l9;
        n8 = l10 == 0L ? 0 : (l10 < 0L ? -1 : 1);
        if (n8) {
            return false;
        }
        object2 = this.deeplink;
        object3 = ((SportMatch)object).deeplink;
        n8 = Intrinsics.c(object2, object3);
        if (!n8) {
            return false;
        }
        object2 = this.status;
        object = ((SportMatch)object).status;
        if (object2 != object) {
            return false;
        }
        return bl;
    }

    public final String getDeeplink() {
        return this.deeplink;
    }

    public final String getMatchId() {
        return this.matchId;
    }

    public final long getMatchTime() {
        return this.matchTime;
    }

    public final SportType getSportType() {
        return this.sportType;
    }

    public final MatchStatus getStatus() {
        return this.status;
    }

    public final String getTeam1Logo() {
        return this.team1Logo;
    }

    public final String getTeam1Name() {
        return this.team1Name;
    }

    public final String getTeam2Logo() {
        return this.team2Logo;
    }

    public final String getTeam2Name() {
        return this.team2Name;
    }

    public int hashCode() {
        String string2 = this.matchId;
        int n8 = string2.hashCode() * 31;
        int n9 = ((Object)((Object)this.sportType)).hashCode();
        n8 = (n8 + n9) * 31;
        n9 = this.team1Name.hashCode();
        n8 = (n8 + n9) * 31;
        String string3 = this.team1Logo;
        int n10 = 0;
        if (string3 == null) {
            n9 = 0;
            string3 = null;
        } else {
            n9 = string3.hashCode();
        }
        n8 = (n8 + n9) * 31;
        n9 = this.team2Name.hashCode();
        n8 = (n8 + n9) * 31;
        string3 = this.team2Logo;
        if (string3 == null) {
            n9 = 0;
            string3 = null;
        } else {
            n9 = string3.hashCode();
        }
        n8 = (n8 + n9) * 31;
        long l8 = this.matchTime;
        n9 = s.a(l8);
        n8 = (n8 + n9) * 31;
        string3 = this.deeplink;
        if (string3 != null) {
            n10 = string3.hashCode();
        }
        n8 = (n8 + n10) * 31;
        n9 = ((Object)((Object)this.status)).hashCode();
        return n8 + n9;
    }

    public String toString() {
        String string2 = this.matchId;
        SportType sportType = this.sportType;
        String string3 = this.team1Name;
        String string4 = this.team1Logo;
        String string5 = this.team2Name;
        String string6 = this.team2Logo;
        long l8 = this.matchTime;
        String string7 = this.deeplink;
        MatchStatus matchStatus = this.status;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SportMatch(matchId=");
        stringBuilder.append(string2);
        stringBuilder.append(", sportType=");
        stringBuilder.append((Object)sportType);
        stringBuilder.append(", team1Name=");
        stringBuilder.append(string3);
        stringBuilder.append(", team1Logo=");
        stringBuilder.append(string4);
        stringBuilder.append(", team2Name=");
        stringBuilder.append(string5);
        stringBuilder.append(", team2Logo=");
        stringBuilder.append(string6);
        stringBuilder.append(", matchTime=");
        stringBuilder.append(l8);
        stringBuilder.append(", deeplink=");
        stringBuilder.append(string7);
        stringBuilder.append(", status=");
        stringBuilder.append((Object)matchStatus);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

