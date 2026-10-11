/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv._channel.model;

import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public final class ShortTvFilterItems
implements Serializable {
    private final List typeList;

    public ShortTvFilterItems(List list2) {
        Intrinsics.h(list2, "typeList");
        this.typeList = list2;
    }

    public static /* synthetic */ ShortTvFilterItems copy$default(ShortTvFilterItems shortTvFilterItems, List list2, int n8, Object object) {
        if ((n8 &= 1) != 0) {
            list2 = shortTvFilterItems.typeList;
        }
        return shortTvFilterItems.copy(list2);
    }

    public final List component1() {
        return this.typeList;
    }

    public final ShortTvFilterItems copy(List list2) {
        Intrinsics.h(list2, "typeList");
        ShortTvFilterItems shortTvFilterItems = new ShortTvFilterItems(list2);
        return shortTvFilterItems;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof ShortTvFilterItems;
        if (!bl2) {
            return false;
        }
        object = (ShortTvFilterItems)object;
        List list2 = this.typeList;
        object = ((ShortTvFilterItems)object).typeList;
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
        stringBuilder.append("ShortTvFilterItems(typeList=");
        stringBuilder.append(list2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

