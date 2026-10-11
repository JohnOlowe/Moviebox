/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.memberapi;

import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class MemberTaskInviteRewards
implements Serializable {
    private final int lastId;
    private final List list;

    public MemberTaskInviteRewards() {
        this(0, null, 3, null);
    }

    public MemberTaskInviteRewards(int n8, List list2) {
        this.lastId = n8;
        this.list = list2;
    }

    public /* synthetic */ MemberTaskInviteRewards(int n8, List list2, int n9, DefaultConstructorMarker defaultConstructorMarker) {
        int n10 = n9 & 1;
        if (n10 != 0) {
            n8 = -1;
        }
        if ((n9 &= 2) != 0) {
            list2 = null;
        }
        this(n8, list2);
    }

    public static /* synthetic */ MemberTaskInviteRewards copy$default(MemberTaskInviteRewards memberTaskInviteRewards, int n8, List list2, int n9, Object object) {
        int n10 = n9 & 1;
        if (n10 != 0) {
            n8 = memberTaskInviteRewards.lastId;
        }
        if ((n9 &= 2) != 0) {
            list2 = memberTaskInviteRewards.list;
        }
        return memberTaskInviteRewards.copy(n8, list2);
    }

    public final int component1() {
        return this.lastId;
    }

    public final List component2() {
        return this.list;
    }

    public final MemberTaskInviteRewards copy(int n8, List list2) {
        MemberTaskInviteRewards memberTaskInviteRewards = new MemberTaskInviteRewards(n8, list2);
        return memberTaskInviteRewards;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        int n8 = object instanceof MemberTaskInviteRewards;
        if (n8 == 0) {
            return false;
        }
        object = (MemberTaskInviteRewards)object;
        n8 = this.lastId;
        int n9 = ((MemberTaskInviteRewards)object).lastId;
        if (n8 != n9) {
            return false;
        }
        List list2 = this.list;
        object = ((MemberTaskInviteRewards)object).list;
        boolean bl2 = Intrinsics.c(list2, object);
        if (!bl2) {
            return false;
        }
        return bl;
    }

    public final int getLastId() {
        return this.lastId;
    }

    public final List getList() {
        return this.list;
    }

    public int hashCode() {
        int n8;
        int n9 = this.lastId * 31;
        List list2 = this.list;
        if (list2 == null) {
            n8 = 0;
            list2 = null;
        } else {
            n8 = ((Object)list2).hashCode();
        }
        return n9 + n8;
    }

    public String toString() {
        int n8 = this.lastId;
        List list2 = this.list;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("MemberTaskInviteRewards(lastId=");
        stringBuilder.append(n8);
        stringBuilder.append(", list=");
        stringBuilder.append(list2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

