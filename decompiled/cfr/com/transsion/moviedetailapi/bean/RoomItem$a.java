/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetailapi.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.moviedetailapi.bean.RoomItem;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public final class RoomItem$a
implements Parcelable.Creator {
    /*
     * WARNING - void declaration
     */
    public final RoomItem a(Parcel parcel) {
        RoomItem roomItem;
        String string2;
        Object object;
        ArrayList<Object> arrayList;
        Object object2;
        Serializable serializable;
        Long l8;
        Object object3 = "parcel";
        Object object4 = parcel;
        Intrinsics.h(parcel, (String)object3);
        String string3 = parcel.readString();
        String string4 = parcel.readString();
        String string5 = parcel.readString();
        String string6 = parcel.readString();
        int bl = parcel.readInt();
        int n8 = 0;
        String string7 = null;
        if (bl == 0) {
            boolean bl2 = false;
            object3 = null;
        } else {
            void var8_13;
            int n9 = parcel.readInt();
            if (n9 != 0) {
                boolean bl3 = true;
            } else {
                boolean bl4 = false;
                object3 = null;
            }
            object3 = (boolean)var8_13;
        }
        Object object5 = parcel.readString();
        Object object6 = parcel.readString();
        int n10 = parcel.readInt();
        if (n10 == 0) {
            n10 = 0;
            l8 = null;
        } else {
            long l9 = parcel.readLong();
            l8 = l9;
        }
        int n11 = parcel.readInt();
        if (n11 == 0) {
            n11 = 0;
            serializable = null;
        } else {
            long l10 = parcel.readLong();
            serializable = l10;
        }
        int n12 = parcel.readInt();
        if (n12 == 0) {
            n12 = 0;
            object2 = null;
        } else {
            long l11 = parcel.readLong();
            object2 = l11;
        }
        Object object7 = parcel.createStringArrayList();
        Object object8 = parcel.readString();
        Object object9 = parcel.readString();
        Object object10 = parcel.createStringArrayList();
        int n13 = parcel.readInt();
        if (n13 == 0) {
            arrayList = null;
        } else {
            n8 = parcel.readInt();
            object = new ArrayList(n8);
            string2 = null;
            for (int i8 = 0; i8 != n8; ++i8) {
                object4 = parcel.readSerializable();
                ((ArrayList)object).add(object4);
                object4 = parcel;
            }
            arrayList = object;
        }
        Object object11 = object4 = parcel.readSerializable();
        object11 = (Cover)object4;
        int n14 = parcel.readInt();
        boolean bl5 = n14 != 0;
        n14 = parcel.readInt();
        boolean bl6 = n14 != 0;
        object4 = roomItem;
        object = object3;
        string2 = object5;
        string7 = object6;
        object5 = l8;
        object6 = serializable;
        l8 = object2;
        serializable = object7;
        object2 = object8;
        object7 = object9;
        object8 = object10;
        object9 = arrayList;
        object10 = object11;
        boolean bl7 = bl5;
        roomItem = new RoomItem(string3, string4, string5, string6, (Boolean)object3, string2, string7, (Long)object5, (Long)object6, l8, (List)((Object)serializable), (String)object2, (String)object7, (List)object8, arrayList, (Cover)object11, bl5, bl6);
        return roomItem;
    }

    public final RoomItem[] b(int n8) {
        return new RoomItem[n8];
    }
}

