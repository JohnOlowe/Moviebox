/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.flow.event.sync.event;

import androidx.compose.foundation.e;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

public final class WatchLaterEvent
implements Serializable {
    private final String subjectId;
    private final boolean watchLater;

    public WatchLaterEvent(boolean bl, String string2) {
        Intrinsics.h(string2, "subjectId");
        this.watchLater = bl;
        this.subjectId = string2;
    }

    public static /* synthetic */ WatchLaterEvent copy$default(WatchLaterEvent watchLaterEvent, boolean bl, String string2, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            bl = watchLaterEvent.watchLater;
        }
        if ((n8 &= 2) != 0) {
            string2 = watchLaterEvent.subjectId;
        }
        return watchLaterEvent.copy(bl, string2);
    }

    public final boolean component1() {
        return this.watchLater;
    }

    public final String component2() {
        return this.subjectId;
    }

    public final WatchLaterEvent copy(boolean bl, String string2) {
        Intrinsics.h(string2, "subjectId");
        WatchLaterEvent watchLaterEvent = new WatchLaterEvent(bl, string2);
        return watchLaterEvent;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof WatchLaterEvent;
        if (!bl2) {
            return false;
        }
        object = (WatchLaterEvent)object;
        bl2 = this.watchLater;
        boolean bl3 = ((WatchLaterEvent)object).watchLater;
        if (bl2 != bl3) {
            return false;
        }
        String string2 = this.subjectId;
        object = ((WatchLaterEvent)object).subjectId;
        boolean bl4 = Intrinsics.c(string2, object);
        if (!bl4) {
            return false;
        }
        return bl;
    }

    public final String getSubjectId() {
        return this.subjectId;
    }

    public final boolean getWatchLater() {
        return this.watchLater;
    }

    public int hashCode() {
        int n8 = e.a(this.watchLater) * 31;
        int n9 = this.subjectId.hashCode();
        return n8 + n9;
    }

    public String toString() {
        boolean bl = this.watchLater;
        String string2 = this.subjectId;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("WatchLaterEvent(watchLater=");
        stringBuilder.append(bl);
        stringBuilder.append(", subjectId=");
        stringBuilder.append(string2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

