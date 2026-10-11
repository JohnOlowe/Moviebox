/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baselib.db.video;

import androidx.collection.s;
import androidx.compose.foundation.e;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class PlaybackRecordTable {
    private final int ep;
    private long lastAdEndTimeStamp;
    private long lastAdStartTimeStamp;
    private boolean rewardUnlock;
    private final int se;
    private final String subjectId;

    public PlaybackRecordTable(String string2, int n8, int n9, long l8, long l9, boolean bl) {
        Intrinsics.h(string2, "subjectId");
        this.subjectId = string2;
        this.se = n8;
        this.ep = n9;
        this.lastAdStartTimeStamp = l8;
        this.lastAdEndTimeStamp = l9;
        this.rewardUnlock = bl;
    }

    public /* synthetic */ PlaybackRecordTable(String string2, int n8, int n9, long l8, long l9, boolean bl, int n10, DefaultConstructorMarker defaultConstructorMarker) {
        boolean bl2;
        int n11 = n10 & 8;
        long l10 = 0L;
        long l11 = n11 != 0 ? l10 : l8;
        n11 = n10 & 0x10;
        long l12 = n11 != 0 ? l10 : l9;
        n11 = n10 & 0x20;
        if (n11 != 0) {
            n11 = 0;
            bl2 = false;
        } else {
            bl2 = bl;
        }
        this(string2, n8, n9, l11, l12, bl2);
    }

    /*
     * WARNING - void declaration
     */
    public static /* synthetic */ PlaybackRecordTable copy$default(PlaybackRecordTable playbackRecordTable, String string2, int n8, int n9, long l8, long l9, boolean bl, int n10, Object object) {
        void var22_21;
        PlaybackRecordTable playbackRecordTable2 = playbackRecordTable;
        int n11 = n10 & 1;
        String string3 = n11 != 0 ? playbackRecordTable.subjectId : string2;
        int n12 = n10 & 2;
        n12 = n12 != 0 ? playbackRecordTable2.se : n8;
        int n13 = n10 & 4;
        n13 = n13 != 0 ? playbackRecordTable2.ep : n9;
        int n14 = n10 & 8;
        long l10 = n14 != 0 ? playbackRecordTable2.lastAdStartTimeStamp : l8;
        int n15 = n10 & 0x10;
        long l11 = n15 != 0 ? playbackRecordTable2.lastAdEndTimeStamp : l9;
        int bl2 = n10 & 0x20;
        if (bl2 != 0) {
            boolean bl3 = playbackRecordTable2.rewardUnlock;
        } else {
            boolean bl4 = bl;
        }
        string2 = string3;
        n8 = n12;
        n9 = n13;
        l8 = l10;
        l9 = l11;
        bl = var22_21;
        return playbackRecordTable.copy(string3, n12, n13, l10, l11, (boolean)var22_21);
    }

    public final String component1() {
        return this.subjectId;
    }

    public final int component2() {
        return this.se;
    }

    public final int component3() {
        return this.ep;
    }

    public final long component4() {
        return this.lastAdStartTimeStamp;
    }

    public final long component5() {
        return this.lastAdEndTimeStamp;
    }

    public final boolean component6() {
        return this.rewardUnlock;
    }

    public final PlaybackRecordTable copy(String string2, int n8, int n9, long l8, long l9, boolean bl) {
        Intrinsics.h(string2, "subjectId");
        PlaybackRecordTable playbackRecordTable = new PlaybackRecordTable(string2, n8, n9, l8, l9, bl);
        return playbackRecordTable;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        int n8 = object instanceof PlaybackRecordTable;
        if (n8 == 0) {
            return false;
        }
        object = (PlaybackRecordTable)object;
        String string2 = this.subjectId;
        String string3 = ((PlaybackRecordTable)object).subjectId;
        n8 = Intrinsics.c(string2, string3);
        if (n8 == 0) {
            return false;
        }
        n8 = this.se;
        int n9 = ((PlaybackRecordTable)object).se;
        if (n8 != n9) {
            return false;
        }
        n8 = this.ep;
        n9 = ((PlaybackRecordTable)object).ep;
        if (n8 != n9) {
            return false;
        }
        long l8 = this.lastAdStartTimeStamp;
        long l9 = ((PlaybackRecordTable)object).lastAdStartTimeStamp;
        long l10 = l8 - l9;
        n8 = l10 == 0L ? 0 : (l10 < 0L ? -1 : 1);
        if (n8 != 0) {
            return false;
        }
        l8 = this.lastAdEndTimeStamp;
        l9 = ((PlaybackRecordTable)object).lastAdEndTimeStamp;
        long l11 = l8 - l9;
        n8 = l11 == 0L ? 0 : (l11 < 0L ? -1 : 1);
        if (n8 != 0) {
            return false;
        }
        n8 = this.rewardUnlock ? 1 : 0;
        int n10 = ((PlaybackRecordTable)object).rewardUnlock;
        if (n8 != n10) {
            return false;
        }
        return bl;
    }

    public final int getEp() {
        return this.ep;
    }

    public final long getLastAdEndTimeStamp() {
        return this.lastAdEndTimeStamp;
    }

    public final long getLastAdStartTimeStamp() {
        return this.lastAdStartTimeStamp;
    }

    public final boolean getRewardUnlock() {
        return this.rewardUnlock;
    }

    public final int getSe() {
        return this.se;
    }

    public final String getSubjectId() {
        return this.subjectId;
    }

    public int hashCode() {
        int n8 = this.subjectId.hashCode() * 31;
        int n9 = this.se;
        n8 = (n8 + n9) * 31;
        n9 = this.ep;
        n8 = (n8 + n9) * 31;
        n9 = s.a(this.lastAdStartTimeStamp);
        n8 = (n8 + n9) * 31;
        n9 = s.a(this.lastAdEndTimeStamp);
        n8 = (n8 + n9) * 31;
        n9 = e.a(this.rewardUnlock);
        return n8 + n9;
    }

    public final void setLastAdEndTimeStamp(long l8) {
        this.lastAdEndTimeStamp = l8;
    }

    public final void setLastAdStartTimeStamp(long l8) {
        this.lastAdStartTimeStamp = l8;
    }

    public final void setRewardUnlock(boolean bl) {
        this.rewardUnlock = bl;
    }

    public String toString() {
        String string2 = this.subjectId;
        int n8 = this.se;
        int n9 = this.ep;
        long l8 = this.lastAdStartTimeStamp;
        long l9 = this.lastAdEndTimeStamp;
        boolean bl = this.rewardUnlock;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("PlaybackRecordTable(subjectId=");
        stringBuilder.append(string2);
        stringBuilder.append(", se=");
        stringBuilder.append(n8);
        stringBuilder.append(", ep=");
        stringBuilder.append(n9);
        stringBuilder.append(", lastAdStartTimeStamp=");
        stringBuilder.append(l8);
        stringBuilder.append(", lastAdEndTimeStamp=");
        stringBuilder.append(l9);
        stringBuilder.append(", rewardUnlock=");
        stringBuilder.append(bl);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

