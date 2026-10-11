/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.sub.bean.subscription;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.room.sub.bean.subscription.SubscriptionFeedBean;
import java.io.Serializable;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

public final class SubscriptionFeedBean$a
implements Parcelable.Creator {
    public final SubscriptionFeedBean a(Parcel object) {
        ArrayList<Serializable> arrayList;
        Intrinsics.h(object, "parcel");
        String string2 = ((Parcel)object).readString();
        int n8 = ((Parcel)object).readInt();
        boolean bl = false;
        if (n8 == 0) {
            n8 = 0;
            arrayList = null;
        } else {
            n8 = ((Parcel)object).readInt();
            ArrayList<Serializable> arrayList2 = new ArrayList<Serializable>(n8);
            for (int i8 = 0; i8 != n8; ++i8) {
                Serializable serializable = ((Parcel)object).readSerializable();
                arrayList2.add(serializable);
            }
            arrayList = arrayList2;
        }
        int n9 = ((Parcel)object).readInt();
        if (n9 != 0) {
            bl = true;
        }
        object = new SubscriptionFeedBean(string2, arrayList, bl);
        return object;
    }

    public final SubscriptionFeedBean[] b(int n8) {
        return new SubscriptionFeedBean[n8];
    }
}

