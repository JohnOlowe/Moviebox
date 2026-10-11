/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.sub.bean.subscription;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.room.sub.bean.subscription.CollectionBelongInfoFeed;
import com.transsion.room.sub.bean.subscription.CoverInfoFeed;
import com.transsion.room.sub.bean.subscription.CreatorInfoFeed;
import com.transsion.room.sub.bean.subscription.FeedItem;
import com.transsion.room.sub.bean.subscription.HashTagFeed;
import com.transsion.room.sub.bean.subscription.InteractiveInfoFeed;
import com.transsion.room.sub.bean.subscription.OperatingInfoFeed;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

public final class FeedItem$a
implements Parcelable.Creator {
    public final FeedItem a(Parcel parcel) {
        Object object;
        Object object2 = parcel;
        Object object3 = "parcel";
        Intrinsics.h(parcel, (String)object3);
        String string2 = parcel.readString();
        String string3 = parcel.readString();
        String string4 = parcel.readString();
        int n8 = parcel.readInt();
        Object object4 = null;
        if (n8 == 0) {
            n8 = 0;
            object3 = null;
        } else {
            object3 = CoverInfoFeed.CREATOR.createFromParcel(parcel);
        }
        Object object5 = object3;
        object5 = (CoverInfoFeed)object3;
        n8 = parcel.readInt();
        if (n8 == 0) {
            n8 = 0;
            object3 = null;
        } else {
            object3 = CreatorInfoFeed.CREATOR.createFromParcel((Parcel)object2);
        }
        Object object6 = object3;
        object6 = (CreatorInfoFeed)object3;
        String string5 = parcel.readString();
        ArrayList<String> arrayList = parcel.createStringArrayList();
        int n9 = parcel.readInt();
        String string6 = parcel.readString();
        String string7 = parcel.readString();
        n8 = parcel.readInt();
        ArrayList arrayList2 = new ArrayList(n8);
        Object object7 = null;
        for (int i8 = 0; i8 != n8; ++i8) {
            object = HashTagFeed.CREATOR.createFromParcel((Parcel)object2);
            arrayList2.add(object);
        }
        n8 = parcel.readInt();
        if (n8 == 0) {
            n8 = 0;
            object3 = null;
        } else {
            object3 = InteractiveInfoFeed.CREATOR.createFromParcel((Parcel)object2);
        }
        object7 = object3;
        object7 = (InteractiveInfoFeed)object3;
        object = parcel.readString();
        n8 = parcel.readInt();
        if (n8 == 0) {
            n8 = 0;
            object3 = null;
        } else {
            object3 = CollectionBelongInfoFeed.CREATOR.createFromParcel((Parcel)object2);
        }
        Object object8 = object3;
        object8 = (CollectionBelongInfoFeed)object3;
        String string8 = parcel.readString();
        String string9 = parcel.readString();
        ArrayList<String> arrayList3 = parcel.createStringArrayList();
        String string10 = parcel.readString();
        n8 = parcel.readInt();
        if (n8 != 0) {
            object3 = OperatingInfoFeed.CREATOR;
            object4 = object3.createFromParcel((Parcel)object2);
        }
        OperatingInfoFeed operatingInfoFeed = object4;
        operatingInfoFeed = (OperatingInfoFeed)object4;
        object4 = object2;
        object2 = new FeedItem(string2, string3, string4, (CoverInfoFeed)object5, (CreatorInfoFeed)object6, string5, arrayList, n9, string6, string7, arrayList2, (InteractiveInfoFeed)object7, (String)object, (CollectionBelongInfoFeed)object8, string8, string9, arrayList3, string10, operatingInfoFeed);
        return object2;
    }

    public final FeedItem[] b(int n8) {
        return new FeedItem[n8];
    }
}

