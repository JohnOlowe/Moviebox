package com.transsion.mbwidget.data;

import androidx.collection.s;
import androidx.core.app.NotificationCompat;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B]\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u000bHÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u000eHÆ\u0003Ji\u0010'\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\n\u001a\u00020\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\r\u001a\u00020\u000eHÆ\u0001J\u0013\u0010(\u001a\u00020)2\b\u0010*\u001a\u0004\u0018\u00010+HÖ\u0003J\t\u0010,\u001a\u00020-HÖ\u0001J\t\u0010.\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0012R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0012R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0012R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001d¨\u0006/"}, d2 = {"Lcom/transsion/mbwidget/data/SportMatch;", "Ljava/io/Serializable;", "matchId", "", "sportType", "Lcom/transsion/mbwidget/data/SportType;", "team1Name", "team1Logo", "team2Name", "team2Logo", "matchTime", "", "deeplink", "status", "Lcom/transsion/mbwidget/data/MatchStatus;", "<init>", "(Ljava/lang/String;Lcom/transsion/mbwidget/data/SportType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Lcom/transsion/mbwidget/data/MatchStatus;)V", "getMatchId", "()Ljava/lang/String;", "getSportType", "()Lcom/transsion/mbwidget/data/SportType;", "getTeam1Name", "getTeam1Logo", "getTeam2Name", "getTeam2Logo", "getMatchTime", "()J", "getDeeplink", "getStatus", "()Lcom/transsion/mbwidget/data/MatchStatus;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "", "hashCode", "", "toString", "DeskWidget_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class SportMatch implements Serializable {
    private final String deeplink;
    private final String matchId;
    private final long matchTime;
    private final SportType sportType;
    private final MatchStatus status;
    private final String team1Logo;
    private final String team1Name;
    private final String team2Logo;
    private final String team2Name;

    public SportMatch(String str, SportType sportType2, String str2, String str3, String str4, String str5, long j11, String str6, MatchStatus matchStatus) {
        Intrinsics.h(str, "matchId");
        Intrinsics.h(sportType2, "sportType");
        Intrinsics.h(str2, "team1Name");
        Intrinsics.h(str4, "team2Name");
        Intrinsics.h(matchStatus, NotificationCompat.CATEGORY_STATUS);
        this.matchId = str;
        this.sportType = sportType2;
        this.team1Name = str2;
        this.team1Logo = str3;
        this.team2Name = str4;
        this.team2Logo = str5;
        this.matchTime = j11;
        this.deeplink = str6;
        this.status = matchStatus;
    }

    public static /* synthetic */ SportMatch copy$default(SportMatch sportMatch, String str, SportType sportType2, String str2, String str3, String str4, String str5, long j11, String str6, MatchStatus matchStatus, int i11, Object obj) {
        String str7;
        SportType sportType3;
        String str8;
        String str9;
        String str10;
        String str11;
        long j12;
        String str12;
        MatchStatus matchStatus2;
        SportMatch sportMatch2 = sportMatch;
        int i12 = i11;
        if ((i12 & 1) != 0) {
            str7 = sportMatch2.matchId;
        } else {
            str7 = str;
        }
        if ((i12 & 2) != 0) {
            sportType3 = sportMatch2.sportType;
        } else {
            sportType3 = sportType2;
        }
        if ((i12 & 4) != 0) {
            str8 = sportMatch2.team1Name;
        } else {
            str8 = str2;
        }
        if ((i12 & 8) != 0) {
            str9 = sportMatch2.team1Logo;
        } else {
            str9 = str3;
        }
        if ((i12 & 16) != 0) {
            str10 = sportMatch2.team2Name;
        } else {
            str10 = str4;
        }
        if ((i12 & 32) != 0) {
            str11 = sportMatch2.team2Logo;
        } else {
            str11 = str5;
        }
        if ((i12 & 64) != 0) {
            j12 = sportMatch2.matchTime;
        } else {
            j12 = j11;
        }
        if ((i12 & 128) != 0) {
            str12 = sportMatch2.deeplink;
        } else {
            str12 = str6;
        }
        if ((i12 & 256) != 0) {
            matchStatus2 = sportMatch2.status;
        } else {
            matchStatus2 = matchStatus;
        }
        return sportMatch.copy(str7, sportType3, str8, str9, str10, str11, j12, str12, matchStatus2);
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

    public final SportMatch copy(String str, SportType sportType2, String str2, String str3, String str4, String str5, long j11, String str6, MatchStatus matchStatus) {
        Intrinsics.h(str, "matchId");
        Intrinsics.h(sportType2, "sportType");
        Intrinsics.h(str2, "team1Name");
        String str7 = str4;
        Intrinsics.h(str7, "team2Name");
        MatchStatus matchStatus2 = matchStatus;
        Intrinsics.h(matchStatus2, NotificationCompat.CATEGORY_STATUS);
        return new SportMatch(str, sportType2, str2, str3, str7, str5, j11, str6, matchStatus2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SportMatch)) {
            return false;
        }
        SportMatch sportMatch = (SportMatch) obj;
        if (Intrinsics.c(this.matchId, sportMatch.matchId) && this.sportType == sportMatch.sportType && Intrinsics.c(this.team1Name, sportMatch.team1Name) && Intrinsics.c(this.team1Logo, sportMatch.team1Logo) && Intrinsics.c(this.team2Name, sportMatch.team2Name) && Intrinsics.c(this.team2Logo, sportMatch.team2Logo) && this.matchTime == sportMatch.matchTime && Intrinsics.c(this.deeplink, sportMatch.deeplink) && this.status == sportMatch.status) {
            return true;
        }
        return false;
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
        int i11;
        int i12;
        int hashCode = ((((this.matchId.hashCode() * 31) + this.sportType.hashCode()) * 31) + this.team1Name.hashCode()) * 31;
        String str = this.team1Logo;
        int i13 = 0;
        if (str == null) {
            i11 = 0;
        } else {
            i11 = str.hashCode();
        }
        int hashCode2 = (((hashCode + i11) * 31) + this.team2Name.hashCode()) * 31;
        String str2 = this.team2Logo;
        if (str2 == null) {
            i12 = 0;
        } else {
            i12 = str2.hashCode();
        }
        int a11 = (((hashCode2 + i12) * 31) + s.a(this.matchTime)) * 31;
        String str3 = this.deeplink;
        if (str3 != null) {
            i13 = str3.hashCode();
        }
        return ((a11 + i13) * 31) + this.status.hashCode();
    }

    public String toString() {
        String str = this.matchId;
        SportType sportType2 = this.sportType;
        String str2 = this.team1Name;
        String str3 = this.team1Logo;
        String str4 = this.team2Name;
        String str5 = this.team2Logo;
        long j11 = this.matchTime;
        String str6 = this.deeplink;
        MatchStatus matchStatus = this.status;
        return "SportMatch(matchId=" + str + ", sportType=" + sportType2 + ", team1Name=" + str2 + ", team1Logo=" + str3 + ", team2Name=" + str4 + ", team2Logo=" + str5 + ", matchTime=" + j11 + ", deeplink=" + str6 + ", status=" + matchStatus + ")";
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ SportMatch(java.lang.String r15, com.transsion.mbwidget.data.SportType r16, java.lang.String r17, java.lang.String r18, java.lang.String r19, java.lang.String r20, long r21, java.lang.String r23, com.transsion.mbwidget.data.MatchStatus r24, int r25, kotlin.jvm.internal.DefaultConstructorMarker r26) {
        /*
            r14 = this;
            r0 = r25
            r1 = r0 & 8
            r2 = 0
            if (r1 == 0) goto L_0x0009
            r7 = r2
            goto L_0x000b
        L_0x0009:
            r7 = r18
        L_0x000b:
            r1 = r0 & 32
            if (r1 == 0) goto L_0x0011
            r9 = r2
            goto L_0x0013
        L_0x0011:
            r9 = r20
        L_0x0013:
            r1 = r0 & 128(0x80, float:1.8E-43)
            if (r1 == 0) goto L_0x0019
            r12 = r2
            goto L_0x001b
        L_0x0019:
            r12 = r23
        L_0x001b:
            r0 = r0 & 256(0x100, float:3.59E-43)
            if (r0 == 0) goto L_0x0023
            com.transsion.mbwidget.data.MatchStatus r0 = com.transsion.mbwidget.data.MatchStatus.UNKNOWN
            r13 = r0
            goto L_0x0025
        L_0x0023:
            r13 = r24
        L_0x0025:
            r3 = r14
            r4 = r15
            r5 = r16
            r6 = r17
            r8 = r19
            r10 = r21
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r12, r13)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.mbwidget.data.SportMatch.<init>(java.lang.String, com.transsion.mbwidget.data.SportType, java.lang.String, java.lang.String, java.lang.String, java.lang.String, long, java.lang.String, com.transsion.mbwidget.data.MatchStatus, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
