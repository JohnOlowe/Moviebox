/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenter.task.dada;

import com.transsion.rewardscenter.task.dada.DadaTaskState;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class r {
    private DadaTaskState a;

    public r() {
        this(null, 1, null);
    }

    public r(DadaTaskState dadaTaskState) {
        Intrinsics.h((Object)dadaTaskState, "taskState");
        this.a = dadaTaskState;
    }

    public /* synthetic */ r(DadaTaskState dadaTaskState, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n8 &= 1) != 0) {
            dadaTaskState = DadaTaskState.NORMAL;
        }
        this(dadaTaskState);
    }

    public final DadaTaskState a() {
        return this.a;
    }

    public final void b(DadaTaskState dadaTaskState) {
        Intrinsics.h((Object)dadaTaskState, "<set-?>");
        this.a = dadaTaskState;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof r;
        if (!bl2) {
            return false;
        }
        object = (r)object;
        DadaTaskState dadaTaskState = this.a;
        object = ((r)object).a;
        if (dadaTaskState != object) {
            return false;
        }
        return bl;
    }

    public int hashCode() {
        return ((Object)((Object)this.a)).hashCode();
    }

    public String toString() {
        DadaTaskState dadaTaskState = this.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("DadaTaskItem(taskState=");
        stringBuilder.append((Object)dadaTaskState);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

