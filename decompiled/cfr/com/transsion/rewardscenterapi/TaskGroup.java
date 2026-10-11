/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenterapi;

import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class TaskGroup
implements Serializable {
    private final String groupType;
    private final List tasks;

    public TaskGroup() {
        this(null, null, 3, null);
    }

    public TaskGroup(String string2, List list2) {
        this.groupType = string2;
        this.tasks = list2;
    }

    public /* synthetic */ TaskGroup(String string2, List list2, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = null;
        }
        if ((n8 &= 2) != 0) {
            list2 = null;
        }
        this(string2, list2);
    }

    public static /* synthetic */ TaskGroup copy$default(TaskGroup taskGroup, String string2, List list2, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = taskGroup.groupType;
        }
        if ((n8 &= 2) != 0) {
            list2 = taskGroup.tasks;
        }
        return taskGroup.copy(string2, list2);
    }

    public final String component1() {
        return this.groupType;
    }

    public final List component2() {
        return this.tasks;
    }

    public final TaskGroup copy(String string2, List list2) {
        TaskGroup taskGroup = new TaskGroup(string2, list2);
        return taskGroup;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof TaskGroup;
        if (!bl2) {
            return false;
        }
        object = (TaskGroup)object;
        Object object2 = this.groupType;
        String string2 = ((TaskGroup)object).groupType;
        bl2 = Intrinsics.c(object2, string2);
        if (!bl2) {
            return false;
        }
        object2 = this.tasks;
        object = ((TaskGroup)object).tasks;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final String getGroupType() {
        return this.groupType;
    }

    public final List getTasks() {
        return this.tasks;
    }

    public int hashCode() {
        int n8;
        String string2 = this.groupType;
        int n9 = 0;
        if (string2 == null) {
            n8 = 0;
            string2 = null;
        } else {
            n8 = string2.hashCode();
        }
        n8 *= 31;
        List list2 = this.tasks;
        if (list2 != null) {
            n9 = ((Object)list2).hashCode();
        }
        return n8 + n9;
    }

    public String toString() {
        String string2 = this.groupType;
        List list2 = this.tasks;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("TaskGroup(groupType=");
        stringBuilder.append(string2);
        stringBuilder.append(", tasks=");
        stringBuilder.append(list2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

