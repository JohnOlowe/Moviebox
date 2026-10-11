/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.sub.bean.subscription;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.room.sub.bean.subscription.GifTrending;
import kotlin.jvm.internal.Intrinsics;

public final class GifTrending$a
implements Parcelable.Creator {
    public final GifTrending a(Parcel object) {
        Intrinsics.h(object, "parcel");
        String string2 = ((Parcel)object).readString();
        object = ((Parcel)object).readString();
        GifTrending gifTrending = new GifTrending(string2, (String)object);
        return gifTrending;
    }

    public final GifTrending[] b(int n8) {
        return new GifTrending[n8];
    }
}

