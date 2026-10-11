/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetailapi.bean;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public final class DubsInfoData {
    private final List dubs;

    public DubsInfoData(List list2) {
        this.dubs = list2;
    }

    public static /* synthetic */ DubsInfoData copy$default(DubsInfoData dubsInfoData, List list2, int n8, Object object) {
        if ((n8 &= 1) != 0) {
            list2 = dubsInfoData.dubs;
        }
        return dubsInfoData.copy(list2);
    }

    public final List component1() {
        return this.dubs;
    }

    public final DubsInfoData copy(List list2) {
        DubsInfoData dubsInfoData = new DubsInfoData(list2);
        return dubsInfoData;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof DubsInfoData;
        if (!bl2) {
            return false;
        }
        object = (DubsInfoData)object;
        List list2 = this.dubs;
        object = ((DubsInfoData)object).dubs;
        boolean bl3 = Intrinsics.c(list2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final List getDubs() {
        return this.dubs;
    }

    public int hashCode() {
        int n8;
        List list2 = this.dubs;
        if (list2 == null) {
            n8 = 0;
            list2 = null;
        } else {
            n8 = ((Object)list2).hashCode();
        }
        return n8;
    }

    public String toString() {
        List list2 = this.dubs;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("DubsInfoData(dubs=");
        stringBuilder.append(list2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

