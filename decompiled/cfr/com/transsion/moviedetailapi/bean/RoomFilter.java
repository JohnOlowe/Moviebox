/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetailapi.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.moviedetailapi.bean.RoomFilter$a;
import com.transsion.moviedetailapi.bean.RoomFilter$b;
import kotlin.jvm.internal.Intrinsics;

public final class RoomFilter
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    public static final RoomFilter$a Companion;
    public static final int NEARBY_CID = 254;
    public static final int RECOMMEND_CID = 255;
    private Integer cid;
    private transient boolean isSelected;
    private String title;

    static {
        Object object = new RoomFilter$a(null);
        Companion = object;
        CREATOR = object = new RoomFilter$b();
    }

    public RoomFilter(Integer n8, String string2) {
        this.cid = n8;
        this.title = string2;
    }

    public static /* synthetic */ RoomFilter copy$default(RoomFilter roomFilter, Integer n8, String string2, int n9, Object object) {
        int n10 = n9 & 1;
        if (n10 != 0) {
            n8 = roomFilter.cid;
        }
        if ((n9 &= 2) != 0) {
            string2 = roomFilter.title;
        }
        return roomFilter.copy(n8, string2);
    }

    public static /* synthetic */ void isSelected$annotations() {
    }

    public final Integer component1() {
        return this.cid;
    }

    public final String component2() {
        return this.title;
    }

    public final RoomFilter copy(Integer n8, String string2) {
        RoomFilter roomFilter = new RoomFilter(n8, string2);
        return roomFilter;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof RoomFilter;
        if (!bl2) {
            return false;
        }
        object = (RoomFilter)object;
        Object object2 = this.cid;
        Integer n8 = ((RoomFilter)object).cid;
        bl2 = Intrinsics.c(object2, n8);
        if (!bl2) {
            return false;
        }
        object2 = this.title;
        object = ((RoomFilter)object).title;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final Integer getCid() {
        return this.cid;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int n8;
        Integer n9 = this.cid;
        int n10 = 0;
        if (n9 == null) {
            n8 = 0;
            n9 = null;
        } else {
            n8 = ((Object)n9).hashCode();
        }
        n8 *= 31;
        String string2 = this.title;
        if (string2 != null) {
            n10 = string2.hashCode();
        }
        return n8 + n10;
    }

    public final boolean isSelected() {
        return this.isSelected;
    }

    public final void setCid(Integer n8) {
        this.cid = n8;
    }

    public final void setSelected(boolean bl) {
        this.isSelected = bl;
    }

    public final void setTitle(String string2) {
        this.title = string2;
    }

    public String toString() {
        Integer n8 = this.cid;
        String string2 = this.title;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("RoomFilter(cid=");
        stringBuilder.append(n8);
        stringBuilder.append(", title=");
        stringBuilder.append(string2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    /*
     * Enabled aggressive block sorting
     */
    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        Object object = this.cid;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            int n9 = 1;
            parcel.writeInt(n9);
            n8 = (Integer)object;
        }
        parcel.writeInt(n8);
        object = this.title;
        parcel.writeString((String)object);
    }
}

