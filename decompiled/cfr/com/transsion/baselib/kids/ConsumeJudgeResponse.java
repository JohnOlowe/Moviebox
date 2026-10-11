/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baselib.kids;

import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class ConsumeJudgeResponse {
    private final List list;

    public ConsumeJudgeResponse() {
        this(null, 1, null);
    }

    public ConsumeJudgeResponse(List list2) {
        this.list = list2;
    }

    public /* synthetic */ ConsumeJudgeResponse(List list2, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n8 &= 1) != 0) {
            list2 = null;
        }
        this(list2);
    }

    public static /* synthetic */ ConsumeJudgeResponse copy$default(ConsumeJudgeResponse consumeJudgeResponse, List list2, int n8, Object object) {
        if ((n8 &= 1) != 0) {
            list2 = consumeJudgeResponse.list;
        }
        return consumeJudgeResponse.copy(list2);
    }

    public final List component1() {
        return this.list;
    }

    public final ConsumeJudgeResponse copy(List list2) {
        ConsumeJudgeResponse consumeJudgeResponse = new ConsumeJudgeResponse(list2);
        return consumeJudgeResponse;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof ConsumeJudgeResponse;
        if (!bl2) {
            return false;
        }
        object = (ConsumeJudgeResponse)object;
        List list2 = this.list;
        object = ((ConsumeJudgeResponse)object).list;
        boolean bl3 = Intrinsics.c(list2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final List getList() {
        return this.list;
    }

    public int hashCode() {
        int n8;
        List list2 = this.list;
        if (list2 == null) {
            n8 = 0;
            list2 = null;
        } else {
            n8 = ((Object)list2).hashCode();
        }
        return n8;
    }

    public String toString() {
        List list2 = this.list;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ConsumeJudgeResponse(list=");
        stringBuilder.append(list2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

