/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.api.bean;

import com.transsion.moviedetailapi.bean.Pager;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public final class UGCVideoList
implements Serializable {
    private transient boolean isLoadDown;
    private List items;
    private Pager pager;

    public UGCVideoList(List list2, Pager pager) {
        this.items = list2;
        this.pager = pager;
    }

    public static /* synthetic */ UGCVideoList copy$default(UGCVideoList uGCVideoList, List list2, Pager pager, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            list2 = uGCVideoList.items;
        }
        if ((n8 &= 2) != 0) {
            pager = uGCVideoList.pager;
        }
        return uGCVideoList.copy(list2, pager);
    }

    public final List component1() {
        return this.items;
    }

    public final Pager component2() {
        return this.pager;
    }

    public final UGCVideoList copy(List list2, Pager pager) {
        UGCVideoList uGCVideoList = new UGCVideoList(list2, pager);
        return uGCVideoList;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof UGCVideoList;
        if (!bl2) {
            return false;
        }
        object = (UGCVideoList)object;
        Object object2 = this.items;
        List list2 = ((UGCVideoList)object).items;
        bl2 = Intrinsics.c(object2, list2);
        if (!bl2) {
            return false;
        }
        object2 = this.pager;
        object = ((UGCVideoList)object).pager;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final List getItems() {
        return this.items;
    }

    public final Pager getPager() {
        return this.pager;
    }

    public int hashCode() {
        int n8;
        List list2 = this.items;
        int n9 = 0;
        if (list2 == null) {
            n8 = 0;
            list2 = null;
        } else {
            n8 = ((Object)list2).hashCode();
        }
        n8 *= 31;
        Pager pager = this.pager;
        if (pager != null) {
            n9 = pager.hashCode();
        }
        return n8 + n9;
    }

    public final boolean isLoadDown() {
        return this.isLoadDown;
    }

    public final void setItems(List list2) {
        this.items = list2;
    }

    public final void setLoadDown(boolean bl) {
        this.isLoadDown = bl;
    }

    public final void setPager(Pager pager) {
        this.pager = pager;
    }

    public String toString() {
        List list2 = this.items;
        Pager pager = this.pager;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("UGCVideoList(items=");
        stringBuilder.append(list2);
        stringBuilder.append(", pager=");
        stringBuilder.append(pager);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

