/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.sub.bean.subscription;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.room.sub.bean.subscription.CreatorInfoFeed;
import kotlin.jvm.internal.Intrinsics;

public final class CreatorInfoFeed$a
implements Parcelable.Creator {
    /*
     * WARNING - void declaration
     */
    public final CreatorInfoFeed a(Parcel parcel) {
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
        CreatorInfoFeed creatorInfoFeed = new CreatorInfoFeed(string2, string3, string4, (boolean)var6_9);
        return creatorInfoFeed;
    }

    public final CreatorInfoFeed[] b(int n8) {
        return new CreatorInfoFeed[n8];
    }
}

