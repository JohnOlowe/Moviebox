/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.bean;

import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public final class FilterItems
implements Serializable {
    public static final int $stable = 8;
    private final List typeList;

    public FilterItems(List list2) {
        Intrinsics.h(list2, "typeList");
        this.typeList = list2;
    }

    public static /* synthetic */ FilterItems copy$default(FilterItems filterItems, List list2, int n8, Object object) {
        if ((n8 &= 1) != 0) {
            list2 = filterItems.typeList;
        }
        return filterItems.copy(list2);
    }

    public final List component1() {
        return this.typeList;
    }

    public final FilterItems copy(List list2) {
        Intrinsics.h(list2, "typeList");
        FilterItems filterItems = new FilterItems(list2);
        return filterItems;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof FilterItems;
        if (!bl2) {
            return false;
        }
        object = (FilterItems)object;
        List list2 = this.typeList;
        object = ((FilterItems)object).typeList;
        boolean bl3 = Intrinsics.c(list2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final List getTypeList() {
        return this.typeList;
    }

    public int hashCode() {
        return ((Object)this.typeList).hashCode();
    }

    public String toString() {
        List list2 = this.typeList;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("FilterItems(typeList=");
        stringBuilder.append(list2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

