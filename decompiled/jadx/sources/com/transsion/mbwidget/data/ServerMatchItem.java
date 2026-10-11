package com.transsion.mbwidget.data;

import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.http2.Settings;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b*\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001BÇ\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\u0013HÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\u0003HÆ\u0003JÉ\u0001\u0010<\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010=\u001a\u00020>2\b\u0010?\u001a\u0004\u0018\u00010@HÖ\u0003J\t\u0010A\u001a\u00020BHÖ\u0001J\t\u0010C\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001bR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0019R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0019R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0019R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0019R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0019R\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b$\u0010#R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0019R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u0019R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u0019R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u0019R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u0019¨\u0006D"}, d2 = {"Lcom/transsion/mbwidget/data/ServerMatchItem;", "Ljava/io/Serializable;", "id", "", "team1", "Lcom/transsion/mbwidget/data/ServerTeam;", "team2", "status", "type", "startTime", "endTime", "timeDesc", "teamMatchInfo1", "Lcom/transsion/mbwidget/data/TeamMatchInfo;", "teamMatchInfo2", "matchResult", "matchRound", "leagueId", "leagueItem", "Lcom/transsion/mbwidget/data/LeagueItem;", "deeplink", "h5link", "<init>", "(Ljava/lang/String;Lcom/transsion/mbwidget/data/ServerTeam;Lcom/transsion/mbwidget/data/ServerTeam;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/transsion/mbwidget/data/TeamMatchInfo;Lcom/transsion/mbwidget/data/TeamMatchInfo;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/transsion/mbwidget/data/LeagueItem;Ljava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getTeam1", "()Lcom/transsion/mbwidget/data/ServerTeam;", "getTeam2", "getStatus", "getType", "getStartTime", "getEndTime", "getTimeDesc", "getTeamMatchInfo1", "()Lcom/transsion/mbwidget/data/TeamMatchInfo;", "getTeamMatchInfo2", "getMatchResult", "getMatchRound", "getLeagueId", "getLeagueItem", "()Lcom/transsion/mbwidget/data/LeagueItem;", "getDeeplink", "getH5link", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "copy", "equals", "", "other", "", "hashCode", "", "toString", "DeskWidget_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class ServerMatchItem implements Serializable {
    private final String deeplink;
    private final String endTime;
    private final String h5link;

    /* renamed from: id  reason: collision with root package name */
    private final String f55201id;
    private final String leagueId;
    private final LeagueItem leagueItem;
    private final String matchResult;
    private final String matchRound;
    private final String startTime;
    private final String status;
    private final ServerTeam team1;
    private final ServerTeam team2;
    private final TeamMatchInfo teamMatchInfo1;
    private final TeamMatchInfo teamMatchInfo2;
    private final String timeDesc;
    private final String type;

    public ServerMatchItem() {
        this((String) null, (ServerTeam) null, (ServerTeam) null, (String) null, (String) null, (String) null, (String) null, (String) null, (TeamMatchInfo) null, (TeamMatchInfo) null, (String) null, (String) null, (String) null, (LeagueItem) null, (String) null, (String) null, Settings.DEFAULT_INITIAL_WINDOW_SIZE, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ ServerMatchItem copy$default(ServerMatchItem serverMatchItem, String str, ServerTeam serverTeam, ServerTeam serverTeam2, String str2, String str3, String str4, String str5, String str6, TeamMatchInfo teamMatchInfo, TeamMatchInfo teamMatchInfo3, String str7, String str8, String str9, LeagueItem leagueItem2, String str10, String str11, int i11, Object obj) {
        String str12;
        ServerTeam serverTeam3;
        ServerTeam serverTeam4;
        String str13;
        String str14;
        String str15;
        String str16;
        String str17;
        TeamMatchInfo teamMatchInfo4;
        TeamMatchInfo teamMatchInfo5;
        String str18;
        String str19;
        String str20;
        LeagueItem leagueItem3;
        String str21;
        String str22;
        ServerMatchItem serverMatchItem2 = serverMatchItem;
        int i12 = i11;
        if ((i12 & 1) != 0) {
            str12 = serverMatchItem2.f55201id;
        } else {
            str12 = str;
        }
        if ((i12 & 2) != 0) {
            serverTeam3 = serverMatchItem2.team1;
        } else {
            serverTeam3 = serverTeam;
        }
        if ((i12 & 4) != 0) {
            serverTeam4 = serverMatchItem2.team2;
        } else {
            serverTeam4 = serverTeam2;
        }
        if ((i12 & 8) != 0) {
            str13 = serverMatchItem2.status;
        } else {
            str13 = str2;
        }
        if ((i12 & 16) != 0) {
            str14 = serverMatchItem2.type;
        } else {
            str14 = str3;
        }
        if ((i12 & 32) != 0) {
            str15 = serverMatchItem2.startTime;
        } else {
            str15 = str4;
        }
        if ((i12 & 64) != 0) {
            str16 = serverMatchItem2.endTime;
        } else {
            str16 = str5;
        }
        if ((i12 & 128) != 0) {
            str17 = serverMatchItem2.timeDesc;
        } else {
            str17 = str6;
        }
        if ((i12 & 256) != 0) {
            teamMatchInfo4 = serverMatchItem2.teamMatchInfo1;
        } else {
            teamMatchInfo4 = teamMatchInfo;
        }
        if ((i12 & 512) != 0) {
            teamMatchInfo5 = serverMatchItem2.teamMatchInfo2;
        } else {
            teamMatchInfo5 = teamMatchInfo3;
        }
        if ((i12 & 1024) != 0) {
            str18 = serverMatchItem2.matchResult;
        } else {
            str18 = str7;
        }
        if ((i12 & 2048) != 0) {
            str19 = serverMatchItem2.matchRound;
        } else {
            str19 = str8;
        }
        if ((i12 & 4096) != 0) {
            str20 = serverMatchItem2.leagueId;
        } else {
            str20 = str9;
        }
        if ((i12 & 8192) != 0) {
            leagueItem3 = serverMatchItem2.leagueItem;
        } else {
            leagueItem3 = leagueItem2;
        }
        LeagueItem leagueItem4 = leagueItem3;
        if ((i12 & 16384) != 0) {
            str21 = serverMatchItem2.deeplink;
        } else {
            str21 = str10;
        }
        if ((i12 & 32768) != 0) {
            str22 = serverMatchItem2.h5link;
        } else {
            str22 = str11;
        }
        return serverMatchItem.copy(str12, serverTeam3, serverTeam4, str13, str14, str15, str16, str17, teamMatchInfo4, teamMatchInfo5, str18, str19, str20, leagueItem4, str21, str22);
    }

    public final String component1() {
        return this.f55201id;
    }

    public final TeamMatchInfo component10() {
        return this.teamMatchInfo2;
    }

    public final String component11() {
        return this.matchResult;
    }

    public final String component12() {
        return this.matchRound;
    }

    public final String component13() {
        return this.leagueId;
    }

    public final LeagueItem component14() {
        return this.leagueItem;
    }

    public final String component15() {
        return this.deeplink;
    }

    public final String component16() {
        return this.h5link;
    }

    public final ServerTeam component2() {
        return this.team1;
    }

    public final ServerTeam component3() {
        return this.team2;
    }

    public final String component4() {
        return this.status;
    }

    public final String component5() {
        return this.type;
    }

    public final String component6() {
        return this.startTime;
    }

    public final String component7() {
        return this.endTime;
    }

    public final String component8() {
        return this.timeDesc;
    }

    public final TeamMatchInfo component9() {
        return this.teamMatchInfo1;
    }

    public final ServerMatchItem copy(String str, ServerTeam serverTeam, ServerTeam serverTeam2, String str2, String str3, String str4, String str5, String str6, TeamMatchInfo teamMatchInfo, TeamMatchInfo teamMatchInfo3, String str7, String str8, String str9, LeagueItem leagueItem2, String str10, String str11) {
        return new ServerMatchItem(str, serverTeam, serverTeam2, str2, str3, str4, str5, str6, teamMatchInfo, teamMatchInfo3, str7, str8, str9, leagueItem2, str10, str11);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ServerMatchItem)) {
            return false;
        }
        ServerMatchItem serverMatchItem = (ServerMatchItem) obj;
        if (Intrinsics.c(this.f55201id, serverMatchItem.f55201id) && Intrinsics.c(this.team1, serverMatchItem.team1) && Intrinsics.c(this.team2, serverMatchItem.team2) && Intrinsics.c(this.status, serverMatchItem.status) && Intrinsics.c(this.type, serverMatchItem.type) && Intrinsics.c(this.startTime, serverMatchItem.startTime) && Intrinsics.c(this.endTime, serverMatchItem.endTime) && Intrinsics.c(this.timeDesc, serverMatchItem.timeDesc) && Intrinsics.c(this.teamMatchInfo1, serverMatchItem.teamMatchInfo1) && Intrinsics.c(this.teamMatchInfo2, serverMatchItem.teamMatchInfo2) && Intrinsics.c(this.matchResult, serverMatchItem.matchResult) && Intrinsics.c(this.matchRound, serverMatchItem.matchRound) && Intrinsics.c(this.leagueId, serverMatchItem.leagueId) && Intrinsics.c(this.leagueItem, serverMatchItem.leagueItem) && Intrinsics.c(this.deeplink, serverMatchItem.deeplink) && Intrinsics.c(this.h5link, serverMatchItem.h5link)) {
            return true;
        }
        return false;
    }

    public final String getDeeplink() {
        return this.deeplink;
    }

    public final String getEndTime() {
        return this.endTime;
    }

    public final String getH5link() {
        return this.h5link;
    }

    public final String getId() {
        return this.f55201id;
    }

    public final String getLeagueId() {
        return this.leagueId;
    }

    public final LeagueItem getLeagueItem() {
        return this.leagueItem;
    }

    public final String getMatchResult() {
        return this.matchResult;
    }

    public final String getMatchRound() {
        return this.matchRound;
    }

    public final String getStartTime() {
        return this.startTime;
    }

    public final String getStatus() {
        return this.status;
    }

    public final ServerTeam getTeam1() {
        return this.team1;
    }

    public final ServerTeam getTeam2() {
        return this.team2;
    }

    public final TeamMatchInfo getTeamMatchInfo1() {
        return this.teamMatchInfo1;
    }

    public final TeamMatchInfo getTeamMatchInfo2() {
        return this.teamMatchInfo2;
    }

    public final String getTimeDesc() {
        return this.timeDesc;
    }

    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        String str = this.f55201id;
        int i26 = 0;
        if (str == null) {
            i11 = 0;
        } else {
            i11 = str.hashCode();
        }
        int i27 = i11 * 31;
        ServerTeam serverTeam = this.team1;
        if (serverTeam == null) {
            i12 = 0;
        } else {
            i12 = serverTeam.hashCode();
        }
        int i28 = (i27 + i12) * 31;
        ServerTeam serverTeam2 = this.team2;
        if (serverTeam2 == null) {
            i13 = 0;
        } else {
            i13 = serverTeam2.hashCode();
        }
        int i29 = (i28 + i13) * 31;
        String str2 = this.status;
        if (str2 == null) {
            i14 = 0;
        } else {
            i14 = str2.hashCode();
        }
        int i30 = (i29 + i14) * 31;
        String str3 = this.type;
        if (str3 == null) {
            i15 = 0;
        } else {
            i15 = str3.hashCode();
        }
        int i31 = (i30 + i15) * 31;
        String str4 = this.startTime;
        if (str4 == null) {
            i16 = 0;
        } else {
            i16 = str4.hashCode();
        }
        int i32 = (i31 + i16) * 31;
        String str5 = this.endTime;
        if (str5 == null) {
            i17 = 0;
        } else {
            i17 = str5.hashCode();
        }
        int i33 = (i32 + i17) * 31;
        String str6 = this.timeDesc;
        if (str6 == null) {
            i18 = 0;
        } else {
            i18 = str6.hashCode();
        }
        int i34 = (i33 + i18) * 31;
        TeamMatchInfo teamMatchInfo = this.teamMatchInfo1;
        if (teamMatchInfo == null) {
            i19 = 0;
        } else {
            i19 = teamMatchInfo.hashCode();
        }
        int i35 = (i34 + i19) * 31;
        TeamMatchInfo teamMatchInfo3 = this.teamMatchInfo2;
        if (teamMatchInfo3 == null) {
            i20 = 0;
        } else {
            i20 = teamMatchInfo3.hashCode();
        }
        int i36 = (i35 + i20) * 31;
        String str7 = this.matchResult;
        if (str7 == null) {
            i21 = 0;
        } else {
            i21 = str7.hashCode();
        }
        int i37 = (i36 + i21) * 31;
        String str8 = this.matchRound;
        if (str8 == null) {
            i22 = 0;
        } else {
            i22 = str8.hashCode();
        }
        int i38 = (i37 + i22) * 31;
        String str9 = this.leagueId;
        if (str9 == null) {
            i23 = 0;
        } else {
            i23 = str9.hashCode();
        }
        int i39 = (i38 + i23) * 31;
        LeagueItem leagueItem2 = this.leagueItem;
        if (leagueItem2 == null) {
            i24 = 0;
        } else {
            i24 = leagueItem2.hashCode();
        }
        int i40 = (i39 + i24) * 31;
        String str10 = this.deeplink;
        if (str10 == null) {
            i25 = 0;
        } else {
            i25 = str10.hashCode();
        }
        int i41 = (i40 + i25) * 31;
        String str11 = this.h5link;
        if (str11 != null) {
            i26 = str11.hashCode();
        }
        return i41 + i26;
    }

    public String toString() {
        String str = this.f55201id;
        ServerTeam serverTeam = this.team1;
        ServerTeam serverTeam2 = this.team2;
        String str2 = this.status;
        String str3 = this.type;
        String str4 = this.startTime;
        String str5 = this.endTime;
        String str6 = this.timeDesc;
        TeamMatchInfo teamMatchInfo = this.teamMatchInfo1;
        TeamMatchInfo teamMatchInfo3 = this.teamMatchInfo2;
        String str7 = this.matchResult;
        String str8 = this.matchRound;
        String str9 = this.leagueId;
        LeagueItem leagueItem2 = this.leagueItem;
        String str10 = this.deeplink;
        String str11 = this.h5link;
        return "ServerMatchItem(id=" + str + ", team1=" + serverTeam + ", team2=" + serverTeam2 + ", status=" + str2 + ", type=" + str3 + ", startTime=" + str4 + ", endTime=" + str5 + ", timeDesc=" + str6 + ", teamMatchInfo1=" + teamMatchInfo + ", teamMatchInfo2=" + teamMatchInfo3 + ", matchResult=" + str7 + ", matchRound=" + str8 + ", leagueId=" + str9 + ", leagueItem=" + leagueItem2 + ", deeplink=" + str10 + ", h5link=" + str11 + ")";
    }

    public ServerMatchItem(String str, ServerTeam serverTeam, ServerTeam serverTeam2, String str2, String str3, String str4, String str5, String str6, TeamMatchInfo teamMatchInfo, TeamMatchInfo teamMatchInfo3, String str7, String str8, String str9, LeagueItem leagueItem2, String str10, String str11) {
        this.f55201id = str;
        this.team1 = serverTeam;
        this.team2 = serverTeam2;
        this.status = str2;
        this.type = str3;
        this.startTime = str4;
        this.endTime = str5;
        this.timeDesc = str6;
        this.teamMatchInfo1 = teamMatchInfo;
        this.teamMatchInfo2 = teamMatchInfo3;
        this.matchResult = str7;
        this.matchRound = str8;
        this.leagueId = str9;
        this.leagueItem = leagueItem2;
        this.deeplink = str10;
        this.h5link = str11;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ ServerMatchItem(java.lang.String r18, com.transsion.mbwidget.data.ServerTeam r19, com.transsion.mbwidget.data.ServerTeam r20, java.lang.String r21, java.lang.String r22, java.lang.String r23, java.lang.String r24, java.lang.String r25, com.transsion.mbwidget.data.TeamMatchInfo r26, com.transsion.mbwidget.data.TeamMatchInfo r27, java.lang.String r28, java.lang.String r29, java.lang.String r30, com.transsion.mbwidget.data.LeagueItem r31, java.lang.String r32, java.lang.String r33, int r34, kotlin.jvm.internal.DefaultConstructorMarker r35) {
        /*
            r17 = this;
            r0 = r34
            r1 = r0 & 1
            if (r1 == 0) goto L_0x0008
            r1 = 0
            goto L_0x000a
        L_0x0008:
            r1 = r18
        L_0x000a:
            r3 = r0 & 2
            if (r3 == 0) goto L_0x0010
            r3 = 0
            goto L_0x0012
        L_0x0010:
            r3 = r19
        L_0x0012:
            r4 = r0 & 4
            if (r4 == 0) goto L_0x0018
            r4 = 0
            goto L_0x001a
        L_0x0018:
            r4 = r20
        L_0x001a:
            r5 = r0 & 8
            if (r5 == 0) goto L_0x0020
            r5 = 0
            goto L_0x0022
        L_0x0020:
            r5 = r21
        L_0x0022:
            r6 = r0 & 16
            if (r6 == 0) goto L_0x0028
            r6 = 0
            goto L_0x002a
        L_0x0028:
            r6 = r22
        L_0x002a:
            r7 = r0 & 32
            if (r7 == 0) goto L_0x0030
            r7 = 0
            goto L_0x0032
        L_0x0030:
            r7 = r23
        L_0x0032:
            r8 = r0 & 64
            if (r8 == 0) goto L_0x0038
            r8 = 0
            goto L_0x003a
        L_0x0038:
            r8 = r24
        L_0x003a:
            r9 = r0 & 128(0x80, float:1.8E-43)
            if (r9 == 0) goto L_0x0040
            r9 = 0
            goto L_0x0042
        L_0x0040:
            r9 = r25
        L_0x0042:
            r10 = r0 & 256(0x100, float:3.59E-43)
            if (r10 == 0) goto L_0x0048
            r10 = 0
            goto L_0x004a
        L_0x0048:
            r10 = r26
        L_0x004a:
            r11 = r0 & 512(0x200, float:7.17E-43)
            if (r11 == 0) goto L_0x0050
            r11 = 0
            goto L_0x0052
        L_0x0050:
            r11 = r27
        L_0x0052:
            r12 = r0 & 1024(0x400, float:1.435E-42)
            if (r12 == 0) goto L_0x0058
            r12 = 0
            goto L_0x005a
        L_0x0058:
            r12 = r28
        L_0x005a:
            r13 = r0 & 2048(0x800, float:2.87E-42)
            if (r13 == 0) goto L_0x0060
            r13 = 0
            goto L_0x0062
        L_0x0060:
            r13 = r29
        L_0x0062:
            r14 = r0 & 4096(0x1000, float:5.74E-42)
            if (r14 == 0) goto L_0x0068
            r14 = 0
            goto L_0x006a
        L_0x0068:
            r14 = r30
        L_0x006a:
            r15 = r0 & 8192(0x2000, float:1.148E-41)
            if (r15 == 0) goto L_0x0070
            r15 = 0
            goto L_0x0072
        L_0x0070:
            r15 = r31
        L_0x0072:
            r2 = r0 & 16384(0x4000, float:2.2959E-41)
            if (r2 == 0) goto L_0x0078
            r2 = 0
            goto L_0x007a
        L_0x0078:
            r2 = r32
        L_0x007a:
            r16 = 32768(0x8000, float:4.5918E-41)
            r0 = r0 & r16
            if (r0 == 0) goto L_0x0083
            r0 = 0
            goto L_0x0085
        L_0x0083:
            r0 = r33
        L_0x0085:
            r18 = r17
            r19 = r1
            r20 = r3
            r21 = r4
            r22 = r5
            r23 = r6
            r24 = r7
            r25 = r8
            r26 = r9
            r27 = r10
            r28 = r11
            r29 = r12
            r30 = r13
            r31 = r14
            r32 = r15
            r33 = r2
            r34 = r0
            r18.<init>(r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.mbwidget.data.ServerMatchItem.<init>(java.lang.String, com.transsion.mbwidget.data.ServerTeam, com.transsion.mbwidget.data.ServerTeam, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, com.transsion.mbwidget.data.TeamMatchInfo, com.transsion.mbwidget.data.TeamMatchInfo, java.lang.String, java.lang.String, java.lang.String, com.transsion.mbwidget.data.LeagueItem, java.lang.String, java.lang.String, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
