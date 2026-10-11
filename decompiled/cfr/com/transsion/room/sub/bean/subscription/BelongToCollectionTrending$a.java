/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.sub.bean.subscription;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.room.sub.bean.subscription.BelongToCollectionTrending;
import kotlin.jvm.internal.Intrinsics;

public final class BelongToCollectionTrending$a
implements Parcelable.Creator {
    public final BelongToCollectionTrending a(Parcel parcel) {
        Intrinsics.h(parcel, "parcel");
        String string2 = parcel.readString();
        int n8 = parcel.readInt();
        int n9 = parcel.readInt();
        BelongToCollectionTrending belongToCollectionTrending = new BelongToCollectionTrending(string2, n8, n9);
        return belongToCollectionTrending;
    }

    public final BelongToCollectionTrending[] b(int n8) {
        return new BelongToCollectionTrending[n8];
    }
}

