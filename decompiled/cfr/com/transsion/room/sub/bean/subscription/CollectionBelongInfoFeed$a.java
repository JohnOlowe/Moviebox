/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.sub.bean.subscription;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.room.sub.bean.subscription.CollectionBelongInfoFeed;
import kotlin.jvm.internal.Intrinsics;

public final class CollectionBelongInfoFeed$a
implements Parcelable.Creator {
    public final CollectionBelongInfoFeed a(Parcel parcel) {
        Intrinsics.h(parcel, "parcel");
        String string2 = parcel.readString();
        int n8 = parcel.readInt();
        int n9 = parcel.readInt();
        CollectionBelongInfoFeed collectionBelongInfoFeed = new CollectionBelongInfoFeed(string2, n8, n9);
        return collectionBelongInfoFeed;
    }

    public final CollectionBelongInfoFeed[] b(int n8) {
        return new CollectionBelongInfoFeed[n8];
    }
}

