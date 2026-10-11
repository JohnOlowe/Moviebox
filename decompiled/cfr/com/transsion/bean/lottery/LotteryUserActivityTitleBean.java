/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.bean.lottery;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.bean.lottery.LotteryUserActivityHighlightTextTitleBean;
import com.transsion.bean.lottery.LotteryUserActivityTitleBean$a;
import kotlin.jvm.internal.Intrinsics;

public final class LotteryUserActivityTitleBean
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private final LotteryUserActivityHighlightTextTitleBean firstTitle;
    private final LotteryUserActivityHighlightTextTitleBean secondTitle;

    static {
        LotteryUserActivityTitleBean$a lotteryUserActivityTitleBean$a = new LotteryUserActivityTitleBean$a();
        CREATOR = lotteryUserActivityTitleBean$a;
    }

    public LotteryUserActivityTitleBean(LotteryUserActivityHighlightTextTitleBean lotteryUserActivityHighlightTextTitleBean, LotteryUserActivityHighlightTextTitleBean lotteryUserActivityHighlightTextTitleBean2) {
        this.firstTitle = lotteryUserActivityHighlightTextTitleBean;
        this.secondTitle = lotteryUserActivityHighlightTextTitleBean2;
    }

    public static /* synthetic */ LotteryUserActivityTitleBean copy$default(LotteryUserActivityTitleBean lotteryUserActivityTitleBean, LotteryUserActivityHighlightTextTitleBean lotteryUserActivityHighlightTextTitleBean, LotteryUserActivityHighlightTextTitleBean lotteryUserActivityHighlightTextTitleBean2, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            lotteryUserActivityHighlightTextTitleBean = lotteryUserActivityTitleBean.firstTitle;
        }
        if ((n8 &= 2) != 0) {
            lotteryUserActivityHighlightTextTitleBean2 = lotteryUserActivityTitleBean.secondTitle;
        }
        return lotteryUserActivityTitleBean.copy(lotteryUserActivityHighlightTextTitleBean, lotteryUserActivityHighlightTextTitleBean2);
    }

    public final LotteryUserActivityHighlightTextTitleBean component1() {
        return this.firstTitle;
    }

    public final LotteryUserActivityHighlightTextTitleBean component2() {
        return this.secondTitle;
    }

    public final LotteryUserActivityTitleBean copy(LotteryUserActivityHighlightTextTitleBean lotteryUserActivityHighlightTextTitleBean, LotteryUserActivityHighlightTextTitleBean lotteryUserActivityHighlightTextTitleBean2) {
        LotteryUserActivityTitleBean lotteryUserActivityTitleBean = new LotteryUserActivityTitleBean(lotteryUserActivityHighlightTextTitleBean, lotteryUserActivityHighlightTextTitleBean2);
        return lotteryUserActivityTitleBean;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof LotteryUserActivityTitleBean;
        if (!bl2) {
            return false;
        }
        object = (LotteryUserActivityTitleBean)object;
        LotteryUserActivityHighlightTextTitleBean lotteryUserActivityHighlightTextTitleBean = this.firstTitle;
        LotteryUserActivityHighlightTextTitleBean lotteryUserActivityHighlightTextTitleBean2 = ((LotteryUserActivityTitleBean)object).firstTitle;
        bl2 = Intrinsics.c(lotteryUserActivityHighlightTextTitleBean, lotteryUserActivityHighlightTextTitleBean2);
        if (!bl2) {
            return false;
        }
        lotteryUserActivityHighlightTextTitleBean = this.secondTitle;
        object = ((LotteryUserActivityTitleBean)object).secondTitle;
        boolean bl3 = Intrinsics.c(lotteryUserActivityHighlightTextTitleBean, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final LotteryUserActivityHighlightTextTitleBean getFirstTitle() {
        return this.firstTitle;
    }

    public final LotteryUserActivityHighlightTextTitleBean getSecondTitle() {
        return this.secondTitle;
    }

    public int hashCode() {
        int n8;
        LotteryUserActivityHighlightTextTitleBean lotteryUserActivityHighlightTextTitleBean = this.firstTitle;
        int n9 = 0;
        if (lotteryUserActivityHighlightTextTitleBean == null) {
            n8 = 0;
            lotteryUserActivityHighlightTextTitleBean = null;
        } else {
            n8 = lotteryUserActivityHighlightTextTitleBean.hashCode();
        }
        n8 *= 31;
        LotteryUserActivityHighlightTextTitleBean lotteryUserActivityHighlightTextTitleBean2 = this.secondTitle;
        if (lotteryUserActivityHighlightTextTitleBean2 != null) {
            n9 = lotteryUserActivityHighlightTextTitleBean2.hashCode();
        }
        return n8 + n9;
    }

    public String toString() {
        LotteryUserActivityHighlightTextTitleBean lotteryUserActivityHighlightTextTitleBean = this.firstTitle;
        LotteryUserActivityHighlightTextTitleBean lotteryUserActivityHighlightTextTitleBean2 = this.secondTitle;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("LotteryUserActivityTitleBean(firstTitle=");
        stringBuilder.append(lotteryUserActivityHighlightTextTitleBean);
        stringBuilder.append(", secondTitle=");
        stringBuilder.append(lotteryUserActivityHighlightTextTitleBean2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        LotteryUserActivityHighlightTextTitleBean lotteryUserActivityHighlightTextTitleBean = this.firstTitle;
        int n9 = 1;
        if (lotteryUserActivityHighlightTextTitleBean == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            lotteryUserActivityHighlightTextTitleBean.writeToParcel(parcel, n8);
        }
        lotteryUserActivityHighlightTextTitleBean = this.secondTitle;
        if (lotteryUserActivityHighlightTextTitleBean == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            lotteryUserActivityHighlightTextTitleBean.writeToParcel(parcel, n8);
        }
    }
}

