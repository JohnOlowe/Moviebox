/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.bean.lottery;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.bean.lottery.LotteryUserActivityInfoUserLotteryBean;
import kotlin.jvm.internal.Intrinsics;

public final class LotteryUserActivityInfoUserLotteryBean$a
implements Parcelable.Creator {
    public final LotteryUserActivityInfoUserLotteryBean a(Parcel object) {
        LotteryUserActivityInfoUserLotteryBean lotteryUserActivityInfoUserLotteryBean;
        Object object2;
        Integer n8;
        Integer n9;
        Object object3;
        Integer n10;
        Intrinsics.h(object, "parcel");
        int n11 = ((Parcel)object).readInt();
        Integer n12 = null;
        if (n11 == 0) {
            n10 = null;
        } else {
            n11 = ((Parcel)object).readInt();
            object3 = n11;
            n10 = object3;
        }
        n11 = ((Parcel)object).readInt();
        if (n11 == 0) {
            n9 = null;
        } else {
            n11 = ((Parcel)object).readInt();
            object3 = n11;
            n9 = object3;
        }
        n11 = ((Parcel)object).readInt();
        if (n11 == 0) {
            n8 = null;
        } else {
            n11 = ((Parcel)object).readInt();
            object3 = n11;
            n8 = object3;
        }
        n11 = ((Parcel)object).readInt();
        if (n11 == 0) {
            object2 = null;
        } else {
            n11 = ((Parcel)object).readInt();
            object2 = object3 = Integer.valueOf(n11);
        }
        n11 = ((Parcel)object).readInt();
        if (n11 == 0) {
            boolean bl = false;
            object = null;
        } else {
            int n13 = ((Parcel)object).readInt();
            if (n13) {
                n13 = 1;
            } else {
                n13 = 0;
                object = null;
            }
            object = n13 != 0;
        }
        object3 = lotteryUserActivityInfoUserLotteryBean;
        n12 = n10;
        n10 = n9;
        n9 = n8;
        n8 = object2;
        object2 = object;
        lotteryUserActivityInfoUserLotteryBean = new LotteryUserActivityInfoUserLotteryBean(n12, n10, n9, n8, (Boolean)object);
        return lotteryUserActivityInfoUserLotteryBean;
    }

    public final LotteryUserActivityInfoUserLotteryBean[] b(int n8) {
        return new LotteryUserActivityInfoUserLotteryBean[n8];
    }
}

