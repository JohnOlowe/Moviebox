/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.upload.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.upload.bean.TstTokenEntity;
import kotlin.jvm.internal.Intrinsics;

public final class TstTokenEntity$a
implements Parcelable.Creator {
    /*
     * Enabled aggressive block sorting
     */
    public final TstTokenEntity a(Parcel parcel) {
        TstTokenEntity tstTokenEntity;
        Object object;
        Intrinsics.h(parcel, "parcel");
        String string2 = parcel.readString();
        String string3 = parcel.readString();
        String string4 = parcel.readString();
        int n8 = parcel.readInt();
        if (n8 == 0) {
            n8 = 0;
            object = null;
        } else {
            long l8 = parcel.readLong();
            object = l8;
        }
        Long l9 = object;
        String string5 = parcel.readString();
        String string6 = parcel.readString();
        String string7 = parcel.readString();
        String string8 = parcel.readString();
        object = tstTokenEntity;
        return new TstTokenEntity(string2, string3, string4, l9, string5, string6, string7, string8);
    }

    public final TstTokenEntity[] b(int n8) {
        return new TstTokenEntity[n8];
    }
}

