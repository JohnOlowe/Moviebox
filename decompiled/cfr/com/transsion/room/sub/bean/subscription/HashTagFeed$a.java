/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.sub.bean.subscription;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.room.sub.bean.subscription.HashTagFeed;
import kotlin.jvm.internal.Intrinsics;

public final class HashTagFeed$a
implements Parcelable.Creator {
    public final HashTagFeed a(Parcel object) {
        Intrinsics.h(object, "parcel");
        String string2 = ((Parcel)object).readString();
        String string3 = ((Parcel)object).readString();
        String string4 = ((Parcel)object).readString();
        object = ((Parcel)object).readString();
        HashTagFeed hashTagFeed = new HashTagFeed(string2, string3, string4, (String)object);
        return hashTagFeed;
    }

    public final HashTagFeed[] b(int n8) {
        return new HashTagFeed[n8];
    }
}

