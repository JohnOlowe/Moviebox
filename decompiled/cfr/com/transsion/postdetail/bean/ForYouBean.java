/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.postdetail.bean.ForYouBean$a;
import com.transsion.postdetail.bean.Pager;
import java.io.Serializable;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public final class ForYouBean
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private List items;
    private Pager pager;

    static {
        ForYouBean$a forYouBean$a = new ForYouBean$a();
        CREATOR = forYouBean$a;
    }

    public ForYouBean(List list2, Pager pager) {
        this.items = list2;
        this.pager = pager;
    }

    public static /* synthetic */ ForYouBean copy$default(ForYouBean forYouBean, List list2, Pager pager, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            list2 = forYouBean.items;
        }
        if ((n8 &= 2) != 0) {
            pager = forYouBean.pager;
        }
        return forYouBean.copy(list2, pager);
    }

    public final List component1() {
        return this.items;
    }

    public final Pager component2() {
        return this.pager;
    }

    public final ForYouBean copy(List list2, Pager pager) {
        ForYouBean forYouBean = new ForYouBean(list2, pager);
        return forYouBean;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof ForYouBean;
        if (!bl2) {
            return false;
        }
        object = (ForYouBean)object;
        Object object2 = this.items;
        List list2 = ((ForYouBean)object).items;
        bl2 = Intrinsics.c(object2, list2);
        if (!bl2) {
            return false;
        }
        object2 = this.pager;
        object = ((ForYouBean)object).pager;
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

    public final void setItems(List list2) {
        this.items = list2;
    }

    public final void setPager(Pager pager) {
        this.pager = pager;
    }

    public String toString() {
        List list2 = this.items;
        Pager pager = this.pager;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ForYouBean(items=");
        stringBuilder.append(list2);
        stringBuilder.append(", pager=");
        stringBuilder.append(pager);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        Iterator iterator = this.items;
        if (iterator == null) {
            iterator = null;
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            int n9 = iterator.size();
            parcel.writeInt(n9);
            iterator = iterator.iterator();
            while ((n9 = (int)(iterator.hasNext() ? 1 : 0)) != 0) {
                Serializable serializable = (Serializable)iterator.next();
                parcel.writeSerializable(serializable);
            }
        }
        iterator = this.pager;
        parcel.writeSerializable((Serializable)((Object)iterator));
    }
}

