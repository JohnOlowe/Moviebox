/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.sub.bean.subscription;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.room.sub.bean.subscription.GifInfoFeed;
import kotlin.jvm.internal.Intrinsics;

public final class GifInfoFeed$a
implements Parcelable.Creator {
    public final GifInfoFeed a(Parcel object) {
        Intrinsics.h(object, "parcel");
        String string2 = ((Parcel)object).readString();
        object = ((Parcel)object).readString();
        GifInfoFeed gifInfoFeed = new GifInfoFeed(string2, (String)object);
        return gifInfoFeed;
    }

    public final GifInfoFeed[] b(int n8) {
        return new GifInfoFeed[n8];
    }
}

