/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenter.task.ad;

import com.transsion.rewardscenter.task.ad.AdTaskState;
import com.transsion.rewardscenter.task.ad.v;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class v$b
extends v {
    private final AdTaskState a;

    public v$b() {
        this(null, 1, null);
    }

    public v$b(AdTaskState adTaskState) {
        Intrinsics.h((Object)adTaskState, "adTaskState");
        super(null);
        this.a = adTaskState;
    }

    public /* synthetic */ v$b(AdTaskState adTaskState, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n8 &= 1) != 0) {
            adTaskState = AdTaskState.NORMAL;
        }
        this(adTaskState);
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof v$b;
        if (!bl2) {
            return false;
        }
        object = (v$b)object;
        AdTaskState adTaskState = this.a;
        object = ((v$b)object).a;
        if (adTaskState != object) {
            return false;
        }
        return bl;
    }

    public int hashCode() {
        return ((Object)((Object)this.a)).hashCode();
    }

    public String toString() {
        AdTaskState adTaskState = this.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("RewardItem(adTaskState=");
        stringBuilder.append((Object)adTaskState);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

