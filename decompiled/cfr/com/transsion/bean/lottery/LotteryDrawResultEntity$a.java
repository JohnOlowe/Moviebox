/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.bean.lottery;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.bean.lottery.LotteryDrawResultEntity;
import com.transsion.bean.lottery.LotteryDrawResultEntity$LotteryResultBean;
import kotlin.jvm.internal.Intrinsics;

public final class LotteryDrawResultEntity$a
implements Parcelable.Creator {
    public final LotteryDrawResultEntity a(Parcel object) {
        Intrinsics.h(object, "parcel");
        object = (LotteryDrawResultEntity$LotteryResultBean)LotteryDrawResultEntity$LotteryResultBean.CREATOR.createFromParcel((Parcel)object);
        LotteryDrawResultEntity lotteryDrawResultEntity = new LotteryDrawResultEntity((LotteryDrawResultEntity$LotteryResultBean)object);
        return lotteryDrawResultEntity;
    }

    public final LotteryDrawResultEntity[] b(int n8) {
        return new LotteryDrawResultEntity[n8];
    }
}

