/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.memberapi;

import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public final class MemberTaskGroup
implements Serializable {
    private final Object groupInfo;
    private final String groupName;
    private final String groupUrl;
    private final List taskItems;

    public MemberTaskGroup(String string2, String string3, Object object, List list2) {
        Intrinsics.h(string2, "groupName");
        Intrinsics.h(string3, "groupUrl");
        Intrinsics.h(object, "groupInfo");
        Intrinsics.h(list2, "taskItems");
        this.groupName = string2;
        this.groupUrl = string3;
        this.groupInfo = object;
        this.taskItems = list2;
    }

    public static /* synthetic */ MemberTaskGroup copy$default(MemberTaskGroup memberTaskGroup, String string2, String string3, Object object, List list2, int n8, Object object2) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = memberTaskGroup.groupName;
        }
        if ((n9 = n8 & 2) != 0) {
            string3 = memberTaskGroup.groupUrl;
        }
        if ((n9 = n8 & 4) != 0) {
            object = memberTaskGroup.groupInfo;
        }
        if ((n8 &= 8) != 0) {
            list2 = memberTaskGroup.taskItems;
        }
        return memberTaskGroup.copy(string2, string3, object, list2);
    }

    public final String component1() {
        return this.groupName;
    }

    public final String component2() {
        return this.groupUrl;
    }

    public final Object component3() {
        return this.groupInfo;
    }

    public final List component4() {
        return this.taskItems;
    }

    public final MemberTaskGroup copy(String string2, String string3, Object object, List list2) {
        Intrinsics.h(string2, "groupName");
        Intrinsics.h(string3, "groupUrl");
        Intrinsics.h(object, "groupInfo");
        Intrinsics.h(list2, "taskItems");
        MemberTaskGroup memberTaskGroup = new MemberTaskGroup(string2, string3, object, list2);
        return memberTaskGroup;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof MemberTaskGroup;
        if (!bl2) {
            return false;
        }
        object = (MemberTaskGroup)object;
        Object object2 = this.groupName;
        Object object3 = ((MemberTaskGroup)object).groupName;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.groupUrl;
        object3 = ((MemberTaskGroup)object).groupUrl;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.groupInfo;
        object3 = ((MemberTaskGroup)object).groupInfo;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.taskItems;
        object = ((MemberTaskGroup)object).taskItems;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final Object getGroupInfo() {
        return this.groupInfo;
    }

    public final String getGroupName() {
        return this.groupName;
    }

    public final String getGroupUrl() {
        return this.groupUrl;
    }

    public final List getTaskItems() {
        return this.taskItems;
    }

    public int hashCode() {
        int n8 = this.groupName.hashCode() * 31;
        int n9 = this.groupUrl.hashCode();
        n8 = (n8 + n9) * 31;
        n9 = this.groupInfo.hashCode();
        n8 = (n8 + n9) * 31;
        n9 = ((Object)this.taskItems).hashCode();
        return n8 + n9;
    }

    public String toString() {
        String string2 = this.groupName;
        String string3 = this.groupUrl;
        Object object = this.groupInfo;
        List list2 = this.taskItems;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("MemberTaskGroup(groupName=");
        stringBuilder.append(string2);
        stringBuilder.append(", groupUrl=");
        stringBuilder.append(string3);
        stringBuilder.append(", groupInfo=");
        stringBuilder.append(object);
        stringBuilder.append(", taskItems=");
        stringBuilder.append(list2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

