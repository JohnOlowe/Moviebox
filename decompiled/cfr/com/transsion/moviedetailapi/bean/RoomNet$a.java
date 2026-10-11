/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetailapi.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.moviedetailapi.bean.RoomNet;
import kotlin.jvm.internal.Intrinsics;

public final class RoomNet$a
implements Parcelable.Creator {
    public final RoomNet a(Parcel object) {
        Intrinsics.h(object, "parcel");
        object = ((Parcel)object).readString();
        RoomNet roomNet = new RoomNet((String)object);
        return roomNet;
    }

    public final RoomNet[] b(int n8) {
        return new RoomNet[n8];
    }
}

