/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetailapi.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.moviedetailapi.bean.RoomFilter;
import kotlin.jvm.internal.Intrinsics;

public final class RoomFilter$b
implements Parcelable.Creator {
    public final RoomFilter a(Parcel object) {
        Integer n8;
        Intrinsics.h(object, "parcel");
        int n9 = ((Parcel)object).readInt();
        if (n9 == 0) {
            n9 = 0;
            n8 = null;
        } else {
            n9 = ((Parcel)object).readInt();
            n8 = n9;
        }
        object = ((Parcel)object).readString();
        RoomFilter roomFilter = new RoomFilter(n8, (String)object);
        return roomFilter;
    }

    public final RoomFilter[] b(int n8) {
        return new RoomFilter[n8];
    }
}

