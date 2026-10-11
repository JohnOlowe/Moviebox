/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.mbwidget.data;

import com.transsion.mbwidget.data.LeagueItem;
import com.transsion.mbwidget.data.ServerTeam;
import com.transsion.mbwidget.data.TeamMatchInfo;
import java.io.Serializable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class ServerMatchItem
implements Serializable {
    private final String deeplink;
    private final String endTime;
    private final String h5link;
    private final String id;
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
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, (char)-1, null);
    }

    public ServerMatchItem(String string2, ServerTeam serverTeam, ServerTeam serverTeam2, String string3, String string4, String string5, String string6, String string7, TeamMatchInfo teamMatchInfo, TeamMatchInfo teamMatchInfo2, String string8, String string9, String string10, LeagueItem leagueItem, String string11, String string12) {
        this.id = string2;
        this.team1 = serverTeam;
        this.team2 = serverTeam2;
        this.status = string3;
        this.type = string4;
        this.startTime = string5;
        this.endTime = string6;
        this.timeDesc = string7;
        this.teamMatchInfo1 = teamMatchInfo;
        this.teamMatchInfo2 = teamMatchInfo2;
        this.matchResult = string8;
        this.matchRound = string9;
        this.leagueId = string10;
        this.leagueItem = leagueItem;
        this.deeplink = string11;
        this.h5link = string12;
    }

    public /* synthetic */ ServerMatchItem(String object, ServerTeam object2, ServerTeam serverTeam, String object3, String string2, String string3, String string4, String string5, TeamMatchInfo object4, TeamMatchInfo teamMatchInfo, String object5, String string6, String string7, LeagueItem object6, String object7, String string8, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        String string9;
        String string10;
        LeagueItem leagueItem;
        String string11;
        String string12;
        String string13;
        TeamMatchInfo teamMatchInfo2;
        TeamMatchInfo teamMatchInfo3;
        String string14;
        String string15;
        String string16;
        String string17;
        String string18;
        ServerTeam serverTeam2;
        ServerTeam serverTeam3;
        String string19;
        int n9 = n8;
        int n10 = n8 & 1;
        if (n10 != 0) {
            n10 = 0;
            string19 = null;
        } else {
            string19 = object;
        }
        int n11 = n9 & 2;
        if (n11 != 0) {
            n11 = 0;
            serverTeam3 = null;
        } else {
            serverTeam3 = object2;
        }
        int n12 = n9 & 4;
        if (n12 != 0) {
            n12 = 0;
            serverTeam2 = null;
        } else {
            serverTeam2 = serverTeam;
        }
        int n13 = n9 & 8;
        if (n13 != 0) {
            n13 = 0;
            string18 = null;
        } else {
            string18 = object3;
        }
        int n14 = n9 & 0x10;
        if (n14 != 0) {
            n14 = 0;
            string17 = null;
        } else {
            string17 = string2;
        }
        int n15 = n9 & 0x20;
        if (n15 != 0) {
            n15 = 0;
            string16 = null;
        } else {
            string16 = string3;
        }
        int n16 = n9 & 0x40;
        if (n16 != 0) {
            n16 = 0;
            string15 = null;
        } else {
            string15 = string4;
        }
        int n17 = n9 & 0x80;
        if (n17 != 0) {
            n17 = 0;
            string14 = null;
        } else {
            string14 = string5;
        }
        int n18 = n9 & 0x100;
        if (n18 != 0) {
            n18 = 0;
            teamMatchInfo3 = null;
        } else {
            teamMatchInfo3 = object4;
        }
        int n19 = n9 & 0x200;
        if (n19 != 0) {
            n19 = 0;
            teamMatchInfo2 = null;
        } else {
            teamMatchInfo2 = teamMatchInfo;
        }
        int n20 = n9 & 0x400;
        if (n20 != 0) {
            n20 = 0;
            string13 = null;
        } else {
            string13 = object5;
        }
        int n21 = n9 & 0x800;
        if (n21 != 0) {
            n21 = 0;
            string12 = null;
        } else {
            string12 = string6;
        }
        int n22 = n9 & 0x1000;
        if (n22 != 0) {
            n22 = 0;
            string11 = null;
        } else {
            string11 = string7;
        }
        int n23 = n9 & 0x2000;
        if (n23 != 0) {
            n23 = 0;
            leagueItem = null;
        } else {
            leagueItem = object6;
        }
        int n24 = n9 & 0x4000;
        if (n24 != 0) {
            n24 = 0;
            string10 = null;
        } else {
            string10 = object7;
        }
        int n25 = 32768;
        if ((n9 &= n25) != 0) {
            n9 = 0;
            string9 = null;
        } else {
            string9 = string8;
        }
        object = this;
        object2 = string19;
        serverTeam = serverTeam3;
        object3 = serverTeam2;
        string2 = string18;
        string3 = string17;
        string4 = string16;
        string5 = string15;
        object4 = string14;
        teamMatchInfo = teamMatchInfo3;
        object5 = teamMatchInfo2;
        string6 = string13;
        string7 = string12;
        object6 = string11;
        object7 = leagueItem;
        string8 = string10;
        this(string19, serverTeam3, serverTeam2, string18, string17, string16, string15, string14, teamMatchInfo3, teamMatchInfo2, string13, string12, string11, leagueItem, string10, string9);
    }

    public static /* synthetic */ ServerMatchItem copy$default(ServerMatchItem serverMatchItem, String string2, ServerTeam serverTeam, ServerTeam serverTeam2, String string3, String string4, String string5, String string6, String string7, TeamMatchInfo teamMatchInfo, TeamMatchInfo teamMatchInfo2, String string8, String string9, String string10, LeagueItem leagueItem, String object, String string11, int n8, Object object2) {
        ServerMatchItem serverMatchItem2 = serverMatchItem;
        int n9 = n8;
        int n10 = n8 & 1;
        String string12 = n10 != 0 ? serverMatchItem.id : string2;
        int n11 = n9 & 2;
        ServerTeam serverTeam3 = n11 != 0 ? serverMatchItem2.team1 : serverTeam;
        int n12 = n9 & 4;
        ServerTeam serverTeam4 = n12 != 0 ? serverMatchItem2.team2 : serverTeam2;
        int n13 = n9 & 8;
        String string13 = n13 != 0 ? serverMatchItem2.status : string3;
        int n14 = n9 & 0x10;
        String string14 = n14 != 0 ? serverMatchItem2.type : string4;
        int n15 = n9 & 0x20;
        String string15 = n15 != 0 ? serverMatchItem2.startTime : string5;
        int n16 = n9 & 0x40;
        String string16 = n16 != 0 ? serverMatchItem2.endTime : string6;
        int n17 = n9 & 0x80;
        String string17 = n17 != 0 ? serverMatchItem2.timeDesc : string7;
        int n18 = n9 & 0x100;
        TeamMatchInfo teamMatchInfo3 = n18 != 0 ? serverMatchItem2.teamMatchInfo1 : teamMatchInfo;
        int n19 = n9 & 0x200;
        TeamMatchInfo teamMatchInfo4 = n19 != 0 ? serverMatchItem2.teamMatchInfo2 : teamMatchInfo2;
        int n20 = n9 & 0x400;
        String string18 = n20 != 0 ? serverMatchItem2.matchResult : string8;
        int n21 = n9 & 0x800;
        String string19 = n21 != 0 ? serverMatchItem2.matchRound : string9;
        int n22 = n9 & 0x1000;
        String string20 = n22 != 0 ? serverMatchItem2.leagueId : string10;
        int n23 = n9 & 0x2000;
        Object object3 = n23 != 0 ? serverMatchItem2.leagueItem : leagueItem;
        leagueItem = object3;
        n23 = n9 & 0x4000;
        object3 = n23 != 0 ? serverMatchItem2.deeplink : object;
        int n24 = 32768;
        String string21 = (n9 &= n24) != 0 ? serverMatchItem2.h5link : string11;
        string2 = string12;
        serverTeam = serverTeam3;
        serverTeam2 = serverTeam4;
        string3 = string13;
        string4 = string14;
        string5 = string15;
        string6 = string16;
        string7 = string17;
        teamMatchInfo = teamMatchInfo3;
        teamMatchInfo2 = teamMatchInfo4;
        string8 = string18;
        string9 = string19;
        string10 = string20;
        object = object3;
        string11 = string21;
        return serverMatchItem.copy(string12, serverTeam3, serverTeam4, string13, string14, string15, string16, string17, teamMatchInfo3, teamMatchInfo4, string18, string19, string20, leagueItem, (String)object3, string21);
    }

    public final String component1() {
        return this.id;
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

    public final ServerMatchItem copy(String string2, ServerTeam serverTeam, ServerTeam serverTeam2, String string3, String string4, String string5, String string6, String string7, TeamMatchInfo teamMatchInfo, TeamMatchInfo teamMatchInfo2, String string8, String string9, String string10, LeagueItem leagueItem, String string11, String string12) {
        ServerMatchItem serverMatchItem = new ServerMatchItem(string2, serverTeam, serverTeam2, string3, string4, string5, string6, string7, teamMatchInfo, teamMatchInfo2, string8, string9, string10, leagueItem, string11, string12);
        return serverMatchItem;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof ServerMatchItem;
        if (!bl2) {
            return false;
        }
        object = (ServerMatchItem)object;
        Object object2 = this.id;
        Object object3 = ((ServerMatchItem)object).id;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.team1;
        object3 = ((ServerMatchItem)object).team1;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.team2;
        object3 = ((ServerMatchItem)object).team2;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.status;
        object3 = ((ServerMatchItem)object).status;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.type;
        object3 = ((ServerMatchItem)object).type;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.startTime;
        object3 = ((ServerMatchItem)object).startTime;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.endTime;
        object3 = ((ServerMatchItem)object).endTime;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.timeDesc;
        object3 = ((ServerMatchItem)object).timeDesc;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.teamMatchInfo1;
        object3 = ((ServerMatchItem)object).teamMatchInfo1;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.teamMatchInfo2;
        object3 = ((ServerMatchItem)object).teamMatchInfo2;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.matchResult;
        object3 = ((ServerMatchItem)object).matchResult;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.matchRound;
        object3 = ((ServerMatchItem)object).matchRound;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.leagueId;
        object3 = ((ServerMatchItem)object).leagueId;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.leagueItem;
        object3 = ((ServerMatchItem)object).leagueItem;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.deeplink;
        object3 = ((ServerMatchItem)object).deeplink;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.h5link;
        object = ((ServerMatchItem)object).h5link;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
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
        return this.id;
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
        Object object = this.team1;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((ServerTeam)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.team2;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((ServerTeam)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.status;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.type;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.startTime;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.endTime;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.timeDesc;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.teamMatchInfo1;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((TeamMatchInfo)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.teamMatchInfo2;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((TeamMatchInfo)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.matchResult;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.matchRound;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.leagueId;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.leagueItem;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((LeagueItem)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.deeplink;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.h5link;
        if (object != null) {
            n10 = ((String)object).hashCode();
        }
        return n9 + n10;
    }

    public String toString() {
        Serializable serializable = this;
        String string2 = this.id;
        ServerTeam serverTeam = this.team1;
        ServerTeam serverTeam2 = this.team2;
        String string3 = this.status;
        String string4 = this.type;
        String string5 = this.startTime;
        String string6 = this.endTime;
        String string7 = this.timeDesc;
        TeamMatchInfo teamMatchInfo = this.teamMatchInfo1;
        TeamMatchInfo teamMatchInfo2 = this.teamMatchInfo2;
        String string8 = this.matchResult;
        String string9 = this.matchRound;
        String string10 = this.leagueId;
        LeagueItem leagueItem = this.leagueItem;
        String string11 = this.deeplink;
        String string12 = this.h5link;
        serializable = new StringBuilder();
        ((StringBuilder)serializable).append("ServerMatchItem(id=");
        ((StringBuilder)serializable).append(string2);
        ((StringBuilder)serializable).append(", team1=");
        ((StringBuilder)serializable).append(serverTeam);
        ((StringBuilder)serializable).append(", team2=");
        ((StringBuilder)serializable).append(serverTeam2);
        ((StringBuilder)serializable).append(", status=");
        ((StringBuilder)serializable).append(string3);
        ((StringBuilder)serializable).append(", type=");
        ((StringBuilder)serializable).append(string4);
        ((StringBuilder)serializable).append(", startTime=");
        ((StringBuilder)serializable).append(string5);
        ((StringBuilder)serializable).append(", endTime=");
        ((StringBuilder)serializable).append(string6);
        ((StringBuilder)serializable).append(", timeDesc=");
        ((StringBuilder)serializable).append(string7);
        ((StringBuilder)serializable).append(", teamMatchInfo1=");
        ((StringBuilder)serializable).append(teamMatchInfo);
        ((StringBuilder)serializable).append(", teamMatchInfo2=");
        ((StringBuilder)serializable).append(teamMatchInfo2);
        ((StringBuilder)serializable).append(", matchResult=");
        ((StringBuilder)serializable).append(string8);
        ((StringBuilder)serializable).append(", matchRound=");
        ((StringBuilder)serializable).append(string9);
        ((StringBuilder)serializable).append(", leagueId=");
        ((StringBuilder)serializable).append(string10);
        ((StringBuilder)serializable).append(", leagueItem=");
        ((StringBuilder)serializable).append(leagueItem);
        ((StringBuilder)serializable).append(", deeplink=");
        string2 = string11;
        ((StringBuilder)serializable).append(string11);
        ((StringBuilder)serializable).append(", h5link=");
        string2 = string12;
        ((StringBuilder)serializable).append(string12);
        ((StringBuilder)serializable).append(")");
        return ((StringBuilder)serializable).toString();
    }
}

