/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.sub.bean.subscription;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.room.sub.bean.subscription.SubscriptionFlollowersData;
import com.transsion.room.sub.bean.subscription.UserItem;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

public final class SubscriptionFlollowersData$a
implements Parcelable.Creator {
    public final SubscriptionFlollowersData a(Parcel object) {
        Intrinsics.h(object, "parcel");
        String string2 = ((Parcel)object).readString();
        int n8 = ((Parcel)object).readInt();
        ArrayList arrayList = new ArrayList(n8);
        boolean bl = false;
        for (int i8 = 0; i8 != n8; ++i8) {
            Object t8 = UserItem.CREATOR.createFromParcel((Parcel)object);
            arrayList.add(t8);
        }
        int n9 = ((Parcel)object).readInt();
        if (n9 != 0) {
            bl = true;
        }
        object = new SubscriptionFlollowersData(string2, arrayList, bl);
        return object;
    }

    public final SubscriptionFlollowersData[] b(int n8) {
        return new SubscriptionFlollowersData[n8];
    }
}

