/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.bean.lottery;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.bean.lottery.LotteryUserActivityInfoUserLotteryBean$a;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class LotteryUserActivityInfoUserLotteryBean
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private final Boolean existClaimPrice;
    private final Integer remain;
    private final Integer todayRemain;
    private final Integer totalAcquire;
    private final Integer totalConsume;

    static {
        LotteryUserActivityInfoUserLotteryBean$a lotteryUserActivityInfoUserLotteryBean$a = new LotteryUserActivityInfoUserLotteryBean$a();
        CREATOR = lotteryUserActivityInfoUserLotteryBean$a;
    }

    public LotteryUserActivityInfoUserLotteryBean() {
        this(null, null, null, null, null, 31, null);
    }

    public LotteryUserActivityInfoUserLotteryBean(Integer n8, Integer n9, Integer n10, Integer n11, Boolean bl) {
        this.remain = n8;
        this.todayRemain = n9;
        this.totalAcquire = n10;
        this.totalConsume = n11;
        this.existClaimPrice = bl;
    }

    public /* synthetic */ LotteryUserActivityInfoUserLotteryBean(Integer object, Integer object2, Integer n8, Integer n9, Boolean comparable, int n10, DefaultConstructorMarker object3) {
        Boolean bl;
        int n11 = n10 & 1;
        if (n11 != 0) {
            n11 = 0;
            object3 = null;
        } else {
            object3 = object;
        }
        int n12 = n10 & 2;
        Object object4 = n12 != 0 ? null : object2;
        n12 = n10 & 4;
        Integer n13 = n12 != 0 ? null : n8;
        n12 = n10 & 8;
        Integer n14 = n12 != 0 ? null : n9;
        n12 = n10 & 0x10;
        if (n12 != 0) {
            n10 = 0;
            bl = null;
        } else {
            bl = comparable;
        }
        object = this;
        object2 = object3;
        n8 = object4;
        n9 = n13;
        comparable = n14;
        this((Integer)object3, (Integer)object4, n13, n14, bl);
    }

    public static /* synthetic */ LotteryUserActivityInfoUserLotteryBean copy$default(LotteryUserActivityInfoUserLotteryBean lotteryUserActivityInfoUserLotteryBean, Integer n8, Integer object, Integer n9, Integer object2, Boolean comparable, int n10, Object object3) {
        int n11 = n10 & 1;
        if (n11 != 0) {
            n8 = lotteryUserActivityInfoUserLotteryBean.remain;
        }
        if ((n11 = n10 & 2) != 0) {
            object = lotteryUserActivityInfoUserLotteryBean.todayRemain;
        }
        object3 = object;
        int n12 = n10 & 4;
        if (n12 != 0) {
            n9 = lotteryUserActivityInfoUserLotteryBean.totalAcquire;
        }
        Integer n13 = n9;
        n12 = n10 & 8;
        if (n12 != 0) {
            object2 = lotteryUserActivityInfoUserLotteryBean.totalConsume;
        }
        Integer n14 = object2;
        n12 = n10 & 0x10;
        if (n12 != 0) {
            comparable = lotteryUserActivityInfoUserLotteryBean.existClaimPrice;
        }
        Boolean bl = comparable;
        object = lotteryUserActivityInfoUserLotteryBean;
        n9 = n8;
        object2 = object3;
        comparable = n13;
        object3 = bl;
        return lotteryUserActivityInfoUserLotteryBean.copy(n8, (Integer)object2, n13, n14, bl);
    }

    public final Integer component1() {
        return this.remain;
    }

    public final Integer component2() {
        return this.todayRemain;
    }

    public final Integer component3() {
        return this.totalAcquire;
    }

    public final Integer component4() {
        return this.totalConsume;
    }

    public final Boolean component5() {
        return this.existClaimPrice;
    }

    public final LotteryUserActivityInfoUserLotteryBean copy(Integer n8, Integer n9, Integer n10, Integer n11, Boolean bl) {
        LotteryUserActivityInfoUserLotteryBean lotteryUserActivityInfoUserLotteryBean = new LotteryUserActivityInfoUserLotteryBean(n8, n9, n10, n11, bl);
        return lotteryUserActivityInfoUserLotteryBean;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof LotteryUserActivityInfoUserLotteryBean;
        if (!bl2) {
            return false;
        }
        object = (LotteryUserActivityInfoUserLotteryBean)object;
        Comparable<Integer> comparable = this.remain;
        Integer n8 = ((LotteryUserActivityInfoUserLotteryBean)object).remain;
        bl2 = Intrinsics.c(comparable, n8);
        if (!bl2) {
            return false;
        }
        comparable = this.todayRemain;
        n8 = ((LotteryUserActivityInfoUserLotteryBean)object).todayRemain;
        bl2 = Intrinsics.c(comparable, n8);
        if (!bl2) {
            return false;
        }
        comparable = this.totalAcquire;
        n8 = ((LotteryUserActivityInfoUserLotteryBean)object).totalAcquire;
        bl2 = Intrinsics.c(comparable, n8);
        if (!bl2) {
            return false;
        }
        comparable = this.totalConsume;
        n8 = ((LotteryUserActivityInfoUserLotteryBean)object).totalConsume;
        bl2 = Intrinsics.c(comparable, n8);
        if (!bl2) {
            return false;
        }
        comparable = this.existClaimPrice;
        object = ((LotteryUserActivityInfoUserLotteryBean)object).existClaimPrice;
        boolean bl3 = Intrinsics.c(comparable, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final Boolean getExistClaimPrice() {
        return this.existClaimPrice;
    }

    public final Integer getRemain() {
        return this.remain;
    }

    public final Integer getTodayRemain() {
        return this.todayRemain;
    }

    public final Integer getTotalAcquire() {
        return this.totalAcquire;
    }

    public final Integer getTotalConsume() {
        return this.totalConsume;
    }

    public int hashCode() {
        int n8;
        int n9;
        Integer n10 = this.remain;
        int n11 = 0;
        if (n10 == null) {
            n9 = 0;
            n10 = null;
        } else {
            n9 = ((Object)n10).hashCode();
        }
        n9 *= 31;
        Comparable<Integer> comparable = this.todayRemain;
        if (comparable == null) {
            n8 = 0;
            comparable = null;
        } else {
            n8 = comparable.hashCode();
        }
        n9 = (n9 + n8) * 31;
        comparable = this.totalAcquire;
        if (comparable == null) {
            n8 = 0;
            comparable = null;
        } else {
            n8 = comparable.hashCode();
        }
        n9 = (n9 + n8) * 31;
        comparable = this.totalConsume;
        if (comparable == null) {
            n8 = 0;
            comparable = null;
        } else {
            n8 = comparable.hashCode();
        }
        n9 = (n9 + n8) * 31;
        comparable = this.existClaimPrice;
        if (comparable != null) {
            n11 = comparable.hashCode();
        }
        return n9 + n11;
    }

    public String toString() {
        Integer n8 = this.remain;
        Integer n9 = this.todayRemain;
        Integer n10 = this.totalAcquire;
        Integer n11 = this.totalConsume;
        Boolean bl = this.existClaimPrice;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("LotteryUserActivityInfoUserLotteryBean(remain=");
        stringBuilder.append(n8);
        stringBuilder.append(", todayRemain=");
        stringBuilder.append(n9);
        stringBuilder.append(", totalAcquire=");
        stringBuilder.append(n10);
        stringBuilder.append(", totalConsume=");
        stringBuilder.append(n11);
        stringBuilder.append(", existClaimPrice=");
        stringBuilder.append(bl);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        Comparable<Integer> comparable = this.remain;
        int n9 = 1;
        if (comparable == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            n8 = (Integer)comparable;
            parcel.writeInt(n8);
        }
        comparable = this.todayRemain;
        if (comparable == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            n8 = (Integer)comparable;
            parcel.writeInt(n8);
        }
        comparable = this.totalAcquire;
        if (comparable == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            n8 = (Integer)comparable;
            parcel.writeInt(n8);
        }
        comparable = this.totalConsume;
        if (comparable == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            n8 = (Integer)comparable;
            parcel.writeInt(n8);
        }
        comparable = this.existClaimPrice;
        if (comparable == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            n8 = ((Boolean)comparable).booleanValue() ? 1 : 0;
            parcel.writeInt(n8);
        }
    }
}

