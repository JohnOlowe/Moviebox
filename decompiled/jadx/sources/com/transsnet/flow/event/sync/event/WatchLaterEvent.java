package com.transsnet.flow.event.sync.event;

import androidx.compose.foundation.e;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/transsnet/flow/event/sync/event/WatchLaterEvent;", "Ljava/io/Serializable;", "watchLater", "", "subjectId", "", "<init>", "(ZLjava/lang/String;)V", "getWatchLater", "()Z", "getSubjectId", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "other", "", "hashCode", "", "toString", "FlowEvent_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class WatchLaterEvent implements Serializable {
    private final String subjectId;
    private final boolean watchLater;

    public WatchLaterEvent(boolean z10, String str) {
        Intrinsics.h(str, "subjectId");
        this.watchLater = z10;
        this.subjectId = str;
    }

    public static /* synthetic */ WatchLaterEvent copy$default(WatchLaterEvent watchLaterEvent, boolean z10, String str, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z10 = watchLaterEvent.watchLater;
        }
        if ((i11 & 2) != 0) {
            str = watchLaterEvent.subjectId;
        }
        return watchLaterEvent.copy(z10, str);
    }

    public final boolean component1() {
        return this.watchLater;
    }

    public final String component2() {
        return this.subjectId;
    }

    public final WatchLaterEvent copy(boolean z10, String str) {
        Intrinsics.h(str, "subjectId");
        return new WatchLaterEvent(z10, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WatchLaterEvent)) {
            return false;
        }
        WatchLaterEvent watchLaterEvent = (WatchLaterEvent) obj;
        if (this.watchLater == watchLaterEvent.watchLater && Intrinsics.c(this.subjectId, watchLaterEvent.subjectId)) {
            return true;
        }
        return false;
    }

    public final String getSubjectId() {
        return this.subjectId;
    }

    public final boolean getWatchLater() {
        return this.watchLater;
    }

    public int hashCode() {
        return (e.a(this.watchLater) * 31) + this.subjectId.hashCode();
    }

    public String toString() {
        boolean z10 = this.watchLater;
        String str = this.subjectId;
        return "WatchLaterEvent(watchLater=" + z10 + ", subjectId=" + str + ")";
    }
}
