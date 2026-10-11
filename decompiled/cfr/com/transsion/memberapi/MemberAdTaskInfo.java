/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.memberapi;

import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public final class MemberAdTaskInfo
implements Serializable {
    private final List list;

    public MemberAdTaskInfo(List list2) {
        Intrinsics.h(list2, "list");
        this.list = list2;
    }

    public static /* synthetic */ MemberAdTaskInfo copy$default(MemberAdTaskInfo memberAdTaskInfo, List list2, int n8, Object object) {
        if ((n8 &= 1) != 0) {
            list2 = memberAdTaskInfo.list;
        }
        return memberAdTaskInfo.copy(list2);
    }

    public final List component1() {
        return this.list;
    }

    public final MemberAdTaskInfo copy(List list2) {
        Intrinsics.h(list2, "list");
        MemberAdTaskInfo memberAdTaskInfo = new MemberAdTaskInfo(list2);
        return memberAdTaskInfo;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof MemberAdTaskInfo;
        if (!bl2) {
            return false;
        }
        object = (MemberAdTaskInfo)object;
        List list2 = this.list;
        object = ((MemberAdTaskInfo)object).list;
        boolean bl3 = Intrinsics.c(list2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final List getList() {
        return this.list;
    }

    public int hashCode() {
        return ((Object)this.list).hashCode();
    }

    public String toString() {
        List list2 = this.list;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("MemberAdTaskInfo(list=");
        stringBuilder.append(list2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

