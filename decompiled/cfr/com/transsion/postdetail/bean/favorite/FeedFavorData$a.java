/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.bean.favorite;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.postdetail.bean.favorite.FeedFavorData;
import com.transsion.postdetail.bean.favorite.Pager;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public final class FeedFavorData$a
implements Parcelable.Creator {
    public final FeedFavorData a(Parcel object) {
        Intrinsics.h(object, "parcel");
        Pager pager = (Pager)Pager.CREATOR.createFromParcel((Parcel)object);
        int n8 = ((Parcel)object).readInt();
        if (n8 == 0) {
            object = null;
        } else {
            n8 = ((Parcel)object).readInt();
            ArrayList<Serializable> arrayList = new ArrayList<Serializable>(n8);
            for (int i8 = 0; i8 != n8; ++i8) {
                Serializable serializable = ((Parcel)object).readSerializable();
                arrayList.add(serializable);
            }
            object = arrayList;
        }
        FeedFavorData feedFavorData = new FeedFavorData(pager, (List)object);
        return feedFavorData;
    }

    public final FeedFavorData[] b(int n8) {
        return new FeedFavorData[n8];
    }
}

