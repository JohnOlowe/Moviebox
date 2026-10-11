/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.bean.ugc;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.home.bean.OperateItem;
import com.transsion.home.bean.ugc.TrendingUGCItem;
import com.transsion.home.bean.ugc.TrendingUGCResponse;
import com.transsion.moviedetailapi.bean.Pager;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

public final class TrendingUGCResponse$a
implements Parcelable.Creator {
    public final TrendingUGCResponse a(Parcel object) {
        Object t8;
        int n8;
        ArrayList arrayList;
        ArrayList arrayList2;
        Object object2 = "parcel";
        Intrinsics.h(object, (String)object2);
        int n9 = ((Parcel)object).readInt();
        int n10 = 0;
        int n11 = 0;
        ArrayList arrayList3 = null;
        if (n9 == 0) {
            arrayList2 = null;
        } else {
            n9 = ((Parcel)object).readInt();
            arrayList2 = new ArrayList(n9);
            arrayList = null;
            for (n8 = 0; n8 != n9; ++n8) {
                t8 = TrendingUGCItem.CREATOR.createFromParcel((Parcel)object);
                arrayList2.add(t8);
            }
        }
        object2 = (Pager)((Parcel)object).readSerializable();
        n8 = ((Parcel)object).readInt();
        if (n8 != 0) {
            n11 = ((Parcel)object).readInt();
            arrayList = new ArrayList(n11);
            while (n10 != n11) {
                t8 = OperateItem.CREATOR.createFromParcel((Parcel)object);
                arrayList.add(t8);
                ++n10;
            }
            arrayList3 = arrayList;
        }
        object = new TrendingUGCResponse(arrayList2, (Pager)object2, arrayList3);
        return object;
    }

    public final TrendingUGCResponse[] b(int n8) {
        return new TrendingUGCResponse[n8];
    }
}

