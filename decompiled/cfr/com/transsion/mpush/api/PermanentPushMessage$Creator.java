/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.mpush.api;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.mpush.api.PermanentPushMessage;
import kotlin.jvm.internal.Intrinsics;

public final class PermanentPushMessage$Creator
implements Parcelable.Creator {
    public final PermanentPushMessage createFromParcel(Parcel parcel) {
        Intrinsics.h(parcel, "parcel");
        int n8 = parcel.readInt();
        String string2 = parcel.readString();
        String string3 = parcel.readString();
        String string4 = parcel.readString();
        String string5 = parcel.readString();
        PermanentPushMessage permanentPushMessage = new PermanentPushMessage(n8, string2, string3, string4, string5);
        return permanentPushMessage;
    }

    public final PermanentPushMessage[] newArray(int n8) {
        return new PermanentPushMessage[n8];
    }
}

