/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.home.bean.OperateItem;
import com.transsion.home.bean.TrendingRespData;
import com.transsion.home.bean.TrendingRespItem;
import com.transsion.moviedetailapi.bean.Pager;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

public final class TrendingRespData$a
implements Parcelable.Creator {
    public final TrendingRespData a(Parcel object) {
        ArrayList<Object> arrayList;
        int n8;
        ArrayList<ArrayList<Object>> arrayList2;
        Object object2 = "parcel";
        Intrinsics.h(object, (String)object2);
        int n9 = ((Parcel)object).readInt();
        int n10 = 0;
        Integer n11 = null;
        if (n9 == 0) {
            arrayList2 = null;
        } else {
            n9 = ((Parcel)object).readInt();
            arrayList2 = new ArrayList<ArrayList<Object>>(n9);
            for (n8 = 0; n8 != n9; ++n8) {
                arrayList = TrendingRespItem.CREATOR.createFromParcel((Parcel)object);
                arrayList2.add(arrayList);
            }
        }
        object2 = (Pager)((Parcel)object).readSerializable();
        n8 = ((Parcel)object).readInt();
        if (n8 == 0) {
            arrayList = null;
        } else {
            n8 = ((Parcel)object).readInt();
            arrayList = new ArrayList<Object>(n8);
            while (n10 != n8) {
                Object t8 = OperateItem.CREATOR.createFromParcel((Parcel)object);
                arrayList.add(t8);
                ++n10;
            }
        }
        n10 = ((Parcel)object).readInt();
        if (n10 != 0) {
            int n12 = ((Parcel)object).readInt();
            n11 = n12;
        }
        object = new TrendingRespData(arrayList2, (Pager)object2, arrayList, n11);
        return object;
    }

    public final TrendingRespData[] b(int n8) {
        return new TrendingRespData[n8];
    }
}

