/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.version.update;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.version.update.NoticeConfig;
import com.transsion.version.update.RemoteVersionInfo;
import kotlin.jvm.internal.Intrinsics;

public final class RemoteVersionInfo$a
implements Parcelable.Creator {
    public final RemoteVersionInfo a(Parcel parcel) {
        RemoteVersionInfo remoteVersionInfo;
        Object object;
        String string2;
        boolean bl;
        Parcel parcel2 = parcel;
        Intrinsics.h(parcel, "parcel");
        int n8 = parcel.readInt();
        boolean bl2 = true;
        float f9 = Float.MIN_VALUE;
        if (n8 != 0) {
            bl = bl2;
        } else {
            bl = false;
            string2 = null;
        }
        n8 = parcel.readInt();
        if (n8 == 0) {
            bl2 = false;
            f9 = 0.0f;
        }
        String string3 = parcel.readString();
        String string4 = parcel.readString();
        long l8 = parcel.readLong();
        String string5 = parcel.readString();
        long l9 = parcel.readLong();
        String string6 = parcel.readString();
        long l10 = parcel.readLong();
        String string7 = parcel.readString();
        String string8 = parcel.readString();
        String string9 = parcel.readString();
        n8 = parcel.readInt();
        if (n8 == 0) {
            parcel2 = null;
        } else {
            object = NoticeConfig.CREATOR;
            parcel2 = object.createFromParcel(parcel2);
        }
        Object object2 = parcel2;
        object2 = (NoticeConfig)((Object)parcel2);
        object = remoteVersionInfo;
        string2 = string3;
        string3 = string4;
        String string10 = string7;
        string7 = string8;
        string8 = string9;
        remoteVersionInfo = new RemoteVersionInfo(bl, bl2, string2, string4, l8, string5, l9, string6, l10, string10, string7, string9, (NoticeConfig)object2);
        return remoteVersionInfo;
    }

    public final RemoteVersionInfo[] b(int n8) {
        return new RemoteVersionInfo[n8];
    }
}

