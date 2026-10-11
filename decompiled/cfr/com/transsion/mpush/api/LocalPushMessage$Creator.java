/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.mpush.api;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.mpush.api.LocalPushMessage;
import kotlin.jvm.internal.Intrinsics;

public final class LocalPushMessage$Creator
implements Parcelable.Creator {
    /*
     * WARNING - void declaration
     */
    public final LocalPushMessage createFromParcel(Parcel parcel) {
        void var22_23;
        boolean bl;
        Intrinsics.h(parcel, "parcel");
        int n8 = parcel.readInt();
        String string2 = parcel.readString();
        String string3 = parcel.readString();
        String string4 = parcel.readString();
        String string5 = parcel.readString();
        String string6 = parcel.readString();
        String string7 = parcel.readString();
        String string8 = parcel.readString();
        String string9 = parcel.readString();
        String string10 = parcel.readString();
        long l8 = parcel.readLong();
        int n9 = parcel.readInt();
        long l9 = parcel.readLong();
        boolean bl2 = parcel.readInt();
        boolean bl3 = false;
        boolean bl4 = true;
        float f9 = Float.MIN_VALUE;
        bl2 = bl2 ? bl4 : false;
        int bl5 = parcel.readInt();
        if (bl5 != 0) {
            boolean bl6 = bl4;
        } else {
            boolean bl7 = false;
        }
        String string11 = parcel.readString();
        int n10 = parcel.readInt();
        if (n10 != 0) {
            bl = bl4;
            float f10 = f9;
        } else {
            bl = false;
            float f11 = 0.0f;
        }
        n10 = parcel.readInt();
        bl3 = var22_23;
        boolean bl8 = bl;
        LocalPushMessage localPushMessage = new LocalPushMessage(n8, string2, string3, string4, string5, string6, string7, string8, string9, string10, l8, n9, l9, bl2, bl3, string11, bl, n10);
        return localPushMessage;
    }

    public final LocalPushMessage[] newArray(int n8) {
        return new LocalPushMessage[n8];
    }
}

