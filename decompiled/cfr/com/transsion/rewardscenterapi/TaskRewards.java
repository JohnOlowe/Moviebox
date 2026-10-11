/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenterapi;

import com.transsion.rewardscenterapi.MemberTaskItem;
import java.io.Serializable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class TaskRewards {
    private final Integer currentPoint;
    private final MemberTaskItem taskInfo;
    private final String tips;

    public TaskRewards() {
        this(null, null, null, 7, null);
    }

    public TaskRewards(MemberTaskItem memberTaskItem, Integer n8, String string2) {
        this.taskInfo = memberTaskItem;
        this.currentPoint = n8;
        this.tips = string2;
    }

    public /* synthetic */ TaskRewards(MemberTaskItem memberTaskItem, Integer n8, String string2, int n9, DefaultConstructorMarker defaultConstructorMarker) {
        int n10 = n9 & 1;
        if (n10 != 0) {
            memberTaskItem = null;
        }
        if ((n10 = n9 & 2) != 0) {
            n8 = null;
        }
        if ((n9 &= 4) != 0) {
            string2 = null;
        }
        this(memberTaskItem, n8, string2);
    }

    public static /* synthetic */ TaskRewards copy$default(TaskRewards taskRewards, MemberTaskItem memberTaskItem, Integer n8, String string2, int n9, Object object) {
        int n10 = n9 & 1;
        if (n10 != 0) {
            memberTaskItem = taskRewards.taskInfo;
        }
        if ((n10 = n9 & 2) != 0) {
            n8 = taskRewards.currentPoint;
        }
        if ((n9 &= 4) != 0) {
            string2 = taskRewards.tips;
        }
        return taskRewards.copy(memberTaskItem, n8, string2);
    }

    public final MemberTaskItem component1() {
        return this.taskInfo;
    }

    public final Integer component2() {
        return this.currentPoint;
    }

    public final String component3() {
        return this.tips;
    }

    public final TaskRewards copy(MemberTaskItem memberTaskItem, Integer n8, String string2) {
        TaskRewards taskRewards = new TaskRewards(memberTaskItem, n8, string2);
        return taskRewards;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof TaskRewards;
        if (!bl2) {
            return false;
        }
        object = (TaskRewards)object;
        Object object2 = this.taskInfo;
        Serializable serializable = ((TaskRewards)object).taskInfo;
        bl2 = Intrinsics.c(object2, serializable);
        if (!bl2) {
            return false;
        }
        object2 = this.currentPoint;
        serializable = ((TaskRewards)object).currentPoint;
        bl2 = Intrinsics.c(object2, serializable);
        if (!bl2) {
            return false;
        }
        object2 = this.tips;
        object = ((TaskRewards)object).tips;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final Integer getCurrentPoint() {
        return this.currentPoint;
    }

    public final MemberTaskItem getTaskInfo() {
        return this.taskInfo;
    }

    public final String getTips() {
        return this.tips;
    }

    public int hashCode() {
        int n8;
        int n9;
        MemberTaskItem memberTaskItem = this.taskInfo;
        int n10 = 0;
        if (memberTaskItem == null) {
            n9 = 0;
            memberTaskItem = null;
        } else {
            n9 = memberTaskItem.hashCode();
        }
        n9 *= 31;
        Object object = this.currentPoint;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.tips;
        if (object != null) {
            n10 = ((String)object).hashCode();
        }
        return n9 + n10;
    }

    public String toString() {
        MemberTaskItem memberTaskItem = this.taskInfo;
        Integer n8 = this.currentPoint;
        String string2 = this.tips;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("TaskRewards(taskInfo=");
        stringBuilder.append(memberTaskItem);
        stringBuilder.append(", currentPoint=");
        stringBuilder.append(n8);
        stringBuilder.append(", tips=");
        stringBuilder.append(string2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

