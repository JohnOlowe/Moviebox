/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.sub.bean.subscription;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.room.sub.bean.subscription.HashTagTrending;
import kotlin.jvm.internal.Intrinsics;

public final class HashTagTrending$a
implements Parcelable.Creator {
    public final HashTagTrending a(Parcel object) {
        Intrinsics.h(object, "parcel");
        String string2 = ((Parcel)object).readString();
        String string3 = ((Parcel)object).readString();
        String string4 = ((Parcel)object).readString();
        object = ((Parcel)object).readString();
        HashTagTrending hashTagTrending = new HashTagTrending(string2, string3, string4, (String)object);
        return hashTagTrending;
    }

    public final HashTagTrending[] b(int n8) {
        return new HashTagTrending[n8];
    }
}

