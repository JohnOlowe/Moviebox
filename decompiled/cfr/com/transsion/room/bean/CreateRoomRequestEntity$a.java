/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.room.bean.CreateRoomRequestEntity;
import kotlin.jvm.internal.Intrinsics;

public final class CreateRoomRequestEntity$a
implements Parcelable.Creator {
    public final CreateRoomRequestEntity a(Parcel parcel) {
        Intrinsics.h(parcel, "parcel");
        String string2 = parcel.readString();
        String string3 = parcel.readString();
        String string4 = parcel.readString();
        String string5 = parcel.readString();
        String string6 = parcel.readString();
        CreateRoomRequestEntity createRoomRequestEntity = new CreateRoomRequestEntity(string2, string3, string4, string5, string6);
        return createRoomRequestEntity;
    }

    public final CreateRoomRequestEntity[] b(int n8) {
        return new CreateRoomRequestEntity[n8];
    }
}

