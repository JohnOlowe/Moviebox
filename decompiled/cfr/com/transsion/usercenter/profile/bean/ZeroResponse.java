/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.profile.bean;

import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public final class ZeroResponse
implements Serializable {
    private final List items;

    public ZeroResponse(List list2) {
        Intrinsics.h(list2, "items");
        this.items = list2;
    }

    public static /* synthetic */ ZeroResponse copy$default(ZeroResponse zeroResponse, List list2, int n8, Object object) {
        if ((n8 &= 1) != 0) {
            list2 = zeroResponse.items;
        }
        return zeroResponse.copy(list2);
    }

    public final List component1() {
        return this.items;
    }

    public final ZeroResponse copy(List list2) {
        Intrinsics.h(list2, "items");
        ZeroResponse zeroResponse = new ZeroResponse(list2);
        return zeroResponse;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof ZeroResponse;
        if (!bl2) {
            return false;
        }
        object = (ZeroResponse)object;
        List list2 = this.items;
        object = ((ZeroResponse)object).items;
        boolean bl3 = Intrinsics.c(list2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final List getItems() {
        return this.items;
    }

    public int hashCode() {
        return ((Object)this.items).hashCode();
    }

    public String toString() {
        List list2 = this.items;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ZeroResponse(items=");
        stringBuilder.append(list2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

