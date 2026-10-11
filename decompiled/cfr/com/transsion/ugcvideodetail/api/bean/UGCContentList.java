/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.api.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.moviedetailapi.bean.Pager;
import com.transsion.ugcvideodetail.api.bean.UGCContent;
import com.transsion.ugcvideodetail.api.bean.UGCContentList$a;
import java.io.Serializable;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class UGCContentList
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private List items;
    private Pager pager;

    static {
        UGCContentList$a uGCContentList$a = new UGCContentList$a();
        CREATOR = uGCContentList$a;
    }

    public UGCContentList() {
        this(null, null, 3, null);
    }

    public UGCContentList(Pager pager, List list2) {
        this.pager = pager;
        this.items = list2;
    }

    public /* synthetic */ UGCContentList(Pager pager, List list2, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            pager = null;
        }
        if ((n8 &= 2) != 0) {
            list2 = null;
        }
        this(pager, list2);
    }

    public static /* synthetic */ UGCContentList copy$default(UGCContentList uGCContentList, Pager pager, List list2, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            pager = uGCContentList.pager;
        }
        if ((n8 &= 2) != 0) {
            list2 = uGCContentList.items;
        }
        return uGCContentList.copy(pager, list2);
    }

    public final Pager component1() {
        return this.pager;
    }

    public final List component2() {
        return this.items;
    }

    public final UGCContentList copy(Pager pager, List list2) {
        UGCContentList uGCContentList = new UGCContentList(pager, list2);
        return uGCContentList;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof UGCContentList;
        if (!bl2) {
            return false;
        }
        object = (UGCContentList)object;
        Object object2 = this.pager;
        Pager pager = ((UGCContentList)object).pager;
        bl2 = Intrinsics.c(object2, pager);
        if (!bl2) {
            return false;
        }
        object2 = this.items;
        object = ((UGCContentList)object).items;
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
        Pager pager = this.pager;
        int n9 = 0;
        if (pager == null) {
            n8 = 0;
            pager = null;
        } else {
            n8 = pager.hashCode();
        }
        n8 *= 31;
        List list2 = this.items;
        if (list2 != null) {
            n9 = ((Object)list2).hashCode();
        }
        return n8 + n9;
    }

    public final void setItems(List list2) {
        this.items = list2;
    }

    public final void setPager(Pager pager) {
        this.pager = pager;
    }

    public String toString() {
        Pager pager = this.pager;
        List list2 = this.items;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("UGCContentList(pager=");
        stringBuilder.append(pager);
        stringBuilder.append(", items=");
        stringBuilder.append(list2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        Iterator iterator = this.pager;
        parcel.writeSerializable((Serializable)((Object)iterator));
        iterator = this.items;
        if (iterator == null) {
            n8 = 0;
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            int n9 = iterator.size();
            parcel.writeInt(n9);
            iterator = iterator.iterator();
            while ((n9 = (int)(iterator.hasNext() ? 1 : 0)) != 0) {
                UGCContent uGCContent = (UGCContent)iterator.next();
                uGCContent.writeToParcel(parcel, n8);
            }
        }
    }
}

