/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.flow.event.sync.event;

import androidx.collection.s;
import androidx.compose.foundation.e;
import java.io.Serializable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class LocalVideoEvent
implements Serializable {
    private final long duration;
    private final boolean isSeries;
    private final long readProgress;
    private final boolean refreshItemAll;
    private final String resourceId;

    public LocalVideoEvent(String string2, long l8, long l9, boolean bl, boolean bl2) {
        Intrinsics.h(string2, "resourceId");
        this.resourceId = string2;
        this.readProgress = l8;
        this.duration = l9;
        this.isSeries = bl;
        this.refreshItemAll = bl2;
    }

    /*
     * WARNING - void declaration
     */
    public /* synthetic */ LocalVideoEvent(String string2, long l8, long l9, boolean bl, boolean bl2, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        void var10_14;
        int n9 = n8 & 2;
        long l10 = -1;
        long l11 = n9 != 0 ? l10 : l8;
        int n10 = n8 & 4;
        if (n10 == 0) {
            l10 = l9;
        }
        int n11 = n8 & 8;
        boolean bl3 = false;
        if (n11 != 0) {
            boolean bl4 = false;
        } else {
            boolean bl5 = bl;
        }
        int n12 = n8 & 0x10;
        if (n12 == 0) {
            bl3 = bl2;
        }
        l9 = l11;
        void var8_7 = var10_14;
        this(string2, l11, l10, (boolean)var10_14, bl3);
    }

    public static /* synthetic */ LocalVideoEvent copy$default(LocalVideoEvent localVideoEvent, String string2, long l8, long l9, boolean bl, boolean bl2, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = localVideoEvent.resourceId;
        }
        if ((n9 = n8 & 2) != 0) {
            l8 = localVideoEvent.readProgress;
        }
        long l10 = l8;
        int n10 = n8 & 4;
        if (n10 != 0) {
            l9 = localVideoEvent.duration;
        }
        long l11 = l9;
        n10 = n8 & 8;
        if (n10 != 0) {
            bl = localVideoEvent.isSeries;
        }
        n9 = bl ? 1 : 0;
        n10 = n8 & 0x10;
        if (n10 != 0) {
            bl2 = localVideoEvent.refreshItemAll;
        }
        l9 = l10;
        n8 = n9;
        n9 = bl2 ? 1 : 0;
        return localVideoEvent.copy(string2, l10, l11, n8 != 0, bl2);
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

    public final LocalVideoEvent copy(String string2, long l8, long l9, boolean bl, boolean bl2) {
        Intrinsics.h(string2, "resourceId");
        LocalVideoEvent localVideoEvent = new LocalVideoEvent(string2, l8, l9, bl, bl2);
        return localVideoEvent;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        int n8 = object instanceof LocalVideoEvent;
        if (!n8) {
            return false;
        }
        object = (LocalVideoEvent)object;
        String string2 = this.resourceId;
        String string3 = ((LocalVideoEvent)object).resourceId;
        n8 = Intrinsics.c(string2, string3);
        if (!n8) {
            return false;
        }
        long l8 = this.readProgress;
        long l9 = ((LocalVideoEvent)object).readProgress;
        long l10 = l8 - l9;
        n8 = l10 == 0L ? 0 : (l10 < 0L ? -1 : 1);
        if (n8) {
            return false;
        }
        l8 = this.duration;
        l9 = ((LocalVideoEvent)object).duration;
        long l11 = l8 - l9;
        n8 = l11 == 0L ? 0 : (l11 < 0L ? -1 : 1);
        if (n8) {
            return false;
        }
        n8 = this.isSeries;
        int n9 = ((LocalVideoEvent)object).isSeries;
        if (n8 != n9) {
            return false;
        }
        n8 = this.refreshItemAll;
        int n10 = ((LocalVideoEvent)object).refreshItemAll;
        if (n8 != n10) {
            return false;
        }
        return bl;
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
        int n8 = this.resourceId.hashCode() * 31;
        int n9 = s.a(this.readProgress);
        n8 = (n8 + n9) * 31;
        n9 = s.a(this.duration);
        n8 = (n8 + n9) * 31;
        n9 = e.a(this.isSeries);
        n8 = (n8 + n9) * 31;
        n9 = e.a(this.refreshItemAll);
        return n8 + n9;
    }

    public final boolean isSeries() {
        return this.isSeries;
    }

    public String toString() {
        String string2 = this.resourceId;
        long l8 = this.readProgress;
        long l9 = this.duration;
        boolean bl = this.isSeries;
        boolean bl2 = this.refreshItemAll;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("LocalVideoEvent(resourceId=");
        stringBuilder.append(string2);
        stringBuilder.append(", readProgress=");
        stringBuilder.append(l8);
        stringBuilder.append(", duration=");
        stringBuilder.append(l9);
        stringBuilder.append(", isSeries=");
        stringBuilder.append(bl);
        stringBuilder.append(", refreshItemAll=");
        stringBuilder.append(bl2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

