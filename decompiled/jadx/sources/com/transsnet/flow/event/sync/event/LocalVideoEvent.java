package com.transsnet.flow.event.sync.event;

import androidx.collection.s;
import androidx.compose.foundation.e;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\bHÆ\u0003J\t\u0010\u0017\u001a\u00020\bHÆ\u0003J;\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bHÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u0011R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011¨\u0006\u001f"}, d2 = {"Lcom/transsnet/flow/event/sync/event/LocalVideoEvent;", "Ljava/io/Serializable;", "resourceId", "", "readProgress", "", "duration", "isSeries", "", "refreshItemAll", "<init>", "(Ljava/lang/String;JJZZ)V", "getResourceId", "()Ljava/lang/String;", "getReadProgress", "()J", "getDuration", "()Z", "getRefreshItemAll", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "", "hashCode", "", "toString", "FlowEvent_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class LocalVideoEvent implements Serializable {
    private final long duration;
    private final boolean isSeries;
    private final long readProgress;
    private final boolean refreshItemAll;
    private final String resourceId;

    public LocalVideoEvent(String str, long j11, long j12, boolean z10, boolean z11) {
        Intrinsics.h(str, "resourceId");
        this.resourceId = str;
        this.readProgress = j11;
        this.duration = j12;
        this.isSeries = z10;
        this.refreshItemAll = z11;
    }

    public static /* synthetic */ LocalVideoEvent copy$default(LocalVideoEvent localVideoEvent, String str, long j11, long j12, boolean z10, boolean z11, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = localVideoEvent.resourceId;
        }
        if ((i11 & 2) != 0) {
            j11 = localVideoEvent.readProgress;
        }
        long j13 = j11;
        if ((i11 & 4) != 0) {
            j12 = localVideoEvent.duration;
        }
        long j14 = j12;
        if ((i11 & 8) != 0) {
            z10 = localVideoEvent.isSeries;
        }
        boolean z12 = z10;
        if ((i11 & 16) != 0) {
            z11 = localVideoEvent.refreshItemAll;
        }
        return localVideoEvent.copy(str, j13, j14, z12, z11);
    }

    public final String component1() {
        return this.resourceId;
    }

    public final long component2() {
        return this.readProgress;
    }

    public final long component3() {
        return this.duration;
    }

    public final boolean component4() {
        return this.isSeries;
    }

    public final boolean component5() {
        return this.refreshItemAll;
    }

    public final LocalVideoEvent copy(String str, long j11, long j12, boolean z10, boolean z11) {
        Intrinsics.h(str, "resourceId");
        return new LocalVideoEvent(str, j11, j12, z10, z11);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LocalVideoEvent)) {
            return false;
        }
        LocalVideoEvent localVideoEvent = (LocalVideoEvent) obj;
        if (Intrinsics.c(this.resourceId, localVideoEvent.resourceId) && this.readProgress == localVideoEvent.readProgress && this.duration == localVideoEvent.duration && this.isSeries == localVideoEvent.isSeries && this.refreshItemAll == localVideoEvent.refreshItemAll) {
            return true;
        }
        return false;
    }

    public final long getDuration() {
        return this.duration;
    }

    public final long getReadProgress() {
        return this.readProgress;
    }

    public final boolean getRefreshItemAll() {
        return this.refreshItemAll;
    }

    public final String getResourceId() {
        return this.resourceId;
    }

    public int hashCode() {
        return (((((((this.resourceId.hashCode() * 31) + s.a(this.readProgress)) * 31) + s.a(this.duration)) * 31) + e.a(this.isSeries)) * 31) + e.a(this.refreshItemAll);
    }

    public final boolean isSeries() {
        return this.isSeries;
    }

    public String toString() {
        String str = this.resourceId;
        long j11 = this.readProgress;
        long j12 = this.duration;
        boolean z10 = this.isSeries;
        boolean z11 = this.refreshItemAll;
        return "LocalVideoEvent(resourceId=" + str + ", readProgress=" + j11 + ", duration=" + j12 + ", isSeries=" + z10 + ", refreshItemAll=" + z11 + ")";
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ LocalVideoEvent(java.lang.String r8, long r9, long r11, boolean r13, boolean r14, int r15, kotlin.jvm.internal.DefaultConstructorMarker r16) {
        /*
            r7 = this;
            r0 = r15 & 2
            r1 = -1
            if (r0 == 0) goto L_0x0008
            r3 = r1
            goto L_0x0009
        L_0x0008:
            r3 = r9
        L_0x0009:
            r0 = r15 & 4
            if (r0 == 0) goto L_0x000e
            goto L_0x000f
        L_0x000e:
            r1 = r11
        L_0x000f:
            r0 = r15 & 8
            r5 = 0
            if (r0 == 0) goto L_0x0016
            r0 = r5
            goto L_0x0017
        L_0x0016:
            r0 = r13
        L_0x0017:
            r6 = r15 & 16
            if (r6 == 0) goto L_0x001c
            goto L_0x001d
        L_0x001c:
            r5 = r14
        L_0x001d:
            r9 = r7
            r10 = r8
            r11 = r3
            r13 = r1
            r15 = r0
            r16 = r5
            r9.<init>(r10, r11, r13, r15, r16)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsnet.flow.event.sync.event.LocalVideoEvent.<init>(java.lang.String, long, long, boolean, boolean, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
