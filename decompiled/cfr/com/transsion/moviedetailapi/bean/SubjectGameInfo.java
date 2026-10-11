/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetailapi.bean;

import com.transsion.bean.GameInfoType;
import java.io.Serializable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class SubjectGameInfo
implements Serializable {
    private String itemId;
    private String type;

    public SubjectGameInfo() {
        this(null, null, 3, null);
    }

    public SubjectGameInfo(String string2, String string3) {
        this.itemId = string2;
        this.type = string3;
    }

    public /* synthetic */ SubjectGameInfo(String string2, String string3, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = null;
        }
        if ((n8 &= 2) != 0) {
            string3 = null;
        }
        this(string2, string3);
    }

    public static /* synthetic */ SubjectGameInfo copy$default(SubjectGameInfo subjectGameInfo, String string2, String string3, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = subjectGameInfo.itemId;
        }
        if ((n8 &= 2) != 0) {
            string3 = subjectGameInfo.type;
        }
        return subjectGameInfo.copy(string2, string3);
    }

    public final String component1() {
        return this.itemId;
    }

    public final String component2() {
        return this.type;
    }

    public final SubjectGameInfo copy(String string2, String string3) {
        SubjectGameInfo subjectGameInfo = new SubjectGameInfo(string2, string3);
        return subjectGameInfo;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof SubjectGameInfo;
        if (!bl2) {
            return false;
        }
        object = (SubjectGameInfo)object;
        String string2 = this.itemId;
        String string3 = ((SubjectGameInfo)object).itemId;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        string2 = this.type;
        object = ((SubjectGameInfo)object).type;
        boolean bl3 = Intrinsics.c(string2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public final GameInfoType getGameInfoType() {
        String string2 = this.type;
        GameInfoType gameInfoType = null;
        if (string2 == null) return gameInfoType;
        int n8 = string2.length();
        if (n8 == 0) return gameInfoType;
        string2 = this.type;
        GameInfoType gameInfoType2 = GameInfoType.AHA;
        String string3 = gameInfoType2.getValue();
        n8 = Intrinsics.c(string2, string3) ? 1 : 0;
        if (n8 != 0) {
            return gameInfoType2;
        }
        string2 = this.type;
        gameInfoType2 = GameInfoType.PS;
        string3 = gameInfoType2.getValue();
        n8 = Intrinsics.c(string2, string3) ? 1 : 0;
        if (n8 == 0) return gameInfoType;
        return gameInfoType2;
    }

    public final String getItemId() {
        return this.itemId;
    }

    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        int n8;
        String string2 = this.itemId;
        int n9 = 0;
        if (string2 == null) {
            n8 = 0;
            string2 = null;
        } else {
            n8 = string2.hashCode();
        }
        n8 *= 31;
        String string3 = this.type;
        if (string3 != null) {
            n9 = string3.hashCode();
        }
        return n8 + n9;
    }

    public final void setItemId(String string2) {
        this.itemId = string2;
    }

    public final void setType(String string2) {
        this.type = string2;
    }

    public String toString() {
        String string2 = this.itemId;
        String string3 = this.type;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SubjectGameInfo(itemId=");
        stringBuilder.append(string2);
        stringBuilder.append(", type=");
        stringBuilder.append(string3);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

