/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.flow.event.sync.event;

import androidx.compose.foundation.e;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

public final class LikeEvent
implements Serializable {
    private final boolean like;
    private final String subjectId;

    public LikeEvent(boolean bl, String string2) {
        Intrinsics.h(string2, "subjectId");
        this.like = bl;
        this.subjectId = string2;
    }

    public static /* synthetic */ LikeEvent copy$default(LikeEvent likeEvent, boolean bl, String string2, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            bl = likeEvent.like;
        }
        if ((n8 &= 2) != 0) {
            string2 = likeEvent.subjectId;
        }
        return likeEvent.copy(bl, string2);
    }

    public final boolean component1() {
        return this.like;
    }

    public final String component2() {
        return this.subjectId;
    }

    public final LikeEvent copy(boolean bl, String string2) {
        Intrinsics.h(string2, "subjectId");
        LikeEvent likeEvent = new LikeEvent(bl, string2);
        return likeEvent;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof LikeEvent;
        if (!bl2) {
            return false;
        }
        object = (LikeEvent)object;
        bl2 = this.like;
        boolean bl3 = ((LikeEvent)object).like;
        if (bl2 != bl3) {
            return false;
        }
        String string2 = this.subjectId;
        object = ((LikeEvent)object).subjectId;
        boolean bl4 = Intrinsics.c(string2, object);
        if (!bl4) {
            return false;
        }
        return bl;
    }

    public final boolean getLike() {
        return this.like;
    }

    public final String getSubjectId() {
        return this.subjectId;
    }

    public int hashCode() {
        int n8 = e.a(this.like) * 31;
        int n9 = this.subjectId.hashCode();
        return n8 + n9;
    }

    public String toString() {
        boolean bl = this.like;
        String string2 = this.subjectId;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("LikeEvent(like=");
        stringBuilder.append(bl);
        stringBuilder.append(", subjectId=");
        stringBuilder.append(string2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

