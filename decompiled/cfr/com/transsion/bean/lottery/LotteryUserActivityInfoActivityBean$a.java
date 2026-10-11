/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.bean.lottery;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.bean.lottery.LotteryUserActivityInfoActivityBean;
import kotlin.jvm.internal.Intrinsics;

public final class LotteryUserActivityInfoActivityBean$a
implements Parcelable.Creator {
    /*
     * Enabled aggressive block sorting
     */
    public final LotteryUserActivityInfoActivityBean a(Parcel parcel) {
        LotteryUserActivityInfoActivityBean lotteryUserActivityInfoActivityBean;
        Object object;
        Intrinsics.h(parcel, "parcel");
        String string2 = parcel.readString();
        String string3 = parcel.readString();
        int n8 = parcel.readInt();
        if (n8 == 0) {
            n8 = 0;
            object = null;
        } else {
            n8 = parcel.readInt();
            object = n8;
        }
        Integer n9 = object;
        String string4 = parcel.readString();
        String string5 = parcel.readString();
        String string6 = parcel.readString();
        String string7 = parcel.readString();
        String string8 = parcel.readString();
        object = lotteryUserActivityInfoActivityBean;
        return new LotteryUserActivityInfoActivityBean(string2, string3, n9, string4, string5, string6, string7, string8);
    }

    public final LotteryUserActivityInfoActivityBean[] b(int n8) {
        return new LotteryUserActivityInfoActivityBean[n8];
    }
}

