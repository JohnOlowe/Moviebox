/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.bean.lottery;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.bean.lottery.LotteryDrawResultEntity$LotteryResultBean;
import com.transsion.bean.lottery.LotteryUserActivityInfoPriceBean;
import kotlin.jvm.internal.Intrinsics;

public final class LotteryDrawResultEntity$LotteryResultBean$a
implements Parcelable.Creator {
    public final LotteryDrawResultEntity$LotteryResultBean a(Parcel parcel) {
        LotteryDrawResultEntity$LotteryResultBean lotteryDrawResultEntity$LotteryResultBean;
        Parcelable parcelable;
        Intrinsics.h(parcel, "parcel");
        String string2 = parcel.readString();
        String string3 = parcel.readString();
        int n8 = parcel.readInt();
        if (n8 == 0) {
            n8 = 0;
            parcelable = null;
        } else {
            parcelable = (Parcelable)LotteryUserActivityInfoPriceBean.CREATOR.createFromParcel(parcel);
        }
        LotteryUserActivityInfoPriceBean lotteryUserActivityInfoPriceBean = parcelable;
        lotteryUserActivityInfoPriceBean = parcelable;
        String string4 = parcel.readString();
        String string5 = parcel.readString();
        String string6 = parcel.readString();
        String string7 = parcel.readString();
        String string8 = parcel.readString();
        parcelable = lotteryDrawResultEntity$LotteryResultBean;
        lotteryDrawResultEntity$LotteryResultBean = new LotteryDrawResultEntity$LotteryResultBean(string2, string3, lotteryUserActivityInfoPriceBean, string4, string5, string6, string7, string8);
        return lotteryDrawResultEntity$LotteryResultBean;
    }

    public final LotteryDrawResultEntity$LotteryResultBean[] b(int n8) {
        return new LotteryDrawResultEntity$LotteryResultBean[n8];
    }
}

