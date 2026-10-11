/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.memberapi;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public final class SkuData {
    private List memberRights;
    private List skuList;
    private List skuPointList;

    public SkuData(List list2, List list3, List list4) {
        this.skuList = list2;
        this.skuPointList = list3;
        this.memberRights = list4;
    }

    public static /* synthetic */ SkuData copy$default(SkuData skuData, List list2, List list3, List list4, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            list2 = skuData.skuList;
        }
        if ((n9 = n8 & 2) != 0) {
            list3 = skuData.skuPointList;
        }
        if ((n8 &= 4) != 0) {
            list4 = skuData.memberRights;
        }
        return skuData.copy(list2, list3, list4);
    }

    public final List component1() {
        return this.skuList;
    }

    public final List component2() {
        return this.skuPointList;
    }

    public final List component3() {
        return this.memberRights;
    }

    public final SkuData copy(List list2, List list3, List list4) {
        SkuData skuData = new SkuData(list2, list3, list4);
        return skuData;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof SkuData;
        if (!bl2) {
            return false;
        }
        object = (SkuData)object;
        List list2 = this.skuList;
        List list3 = ((SkuData)object).skuList;
        bl2 = Intrinsics.c(list2, list3);
        if (!bl2) {
            return false;
        }
        list2 = this.skuPointList;
        list3 = ((SkuData)object).skuPointList;
        bl2 = Intrinsics.c(list2, list3);
        if (!bl2) {
            return false;
        }
        list2 = this.memberRights;
        object = ((SkuData)object).memberRights;
        boolean bl3 = Intrinsics.c(list2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final List getMemberRights() {
        return this.memberRights;
    }

    public final List getSkuList() {
        return this.skuList;
    }

    public final List getSkuPointList() {
        return this.skuPointList;
    }

    public int hashCode() {
        int n8;
        int n9;
        List list2 = this.skuList;
        int n10 = 0;
        if (list2 == null) {
            n9 = 0;
            list2 = null;
        } else {
            n9 = ((Object)list2).hashCode();
        }
        n9 *= 31;
        List list3 = this.skuPointList;
        if (list3 == null) {
            n8 = 0;
            list3 = null;
        } else {
            n8 = ((Object)list3).hashCode();
        }
        n9 = (n9 + n8) * 31;
        list3 = this.memberRights;
        if (list3 != null) {
            n10 = ((Object)list3).hashCode();
        }
        return n9 + n10;
    }

    public final void setMemberRights(List list2) {
        this.memberRights = list2;
    }

    public final void setSkuList(List list2) {
        this.skuList = list2;
    }

    public final void setSkuPointList(List list2) {
        this.skuPointList = list2;
    }

    public String toString() {
        List list2 = this.skuList;
        List list3 = this.skuPointList;
        List list4 = this.memberRights;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SkuData(skuList=");
        stringBuilder.append(list2);
        stringBuilder.append(", skuPointList=");
        stringBuilder.append(list3);
        stringBuilder.append(", memberRights=");
        stringBuilder.append(list4);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

