/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.monopoly.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.ad.monopoly.model.MbAdVideo;
import kotlin.jvm.internal.Intrinsics;

public final class MbAdVideo$a
implements Parcelable.Creator {
    public final MbAdVideo a(Parcel object) {
        MbAdVideo mbAdVideo;
        Object object2;
        Number number;
        Number number2;
        Number number3;
        Number number4;
        Number number5;
        Object object3;
        Object object4;
        Integer n8;
        Intrinsics.h(object, "parcel");
        String string2 = ((Parcel)object).readString();
        int n9 = ((Parcel)object).readInt();
        Integer n10 = null;
        if (n9 == 0) {
            n8 = null;
        } else {
            n9 = ((Parcel)object).readInt();
            object4 = n9;
            n8 = object4;
        }
        n9 = ((Parcel)object).readInt();
        if (n9 == 0) {
            object3 = null;
        } else {
            n9 = ((Parcel)object).readInt();
            object3 = object4 = Integer.valueOf(n9);
        }
        Object object5 = ((Parcel)object).readString();
        n9 = ((Parcel)object).readInt();
        if (n9 == 0) {
            number5 = null;
        } else {
            long l8 = ((Parcel)object).readLong();
            object4 = l8;
            number5 = object4;
        }
        n9 = ((Parcel)object).readInt();
        if (n9 == 0) {
            number4 = null;
        } else {
            n9 = ((Parcel)object).readInt();
            object4 = n9;
            number4 = object4;
        }
        n9 = ((Parcel)object).readInt();
        if (n9 == 0) {
            number3 = null;
        } else {
            n9 = ((Parcel)object).readInt();
            object4 = n9;
            number3 = object4;
        }
        n9 = ((Parcel)object).readInt();
        if (n9 == 0) {
            number2 = null;
        } else {
            n9 = ((Parcel)object).readInt();
            object4 = n9;
            number2 = object4;
        }
        n9 = ((Parcel)object).readInt();
        if (n9 == 0) {
            number = null;
        } else {
            n9 = ((Parcel)object).readInt();
            object4 = n9;
            number = object4;
        }
        n9 = ((Parcel)object).readInt();
        if (n9 == 0) {
            object2 = null;
        } else {
            n9 = ((Parcel)object).readInt();
            object2 = object4 = Integer.valueOf(n9);
        }
        Object object6 = ((Parcel)object).readString();
        object = ((Parcel)object).readString();
        object4 = mbAdVideo;
        n10 = n8;
        n8 = object3;
        object3 = object5;
        object5 = number5;
        number5 = number4;
        number4 = number3;
        number3 = number2;
        number2 = number;
        number = object2;
        object2 = object6;
        object6 = object;
        mbAdVideo = new MbAdVideo(string2, n10, n8, (String)object3, (Long)object5, (Integer)number5, (Integer)number4, (Integer)number3, (Integer)number2, (Integer)number, (String)object2, (String)object);
        return mbAdVideo;
    }

    public final MbAdVideo[] b(int n8) {
        return new MbAdVideo[n8];
    }
}

