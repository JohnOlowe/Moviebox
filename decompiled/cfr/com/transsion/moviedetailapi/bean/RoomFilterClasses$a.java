/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetailapi.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.moviedetailapi.bean.RoomFilter;
import com.transsion.moviedetailapi.bean.RoomFilterClasses;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

public final class RoomFilterClasses$a
implements Parcelable.Creator {
    public final RoomFilterClasses a(Parcel object) {
        ArrayList arrayList;
        String string2 = "parcel";
        Intrinsics.h(object, string2);
        int n8 = ((Parcel)object).readInt();
        Integer n9 = null;
        if (n8 == 0) {
            arrayList = null;
        } else {
            n8 = ((Parcel)object).readInt();
            arrayList = new ArrayList(n8);
            for (int i8 = 0; i8 != n8; ++i8) {
                Object t8 = RoomFilter.CREATOR.createFromParcel((Parcel)object);
                arrayList.add(t8);
            }
        }
        n8 = ((Parcel)object).readInt();
        if (n8 != 0) {
            int n10 = ((Parcel)object).readInt();
            n9 = n10;
        }
        object = new RoomFilterClasses(arrayList, n9);
        return object;
    }

    public final RoomFilterClasses[] b(int n8) {
        return new RoomFilterClasses[n8];
    }
}

