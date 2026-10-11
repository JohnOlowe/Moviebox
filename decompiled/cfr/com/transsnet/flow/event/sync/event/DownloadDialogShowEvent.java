/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.flow.event.sync.event;

import androidx.compose.foundation.e;
import java.io.Serializable;

public final class DownloadDialogShowEvent
implements Serializable {
    private final boolean show;

    public DownloadDialogShowEvent(boolean bl) {
        this.show = bl;
    }

    public static /* synthetic */ DownloadDialogShowEvent copy$default(DownloadDialogShowEvent downloadDialogShowEvent, boolean bl, int n8, Object object) {
        if ((n8 &= 1) != 0) {
            bl = downloadDialogShowEvent.show;
        }
        return downloadDialogShowEvent.copy(bl);
    }

    public final boolean component1() {
        return this.show;
    }

    public final DownloadDialogShowEvent copy(boolean bl) {
        DownloadDialogShowEvent downloadDialogShowEvent = new DownloadDialogShowEvent(bl);
        return downloadDialogShowEvent;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof DownloadDialogShowEvent;
        if (!bl2) {
            return false;
        }
        object = (DownloadDialogShowEvent)object;
        bl2 = this.show;
        boolean bl3 = ((DownloadDialogShowEvent)object).show;
        if (bl2 != bl3) {
            return false;
        }
        return bl;
    }

    public final boolean getShow() {
        return this.show;
    }

    public int hashCode() {
        return e.a(this.show);
    }

    public String toString() {
        boolean bl = this.show;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("DownloadDialogShowEvent(show=");
        stringBuilder.append(bl);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

