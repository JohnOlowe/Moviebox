/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.postdetail.bean.RoomCacheImage;
import kotlin.jvm.internal.Intrinsics;

public final class RoomCacheImage$a
implements Parcelable.Creator {
    public final RoomCacheImage a(Parcel object) {
        Intrinsics.h(object, "parcel");
        String string2 = ((Parcel)object).readString();
        int n8 = ((Parcel)object).readInt();
        int n9 = ((Parcel)object).readInt();
        if (n9 == 0) {
            boolean bl = false;
            object = null;
        } else {
            int n10 = ((Parcel)object).readInt();
            object = n10;
        }
        RoomCacheImage roomCacheImage = new RoomCacheImage(string2, n8, (Integer)object);
        return roomCacheImage;
    }

    public final RoomCacheImage[] b(int n8) {
        return new RoomCacheImage[n8];
    }
}

