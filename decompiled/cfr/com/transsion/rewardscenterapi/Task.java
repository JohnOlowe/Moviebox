/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenterapi;

import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class Task
implements Serializable {
    private final List taskGroups;

    public Task() {
        this(null, 1, null);
    }

    public Task(List list2) {
        this.taskGroups = list2;
    }

    public /* synthetic */ Task(List list2, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n8 &= 1) != 0) {
            list2 = null;
        }
        this(list2);
    }

    public static /* synthetic */ Task copy$default(Task task2, List list2, int n8, Object object) {
        if ((n8 &= 1) != 0) {
            list2 = task2.taskGroups;
        }
        return task2.copy(list2);
    }

    public final List component1() {
        return this.taskGroups;
    }

    public final Task copy(List list2) {
        Task task2 = new Task(list2);
        return task2;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof Task;
        if (!bl2) {
            return false;
        }
        object = (Task)object;
        List list2 = this.taskGroups;
        object = ((Task)object).taskGroups;
        boolean bl3 = Intrinsics.c(list2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final List getTaskGroups() {
        return this.taskGroups;
    }

    public int hashCode() {
        int n8;
        List list2 = this.taskGroups;
        if (list2 == null) {
            n8 = 0;
            list2 = null;
        } else {
            n8 = ((Object)list2).hashCode();
        }
        return n8;
    }

    public String toString() {
        List list2 = this.taskGroups;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Task(taskGroups=");
        stringBuilder.append(list2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

