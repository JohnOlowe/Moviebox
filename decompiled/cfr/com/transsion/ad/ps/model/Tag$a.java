/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.ps.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.ad.ps.model.Tag;
import kotlin.jvm.internal.Intrinsics;

public final class Tag$a
implements Parcelable.Creator {
    public final Tag a(Parcel parcel) {
        Intrinsics.h(parcel, "parcel");
        String string2 = parcel.readString();
        String string3 = parcel.readString();
        String string4 = parcel.readString();
        String string5 = parcel.readString();
        String string6 = parcel.readString();
        Tag tag = new Tag(string2, string3, string4, string5, string6);
        return tag;
    }

    public final Tag[] b(int n8) {
        return new Tag[n8];
    }
}

