/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.memberapi;

import com.transsion.memberapi.MemberTaskGroup;
import com.transsion.memberapi.MemberTaskItem;
import java.io.Serializable;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public final class MemberTaskInfo
implements Serializable {
    private final List list;

    public MemberTaskInfo(List list2) {
        Intrinsics.h(list2, "list");
        this.list = list2;
    }

    public static /* synthetic */ MemberTaskInfo copy$default(MemberTaskInfo memberTaskInfo, List list2, int n8, Object object) {
        if ((n8 &= 1) != 0) {
            list2 = memberTaskInfo.list;
        }
        return memberTaskInfo.copy(list2);
    }

    public final List component1() {
        return this.list;
    }

    public final MemberTaskInfo copy(List list2) {
        Intrinsics.h(list2, "list");
        MemberTaskInfo memberTaskInfo = new MemberTaskInfo(list2);
        return memberTaskInfo;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof MemberTaskInfo;
        if (!bl2) {
            return false;
        }
        object = (MemberTaskInfo)object;
        List list2 = this.list;
        object = ((MemberTaskInfo)object).list;
        boolean bl3 = Intrinsics.c(list2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final List findCheckInTaskList() {
        Object object;
        List list2;
        boolean bl;
        Object object2;
        block5: {
            block4: {
                Object e9;
                object2 = ((Iterable)this.list).iterator();
                block0: do {
                    boolean bl2;
                    bl = object2.hasNext();
                    list2 = null;
                    if (!bl) break block4;
                    Object object3 = object = object2.next();
                    object3 = ((Iterable)((MemberTaskGroup)object).getTaskItems()).iterator();
                    while (bl2 = object3.hasNext()) {
                        boolean bl3;
                        int n8;
                        int n9;
                        e9 = object3.next();
                        Object object4 = e9;
                        object4 = (MemberTaskItem)e9;
                        Integer n10 = ((MemberTaskItem)object4).getTaskSubType();
                        if (n10 != null && (n9 = n10.intValue()) == (n8 = 8) && (object4 = (Collection)((MemberTaskItem)object4).getCheckInList()) != null && !(bl3 = object4.isEmpty())) continue block0;
                    }
                    bl2 = false;
                    e9 = null;
                } while (e9 == null);
                break block5;
            }
            bl = false;
            object = null;
        }
        object = (MemberTaskGroup)object;
        if (object != null && (object2 = ((MemberTaskGroup)object).getTaskItems()) != null) {
            bl = false;
            object = null;
            if ((object2 = (MemberTaskItem)object2.get(0)) != null) {
                list2 = ((MemberTaskItem)object2).getCheckInList();
            }
        }
        return list2;
    }

    public final List findInviteTaskList() {
        Object object;
        List list2;
        boolean bl;
        Object object2;
        block5: {
            block4: {
                Object e9;
                object2 = ((Iterable)this.list).iterator();
                block0: do {
                    boolean bl2;
                    bl = object2.hasNext();
                    list2 = null;
                    if (!bl) break block4;
                    Object object3 = object = object2.next();
                    object3 = ((Iterable)((MemberTaskGroup)object).getTaskItems()).iterator();
                    while (bl2 = object3.hasNext()) {
                        boolean bl3;
                        int n8;
                        int n9;
                        e9 = object3.next();
                        Object object4 = e9;
                        object4 = (MemberTaskItem)e9;
                        Integer n10 = ((MemberTaskItem)object4).getTaskSubType();
                        if (n10 != null && (n9 = n10.intValue()) == (n8 = 2) && (object4 = (Collection)((MemberTaskItem)object4).getInviteList()) != null && !(bl3 = object4.isEmpty())) continue block0;
                    }
                    bl2 = false;
                    e9 = null;
                } while (e9 == null);
                break block5;
            }
            bl = false;
            object = null;
        }
        object = (MemberTaskGroup)object;
        if (object != null && (object2 = ((MemberTaskGroup)object).getTaskItems()) != null) {
            bl = false;
            object = null;
            if ((object2 = (MemberTaskItem)object2.get(0)) != null) {
                list2 = ((MemberTaskItem)object2).getInviteList();
            }
        }
        return list2;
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
        stringBuilder.append("MemberTaskInfo(list=");
        stringBuilder.append(list2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

