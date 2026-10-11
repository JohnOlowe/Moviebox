/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.memberapi;

import com.transsion.memberapi.MemberTaskItem;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public final class GlobalTaskInfo
implements Serializable {
    private final List globalTaskConf;
    private final MemberTaskItem taskInfo;

    public GlobalTaskInfo(List list2, MemberTaskItem memberTaskItem) {
        this.globalTaskConf = list2;
        this.taskInfo = memberTaskItem;
    }

    public static /* synthetic */ GlobalTaskInfo copy$default(GlobalTaskInfo globalTaskInfo, List list2, MemberTaskItem memberTaskItem, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            list2 = globalTaskInfo.globalTaskConf;
        }
        if ((n8 &= 2) != 0) {
            memberTaskItem = globalTaskInfo.taskInfo;
        }
        return globalTaskInfo.copy(list2, memberTaskItem);
    }

    public final List component1() {
        return this.globalTaskConf;
    }

    public final MemberTaskItem component2() {
        return this.taskInfo;
    }

    public final GlobalTaskInfo copy(List list2, MemberTaskItem memberTaskItem) {
        GlobalTaskInfo globalTaskInfo = new GlobalTaskInfo(list2, memberTaskItem);
        return globalTaskInfo;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof GlobalTaskInfo;
        if (!bl2) {
            return false;
        }
        object = (GlobalTaskInfo)object;
        Object object2 = this.globalTaskConf;
        List list2 = ((GlobalTaskInfo)object).globalTaskConf;
        bl2 = Intrinsics.c(object2, list2);
        if (!bl2) {
            return false;
        }
        object2 = this.taskInfo;
        object = ((GlobalTaskInfo)object).taskInfo;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final List getGlobalTaskConf() {
        return this.globalTaskConf;
    }

    public final MemberTaskItem getTaskInfo() {
        return this.taskInfo;
    }

    public int hashCode() {
        int n8;
        List list2 = this.globalTaskConf;
        int n9 = 0;
        if (list2 == null) {
            n8 = 0;
            list2 = null;
        } else {
            n8 = ((Object)list2).hashCode();
        }
        n8 *= 31;
        MemberTaskItem memberTaskItem = this.taskInfo;
        if (memberTaskItem != null) {
            n9 = memberTaskItem.hashCode();
        }
        return n8 + n9;
    }

    public String toString() {
        List list2 = this.globalTaskConf;
        MemberTaskItem memberTaskItem = this.taskInfo;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("GlobalTaskInfo(globalTaskConf=");
        stringBuilder.append(list2);
        stringBuilder.append(", taskInfo=");
        stringBuilder.append(memberTaskItem);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

