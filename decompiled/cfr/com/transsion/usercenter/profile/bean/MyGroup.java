/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.profile.bean;

import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public final class MyGroup
implements Serializable {
    private int count;
    private List groups;

    public MyGroup(int n8, List list2) {
        this.count = n8;
        this.groups = list2;
    }

    public static /* synthetic */ MyGroup copy$default(MyGroup myGroup, int n8, List list2, int n9, Object object) {
        int n10 = n9 & 1;
        if (n10 != 0) {
            n8 = myGroup.count;
        }
        if ((n9 &= 2) != 0) {
            list2 = myGroup.groups;
        }
        return myGroup.copy(n8, list2);
    }

    public final int component1() {
        return this.count;
    }

    public final List component2() {
        return this.groups;
    }

    public final MyGroup copy(int n8, List list2) {
        MyGroup myGroup = new MyGroup(n8, list2);
        return myGroup;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        int n8 = object instanceof MyGroup;
        if (n8 == 0) {
            return false;
        }
        object = (MyGroup)object;
        n8 = this.count;
        int n9 = ((MyGroup)object).count;
        if (n8 != n9) {
            return false;
        }
        List list2 = this.groups;
        object = ((MyGroup)object).groups;
        boolean bl2 = Intrinsics.c(list2, object);
        if (!bl2) {
            return false;
        }
        return bl;
    }

    public final int getCount() {
        return this.count;
    }

    public final List getGroups() {
        return this.groups;
    }

    public int hashCode() {
        int n8;
        int n9 = this.count * 31;
        List list2 = this.groups;
        if (list2 == null) {
            n8 = 0;
            list2 = null;
        } else {
            n8 = ((Object)list2).hashCode();
        }
        return n9 + n8;
    }

    public final void setCount(int n8) {
        this.count = n8;
    }

    public final void setGroups(List list2) {
        this.groups = list2;
    }

    public String toString() {
        int n8 = this.count;
        List list2 = this.groups;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("MyGroup(count=");
        stringBuilder.append(n8);
        stringBuilder.append(", groups=");
        stringBuilder.append(list2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

