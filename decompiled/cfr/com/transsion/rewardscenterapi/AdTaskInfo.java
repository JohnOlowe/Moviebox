/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenterapi;

import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class AdTaskInfo
implements Serializable {
    private final List list;

    public AdTaskInfo() {
        this(null, 1, null);
    }

    public AdTaskInfo(List list2) {
        this.list = list2;
    }

    public /* synthetic */ AdTaskInfo(List list2, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n8 &= 1) != 0) {
            list2 = null;
        }
        this(list2);
    }

    public static /* synthetic */ AdTaskInfo copy$default(AdTaskInfo adTaskInfo, List list2, int n8, Object object) {
        if ((n8 &= 1) != 0) {
            list2 = adTaskInfo.list;
        }
        return adTaskInfo.copy(list2);
    }

    public final List component1() {
        return this.list;
    }

    public final AdTaskInfo copy(List list2) {
        AdTaskInfo adTaskInfo = new AdTaskInfo(list2);
        return adTaskInfo;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof AdTaskInfo;
        if (!bl2) {
            return false;
        }
        object = (AdTaskInfo)object;
        List list2 = this.list;
        object = ((AdTaskInfo)object).list;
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
        int n8;
        List list2 = this.list;
        if (list2 == null) {
            n8 = 0;
            list2 = null;
        } else {
            n8 = ((Object)list2).hashCode();
        }
        return n8;
    }

    public String toString() {
        List list2 = this.list;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("AdTaskInfo(list=");
        stringBuilder.append(list2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

