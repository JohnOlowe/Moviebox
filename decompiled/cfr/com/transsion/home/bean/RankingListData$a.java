/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.home.bean.RankingListData;
import com.transsion.home.bean.RankingListItem;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public final class RankingListData$a
implements Parcelable.Creator {
    public final RankingListData a(Parcel object) {
        Object object2;
        Object object3 = "parcel";
        Intrinsics.h(object, (String)object3);
        int n8 = ((Parcel)object).readInt();
        if (n8 == 0) {
            n8 = 0;
            object3 = null;
        } else {
            n8 = ((Parcel)object).readInt();
            object2 = new ArrayList(n8);
            for (int i8 = 0; i8 != n8; ++i8) {
                Object t8 = RankingListItem.CREATOR.createFromParcel((Parcel)object);
                ((ArrayList)object2).add(t8);
            }
            object3 = object2;
        }
        object = ((Parcel)object).readString();
        object2 = new RankingListData((List)object3, (String)object);
        return object2;
    }

    public final RankingListData[] b(int n8) {
        return new RankingListData[n8];
    }
}

