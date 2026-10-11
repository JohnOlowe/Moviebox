/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.mbwidget.data;

import java.io.Serializable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class TeamMatchInfo
implements Serializable {
    private final String crtOvers;
    private final String crtOversExtraBalls;
    private final String crtRunsScored;
    private final String crtWicketsLost;
    private final String score;

    public TeamMatchInfo() {
        this(null, null, null, null, null, 31, null);
    }

    public TeamMatchInfo(String string2, String string3, String string4, String string5, String string6) {
        this.score = string2;
        this.crtRunsScored = string3;
        this.crtWicketsLost = string4;
        this.crtOvers = string5;
        this.crtOversExtraBalls = string6;
    }

    public /* synthetic */ TeamMatchInfo(String object, String object2, String string2, String string3, String string4, int n8, DefaultConstructorMarker object3) {
        String string5;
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
        String string6 = n10 != 0 ? null : string2;
        n10 = n8 & 8;
        String string7 = n10 != 0 ? null : string3;
        n10 = n8 & 0x10;
        if (n10 != 0) {
            n8 = 0;
            string5 = null;
        } else {
            string5 = string4;
        }
        object = this;
        object2 = object3;
        string2 = object4;
        string3 = string6;
        string4 = string7;
        this((String)object3, (String)object4, string6, string7, string5);
    }

    public static /* synthetic */ TeamMatchInfo copy$default(TeamMatchInfo teamMatchInfo, String string2, String object, String string3, String object2, String string4, int n8, Object object3) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = teamMatchInfo.score;
        }
        if ((n9 = n8 & 2) != 0) {
            object = teamMatchInfo.crtRunsScored;
        }
        object3 = object;
        int n10 = n8 & 4;
        if (n10 != 0) {
            string3 = teamMatchInfo.crtWicketsLost;
        }
        String string5 = string3;
        n10 = n8 & 8;
        if (n10 != 0) {
            object2 = teamMatchInfo.crtOvers;
        }
        String string6 = object2;
        n10 = n8 & 0x10;
        if (n10 != 0) {
            string4 = teamMatchInfo.crtOversExtraBalls;
        }
        String string7 = string4;
        object = teamMatchInfo;
        string3 = string2;
        object2 = object3;
        string4 = string5;
        object3 = string7;
        return teamMatchInfo.copy(string2, (String)object2, string5, string6, string7);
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

    public final TeamMatchInfo copy(String string2, String string3, String string4, String string5, String string6) {
        TeamMatchInfo teamMatchInfo = new TeamMatchInfo(string2, string3, string4, string5, string6);
        return teamMatchInfo;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof TeamMatchInfo;
        if (!bl2) {
            return false;
        }
        object = (TeamMatchInfo)object;
        String string2 = this.score;
        String string3 = ((TeamMatchInfo)object).score;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        string2 = this.crtRunsScored;
        string3 = ((TeamMatchInfo)object).crtRunsScored;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        string2 = this.crtWicketsLost;
        string3 = ((TeamMatchInfo)object).crtWicketsLost;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        string2 = this.crtOvers;
        string3 = ((TeamMatchInfo)object).crtOvers;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        string2 = this.crtOversExtraBalls;
        object = ((TeamMatchInfo)object).crtOversExtraBalls;
        boolean bl3 = Intrinsics.c(string2, object);
        if (!bl3) {
            return false;
        }
        return bl;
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
        int n8;
        int n9;
        String string2 = this.score;
        int n10 = 0;
        if (string2 == null) {
            n9 = 0;
            string2 = null;
        } else {
            n9 = string2.hashCode();
        }
        n9 *= 31;
        String string3 = this.crtRunsScored;
        if (string3 == null) {
            n8 = 0;
            string3 = null;
        } else {
            n8 = string3.hashCode();
        }
        n9 = (n9 + n8) * 31;
        string3 = this.crtWicketsLost;
        if (string3 == null) {
            n8 = 0;
            string3 = null;
        } else {
            n8 = string3.hashCode();
        }
        n9 = (n9 + n8) * 31;
        string3 = this.crtOvers;
        if (string3 == null) {
            n8 = 0;
            string3 = null;
        } else {
            n8 = string3.hashCode();
        }
        n9 = (n9 + n8) * 31;
        string3 = this.crtOversExtraBalls;
        if (string3 != null) {
            n10 = string3.hashCode();
        }
        return n9 + n10;
    }

    public String toString() {
        String string2 = this.score;
        String string3 = this.crtRunsScored;
        String string4 = this.crtWicketsLost;
        String string5 = this.crtOvers;
        String string6 = this.crtOversExtraBalls;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("TeamMatchInfo(score=");
        stringBuilder.append(string2);
        stringBuilder.append(", crtRunsScored=");
        stringBuilder.append(string3);
        stringBuilder.append(", crtWicketsLost=");
        stringBuilder.append(string4);
        stringBuilder.append(", crtOvers=");
        stringBuilder.append(string5);
        stringBuilder.append(", crtOversExtraBalls=");
        stringBuilder.append(string6);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

