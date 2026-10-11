/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.bean.lottery;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.bean.lottery.LotteryDrawResultEntity$LotteryResultBean;
import com.transsion.bean.lottery.LotteryDrawResultEntity$a;
import kotlin.jvm.internal.Intrinsics;

public final class LotteryDrawResultEntity
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private final LotteryDrawResultEntity$LotteryResultBean result;

    static {
        LotteryDrawResultEntity$a lotteryDrawResultEntity$a = new LotteryDrawResultEntity$a();
        CREATOR = lotteryDrawResultEntity$a;
    }

    public LotteryDrawResultEntity(LotteryDrawResultEntity$LotteryResultBean lotteryDrawResultEntity$LotteryResultBean) {
        Intrinsics.h(lotteryDrawResultEntity$LotteryResultBean, "result");
        this.result = lotteryDrawResultEntity$LotteryResultBean;
    }

    public static /* synthetic */ LotteryDrawResultEntity copy$default(LotteryDrawResultEntity lotteryDrawResultEntity, LotteryDrawResultEntity$LotteryResultBean lotteryDrawResultEntity$LotteryResultBean, int n8, Object object) {
        if ((n8 &= 1) != 0) {
            lotteryDrawResultEntity$LotteryResultBean = lotteryDrawResultEntity.result;
        }
        return lotteryDrawResultEntity.copy(lotteryDrawResultEntity$LotteryResultBean);
    }

    public final LotteryDrawResultEntity$LotteryResultBean component1() {
        return this.result;
    }

    public final LotteryDrawResultEntity copy(LotteryDrawResultEntity$LotteryResultBean lotteryDrawResultEntity$LotteryResultBean) {
        Intrinsics.h(lotteryDrawResultEntity$LotteryResultBean, "result");
        LotteryDrawResultEntity lotteryDrawResultEntity = new LotteryDrawResultEntity(lotteryDrawResultEntity$LotteryResultBean);
        return lotteryDrawResultEntity;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof LotteryDrawResultEntity;
        if (!bl2) {
            return false;
        }
        object = (LotteryDrawResultEntity)object;
        LotteryDrawResultEntity$LotteryResultBean lotteryDrawResultEntity$LotteryResultBean = this.result;
        object = ((LotteryDrawResultEntity)object).result;
        boolean bl3 = Intrinsics.c(lotteryDrawResultEntity$LotteryResultBean, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final LotteryDrawResultEntity$LotteryResultBean getResult() {
        return this.result;
    }

    public int hashCode() {
        return this.result.hashCode();
    }

    public String toString() {
        LotteryDrawResultEntity$LotteryResultBean lotteryDrawResultEntity$LotteryResultBean = this.result;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("LotteryDrawResultEntity(result=");
        stringBuilder.append(lotteryDrawResultEntity$LotteryResultBean);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        this.result.writeToParcel(parcel, n8);
    }
}

