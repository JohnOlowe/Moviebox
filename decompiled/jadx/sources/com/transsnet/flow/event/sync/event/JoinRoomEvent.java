package com.transsnet.flow.event.sync.event;

import androidx.compose.foundation.e;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/transsnet/flow/event/sync/event/JoinRoomEvent;", "Ljava/io/Serializable;", "join", "", "groupId", "", "<init>", "(ZLjava/lang/String;)V", "getJoin", "()Z", "getGroupId", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "other", "", "hashCode", "", "toString", "FlowEvent_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class JoinRoomEvent implements Serializable {
    private final String groupId;
    private final boolean join;

    public JoinRoomEvent(boolean z10, String str) {
        Intrinsics.h(str, "groupId");
        this.join = z10;
        this.groupId = str;
    }

    public static /* synthetic */ JoinRoomEvent copy$default(JoinRoomEvent joinRoomEvent, boolean z10, String str, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z10 = joinRoomEvent.join;
        }
        if ((i11 & 2) != 0) {
            str = joinRoomEvent.groupId;
        }
        return joinRoomEvent.copy(z10, str);
    }

    public final boolean component1() {
        return this.join;
    }

    public final String component2() {
        return this.groupId;
    }

    public final JoinRoomEvent copy(boolean z10, String str) {
        Intrinsics.h(str, "groupId");
        return new JoinRoomEvent(z10, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof JoinRoomEvent)) {
            return false;
        }
        JoinRoomEvent joinRoomEvent = (JoinRoomEvent) obj;
        if (this.join == joinRoomEvent.join && Intrinsics.c(this.groupId, joinRoomEvent.groupId)) {
            return true;
        }
        return false;
    }

    public final String getGroupId() {
        return this.groupId;
    }

    public final boolean getJoin() {
        return this.join;
    }

    public int hashCode() {
        return (e.a(this.join) * 31) + this.groupId.hashCode();
    }

    public String toString() {
        boolean z10 = this.join;
        String str = this.groupId;
        return "JoinRoomEvent(join=" + z10 + ", groupId=" + str + ")";
    }
}
