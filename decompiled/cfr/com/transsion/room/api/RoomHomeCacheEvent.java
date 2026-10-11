/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.api;

import androidx.compose.foundation.e;
import java.io.Serializable;

public final class RoomHomeCacheEvent
implements Serializable {
    private final boolean cached;

    public RoomHomeCacheEvent(boolean bl) {
        this.cached = bl;
    }

    public static /* synthetic */ RoomHomeCacheEvent copy$default(RoomHomeCacheEvent roomHomeCacheEvent, boolean bl, int n8, Object object) {
        if ((n8 &= 1) != 0) {
            bl = roomHomeCacheEvent.cached;
        }
        return roomHomeCacheEvent.copy(bl);
    }

    public final boolean component1() {
        return this.cached;
    }

    public final RoomHomeCacheEvent copy(boolean bl) {
        RoomHomeCacheEvent roomHomeCacheEvent = new RoomHomeCacheEvent(bl);
        return roomHomeCacheEvent;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof RoomHomeCacheEvent;
        if (!bl2) {
            return false;
        }
        object = (RoomHomeCacheEvent)object;
        bl2 = this.cached;
        boolean bl3 = ((RoomHomeCacheEvent)object).cached;
        if (bl2 != bl3) {
            return false;
        }
        return bl;
    }

    public final boolean getCached() {
        return this.cached;
    }

    public int hashCode() {
        return e.a(this.cached);
    }

    public String toString() {
        boolean bl = this.cached;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("RoomHomeCacheEvent(cached=");
        stringBuilder.append(bl);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

