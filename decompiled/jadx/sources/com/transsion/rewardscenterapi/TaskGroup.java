package com.transsion.rewardscenterapi;

import androidx.annotation.Keep;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B%\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/transsion/rewardscenterapi/TaskGroup;", "Ljava/io/Serializable;", "groupType", "", "tasks", "", "Lcom/transsion/rewardscenterapi/MemberTaskItem;", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getGroupType", "()Ljava/lang/String;", "getTasks", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RewardsCenterApi_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class TaskGroup implements Serializable {
    private final String groupType;
    private final List<MemberTaskItem> tasks;

    public TaskGroup() {
        this((String) null, (List) null, 3, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ TaskGroup copy$default(TaskGroup taskGroup, String str, List<MemberTaskItem> list, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = taskGroup.groupType;
        }
        if ((i11 & 2) != 0) {
            list = taskGroup.tasks;
        }
        return taskGroup.copy(str, list);
    }

    public final String component1() {
        return this.groupType;
    }

    public final List<MemberTaskItem> component2() {
        return this.tasks;
    }

    public final TaskGroup copy(String str, List<MemberTaskItem> list) {
        return new TaskGroup(str, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TaskGroup)) {
            return false;
        }
        TaskGroup taskGroup = (TaskGroup) obj;
        if (Intrinsics.c(this.groupType, taskGroup.groupType) && Intrinsics.c(this.tasks, taskGroup.tasks)) {
            return true;
        }
        return false;
    }

    public final String getGroupType() {
        return this.groupType;
    }

    public final List<MemberTaskItem> getTasks() {
        return this.tasks;
    }

    public int hashCode() {
        int i11;
        String str = this.groupType;
        int i12 = 0;
        if (str == null) {
            i11 = 0;
        } else {
            i11 = str.hashCode();
        }
        int i13 = i11 * 31;
        List<MemberTaskItem> list = this.tasks;
        if (list != null) {
            i12 = list.hashCode();
        }
        return i13 + i12;
    }

    public String toString() {
        String str = this.groupType;
        List<MemberTaskItem> list = this.tasks;
        return "TaskGroup(groupType=" + str + ", tasks=" + list + ")";
    }

    public TaskGroup(String str, List<MemberTaskItem> list) {
        this.groupType = str;
        this.tasks = list;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ TaskGroup(String str, List list, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : str, (i11 & 2) != 0 ? null : list);
    }
}
