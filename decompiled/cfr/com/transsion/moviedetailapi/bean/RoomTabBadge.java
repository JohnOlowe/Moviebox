/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetailapi.bean;

import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

public final class RoomTabBadge
implements Serializable {
    private final String bgHue;
    private final String text;

    public RoomTabBadge(String string2, String string3) {
        this.text = string2;
        this.bgHue = string3;
    }

    public static /* synthetic */ RoomTabBadge copy$default(RoomTabBadge roomTabBadge, String string2, String string3, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = roomTabBadge.text;
        }
        if ((n8 &= 2) != 0) {
            string3 = roomTabBadge.bgHue;
        }
        return roomTabBadge.copy(string2, string3);
    }

    public final String component1() {
        return this.text;
    }

    public final String component2() {
        return this.bgHue;
    }

    public final RoomTabBadge copy(String string2, String string3) {
        RoomTabBadge roomTabBadge = new RoomTabBadge(string2, string3);
        return roomTabBadge;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof RoomTabBadge;
        if (!bl2) {
            return false;
        }
        object = (RoomTabBadge)object;
        String string2 = this.text;
        String string3 = ((RoomTabBadge)object).text;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        string2 = this.bgHue;
        object = ((RoomTabBadge)object).bgHue;
        boolean bl3 = Intrinsics.c(string2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final String getBgHue() {
        return this.bgHue;
    }

    public final String getText() {
        return this.text;
    }

    public int hashCode() {
        int n8;
        String string2 = this.text;
        int n9 = 0;
        if (string2 == null) {
            n8 = 0;
            string2 = null;
        } else {
            n8 = string2.hashCode();
        }
        n8 *= 31;
        String string3 = this.bgHue;
        if (string3 != null) {
            n9 = string3.hashCode();
        }
        return n8 + n9;
    }

    public String toString() {
        String string2 = this.text;
        String string3 = this.bgHue;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("RoomTabBadge(text=");
        stringBuilder.append(string2);
        stringBuilder.append(", bgHue=");
        stringBuilder.append(string3);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

