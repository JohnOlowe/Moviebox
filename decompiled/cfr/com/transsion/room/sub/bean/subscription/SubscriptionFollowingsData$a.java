/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.sub.bean.subscription;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.room.sub.bean.subscription.SubscriptionFollowingsData;
import com.transsion.room.sub.bean.subscription.UserInfoFollowings;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

public final class SubscriptionFollowingsData$a
implements Parcelable.Creator {
    public final SubscriptionFollowingsData a(Parcel object) {
        ArrayList arrayList;
        Intrinsics.h(object, "parcel");
        String string2 = ((Parcel)object).readString();
        int n8 = ((Parcel)object).readInt();
        boolean bl = false;
        if (n8 == 0) {
            n8 = 0;
            arrayList = null;
        } else {
            n8 = ((Parcel)object).readInt();
            ArrayList arrayList2 = new ArrayList(n8);
            for (int i8 = 0; i8 != n8; ++i8) {
                Object t8 = UserInfoFollowings.CREATOR.createFromParcel((Parcel)object);
                arrayList2.add(t8);
            }
            arrayList = arrayList2;
        }
        int n9 = ((Parcel)object).readInt();
        if (n9 != 0) {
            bl = true;
        }
        object = new SubscriptionFollowingsData(string2, arrayList, bl);
        return object;
    }

    public final SubscriptionFollowingsData[] b(int n8) {
        return new SubscriptionFollowingsData[n8];
    }
}

