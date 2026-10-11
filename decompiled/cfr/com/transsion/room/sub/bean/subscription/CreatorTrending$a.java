/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.sub.bean.subscription;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.room.sub.bean.subscription.CreatorTrending;
import kotlin.jvm.internal.Intrinsics;

public final class CreatorTrending$a
implements Parcelable.Creator {
    /*
     * WARNING - void declaration
     */
    public final CreatorTrending a(Parcel parcel) {
        void var6_9;
        Intrinsics.h(parcel, "parcel");
        String string2 = parcel.readString();
        String string3 = parcel.readString();
        String string4 = parcel.readString();
        int bl = parcel.readInt();
        if (bl != 0) {
            boolean bl2 = true;
        } else {
            boolean bl3 = false;
            parcel = null;
        }
        CreatorTrending creatorTrending = new CreatorTrending(string2, string3, string4, (boolean)var6_9);
        return creatorTrending;
    }

    public final CreatorTrending[] b(int n8) {
        return new CreatorTrending[n8];
    }
}

