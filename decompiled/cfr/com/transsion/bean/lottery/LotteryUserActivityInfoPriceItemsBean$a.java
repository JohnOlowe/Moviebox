/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.bean.lottery;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.bean.lottery.LotteryUserActivityInfoPriceItemsBean;
import kotlin.jvm.internal.Intrinsics;

public final class LotteryUserActivityInfoPriceItemsBean$a
implements Parcelable.Creator {
    public final LotteryUserActivityInfoPriceItemsBean a(Parcel object) {
        LotteryUserActivityInfoPriceItemsBean lotteryUserActivityInfoPriceItemsBean;
        Object object2;
        Object object3;
        Integer n8;
        Intrinsics.h(object, "parcel");
        String string2 = ((Parcel)object).readString();
        String string3 = ((Parcel)object).readString();
        String string4 = ((Parcel)object).readString();
        int n9 = ((Parcel)object).readInt();
        Integer n10 = null;
        if (n9 == 0) {
            n8 = null;
        } else {
            n9 = ((Parcel)object).readInt();
            object3 = n9;
            n8 = object3;
        }
        n9 = ((Parcel)object).readInt();
        if (n9 == 0) {
            object2 = null;
        } else {
            n9 = ((Parcel)object).readInt();
            object2 = object3 = Integer.valueOf(n9);
        }
        Object object4 = ((Parcel)object).readString();
        object = ((Parcel)object).readString();
        object3 = lotteryUserActivityInfoPriceItemsBean;
        n10 = n8;
        n8 = object2;
        object2 = object4;
        object4 = object;
        lotteryUserActivityInfoPriceItemsBean = new LotteryUserActivityInfoPriceItemsBean(string2, string3, string4, n10, n8, (String)object2, (String)object);
        return lotteryUserActivityInfoPriceItemsBean;
    }

    public final LotteryUserActivityInfoPriceItemsBean[] b(int n8) {
        return new LotteryUserActivityInfoPriceItemsBean[n8];
    }
}

