/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.api.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.room.api.bean.RoomGeo;
import kotlin.jvm.internal.Intrinsics;

public final class RoomGeo$a
implements Parcelable.Creator {
    public final RoomGeo a(Parcel parcel) {
        Intrinsics.h(parcel, "parcel");
        double d9 = parcel.readDouble();
        double d10 = parcel.readDouble();
        String string2 = parcel.readString();
        String string3 = parcel.readString();
        String string4 = parcel.readString();
        String string5 = parcel.readString();
        String string6 = parcel.readString();
        RoomGeo roomGeo = new RoomGeo(d9, d10, string2, string3, string4, string5, string6);
        return roomGeo;
    }

    public final RoomGeo[] b(int n8) {
        return new RoomGeo[n8];
    }
}

