/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.api.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.room.api.bean.RoomGeo;
import com.transsion.room.api.bean.RoomRequestEntity;
import kotlin.jvm.internal.Intrinsics;

public final class RoomRequestEntity$a
implements Parcelable.Creator {
    public final RoomRequestEntity a(Parcel object) {
        RoomRequestEntity roomRequestEntity;
        Object object2;
        Object object3;
        Intrinsics.h(object, "parcel");
        String string2 = ((Parcel)object).readString();
        int n8 = ((Parcel)object).readInt();
        int n9 = ((Parcel)object).readInt();
        int n10 = ((Parcel)object).readInt();
        Object object4 = null;
        if (n10 == 0) {
            object3 = null;
        } else {
            n10 = ((Parcel)object).readInt();
            object3 = object2 = Integer.valueOf(n10);
        }
        n10 = ((Parcel)object).readInt();
        if (n10 != 0) {
            object2 = RoomGeo.CREATOR;
            object4 = object2.createFromParcel((Parcel)object);
        }
        Object object5 = object4;
        object5 = (RoomGeo)object4;
        object = ((Parcel)object).readString();
        object2 = roomRequestEntity;
        object4 = object3;
        object3 = object5;
        object5 = object;
        roomRequestEntity = new RoomRequestEntity(string2, n8, n9, (Integer)object4, (RoomGeo)object3, (String)object);
        return roomRequestEntity;
    }

    public final RoomRequestEntity[] b(int n8) {
        return new RoomRequestEntity[n8];
    }
}

