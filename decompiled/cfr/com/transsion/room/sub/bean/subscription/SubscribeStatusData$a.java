/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.sub.bean.subscription;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.room.sub.bean.subscription.SubscribeStatusData;
import kotlin.jvm.internal.Intrinsics;

public final class SubscribeStatusData$a
implements Parcelable.Creator {
    /*
     * WARNING - void declaration
     */
    public final SubscribeStatusData a(Parcel parcel) {
        void var3_6;
        Intrinsics.h(parcel, "parcel");
        int bl = parcel.readInt();
        boolean bl2 = false;
        boolean bl3 = true;
        if (bl != 0) {
            boolean bl4 = bl3;
        } else {
            boolean bl5 = false;
        }
        int n8 = parcel.readInt();
        if (n8 != 0) {
            bl2 = bl3;
        }
        SubscribeStatusData subscribeStatusData = new SubscribeStatusData((boolean)var3_6, bl2);
        return subscribeStatusData;
    }

    public final SubscribeStatusData[] b(int n8) {
        return new SubscribeStatusData[n8];
    }
}

