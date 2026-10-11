/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.api;

import androidx.compose.foundation.e;
import java.io.Serializable;

public final class RoomHomeRefreshCacheEvent
implements Serializable {
    private final boolean isRefresh;

    public RoomHomeRefreshCacheEvent(boolean bl) {
        this.isRefresh = bl;
    }

    public static /* synthetic */ RoomHomeRefreshCacheEvent copy$default(RoomHomeRefreshCacheEvent roomHomeRefreshCacheEvent, boolean bl, int n8, Object object) {
        if ((n8 &= 1) != 0) {
            bl = roomHomeRefreshCacheEvent.isRefresh;
        }
        return roomHomeRefreshCacheEvent.copy(bl);
    }

    public final boolean component1() {
        return this.isRefresh;
    }

    public final RoomHomeRefreshCacheEvent copy(boolean bl) {
        RoomHomeRefreshCacheEvent roomHomeRefreshCacheEvent = new RoomHomeRefreshCacheEvent(bl);
        return roomHomeRefreshCacheEvent;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof RoomHomeRefreshCacheEvent;
        if (!bl2) {
            return false;
        }
        object = (RoomHomeRefreshCacheEvent)object;
        bl2 = this.isRefresh;
        boolean bl3 = ((RoomHomeRefreshCacheEvent)object).isRefresh;
        if (bl2 != bl3) {
            return false;
        }
        return bl;
    }

    public int hashCode() {
        return e.a(this.isRefresh);
    }

    public final boolean isRefresh() {
        return this.isRefresh;
    }

    public String toString() {
        boolean bl = this.isRefresh;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("RoomHomeRefreshCacheEvent(isRefresh=");
        stringBuilder.append(bl);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

