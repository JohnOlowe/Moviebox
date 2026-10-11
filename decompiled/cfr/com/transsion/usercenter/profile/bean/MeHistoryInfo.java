/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.profile.bean;

import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public final class MeHistoryInfo
implements Serializable {
    private List list;

    public MeHistoryInfo(List list2) {
        this.list = list2;
    }

    public static /* synthetic */ MeHistoryInfo copy$default(MeHistoryInfo meHistoryInfo, List list2, int n8, Object object) {
        if ((n8 &= 1) != 0) {
            list2 = meHistoryInfo.list;
        }
        return meHistoryInfo.copy(list2);
    }

    public final List component1() {
        return this.list;
    }

    public final MeHistoryInfo copy(List list2) {
        MeHistoryInfo meHistoryInfo = new MeHistoryInfo(list2);
        return meHistoryInfo;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof MeHistoryInfo;
        if (!bl2) {
            return false;
        }
        object = (MeHistoryInfo)object;
        List list2 = this.list;
        object = ((MeHistoryInfo)object).list;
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

    public final void setList(List list2) {
        this.list = list2;
    }

    public String toString() {
        List list2 = this.list;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("MeHistoryInfo(list=");
        stringBuilder.append(list2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

