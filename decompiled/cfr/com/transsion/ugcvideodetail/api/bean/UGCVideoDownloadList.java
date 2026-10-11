/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.api.bean;

import com.transsion.moviedetailapi.bean.Pager;
import com.transsion.ugcvideodetail.api.bean.UGCCollection;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public final class UGCVideoDownloadList
implements Serializable {
    private UGCCollection collection;
    private List items;
    private Pager pager;

    public UGCVideoDownloadList(List list2, Pager pager, UGCCollection uGCCollection) {
        this.items = list2;
        this.pager = pager;
        this.collection = uGCCollection;
    }

    public static /* synthetic */ UGCVideoDownloadList copy$default(UGCVideoDownloadList uGCVideoDownloadList, List list2, Pager pager, UGCCollection uGCCollection, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            list2 = uGCVideoDownloadList.items;
        }
        if ((n9 = n8 & 2) != 0) {
            pager = uGCVideoDownloadList.pager;
        }
        if ((n8 &= 4) != 0) {
            uGCCollection = uGCVideoDownloadList.collection;
        }
        return uGCVideoDownloadList.copy(list2, pager, uGCCollection);
    }

    public final List component1() {
        return this.items;
    }

    public final Pager component2() {
        return this.pager;
    }

    public final UGCCollection component3() {
        return this.collection;
    }

    public final UGCVideoDownloadList copy(List list2, Pager pager, UGCCollection uGCCollection) {
        UGCVideoDownloadList uGCVideoDownloadList = new UGCVideoDownloadList(list2, pager, uGCCollection);
        return uGCVideoDownloadList;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof UGCVideoDownloadList;
        if (!bl2) {
            return false;
        }
        object = (UGCVideoDownloadList)object;
        Object object2 = this.items;
        Object object3 = ((UGCVideoDownloadList)object).items;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.pager;
        object3 = ((UGCVideoDownloadList)object).pager;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.collection;
        object = ((UGCVideoDownloadList)object).collection;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final UGCCollection getCollection() {
        return this.collection;
    }

    public final List getItems() {
        return this.items;
    }

    public final Pager getPager() {
        return this.pager;
    }

    public int hashCode() {
        int n8;
        int n9;
        List list2 = this.items;
        int n10 = 0;
        if (list2 == null) {
            n9 = 0;
            list2 = null;
        } else {
            n9 = ((Object)list2).hashCode();
        }
        n9 *= 31;
        Object object = this.pager;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((Pager)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.collection;
        if (object != null) {
            n10 = ((UGCCollection)object).hashCode();
        }
        return n9 + n10;
    }

    public final void setCollection(UGCCollection uGCCollection) {
        this.collection = uGCCollection;
    }

    public final void setItems(List list2) {
        this.items = list2;
    }

    public final void setPager(Pager pager) {
        this.pager = pager;
    }

    public String toString() {
        List list2 = this.items;
        Pager pager = this.pager;
        UGCCollection uGCCollection = this.collection;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("UGCVideoDownloadList(items=");
        stringBuilder.append(list2);
        stringBuilder.append(", pager=");
        stringBuilder.append(pager);
        stringBuilder.append(", collection=");
        stringBuilder.append(uGCCollection);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

