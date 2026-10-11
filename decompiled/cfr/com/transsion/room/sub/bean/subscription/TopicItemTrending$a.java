/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.sub.bean.subscription;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.room.sub.bean.subscription.CollectionItemTrending;
import com.transsion.room.sub.bean.subscription.TopicItemTrending;
import com.transsion.room.sub.bean.subscription.VerticalRankItemTrending;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import kotlin.jvm.internal.Intrinsics;

public final class TopicItemTrending$a
implements Parcelable.Creator {
    public final TopicItemTrending a(Parcel parcel) {
        CollectionItemTrending collectionItemTrending;
        Intrinsics.h(parcel, "parcel");
        String string2 = parcel.readString();
        UGCVideo uGCVideo = (UGCVideo)parcel.readSerializable();
        int n8 = parcel.readInt();
        VerticalRankItemTrending verticalRankItemTrending = null;
        if (n8 == 0) {
            n8 = 0;
            collectionItemTrending = null;
        } else {
            collectionItemTrending = (CollectionItemTrending)CollectionItemTrending.CREATOR.createFromParcel(parcel);
        }
        collectionItemTrending = collectionItemTrending;
        int n9 = parcel.readInt();
        if (n9 != 0) {
            verticalRankItemTrending = VerticalRankItemTrending.CREATOR.createFromParcel(parcel);
        }
        verticalRankItemTrending = verticalRankItemTrending;
        TopicItemTrending topicItemTrending = new TopicItemTrending(string2, uGCVideo, collectionItemTrending, verticalRankItemTrending);
        return topicItemTrending;
    }

    public final TopicItemTrending[] b(int n8) {
        return new TopicItemTrending[n8];
    }
}

