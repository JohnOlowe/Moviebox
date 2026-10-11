/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.flow.event.sync.event;

import androidx.compose.foundation.e;
import java.io.Serializable;

public final class DiffUpdateResultEvent
implements Serializable {
    private final boolean hasUpdate;

    public DiffUpdateResultEvent(boolean bl) {
        this.hasUpdate = bl;
    }

    public static /* synthetic */ DiffUpdateResultEvent copy$default(DiffUpdateResultEvent diffUpdateResultEvent, boolean bl, int n8, Object object) {
        if ((n8 &= 1) != 0) {
            bl = diffUpdateResultEvent.hasUpdate;
        }
        return diffUpdateResultEvent.copy(bl);
    }

    public final boolean component1() {
        return this.hasUpdate;
    }

    public final DiffUpdateResultEvent copy(boolean bl) {
        DiffUpdateResultEvent diffUpdateResultEvent = new DiffUpdateResultEvent(bl);
        return diffUpdateResultEvent;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof DiffUpdateResultEvent;
        if (!bl2) {
            return false;
        }
        object = (DiffUpdateResultEvent)object;
        bl2 = this.hasUpdate;
        boolean bl3 = ((DiffUpdateResultEvent)object).hasUpdate;
        if (bl2 != bl3) {
            return false;
        }
        return bl;
    }

    public final boolean getHasUpdate() {
        return this.hasUpdate;
    }

    public int hashCode() {
        return e.a(this.hasUpdate);
    }

    public String toString() {
        boolean bl = this.hasUpdate;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("DiffUpdateResultEvent(hasUpdate=");
        stringBuilder.append(bl);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

