/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.sub.bean.subscription;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.room.sub.bean.subscription.ItemTrending;
import com.transsion.room.sub.bean.subscription.PagerTrending;
import com.transsion.room.sub.bean.subscription.UgcTrendingHomeBean;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public final class UgcTrendingHomeBean$a
implements Parcelable.Creator {
    public final UgcTrendingHomeBean a(Parcel object) {
        Intrinsics.h(object, "parcel");
        PagerTrending pagerTrending = (PagerTrending)PagerTrending.CREATOR.createFromParcel((Parcel)object);
        int n8 = ((Parcel)object).readInt();
        if (n8 == 0) {
            object = null;
        } else {
            n8 = ((Parcel)object).readInt();
            ArrayList arrayList = new ArrayList(n8);
            for (int i8 = 0; i8 != n8; ++i8) {
                Object t8 = ItemTrending.CREATOR.createFromParcel((Parcel)object);
                arrayList.add(t8);
            }
            object = arrayList;
        }
        UgcTrendingHomeBean ugcTrendingHomeBean = new UgcTrendingHomeBean(pagerTrending, (List)object);
        return ugcTrendingHomeBean;
    }

    public final UgcTrendingHomeBean[] b(int n8) {
        return new UgcTrendingHomeBean[n8];
    }
}

