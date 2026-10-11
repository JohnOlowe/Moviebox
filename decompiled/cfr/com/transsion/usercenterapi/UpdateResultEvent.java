/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenterapi;

import androidx.compose.foundation.e;
import java.io.Serializable;

public final class UpdateResultEvent
implements Serializable {
    private final boolean hasUpdate;

    public UpdateResultEvent(boolean bl) {
        this.hasUpdate = bl;
    }

    public static /* synthetic */ UpdateResultEvent copy$default(UpdateResultEvent updateResultEvent, boolean bl, int n8, Object object) {
        if ((n8 &= 1) != 0) {
            bl = updateResultEvent.hasUpdate;
        }
        return updateResultEvent.copy(bl);
    }

    public final boolean component1() {
        return this.hasUpdate;
    }

    public final UpdateResultEvent copy(boolean bl) {
        UpdateResultEvent updateResultEvent = new UpdateResultEvent(bl);
        return updateResultEvent;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof UpdateResultEvent;
        if (!bl2) {
            return false;
        }
        object = (UpdateResultEvent)object;
        bl2 = this.hasUpdate;
        boolean bl3 = ((UpdateResultEvent)object).hasUpdate;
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
        stringBuilder.append("UpdateResultEvent(hasUpdate=");
        stringBuilder.append(bl);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

