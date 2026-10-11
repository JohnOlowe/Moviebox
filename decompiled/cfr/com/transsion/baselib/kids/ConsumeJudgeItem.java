/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baselib.kids;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class ConsumeJudgeItem {
    private final String consumeType;
    private final Boolean isConsume;

    public ConsumeJudgeItem() {
        this(null, null, 3, null);
    }

    public ConsumeJudgeItem(String string2, Boolean bl) {
        this.consumeType = string2;
        this.isConsume = bl;
    }

    public /* synthetic */ ConsumeJudgeItem(String string2, Boolean bl, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = null;
        }
        if ((n8 &= 2) != 0) {
            bl = null;
        }
        this(string2, bl);
    }

    public static /* synthetic */ ConsumeJudgeItem copy$default(ConsumeJudgeItem consumeJudgeItem, String string2, Boolean bl, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = consumeJudgeItem.consumeType;
        }
        if ((n8 &= 2) != 0) {
            bl = consumeJudgeItem.isConsume;
        }
        return consumeJudgeItem.copy(string2, bl);
    }

    public final String component1() {
        return this.consumeType;
    }

    public final Boolean component2() {
        return this.isConsume;
    }

    public final ConsumeJudgeItem copy(String string2, Boolean bl) {
        ConsumeJudgeItem consumeJudgeItem = new ConsumeJudgeItem(string2, bl);
        return consumeJudgeItem;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof ConsumeJudgeItem;
        if (!bl2) {
            return false;
        }
        object = (ConsumeJudgeItem)object;
        Object object2 = this.consumeType;
        String string2 = ((ConsumeJudgeItem)object).consumeType;
        bl2 = Intrinsics.c(object2, string2);
        if (!bl2) {
            return false;
        }
        object2 = this.isConsume;
        object = ((ConsumeJudgeItem)object).isConsume;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final String getConsumeType() {
        return this.consumeType;
    }

    public int hashCode() {
        int n8;
        String string2 = this.consumeType;
        int n9 = 0;
        if (string2 == null) {
            n8 = 0;
            string2 = null;
        } else {
            n8 = string2.hashCode();
        }
        n8 *= 31;
        Boolean bl = this.isConsume;
        if (bl != null) {
            n9 = ((Object)bl).hashCode();
        }
        return n8 + n9;
    }

    public final Boolean isConsume() {
        return this.isConsume;
    }

    public String toString() {
        String string2 = this.consumeType;
        Boolean bl = this.isConsume;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ConsumeJudgeItem(consumeType=");
        stringBuilder.append(string2);
        stringBuilder.append(", isConsume=");
        stringBuilder.append(bl);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

