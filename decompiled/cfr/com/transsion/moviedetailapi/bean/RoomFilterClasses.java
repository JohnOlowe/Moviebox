/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetailapi.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.moviedetailapi.bean.RoomFilter;
import com.transsion.moviedetailapi.bean.RoomFilterClasses$a;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public final class RoomFilterClasses
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private List classes;
    private Integer defCid;

    static {
        RoomFilterClasses$a roomFilterClasses$a = new RoomFilterClasses$a();
        CREATOR = roomFilterClasses$a;
    }

    public RoomFilterClasses(List list2, Integer n8) {
        this.classes = list2;
        this.defCid = n8;
    }

    public static /* synthetic */ RoomFilterClasses copy$default(RoomFilterClasses roomFilterClasses, List list2, Integer n8, int n9, Object object) {
        int n10 = n9 & 1;
        if (n10 != 0) {
            list2 = roomFilterClasses.classes;
        }
        if ((n9 &= 2) != 0) {
            n8 = roomFilterClasses.defCid;
        }
        return roomFilterClasses.copy(list2, n8);
    }

    public final List component1() {
        return this.classes;
    }

    public final Integer component2() {
        return this.defCid;
    }

    public final RoomFilterClasses copy(List list2, Integer n8) {
        RoomFilterClasses roomFilterClasses = new RoomFilterClasses(list2, n8);
        return roomFilterClasses;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof RoomFilterClasses;
        if (!bl2) {
            return false;
        }
        object = (RoomFilterClasses)object;
        Object object2 = this.classes;
        List list2 = ((RoomFilterClasses)object).classes;
        bl2 = Intrinsics.c(object2, list2);
        if (!bl2) {
            return false;
        }
        object2 = this.defCid;
        object = ((RoomFilterClasses)object).defCid;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final List getClasses() {
        return this.classes;
    }

    public final Integer getDefCid() {
        return this.defCid;
    }

    public int hashCode() {
        int n8;
        List list2 = this.classes;
        int n9 = 0;
        if (list2 == null) {
            n8 = 0;
            list2 = null;
        } else {
            n8 = ((Object)list2).hashCode();
        }
        n8 *= 31;
        Integer n10 = this.defCid;
        if (n10 != null) {
            n9 = ((Object)n10).hashCode();
        }
        return n8 + n9;
    }

    public final void setClasses(List list2) {
        this.classes = list2;
    }

    public final void setDefCid(Integer n8) {
        this.defCid = n8;
    }

    public String toString() {
        List list2 = this.classes;
        Integer n8 = this.defCid;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("RoomFilterClasses(classes=");
        stringBuilder.append(list2);
        stringBuilder.append(", defCid=");
        stringBuilder.append(n8);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        Object object = this.classes;
        int n9 = 1;
        if (object == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            int n10 = object.size();
            parcel.writeInt(n10);
            object = object.iterator();
            while ((n10 = (int)(object.hasNext() ? 1 : 0)) != 0) {
                RoomFilter roomFilter = (RoomFilter)object.next();
                roomFilter.writeToParcel(parcel, n8);
            }
        }
        Integer n11 = this.defCid;
        if (n11 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            n8 = n11;
            parcel.writeInt(n8);
        }
    }
}

