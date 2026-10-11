/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.api.bean;

import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public final class UGCVideoPlayInfoList
implements Serializable {
    private final List items;

    public UGCVideoPlayInfoList(List list2) {
        Intrinsics.h(list2, "items");
        this.items = list2;
    }

    public static /* synthetic */ UGCVideoPlayInfoList copy$default(UGCVideoPlayInfoList uGCVideoPlayInfoList, List list2, int n8, Object object) {
        if ((n8 &= 1) != 0) {
            list2 = uGCVideoPlayInfoList.items;
        }
        return uGCVideoPlayInfoList.copy(list2);
    }

    public final List component1() {
        return this.items;
    }

    public final UGCVideoPlayInfoList copy(List list2) {
        Intrinsics.h(list2, "items");
        UGCVideoPlayInfoList uGCVideoPlayInfoList = new UGCVideoPlayInfoList(list2);
        return uGCVideoPlayInfoList;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof UGCVideoPlayInfoList;
        if (!bl2) {
            return false;
        }
        object = (UGCVideoPlayInfoList)object;
        List list2 = this.items;
        object = ((UGCVideoPlayInfoList)object).items;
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
        stringBuilder.append("UGCVideoPlayInfoList(items=");
        stringBuilder.append(list2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

