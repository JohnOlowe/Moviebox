/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.push.feature.sport;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.compose.foundation.e;
import com.transsion.push.feature.sport.ServerMatchListItemData$a;
import com.transsion.push.feature.sport.TeamInfoMatch;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class ServerMatchListItemData
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private String endTime;
    private String id;
    private boolean isSub;
    private String league;
    private String leagueId;
    private String leagueType;
    private String liveDeviceId;
    private String liveRegion;
    private String liveType;
    private String matchResult;
    private String matchRound;
    private String playPath;
    private String playType;
    private int score;
    private String season;
    private String startTime;
    private boolean startTimeTbd;
    private String status;
    private String statusLive;
    private TeamInfoMatch team1;
    private TeamInfoMatch team2;
    private String timeDesc;
    private String type;

    static {
        ServerMatchListItemData$a serverMatchListItemData$a = new ServerMatchListItemData$a();
        CREATOR = serverMatchListItemData$a;
    }

    public ServerMatchListItemData() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, null, null, null, false, false, null, null, 0x7FFFFF, null);
    }

    public ServerMatchListItemData(String string2, TeamInfoMatch teamInfoMatch, TeamInfoMatch teamInfoMatch2, String string3, String string4, String string5, String string6, String string7, String string8, String string9, String string10, String string11, String string12, String string13, String string14, int n8, String string15, String string16, String string17, boolean bl, boolean bl2, String string18, String string19) {
        this.id = string2;
        this.team1 = teamInfoMatch;
        this.team2 = teamInfoMatch2;
        this.status = string3;
        this.playType = string4;
        this.playPath = string5;
        this.startTime = string6;
        this.endTime = string7;
        this.type = string8;
        this.timeDesc = string9;
        this.statusLive = string10;
        this.league = string11;
        this.liveDeviceId = string12;
        this.matchResult = string13;
        this.matchRound = string14;
        this.score = n8;
        this.liveType = string15;
        this.liveRegion = string16;
        this.leagueId = string17;
        this.isSub = bl;
        this.startTimeTbd = bl2;
        this.leagueType = string18;
        this.season = string19;
    }

    /*
     * WARNING - void declaration
     */
    public /* synthetic */ ServerMatchListItemData(String object, TeamInfoMatch object2, TeamInfoMatch teamInfoMatch, String object3, String string2, String string3, String string4, String string5, String string6, String string7, String string8, String string9, String string10, String string11, String string12, int n8, String string13, String string14, String string15, boolean bl, boolean bl2, String string16, String string17, int n9, DefaultConstructorMarker defaultConstructorMarker) {
        void var65_68;
        String string18;
        String string19;
        String string20;
        String string21;
        String string22;
        String string23;
        String string24;
        String string25;
        String string26;
        String string27;
        String string28;
        String string29;
        String string30;
        String string31;
        String string32;
        String string33;
        Object string34;
        TeamInfoMatch teamInfoMatch2;
        Object teamInfoMatch3;
        Object string35;
        int n10 = n9;
        int n11 = n9 & 1;
        if (n11 != 0) {
            n11 = 0;
            string35 = null;
        } else {
            string35 = object;
        }
        int n12 = n10 & 2;
        if (n12 != 0) {
            n12 = 0;
            teamInfoMatch3 = null;
        } else {
            teamInfoMatch3 = object2;
        }
        int n13 = n10 & 4;
        if (n13 != 0) {
            n13 = 0;
            teamInfoMatch2 = null;
        } else {
            teamInfoMatch2 = teamInfoMatch;
        }
        int n14 = n10 & 8;
        if (n14 != 0) {
            n14 = 0;
            string34 = null;
        } else {
            string34 = object3;
        }
        int n15 = n10 & 0x10;
        if (n15 != 0) {
            n15 = 0;
            string33 = null;
        } else {
            string33 = string2;
        }
        int n16 = n10 & 0x20;
        if (n16 != 0) {
            n16 = 0;
            string32 = null;
        } else {
            string32 = string3;
        }
        int n17 = n10 & 0x40;
        if (n17 != 0) {
            n17 = 0;
            string31 = null;
        } else {
            string31 = string4;
        }
        int n18 = n10 & 0x80;
        if (n18 != 0) {
            n18 = 0;
            string30 = null;
        } else {
            string30 = string5;
        }
        int n19 = n10 & 0x100;
        if (n19 != 0) {
            n19 = 0;
            string29 = null;
        } else {
            string29 = string6;
        }
        int n20 = n10 & 0x200;
        if (n20 != 0) {
            n20 = 0;
            string28 = null;
        } else {
            string28 = string7;
        }
        int n21 = n10 & 0x400;
        if (n21 != 0) {
            n21 = 0;
            string27 = null;
        } else {
            string27 = string8;
        }
        int n22 = n10 & 0x800;
        if (n22 != 0) {
            n22 = 0;
            string26 = null;
        } else {
            string26 = string9;
        }
        int n23 = n10 & 0x1000;
        if (n23 != 0) {
            n23 = 0;
            string25 = null;
        } else {
            string25 = string10;
        }
        int n24 = n10 & 0x2000;
        if (n24 != 0) {
            n24 = 0;
            string24 = null;
        } else {
            string24 = string11;
        }
        int n25 = n10 & 0x4000;
        if (n25 != 0) {
            n25 = 0;
            string23 = null;
        } else {
            string23 = string12;
        }
        int n26 = n10 & 0x8000;
        boolean bl3 = false;
        n26 = n26 != 0 ? 0 : n8;
        int n27 = n10 & 0x10000;
        if (n27 != 0) {
            n27 = 0;
            string22 = null;
        } else {
            string22 = string13;
        }
        int n28 = n10 & 0x20000;
        if (n28 != 0) {
            n28 = 0;
            string21 = null;
        } else {
            string21 = string14;
        }
        int n29 = n10 & 0x40000;
        if (n29 != 0) {
            n29 = 0;
            string20 = null;
        } else {
            string20 = string15;
        }
        int bl4 = n10 & 0x80000;
        if (bl4 != 0) {
            boolean bl5 = false;
        } else {
            boolean bl6 = bl;
        }
        int n30 = n10 & 0x100000;
        if (n30 == 0) {
            bl3 = bl2;
        }
        n30 = n10 & 0x200000;
        if (n30 != 0) {
            n30 = 0;
            string19 = null;
        } else {
            string19 = string16;
        }
        int n31 = 0x400000;
        if ((n10 &= n31) != 0) {
            n10 = 0;
            string18 = null;
        } else {
            string18 = string17;
        }
        object = this;
        object2 = string35;
        teamInfoMatch = teamInfoMatch3;
        object3 = teamInfoMatch2;
        string2 = string34;
        string3 = string33;
        string4 = string32;
        string5 = string31;
        string6 = string30;
        string7 = string29;
        string8 = string28;
        string9 = string27;
        string10 = string26;
        string11 = string25;
        string12 = string24;
        string14 = string22;
        string15 = string21;
        bl2 = var65_68;
        string17 = string19;
        this((String)string35, (TeamInfoMatch)teamInfoMatch3, teamInfoMatch2, (String)string34, string33, string32, string31, string30, string29, string28, string27, string26, string25, string24, string23, n26, string22, string21, string20, (boolean)var65_68, bl3, string19, string18);
    }

    /*
     * WARNING - void declaration
     */
    public static /* synthetic */ ServerMatchListItemData copy$default(ServerMatchListItemData serverMatchListItemData, String string2, TeamInfoMatch teamInfoMatch, TeamInfoMatch teamInfoMatch2, String string3, String string4, String string5, String string6, String string7, String string8, String string9, String string10, String string11, String string12, String string13, String string14, int n8, String string15, String string16, String string17, boolean bl, boolean bl2, String string18, String string19, int n9, Object object) {
        String string20;
        String string21;
        void var21_22;
        void var24_26;
        ServerMatchListItemData serverMatchListItemData2 = serverMatchListItemData;
        int n10 = var24_26;
        int n11 = var24_26 & 1;
        String string22 = n11 != 0 ? serverMatchListItemData.id : string2;
        int n12 = n10 & 2;
        TeamInfoMatch teamInfoMatch3 = n12 != 0 ? serverMatchListItemData2.team1 : teamInfoMatch;
        int n13 = n10 & 4;
        TeamInfoMatch teamInfoMatch4 = n13 != 0 ? serverMatchListItemData2.team2 : teamInfoMatch2;
        int n14 = n10 & 8;
        String string23 = n14 != 0 ? serverMatchListItemData2.status : string3;
        int n15 = n10 & 0x10;
        String string24 = n15 != 0 ? serverMatchListItemData2.playType : string4;
        int n16 = n10 & 0x20;
        String string25 = n16 != 0 ? serverMatchListItemData2.playPath : string5;
        int n17 = n10 & 0x40;
        String string26 = n17 != 0 ? serverMatchListItemData2.startTime : string6;
        int n18 = n10 & 0x80;
        String string27 = n18 != 0 ? serverMatchListItemData2.endTime : string7;
        int n19 = n10 & 0x100;
        String string28 = n19 != 0 ? serverMatchListItemData2.type : string8;
        int n20 = n10 & 0x200;
        String string29 = n20 != 0 ? serverMatchListItemData2.timeDesc : string9;
        int n21 = n10 & 0x400;
        String string30 = n21 != 0 ? serverMatchListItemData2.statusLive : string10;
        int n22 = n10 & 0x800;
        String string31 = n22 != 0 ? serverMatchListItemData2.league : string11;
        int n23 = n10 & 0x1000;
        String string32 = n23 != 0 ? serverMatchListItemData2.liveDeviceId : string12;
        boolean bl3 = n10 & 0x2000;
        String string33 = bl3 ? serverMatchListItemData2.matchResult : string13;
        string13 = string33;
        bl3 = n10 & 0x4000;
        string33 = bl3 ? serverMatchListItemData2.matchRound : string14;
        int n24 = n10 & 0x8000;
        string14 = string33;
        bl3 = n24 != 0 ? serverMatchListItemData2.score : n8;
        n24 = n10 & 0x10000;
        n8 = bl3;
        string33 = n24 != 0 ? serverMatchListItemData2.liveType : string15;
        n24 = n10 & 0x20000;
        string15 = string33;
        string33 = n24 != 0 ? serverMatchListItemData2.liveRegion : string16;
        n24 = n10 & 0x40000;
        string16 = string33;
        string33 = n24 != 0 ? serverMatchListItemData2.leagueId : string17;
        n24 = n10 & 0x80000;
        string17 = string33;
        bl3 = n24 != 0 ? (boolean)serverMatchListItemData2.isSub : (boolean)bl;
        n24 = n10 & 0x100000;
        boolean bl4 = bl3;
        bl3 = n24 != 0 ? (boolean)serverMatchListItemData2.startTimeTbd : var21_22;
        n24 = n10 & 0x200000;
        boolean bl5 = bl3;
        string33 = n24 != 0 ? serverMatchListItemData2.leagueType : string21;
        n24 = 0x400000;
        String string34 = (n10 &= n24) != 0 ? serverMatchListItemData2.season : string20;
        string2 = string22;
        teamInfoMatch = teamInfoMatch3;
        teamInfoMatch2 = teamInfoMatch4;
        string3 = string23;
        string4 = string24;
        string5 = string25;
        string6 = string26;
        string7 = string27;
        string8 = string28;
        string9 = string29;
        string10 = string30;
        string11 = string31;
        string12 = string32;
        string21 = string33;
        string20 = string34;
        return serverMatchListItemData.copy(string22, teamInfoMatch3, teamInfoMatch4, string23, string24, string25, string26, string27, string28, string29, string30, string31, string32, string13, string14, n8 ? 1 : 0, string15, string16, string17, bl4, bl5, string33, string34);
    }

    public final String component1() {
        return this.id;
    }

    public final String component10() {
        return this.timeDesc;
    }

    public final String component11() {
        return this.statusLive;
    }

    public final String component12() {
        return this.league;
    }

    public final String component13() {
        return this.liveDeviceId;
    }

    public final String component14() {
        return this.matchResult;
    }

    public final String component15() {
        return this.matchRound;
    }

    public final int component16() {
        return this.score;
    }

    public final String component17() {
        return this.liveType;
    }

    public final String component18() {
        return this.liveRegion;
    }

    public final String component19() {
        return this.leagueId;
    }

    public final TeamInfoMatch component2() {
        return this.team1;
    }

    public final boolean component20() {
        return this.isSub;
    }

    public final boolean component21() {
        return this.startTimeTbd;
    }

    public final String component22() {
        return this.leagueType;
    }

    public final String component23() {
        return this.season;
    }

    public final TeamInfoMatch component3() {
        return this.team2;
    }

    public final String component4() {
        return this.status;
    }

    public final String component5() {
        return this.playType;
    }

    public final String component6() {
        return this.playPath;
    }

    public final String component7() {
        return this.startTime;
    }

    public final String component8() {
        return this.endTime;
    }

    public final String component9() {
        return this.type;
    }

    public final ServerMatchListItemData copy(String string2, TeamInfoMatch teamInfoMatch, TeamInfoMatch teamInfoMatch2, String string3, String string4, String string5, String string6, String string7, String string8, String string9, String string10, String string11, String string12, String string13, String string14, int n8, String string15, String string16, String string17, boolean bl, boolean bl2, String string18, String string19) {
        ServerMatchListItemData serverMatchListItemData = new ServerMatchListItemData(string2, teamInfoMatch, teamInfoMatch2, string3, string4, string5, string6, string7, string8, string9, string10, string11, string12, string13, string14, n8, string15, string16, string17, bl, bl2, string18, string19);
        return serverMatchListItemData;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        int n8 = object instanceof ServerMatchListItemData;
        if (n8 == 0) {
            return false;
        }
        object = (ServerMatchListItemData)object;
        Object object2 = this.id;
        Object object3 = ((ServerMatchListItemData)object).id;
        n8 = Intrinsics.c(object2, object3);
        if (n8 == 0) {
            return false;
        }
        object2 = this.team1;
        object3 = ((ServerMatchListItemData)object).team1;
        n8 = Intrinsics.c(object2, object3);
        if (n8 == 0) {
            return false;
        }
        object2 = this.team2;
        object3 = ((ServerMatchListItemData)object).team2;
        n8 = Intrinsics.c(object2, object3);
        if (n8 == 0) {
            return false;
        }
        object2 = this.status;
        object3 = ((ServerMatchListItemData)object).status;
        n8 = Intrinsics.c(object2, object3);
        if (n8 == 0) {
            return false;
        }
        object2 = this.playType;
        object3 = ((ServerMatchListItemData)object).playType;
        n8 = Intrinsics.c(object2, object3);
        if (n8 == 0) {
            return false;
        }
        object2 = this.playPath;
        object3 = ((ServerMatchListItemData)object).playPath;
        n8 = Intrinsics.c(object2, object3);
        if (n8 == 0) {
            return false;
        }
        object2 = this.startTime;
        object3 = ((ServerMatchListItemData)object).startTime;
        n8 = Intrinsics.c(object2, object3);
        if (n8 == 0) {
            return false;
        }
        object2 = this.endTime;
        object3 = ((ServerMatchListItemData)object).endTime;
        n8 = Intrinsics.c(object2, object3);
        if (n8 == 0) {
            return false;
        }
        object2 = this.type;
        object3 = ((ServerMatchListItemData)object).type;
        n8 = Intrinsics.c(object2, object3);
        if (n8 == 0) {
            return false;
        }
        object2 = this.timeDesc;
        object3 = ((ServerMatchListItemData)object).timeDesc;
        n8 = Intrinsics.c(object2, object3);
        if (n8 == 0) {
            return false;
        }
        object2 = this.statusLive;
        object3 = ((ServerMatchListItemData)object).statusLive;
        n8 = Intrinsics.c(object2, object3);
        if (n8 == 0) {
            return false;
        }
        object2 = this.league;
        object3 = ((ServerMatchListItemData)object).league;
        n8 = Intrinsics.c(object2, object3);
        if (n8 == 0) {
            return false;
        }
        object2 = this.liveDeviceId;
        object3 = ((ServerMatchListItemData)object).liveDeviceId;
        n8 = Intrinsics.c(object2, object3);
        if (n8 == 0) {
            return false;
        }
        object2 = this.matchResult;
        object3 = ((ServerMatchListItemData)object).matchResult;
        n8 = Intrinsics.c(object2, object3);
        if (n8 == 0) {
            return false;
        }
        object2 = this.matchRound;
        object3 = ((ServerMatchListItemData)object).matchRound;
        n8 = Intrinsics.c(object2, object3);
        if (n8 == 0) {
            return false;
        }
        n8 = this.score;
        int n9 = ((ServerMatchListItemData)object).score;
        if (n8 != n9) {
            return false;
        }
        object2 = this.liveType;
        object3 = ((ServerMatchListItemData)object).liveType;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.liveRegion;
        object3 = ((ServerMatchListItemData)object).liveRegion;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.leagueId;
        object3 = ((ServerMatchListItemData)object).leagueId;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        n8 = this.isSub ? 1 : 0;
        n9 = ((ServerMatchListItemData)object).isSub ? 1 : 0;
        if (n8 != n9) {
            return false;
        }
        n8 = this.startTimeTbd ? 1 : 0;
        n9 = ((ServerMatchListItemData)object).startTimeTbd ? 1 : 0;
        if (n8 != n9) {
            return false;
        }
        object2 = this.leagueType;
        object3 = ((ServerMatchListItemData)object).leagueType;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.season;
        object = ((ServerMatchListItemData)object).season;
        boolean bl2 = Intrinsics.c(object2, object);
        if (!bl2) {
            return false;
        }
        return bl;
    }

    public final String getEndTime() {
        return this.endTime;
    }

    public final String getId() {
        return this.id;
    }

    public final String getLeague() {
        return this.league;
    }

    public final String getLeagueId() {
        return this.leagueId;
    }

    public final String getLeagueType() {
        return this.leagueType;
    }

    public final String getLiveDeviceId() {
        return this.liveDeviceId;
    }

    public final String getLiveRegion() {
        return this.liveRegion;
    }

    public final String getLiveType() {
        return this.liveType;
    }

    public final String getMatchResult() {
        return this.matchResult;
    }

    public final String getMatchRound() {
        return this.matchRound;
    }

    public final String getPlayPath() {
        return this.playPath;
    }

    public final String getPlayType() {
        return this.playType;
    }

    public final int getScore() {
        return this.score;
    }

    public final String getSeason() {
        return this.season;
    }

    public final String getStartTime() {
        return this.startTime;
    }

    public final boolean getStartTimeTbd() {
        return this.startTimeTbd;
    }

    public final String getStatus() {
        return this.status;
    }

    public final String getStatusLive() {
        return this.statusLive;
    }

    public final TeamInfoMatch getTeam1() {
        return this.team1;
    }

    public final TeamInfoMatch getTeam2() {
        return this.team2;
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
            n8 = ((TeamInfoMatch)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.team2;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((TeamInfoMatch)object).hashCode();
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
        object = this.playType;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.playPath;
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
        object = this.type;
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
        object = this.statusLive;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.league;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.liveDeviceId;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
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
        n8 = this.score;
        n9 = (n9 + n8) * 31;
        object = this.liveType;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.liveRegion;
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
        n8 = e.a(this.isSub);
        n9 = (n9 + n8) * 31;
        n8 = e.a(this.startTimeTbd);
        n9 = (n9 + n8) * 31;
        object = this.leagueType;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.season;
        if (object != null) {
            n10 = ((String)object).hashCode();
        }
        return n9 + n10;
    }

    public final boolean isSub() {
        return this.isSub;
    }

    public final void setEndTime(String string2) {
        this.endTime = string2;
    }

    public final void setId(String string2) {
        this.id = string2;
    }

    public final void setLeague(String string2) {
        this.league = string2;
    }

    public final void setLeagueId(String string2) {
        this.leagueId = string2;
    }

    public final void setLeagueType(String string2) {
        this.leagueType = string2;
    }

    public final void setLiveDeviceId(String string2) {
        this.liveDeviceId = string2;
    }

    public final void setLiveRegion(String string2) {
        this.liveRegion = string2;
    }

    public final void setLiveType(String string2) {
        this.liveType = string2;
    }

    public final void setMatchResult(String string2) {
        this.matchResult = string2;
    }

    public final void setMatchRound(String string2) {
        this.matchRound = string2;
    }

    public final void setPlayPath(String string2) {
        this.playPath = string2;
    }

    public final void setPlayType(String string2) {
        this.playType = string2;
    }

    public final void setScore(int n8) {
        this.score = n8;
    }

    public final void setSeason(String string2) {
        this.season = string2;
    }

    public final void setStartTime(String string2) {
        this.startTime = string2;
    }

    public final void setStartTimeTbd(boolean bl) {
        this.startTimeTbd = bl;
    }

    public final void setStatus(String string2) {
        this.status = string2;
    }

    public final void setStatusLive(String string2) {
        this.statusLive = string2;
    }

    public final void setSub(boolean bl) {
        this.isSub = bl;
    }

    public final void setTeam1(TeamInfoMatch teamInfoMatch) {
        this.team1 = teamInfoMatch;
    }

    public final void setTeam2(TeamInfoMatch teamInfoMatch) {
        this.team2 = teamInfoMatch;
    }

    public final void setTimeDesc(String string2) {
        this.timeDesc = string2;
    }

    public final void setType(String string2) {
        this.type = string2;
    }

    public String toString() {
        Object object = this;
        String string2 = this.id;
        TeamInfoMatch teamInfoMatch = this.team1;
        TeamInfoMatch teamInfoMatch2 = this.team2;
        String string3 = this.status;
        String string4 = this.playType;
        String string5 = this.playPath;
        String string6 = this.startTime;
        String string7 = this.endTime;
        String string8 = this.type;
        String string9 = this.timeDesc;
        String string10 = this.statusLive;
        String string11 = this.league;
        String string12 = this.liveDeviceId;
        String string13 = this.matchResult;
        String string14 = this.matchRound;
        int n8 = this.score;
        String string15 = this.liveType;
        String string16 = this.liveRegion;
        String string17 = this.leagueId;
        boolean bl = this.isSub;
        boolean bl2 = this.startTimeTbd;
        String string18 = this.leagueType;
        String string19 = this.season;
        object = new StringBuilder();
        ((StringBuilder)object).append("ServerMatchListItemData(id=");
        ((StringBuilder)object).append(string2);
        ((StringBuilder)object).append(", team1=");
        ((StringBuilder)object).append(teamInfoMatch);
        ((StringBuilder)object).append(", team2=");
        ((StringBuilder)object).append(teamInfoMatch2);
        ((StringBuilder)object).append(", status=");
        ((StringBuilder)object).append(string3);
        ((StringBuilder)object).append(", playType=");
        ((StringBuilder)object).append(string4);
        ((StringBuilder)object).append(", playPath=");
        ((StringBuilder)object).append(string5);
        ((StringBuilder)object).append(", startTime=");
        ((StringBuilder)object).append(string6);
        ((StringBuilder)object).append(", endTime=");
        ((StringBuilder)object).append(string7);
        ((StringBuilder)object).append(", type=");
        ((StringBuilder)object).append(string8);
        ((StringBuilder)object).append(", timeDesc=");
        ((StringBuilder)object).append(string9);
        ((StringBuilder)object).append(", statusLive=");
        ((StringBuilder)object).append(string10);
        ((StringBuilder)object).append(", league=");
        ((StringBuilder)object).append(string11);
        ((StringBuilder)object).append(", liveDeviceId=");
        ((StringBuilder)object).append(string12);
        ((StringBuilder)object).append(", matchResult=");
        ((StringBuilder)object).append(string13);
        ((StringBuilder)object).append(", matchRound=");
        string2 = string14;
        ((StringBuilder)object).append(string14);
        ((StringBuilder)object).append(", score=");
        ((StringBuilder)object).append(n8);
        ((StringBuilder)object).append(", liveType=");
        string2 = string15;
        ((StringBuilder)object).append(string15);
        ((StringBuilder)object).append(", liveRegion=");
        string2 = string16;
        ((StringBuilder)object).append(string16);
        ((StringBuilder)object).append(", leagueId=");
        string2 = string17;
        ((StringBuilder)object).append(string17);
        ((StringBuilder)object).append(", isSub=");
        ((StringBuilder)object).append(bl);
        ((StringBuilder)object).append(", startTimeTbd=");
        ((StringBuilder)object).append(bl2);
        ((StringBuilder)object).append(", leagueType=");
        string2 = string18;
        ((StringBuilder)object).append(string18);
        ((StringBuilder)object).append(", season=");
        string2 = string19;
        ((StringBuilder)object).append(string19);
        ((StringBuilder)object).append(")");
        return ((StringBuilder)object).toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        Object object = this.id;
        parcel.writeString((String)object);
        object = this.team1;
        int n9 = 1;
        if (object == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            ((TeamInfoMatch)object).writeToParcel(parcel, n8);
        }
        object = this.team2;
        if (object == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            ((TeamInfoMatch)object).writeToParcel(parcel, n8);
        }
        String string2 = this.status;
        parcel.writeString(string2);
        string2 = this.playType;
        parcel.writeString(string2);
        string2 = this.playPath;
        parcel.writeString(string2);
        string2 = this.startTime;
        parcel.writeString(string2);
        string2 = this.endTime;
        parcel.writeString(string2);
        string2 = this.type;
        parcel.writeString(string2);
        string2 = this.timeDesc;
        parcel.writeString(string2);
        string2 = this.statusLive;
        parcel.writeString(string2);
        string2 = this.league;
        parcel.writeString(string2);
        string2 = this.liveDeviceId;
        parcel.writeString(string2);
        string2 = this.matchResult;
        parcel.writeString(string2);
        string2 = this.matchRound;
        parcel.writeString(string2);
        n8 = this.score;
        parcel.writeInt(n8);
        string2 = this.liveType;
        parcel.writeString(string2);
        string2 = this.liveRegion;
        parcel.writeString(string2);
        string2 = this.leagueId;
        parcel.writeString(string2);
        n8 = this.isSub ? 1 : 0;
        parcel.writeInt(n8);
        n8 = this.startTimeTbd ? 1 : 0;
        parcel.writeInt(n8);
        string2 = this.leagueType;
        parcel.writeString(string2);
        string2 = this.season;
        parcel.writeString(string2);
    }
}

