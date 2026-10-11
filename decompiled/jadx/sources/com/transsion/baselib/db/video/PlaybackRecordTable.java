package com.transsion.baselib.db.video;

import androidx.annotation.Keep;
import androidx.collection.s;
import androidx.compose.foundation.e;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u001d\b\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÆ\u0003J\t\u0010 \u001a\u00020\bHÆ\u0003J\t\u0010!\u001a\u00020\bHÆ\u0003J\t\u0010\"\u001a\u00020\u000bHÆ\u0003JE\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\u000bHÆ\u0001J\u0013\u0010$\u001a\u00020\u000b2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010&\u001a\u00020\u0005HÖ\u0001J\t\u0010'\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u001a\u0010\u0007\u001a\u00020\bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001a\u0010\t\u001a\u00020\bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0014\"\u0004\b\u0018\u0010\u0016R\u001a\u0010\n\u001a\u00020\u000bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001c¨\u0006("}, d2 = {"Lcom/transsion/baselib/db/video/PlaybackRecordTable;", "", "subjectId", "", "se", "", "ep", "lastAdStartTimeStamp", "", "lastAdEndTimeStamp", "rewardUnlock", "", "<init>", "(Ljava/lang/String;IIJJZ)V", "getSubjectId", "()Ljava/lang/String;", "getSe", "()I", "getEp", "getLastAdStartTimeStamp", "()J", "setLastAdStartTimeStamp", "(J)V", "getLastAdEndTimeStamp", "setLastAdEndTimeStamp", "getRewardUnlock", "()Z", "setRewardUnlock", "(Z)V", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "toString", "BaseLib_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class PlaybackRecordTable {

    /* renamed from: ep  reason: collision with root package name */
    private final int f52361ep;
    private long lastAdEndTimeStamp;
    private long lastAdStartTimeStamp;
    private boolean rewardUnlock;

    /* renamed from: se  reason: collision with root package name */
    private final int f52362se;
    private final String subjectId;

    public PlaybackRecordTable(String str, int i11, int i12, long j11, long j12, boolean z10) {
        Intrinsics.h(str, "subjectId");
        this.subjectId = str;
        this.f52362se = i11;
        this.f52361ep = i12;
        this.lastAdStartTimeStamp = j11;
        this.lastAdEndTimeStamp = j12;
        this.rewardUnlock = z10;
    }

    public static /* synthetic */ PlaybackRecordTable copy$default(PlaybackRecordTable playbackRecordTable, String str, int i11, int i12, long j11, long j12, boolean z10, int i13, Object obj) {
        String str2;
        int i14;
        int i15;
        long j13;
        long j14;
        boolean z11;
        PlaybackRecordTable playbackRecordTable2 = playbackRecordTable;
        if ((i13 & 1) != 0) {
            str2 = playbackRecordTable2.subjectId;
        } else {
            str2 = str;
        }
        if ((i13 & 2) != 0) {
            i14 = playbackRecordTable2.f52362se;
        } else {
            i14 = i11;
        }
        if ((i13 & 4) != 0) {
            i15 = playbackRecordTable2.f52361ep;
        } else {
            i15 = i12;
        }
        if ((i13 & 8) != 0) {
            j13 = playbackRecordTable2.lastAdStartTimeStamp;
        } else {
            j13 = j11;
        }
        if ((i13 & 16) != 0) {
            j14 = playbackRecordTable2.lastAdEndTimeStamp;
        } else {
            j14 = j12;
        }
        if ((i13 & 32) != 0) {
            z11 = playbackRecordTable2.rewardUnlock;
        } else {
            z11 = z10;
        }
        return playbackRecordTable.copy(str2, i14, i15, j13, j14, z11);
    }

    public final String component1() {
        return this.subjectId;
    }

    public final int component2() {
        return this.f52362se;
    }

    public final int component3() {
        return this.f52361ep;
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

    public final PlaybackRecordTable copy(String str, int i11, int i12, long j11, long j12, boolean z10) {
        Intrinsics.h(str, "subjectId");
        return new PlaybackRecordTable(str, i11, i12, j11, j12, z10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PlaybackRecordTable)) {
            return false;
        }
        PlaybackRecordTable playbackRecordTable = (PlaybackRecordTable) obj;
        if (Intrinsics.c(this.subjectId, playbackRecordTable.subjectId) && this.f52362se == playbackRecordTable.f52362se && this.f52361ep == playbackRecordTable.f52361ep && this.lastAdStartTimeStamp == playbackRecordTable.lastAdStartTimeStamp && this.lastAdEndTimeStamp == playbackRecordTable.lastAdEndTimeStamp && this.rewardUnlock == playbackRecordTable.rewardUnlock) {
            return true;
        }
        return false;
    }

    public final int getEp() {
        return this.f52361ep;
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
        return this.f52362se;
    }

    public final String getSubjectId() {
        return this.subjectId;
    }

    public int hashCode() {
        return (((((((((this.subjectId.hashCode() * 31) + this.f52362se) * 31) + this.f52361ep) * 31) + s.a(this.lastAdStartTimeStamp)) * 31) + s.a(this.lastAdEndTimeStamp)) * 31) + e.a(this.rewardUnlock);
    }

    public final void setLastAdEndTimeStamp(long j11) {
        this.lastAdEndTimeStamp = j11;
    }

    public final void setLastAdStartTimeStamp(long j11) {
        this.lastAdStartTimeStamp = j11;
    }

    public final void setRewardUnlock(boolean z10) {
        this.rewardUnlock = z10;
    }

    public String toString() {
        String str = this.subjectId;
        int i11 = this.f52362se;
        int i12 = this.f52361ep;
        long j11 = this.lastAdStartTimeStamp;
        long j12 = this.lastAdEndTimeStamp;
        boolean z10 = this.rewardUnlock;
        return "PlaybackRecordTable(subjectId=" + str + ", se=" + i11 + ", ep=" + i12 + ", lastAdStartTimeStamp=" + j11 + ", lastAdEndTimeStamp=" + j12 + ", rewardUnlock=" + z10 + ")";
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ PlaybackRecordTable(String str, int i11, int i12, long j11, long j12, boolean z10, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i11, i12, (i13 & 8) != 0 ? 0 : j11, (i13 & 16) != 0 ? 0 : j12, (i13 & 32) != 0 ? false : z10);
    }
}
