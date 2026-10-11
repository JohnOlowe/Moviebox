/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baselib.kids;

import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class ConsumeJudgeRequest {
    private final List consumeList;

    public ConsumeJudgeRequest() {
        this(null, 1, null);
    }

    public ConsumeJudgeRequest(List list2) {
        this.consumeList = list2;
    }

    public /* synthetic */ ConsumeJudgeRequest(List list2, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n8 &= 1) != 0) {
            list2 = null;
        }
        this(list2);
    }

    public static /* synthetic */ ConsumeJudgeRequest copy$default(ConsumeJudgeRequest consumeJudgeRequest, List list2, int n8, Object object) {
        if ((n8 &= 1) != 0) {
            list2 = consumeJudgeRequest.consumeList;
        }
        return consumeJudgeRequest.copy(list2);
    }

    public final List component1() {
        return this.consumeList;
    }

    public final ConsumeJudgeRequest copy(List list2) {
        ConsumeJudgeRequest consumeJudgeRequest = new ConsumeJudgeRequest(list2);
        return consumeJudgeRequest;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof ConsumeJudgeRequest;
        if (!bl2) {
            return false;
        }
        object = (ConsumeJudgeRequest)object;
        List list2 = this.consumeList;
        object = ((ConsumeJudgeRequest)object).consumeList;
        boolean bl3 = Intrinsics.c(list2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final List getConsumeList() {
        return this.consumeList;
    }

    public int hashCode() {
        int n8;
        List list2 = this.consumeList;
        if (list2 == null) {
            n8 = 0;
            list2 = null;
        } else {
            n8 = ((Object)list2).hashCode();
        }
        return n8;
    }

    public String toString() {
        List list2 = this.consumeList;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ConsumeJudgeRequest(consumeList=");
        stringBuilder.append(list2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

