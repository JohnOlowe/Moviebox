/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.shorttv_pugc.ShorttvModel$StreamInfo;
import kotlin.jvm.internal.Intrinsics;

public final class ShorttvModel$StreamInfo$a
implements Parcelable.Creator {
    /*
     * Enabled aggressive block sorting
     */
    public final ShorttvModel$StreamInfo a(Parcel parcel) {
        ShorttvModel$StreamInfo shorttvModel$StreamInfo;
        Object object;
        Intrinsics.h(parcel, "parcel");
        String string2 = parcel.readString();
        String string3 = parcel.readString();
        String string4 = parcel.readString();
        String string5 = parcel.readString();
        String string6 = parcel.readString();
        int n8 = parcel.readInt();
        if (n8 == 0) {
            n8 = 0;
            object = null;
        } else {
            long l8 = parcel.readLong();
            object = l8;
        }
        Long l9 = object;
        String string7 = parcel.readString();
        String string8 = parcel.readString();
        String string9 = parcel.readString();
        object = shorttvModel$StreamInfo;
        return new ShorttvModel$StreamInfo(string2, string3, string4, string5, string6, l9, string7, string8, string9);
    }

    public final ShorttvModel$StreamInfo[] b(int n8) {
        return new ShorttvModel$StreamInfo[n8];
    }
}

