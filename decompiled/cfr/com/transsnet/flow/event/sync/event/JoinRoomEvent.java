/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.flow.event.sync.event;

import androidx.compose.foundation.e;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

public final class JoinRoomEvent
implements Serializable {
    private final String groupId;
    private final boolean join;

    public JoinRoomEvent(boolean bl, String string2) {
        Intrinsics.h(string2, "groupId");
        this.join = bl;
        this.groupId = string2;
    }

    public static /* synthetic */ JoinRoomEvent copy$default(JoinRoomEvent joinRoomEvent, boolean bl, String string2, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            bl = joinRoomEvent.join;
        }
        if ((n8 &= 2) != 0) {
            string2 = joinRoomEvent.groupId;
        }
        return joinRoomEvent.copy(bl, string2);
    }

    public final boolean component1() {
        return this.join;
    }

    public final String component2() {
        return this.groupId;
    }

    public final JoinRoomEvent copy(boolean bl, String string2) {
        Intrinsics.h(string2, "groupId");
        JoinRoomEvent joinRoomEvent = new JoinRoomEvent(bl, string2);
        return joinRoomEvent;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof JoinRoomEvent;
        if (!bl2) {
            return false;
        }
        object = (JoinRoomEvent)object;
        bl2 = this.join;
        boolean bl3 = ((JoinRoomEvent)object).join;
        if (bl2 != bl3) {
            return false;
        }
        String string2 = this.groupId;
        object = ((JoinRoomEvent)object).groupId;
        boolean bl4 = Intrinsics.c(string2, object);
        if (!bl4) {
            return false;
        }
        return bl;
    }

    public final String getGroupId() {
        return this.groupId;
    }

    public final boolean getJoin() {
        return this.join;
    }

    public int hashCode() {
        int n8 = e.a(this.join) * 31;
        int n9 = this.groupId.hashCode();
        return n8 + n9;
    }

    public String toString() {
        boolean bl = this.join;
        String string2 = this.groupId;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("JoinRoomEvent(join=");
        stringBuilder.append(bl);
        stringBuilder.append(", groupId=");
        stringBuilder.append(string2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

