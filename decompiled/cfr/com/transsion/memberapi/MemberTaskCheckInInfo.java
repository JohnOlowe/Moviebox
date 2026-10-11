/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.memberapi;

import com.transsion.memberapi.MemberTaskItem;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class MemberTaskCheckInInfo
implements Serializable {
    private final List checkInList;
    private final MemberTaskItem taskInfo;

    public MemberTaskCheckInInfo(List list2, MemberTaskItem memberTaskItem) {
        Intrinsics.h(list2, "checkInList");
        this.checkInList = list2;
        this.taskInfo = memberTaskItem;
    }

    public /* synthetic */ MemberTaskCheckInInfo(List list2, MemberTaskItem memberTaskItem, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n8 &= 2) != 0) {
            memberTaskItem = null;
        }
        this(list2, memberTaskItem);
    }

    public static /* synthetic */ MemberTaskCheckInInfo copy$default(MemberTaskCheckInInfo memberTaskCheckInInfo, List list2, MemberTaskItem memberTaskItem, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            list2 = memberTaskCheckInInfo.checkInList;
        }
        if ((n8 &= 2) != 0) {
            memberTaskItem = memberTaskCheckInInfo.taskInfo;
        }
        return memberTaskCheckInInfo.copy(list2, memberTaskItem);
    }

    public final List component1() {
        return this.checkInList;
    }

    public final MemberTaskItem component2() {
        return this.taskInfo;
    }

    public final MemberTaskCheckInInfo copy(List list2, MemberTaskItem memberTaskItem) {
        Intrinsics.h(list2, "checkInList");
        MemberTaskCheckInInfo memberTaskCheckInInfo = new MemberTaskCheckInInfo(list2, memberTaskItem);
        return memberTaskCheckInInfo;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof MemberTaskCheckInInfo;
        if (!bl2) {
            return false;
        }
        object = (MemberTaskCheckInInfo)object;
        Object object2 = this.checkInList;
        List list2 = ((MemberTaskCheckInInfo)object).checkInList;
        bl2 = Intrinsics.c(object2, list2);
        if (!bl2) {
            return false;
        }
        object2 = this.taskInfo;
        object = ((MemberTaskCheckInInfo)object).taskInfo;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final List getCheckInList() {
        return this.checkInList;
    }

    public final MemberTaskItem getTaskInfo() {
        return this.taskInfo;
    }

    public int hashCode() {
        int n8;
        List list2 = this.checkInList;
        int n9 = ((Object)list2).hashCode() * 31;
        MemberTaskItem memberTaskItem = this.taskInfo;
        if (memberTaskItem == null) {
            n8 = 0;
            memberTaskItem = null;
        } else {
            n8 = memberTaskItem.hashCode();
        }
        return n9 + n8;
    }

    public String toString() {
        List list2 = this.checkInList;
        MemberTaskItem memberTaskItem = this.taskInfo;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("MemberTaskCheckInInfo(checkInList=");
        stringBuilder.append(list2);
        stringBuilder.append(", taskInfo=");
        stringBuilder.append(memberTaskItem);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

