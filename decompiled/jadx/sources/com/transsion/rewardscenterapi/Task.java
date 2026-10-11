package com.transsion.rewardscenterapi;

import androidx.annotation.Keep;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u001b\u0010\n\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/transsion/rewardscenterapi/Task;", "Ljava/io/Serializable;", "taskGroups", "", "Lcom/transsion/rewardscenterapi/TaskGroup;", "<init>", "(Ljava/util/List;)V", "getTaskGroups", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RewardsCenterApi_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class Task implements Serializable {
    private final List<TaskGroup> taskGroups;

    public Task() {
        this((List) null, 1, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ Task copy$default(Task task, List<TaskGroup> list, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            list = task.taskGroups;
        }
        return task.copy(list);
    }

    public final List<TaskGroup> component1() {
        return this.taskGroups;
    }

    public final Task copy(List<TaskGroup> list) {
        return new Task(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof Task) && Intrinsics.c(this.taskGroups, ((Task) obj).taskGroups)) {
            return true;
        }
        return false;
    }

    public final List<TaskGroup> getTaskGroups() {
        return this.taskGroups;
    }

    public int hashCode() {
        List<TaskGroup> list = this.taskGroups;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public String toString() {
        List<TaskGroup> list = this.taskGroups;
        return "Task(taskGroups=" + list + ")";
    }

    public Task(List<TaskGroup> list) {
        this.taskGroups = list;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ Task(List list, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : list);
    }
}
