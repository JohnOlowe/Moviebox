/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.sub.bean.likes;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.room.sub.bean.likes.GetUgcVideoLikesBean$a;
import com.transsion.room.sub.bean.likes.PagerInfoLikes;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class GetUgcVideoLikesBean
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private List items;
    private PagerInfoLikes pager;

    static {
        GetUgcVideoLikesBean$a getUgcVideoLikesBean$a = new GetUgcVideoLikesBean$a();
        CREATOR = getUgcVideoLikesBean$a;
    }

    public GetUgcVideoLikesBean(PagerInfoLikes pagerInfoLikes, List list2) {
        Intrinsics.h(pagerInfoLikes, "pager");
        this.pager = pagerInfoLikes;
        this.items = list2;
    }

    public /* synthetic */ GetUgcVideoLikesBean(PagerInfoLikes pagerInfoLikes, List list2, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n8 &= 1) != 0) {
            int n9 = 31;
            pagerInfoLikes = new PagerInfoLikes(false, null, null, 0, 0, n9, null);
        }
        this(pagerInfoLikes, list2);
    }

    public static /* synthetic */ GetUgcVideoLikesBean copy$default(GetUgcVideoLikesBean getUgcVideoLikesBean2, PagerInfoLikes pagerInfoLikes, List list2, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            pagerInfoLikes = getUgcVideoLikesBean2.pager;
        }
        if ((n8 &= 2) != 0) {
            list2 = getUgcVideoLikesBean2.items;
        }
        return getUgcVideoLikesBean2.copy(pagerInfoLikes, list2);
    }

    public final PagerInfoLikes component1() {
        return this.pager;
    }

    public final List component2() {
        return this.items;
    }

    public final GetUgcVideoLikesBean copy(PagerInfoLikes pagerInfoLikes, List list2) {
        Intrinsics.h(pagerInfoLikes, "pager");
        GetUgcVideoLikesBean getUgcVideoLikesBean2 = new GetUgcVideoLikesBean(pagerInfoLikes, list2);
        return getUgcVideoLikesBean2;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof GetUgcVideoLikesBean;
        if (!bl2) {
            return false;
        }
        object = (GetUgcVideoLikesBean)object;
        Object object2 = this.pager;
        PagerInfoLikes pagerInfoLikes = ((GetUgcVideoLikesBean)object).pager;
        bl2 = Intrinsics.c(object2, pagerInfoLikes);
        if (!bl2) {
            return false;
        }
        object2 = this.items;
        object = ((GetUgcVideoLikesBean)object).items;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final List getItems() {
        return this.items;
    }

    public final PagerInfoLikes getPager() {
        return this.pager;
    }

    public int hashCode() {
        int n8;
        PagerInfoLikes pagerInfoLikes = this.pager;
        int n9 = pagerInfoLikes.hashCode() * 31;
        List list2 = this.items;
        if (list2 == null) {
            n8 = 0;
            list2 = null;
        } else {
            n8 = ((Object)list2).hashCode();
        }
        return n9 + n8;
    }

    public final void setItems(List list2) {
        this.items = list2;
    }

    public final void setPager(PagerInfoLikes pagerInfoLikes) {
        Intrinsics.h(pagerInfoLikes, "<set-?>");
        this.pager = pagerInfoLikes;
    }

    public String toString() {
        PagerInfoLikes pagerInfoLikes = this.pager;
        List list2 = this.items;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("GetUgcVideoLikesBean(pager=");
        stringBuilder.append(pagerInfoLikes);
        stringBuilder.append(", items=");
        stringBuilder.append(list2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        Object object = this.pager;
        ((PagerInfoLikes)object).writeToParcel(parcel, n8);
        Object object2 = this.items;
        if (object2 == null) {
            n8 = 0;
            object2 = null;
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            int n9 = object2.size();
            parcel.writeInt(n9);
            object2 = object2.iterator();
            while ((n9 = (int)(object2.hasNext() ? 1 : 0)) != 0) {
                object = (Serializable)object2.next();
                parcel.writeSerializable((Serializable)object);
            }
        }
    }
}

