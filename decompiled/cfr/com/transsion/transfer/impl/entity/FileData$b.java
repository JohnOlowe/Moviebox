/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.impl.entity;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.transfer.impl.entity.FileData;
import kotlin.jvm.internal.Intrinsics;

public final class FileData$b
implements Parcelable.Creator {
    public final FileData a(Parcel parcel) {
        Intrinsics.h(parcel, "parcel");
        String string2 = parcel.readString();
        String string3 = parcel.readString();
        long l8 = parcel.readLong();
        String string4 = parcel.readString();
        String string5 = parcel.readString();
        String string6 = parcel.readString();
        int n8 = parcel.readInt();
        long l9 = parcel.readLong();
        FileData fileData = new FileData(string2, string3, l8, string4, string5, string6, n8, l9);
        return fileData;
    }

    public final FileData[] b(int n8) {
        return new FileData[n8];
    }
}

