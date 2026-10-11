/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenterapi;

import com.transsion.rewardscenterapi.Lottery;
import com.transsion.rewardscenterapi.Redeem;
import com.transsion.rewardscenterapi.Rule;
import com.transsion.rewardscenterapi.Task;
import com.transsion.rewardscenterapi.User;
import java.io.Serializable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class RewardsCenterData
implements Serializable {
    private final Lottery lottery;
    private final Redeem redeem;
    private final Rule rule;
    private final Task task;
    private final User user;

    public RewardsCenterData() {
        this(null, null, null, null, null, 31, null);
    }

    public RewardsCenterData(Lottery lottery, User user, Redeem redeem2, Task task2, Rule rule) {
        this.lottery = lottery;
        this.user = user;
        this.redeem = redeem2;
        this.task = task2;
        this.rule = rule;
    }

    public /* synthetic */ RewardsCenterData(Lottery serializable, User object, Redeem serializable2, Task serializable3, Rule serializable4, int n8, DefaultConstructorMarker object2) {
        Rule rule;
        int n9 = n8 & 1;
        if (n9 != 0) {
            n9 = 0;
            object2 = null;
        } else {
            object2 = serializable;
        }
        int n10 = n8 & 2;
        Object object3 = n10 != 0 ? null : object;
        n10 = n8 & 4;
        Redeem redeem2 = n10 != 0 ? null : serializable2;
        n10 = n8 & 8;
        Task task2 = n10 != 0 ? null : serializable3;
        n10 = n8 & 0x10;
        if (n10 != 0) {
            n8 = 0;
            rule = null;
        } else {
            rule = serializable4;
        }
        serializable = this;
        object = object2;
        serializable2 = object3;
        serializable3 = redeem2;
        serializable4 = task2;
        this((Lottery)object2, (User)object3, redeem2, task2, rule);
    }

    public static /* synthetic */ RewardsCenterData copy$default(RewardsCenterData rewardsCenterData, Lottery lottery, User serializable, Redeem serializable2, Task object, Rule serializable3, int n8, Object object2) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            lottery = rewardsCenterData.lottery;
        }
        if ((n9 = n8 & 2) != 0) {
            serializable = rewardsCenterData.user;
        }
        object2 = serializable;
        int n10 = n8 & 4;
        if (n10 != 0) {
            serializable2 = rewardsCenterData.redeem;
        }
        Redeem redeem2 = serializable2;
        n10 = n8 & 8;
        if (n10 != 0) {
            object = rewardsCenterData.task;
        }
        Task task2 = object;
        n10 = n8 & 0x10;
        if (n10 != 0) {
            serializable3 = rewardsCenterData.rule;
        }
        Rule rule = serializable3;
        serializable = rewardsCenterData;
        serializable2 = lottery;
        object = object2;
        serializable3 = redeem2;
        object2 = rule;
        return rewardsCenterData.copy(lottery, (User)object, redeem2, task2, rule);
    }

    public final Lottery component1() {
        return this.lottery;
    }

    public final User component2() {
        return this.user;
    }

    public final Redeem component3() {
        return this.redeem;
    }

    public final Task component4() {
        return this.task;
    }

    public final Rule component5() {
        return this.rule;
    }

    public final RewardsCenterData copy(Lottery lottery, User user, Redeem redeem2, Task task2, Rule rule) {
        RewardsCenterData rewardsCenterData = new RewardsCenterData(lottery, user, redeem2, task2, rule);
        return rewardsCenterData;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof RewardsCenterData;
        if (!bl2) {
            return false;
        }
        object = (RewardsCenterData)object;
        Serializable serializable = this.lottery;
        Serializable serializable2 = ((RewardsCenterData)object).lottery;
        bl2 = Intrinsics.c(serializable, serializable2);
        if (!bl2) {
            return false;
        }
        serializable = this.user;
        serializable2 = ((RewardsCenterData)object).user;
        bl2 = Intrinsics.c(serializable, serializable2);
        if (!bl2) {
            return false;
        }
        serializable = this.redeem;
        serializable2 = ((RewardsCenterData)object).redeem;
        bl2 = Intrinsics.c(serializable, serializable2);
        if (!bl2) {
            return false;
        }
        serializable = this.task;
        serializable2 = ((RewardsCenterData)object).task;
        bl2 = Intrinsics.c(serializable, serializable2);
        if (!bl2) {
            return false;
        }
        serializable = this.rule;
        object = ((RewardsCenterData)object).rule;
        boolean bl3 = Intrinsics.c(serializable, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final Lottery getLottery() {
        return this.lottery;
    }

    public final Redeem getRedeem() {
        return this.redeem;
    }

    public final Rule getRule() {
        return this.rule;
    }

    public final Task getTask() {
        return this.task;
    }

    public final User getUser() {
        return this.user;
    }

    public int hashCode() {
        int n8;
        int n9;
        Lottery lottery = this.lottery;
        int n10 = 0;
        if (lottery == null) {
            n9 = 0;
            lottery = null;
        } else {
            n9 = lottery.hashCode();
        }
        n9 *= 31;
        Serializable serializable = this.user;
        if (serializable == null) {
            n8 = 0;
            serializable = null;
        } else {
            n8 = ((User)serializable).hashCode();
        }
        n9 = (n9 + n8) * 31;
        serializable = this.redeem;
        if (serializable == null) {
            n8 = 0;
            serializable = null;
        } else {
            n8 = ((Redeem)serializable).hashCode();
        }
        n9 = (n9 + n8) * 31;
        serializable = this.task;
        if (serializable == null) {
            n8 = 0;
            serializable = null;
        } else {
            n8 = ((Task)serializable).hashCode();
        }
        n9 = (n9 + n8) * 31;
        serializable = this.rule;
        if (serializable != null) {
            n10 = ((Rule)serializable).hashCode();
        }
        return n9 + n10;
    }

    public String toString() {
        Lottery lottery = this.lottery;
        User user = this.user;
        Redeem redeem2 = this.redeem;
        Task task2 = this.task;
        Rule rule = this.rule;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("RewardsCenterData(lottery=");
        stringBuilder.append(lottery);
        stringBuilder.append(", user=");
        stringBuilder.append(user);
        stringBuilder.append(", redeem=");
        stringBuilder.append(redeem2);
        stringBuilder.append(", task=");
        stringBuilder.append(task2);
        stringBuilder.append(", rule=");
        stringBuilder.append(rule);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

