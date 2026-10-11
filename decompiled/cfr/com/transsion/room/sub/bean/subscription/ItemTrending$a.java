/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.sub.bean.subscription;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.room.sub.bean.subscription.DisplayMeta;
import com.transsion.room.sub.bean.subscription.ItemTrending;
import com.transsion.room.sub.bean.subscription.TopicItemTrending;
import kotlin.jvm.internal.Intrinsics;

public final class ItemTrending$a
implements Parcelable.Creator {
    public final ItemTrending a(Parcel object) {
        Intrinsics.h(object, "parcel");
        TopicItemTrending topicItemTrending = (TopicItemTrending)TopicItemTrending.CREATOR.createFromParcel((Parcel)object);
        object = (DisplayMeta)DisplayMeta.CREATOR.createFromParcel((Parcel)object);
        ItemTrending itemTrending = new ItemTrending(topicItemTrending, (DisplayMeta)object);
        return itemTrending;
    }

    public final ItemTrending[] b(int n8) {
        return new ItemTrending[n8];
    }
}

