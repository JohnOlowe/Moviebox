package com.transsion.mbwidget.data;

import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001BC\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003JE\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001d"}, d2 = {"Lcom/transsion/mbwidget/data/TeamMatchInfo;", "Ljava/io/Serializable;", "score", "", "crtRunsScored", "crtWicketsLost", "crtOvers", "crtOversExtraBalls", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getScore", "()Ljava/lang/String;", "getCrtRunsScored", "getCrtWicketsLost", "getCrtOvers", "getCrtOversExtraBalls", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "", "toString", "DeskWidget_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class TeamMatchInfo implements Serializable {
    private final String crtOvers;
    private final String crtOversExtraBalls;
    private final String crtRunsScored;
    private final String crtWicketsLost;
    private final String score;

    public TeamMatchInfo() {
        this((String) null, (String) null, (String) null, (String) null, (String) null, 31, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ TeamMatchInfo copy$default(TeamMatchInfo teamMatchInfo, String str, String str2, String str3, String str4, String str5, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = teamMatchInfo.score;
        }
        if ((i11 & 2) != 0) {
            str2 = teamMatchInfo.crtRunsScored;
        }
        String str6 = str2;
        if ((i11 & 4) != 0) {
            str3 = teamMatchInfo.crtWicketsLost;
        }
        String str7 = str3;
        if ((i11 & 8) != 0) {
            str4 = teamMatchInfo.crtOvers;
        }
        String str8 = str4;
        if ((i11 & 16) != 0) {
            str5 = teamMatchInfo.crtOversExtraBalls;
        }
        return teamMatchInfo.copy(str, str6, str7, str8, str5);
    }

    public final String component1() {
        return this.score;
    }

    public final String component2() {
        return this.crtRunsScored;
    }

    public final String component3() {
        return this.crtWicketsLost;
    }

    public final String component4() {
        return this.crtOvers;
    }

    public final String component5() {
        return this.crtOversExtraBalls;
    }

    public final TeamMatchInfo copy(String str, String str2, String str3, String str4, String str5) {
        return new TeamMatchInfo(str, str2, str3, str4, str5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TeamMatchInfo)) {
            return false;
        }
        TeamMatchInfo teamMatchInfo = (TeamMatchInfo) obj;
        if (Intrinsics.c(this.score, teamMatchInfo.score) && Intrinsics.c(this.crtRunsScored, teamMatchInfo.crtRunsScored) && Intrinsics.c(this.crtWicketsLost, teamMatchInfo.crtWicketsLost) && Intrinsics.c(this.crtOvers, teamMatchInfo.crtOvers) && Intrinsics.c(this.crtOversExtraBalls, teamMatchInfo.crtOversExtraBalls)) {
            return true;
        }
        return false;
    }

    public final String getCrtOvers() {
        return this.crtOvers;
    }

    public final String getCrtOversExtraBalls() {
        return this.crtOversExtraBalls;
    }

    public final String getCrtRunsScored() {
        return this.crtRunsScored;
    }

    public final String getCrtWicketsLost() {
        return this.crtWicketsLost;
    }

    public final String getScore() {
        return this.score;
    }

    public int hashCode() {
        int i11;
        int i12;
        int i13;
        int i14;
        String str = this.score;
        int i15 = 0;
        if (str == null) {
            i11 = 0;
        } else {
            i11 = str.hashCode();
        }
        int i16 = i11 * 31;
        String str2 = this.crtRunsScored;
        if (str2 == null) {
            i12 = 0;
        } else {
            i12 = str2.hashCode();
        }
        int i17 = (i16 + i12) * 31;
        String str3 = this.crtWicketsLost;
        if (str3 == null) {
            i13 = 0;
        } else {
            i13 = str3.hashCode();
        }
        int i18 = (i17 + i13) * 31;
        String str4 = this.crtOvers;
        if (str4 == null) {
            i14 = 0;
        } else {
            i14 = str4.hashCode();
        }
        int i19 = (i18 + i14) * 31;
        String str5 = this.crtOversExtraBalls;
        if (str5 != null) {
            i15 = str5.hashCode();
        }
        return i19 + i15;
    }

    public String toString() {
        String str = this.score;
        String str2 = this.crtRunsScored;
        String str3 = this.crtWicketsLost;
        String str4 = this.crtOvers;
        String str5 = this.crtOversExtraBalls;
        return "TeamMatchInfo(score=" + str + ", crtRunsScored=" + str2 + ", crtWicketsLost=" + str3 + ", crtOvers=" + str4 + ", crtOversExtraBalls=" + str5 + ")";
    }

    public TeamMatchInfo(String str, String str2, String str3, String str4, String str5) {
        this.score = str;
        this.crtRunsScored = str2;
        this.crtWicketsLost = str3;
        this.crtOvers = str4;
        this.crtOversExtraBalls = str5;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ TeamMatchInfo(java.lang.String r5, java.lang.String r6, java.lang.String r7, java.lang.String r8, java.lang.String r9, int r10, kotlin.jvm.internal.DefaultConstructorMarker r11) {
        /*
            r4 = this;
            r11 = r10 & 1
            r0 = 0
            if (r11 == 0) goto L_0x0007
            r11 = r0
            goto L_0x0008
        L_0x0007:
            r11 = r5
        L_0x0008:
            r5 = r10 & 2
            if (r5 == 0) goto L_0x000e
            r1 = r0
            goto L_0x000f
        L_0x000e:
            r1 = r6
        L_0x000f:
            r5 = r10 & 4
            if (r5 == 0) goto L_0x0015
            r2 = r0
            goto L_0x0016
        L_0x0015:
            r2 = r7
        L_0x0016:
            r5 = r10 & 8
            if (r5 == 0) goto L_0x001c
            r3 = r0
            goto L_0x001d
        L_0x001c:
            r3 = r8
        L_0x001d:
            r5 = r10 & 16
            if (r5 == 0) goto L_0x0023
            r10 = r0
            goto L_0x0024
        L_0x0023:
            r10 = r9
        L_0x0024:
            r5 = r4
            r6 = r11
            r7 = r1
            r8 = r2
            r9 = r3
            r5.<init>(r6, r7, r8, r9, r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.mbwidget.data.TeamMatchInfo.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
