/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenterapi;

import com.transsion.rewardscenterapi.DrawChance;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class UserPrize
implements Serializable {
    private final DrawChance drawChance;
    private final List prizeItems;

    public UserPrize() {
        this(null, null, 3, null);
    }

    public UserPrize(DrawChance drawChance, List list2) {
        this.drawChance = drawChance;
        this.prizeItems = list2;
    }

    public /* synthetic */ UserPrize(DrawChance drawChance, List list2, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            drawChance = null;
        }
        if ((n8 &= 2) != 0) {
            list2 = null;
        }
        this(drawChance, list2);
    }

    public static /* synthetic */ UserPrize copy$default(UserPrize userPrize, DrawChance drawChance, List list2, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            drawChance = userPrize.drawChance;
        }
        if ((n8 &= 2) != 0) {
            list2 = userPrize.prizeItems;
        }
        return userPrize.copy(drawChance, list2);
    }

    public final DrawChance component1() {
        return this.drawChance;
    }

    public final List component2() {
        return this.prizeItems;
    }

    public final UserPrize copy(DrawChance drawChance, List list2) {
        UserPrize userPrize = new UserPrize(drawChance, list2);
        return userPrize;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof UserPrize;
        if (!bl2) {
            return false;
        }
        object = (UserPrize)object;
        Object object2 = this.drawChance;
        DrawChance drawChance = ((UserPrize)object).drawChance;
        bl2 = Intrinsics.c(object2, drawChance);
        if (!bl2) {
            return false;
        }
        object2 = this.prizeItems;
        object = ((UserPrize)object).prizeItems;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final DrawChance getDrawChance() {
        return this.drawChance;
    }

    public final List getPrizeItems() {
        return this.prizeItems;
    }

    public int hashCode() {
        int n8;
        DrawChance drawChance = this.drawChance;
        int n9 = 0;
        if (drawChance == null) {
            n8 = 0;
            drawChance = null;
        } else {
            n8 = drawChance.hashCode();
        }
        n8 *= 31;
        List list2 = this.prizeItems;
        if (list2 != null) {
            n9 = ((Object)list2).hashCode();
        }
        return n8 + n9;
    }

    public String toString() {
        DrawChance drawChance = this.drawChance;
        List list2 = this.prizeItems;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("UserPrize(drawChance=");
        stringBuilder.append(drawChance);
        stringBuilder.append(", prizeItems=");
        stringBuilder.append(list2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

