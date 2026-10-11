/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.room.bean.CheckInEntity;
import kotlin.jvm.internal.Intrinsics;

public final class CheckInEntity$a
implements Parcelable.Creator {
    public final CheckInEntity a(Parcel object) {
        Intrinsics.h(object, "parcel");
        object = ((Parcel)object).readString();
        CheckInEntity checkInEntity = new CheckInEntity((String)object);
        return checkInEntity;
    }

    public final CheckInEntity[] b(int n8) {
        return new CheckInEntity[n8];
    }
}

