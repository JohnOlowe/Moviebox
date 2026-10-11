/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.sub.bean.subscription;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.room.sub.bean.subscription.FeedItem;
import com.transsion.room.sub.bean.subscription.SubscriptionUserFeedData;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

public final class SubscriptionUserFeedData$a
implements Parcelable.Creator {
    public final SubscriptionUserFeedData a(Parcel object) {
        Intrinsics.h(object, "parcel");
        String string2 = ((Parcel)object).readString();
        int n8 = ((Parcel)object).readInt();
        ArrayList arrayList = new ArrayList(n8);
        boolean bl = false;
        for (int i8 = 0; i8 != n8; ++i8) {
            Object t8 = FeedItem.CREATOR.createFromParcel((Parcel)object);
            arrayList.add(t8);
        }
        int n9 = ((Parcel)object).readInt();
        if (n9 != 0) {
            bl = true;
        }
        object = new SubscriptionUserFeedData(string2, arrayList, bl);
        return object;
    }

    public final SubscriptionUserFeedData[] b(int n8) {
        return new SubscriptionUserFeedData[n8];
    }
}

