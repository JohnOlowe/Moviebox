/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.bean.lottery;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.bean.lottery.LotteryUserActivityInfoUserLotteryBean;
import com.transsion.bean.lottery.LotteryUserInfoInfoBean;
import kotlin.jvm.internal.Intrinsics;

public final class LotteryUserInfoInfoBean$a
implements Parcelable.Creator {
    public final LotteryUserInfoInfoBean a(Parcel object) {
        Intrinsics.h(object, "parcel");
        String string2 = ((Parcel)object).readString();
        int n8 = ((Parcel)object).readInt();
        if (n8 == 0) {
            object = null;
        } else {
            Parcelable.Creator creator = LotteryUserActivityInfoUserLotteryBean.CREATOR;
            object = creator.createFromParcel((Parcel)object);
        }
        object = (LotteryUserActivityInfoUserLotteryBean)object;
        LotteryUserInfoInfoBean lotteryUserInfoInfoBean = new LotteryUserInfoInfoBean(string2, (LotteryUserActivityInfoUserLotteryBean)object);
        return lotteryUserInfoInfoBean;
    }

    public final LotteryUserInfoInfoBean[] b(int n8) {
        return new LotteryUserInfoInfoBean[n8];
    }
}

