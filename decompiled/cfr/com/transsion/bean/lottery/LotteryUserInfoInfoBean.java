/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.bean.lottery;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.bean.lottery.LotteryUserActivityInfoUserLotteryBean;
import com.transsion.bean.lottery.LotteryUserInfoInfoBean$a;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class LotteryUserInfoInfoBean
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private final String activityId;
    private final LotteryUserActivityInfoUserLotteryBean userLottery;

    static {
        LotteryUserInfoInfoBean$a lotteryUserInfoInfoBean$a = new LotteryUserInfoInfoBean$a();
        CREATOR = lotteryUserInfoInfoBean$a;
    }

    public LotteryUserInfoInfoBean() {
        this(null, null, 3, null);
    }

    public LotteryUserInfoInfoBean(String string2, LotteryUserActivityInfoUserLotteryBean lotteryUserActivityInfoUserLotteryBean) {
        this.activityId = string2;
        this.userLottery = lotteryUserActivityInfoUserLotteryBean;
    }

    public /* synthetic */ LotteryUserInfoInfoBean(String string2, LotteryUserActivityInfoUserLotteryBean lotteryUserActivityInfoUserLotteryBean, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = null;
        }
        if ((n8 &= 2) != 0) {
            lotteryUserActivityInfoUserLotteryBean = null;
        }
        this(string2, lotteryUserActivityInfoUserLotteryBean);
    }

    public static /* synthetic */ LotteryUserInfoInfoBean copy$default(LotteryUserInfoInfoBean lotteryUserInfoInfoBean, String string2, LotteryUserActivityInfoUserLotteryBean lotteryUserActivityInfoUserLotteryBean, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = lotteryUserInfoInfoBean.activityId;
        }
        if ((n8 &= 2) != 0) {
            lotteryUserActivityInfoUserLotteryBean = lotteryUserInfoInfoBean.userLottery;
        }
        return lotteryUserInfoInfoBean.copy(string2, lotteryUserActivityInfoUserLotteryBean);
    }

    public final String component1() {
        return this.activityId;
    }

    public final LotteryUserActivityInfoUserLotteryBean component2() {
        return this.userLottery;
    }

    public final LotteryUserInfoInfoBean copy(String string2, LotteryUserActivityInfoUserLotteryBean lotteryUserActivityInfoUserLotteryBean) {
        LotteryUserInfoInfoBean lotteryUserInfoInfoBean = new LotteryUserInfoInfoBean(string2, lotteryUserActivityInfoUserLotteryBean);
        return lotteryUserInfoInfoBean;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof LotteryUserInfoInfoBean;
        if (!bl2) {
            return false;
        }
        object = (LotteryUserInfoInfoBean)object;
        Object object2 = this.activityId;
        String string2 = ((LotteryUserInfoInfoBean)object).activityId;
        bl2 = Intrinsics.c(object2, string2);
        if (!bl2) {
            return false;
        }
        object2 = this.userLottery;
        object = ((LotteryUserInfoInfoBean)object).userLottery;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final String getActivityId() {
        return this.activityId;
    }

    public final LotteryUserActivityInfoUserLotteryBean getUserLottery() {
        return this.userLottery;
    }

    public int hashCode() {
        int n8;
        String string2 = this.activityId;
        int n9 = 0;
        if (string2 == null) {
            n8 = 0;
            string2 = null;
        } else {
            n8 = string2.hashCode();
        }
        n8 *= 31;
        LotteryUserActivityInfoUserLotteryBean lotteryUserActivityInfoUserLotteryBean = this.userLottery;
        if (lotteryUserActivityInfoUserLotteryBean != null) {
            n9 = lotteryUserActivityInfoUserLotteryBean.hashCode();
        }
        return n8 + n9;
    }

    public String toString() {
        String string2 = this.activityId;
        LotteryUserActivityInfoUserLotteryBean lotteryUserActivityInfoUserLotteryBean = this.userLottery;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("LotteryUserInfoInfoBean(activityId=");
        stringBuilder.append(string2);
        stringBuilder.append(", userLottery=");
        stringBuilder.append(lotteryUserActivityInfoUserLotteryBean);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        Object object = this.activityId;
        parcel.writeString((String)object);
        object = this.userLottery;
        if (object == null) {
            n8 = 0;
            parcel.writeInt(0);
        } else {
            int n9 = 1;
            parcel.writeInt(n9);
            ((LotteryUserActivityInfoUserLotteryBean)object).writeToParcel(parcel, n8);
        }
    }
}

