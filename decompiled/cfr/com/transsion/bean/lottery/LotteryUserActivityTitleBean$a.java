/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.bean.lottery;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.bean.lottery.LotteryUserActivityHighlightTextTitleBean;
import com.transsion.bean.lottery.LotteryUserActivityTitleBean;
import kotlin.jvm.internal.Intrinsics;

public final class LotteryUserActivityTitleBean$a
implements Parcelable.Creator {
    public final LotteryUserActivityTitleBean a(Parcel parcel) {
        LotteryUserActivityHighlightTextTitleBean lotteryUserActivityHighlightTextTitleBean;
        Intrinsics.h(parcel, "parcel");
        int n8 = parcel.readInt();
        LotteryUserActivityHighlightTextTitleBean lotteryUserActivityHighlightTextTitleBean2 = null;
        if (n8 == 0) {
            n8 = 0;
            lotteryUserActivityHighlightTextTitleBean = null;
        } else {
            lotteryUserActivityHighlightTextTitleBean = (LotteryUserActivityHighlightTextTitleBean)LotteryUserActivityHighlightTextTitleBean.CREATOR.createFromParcel(parcel);
        }
        lotteryUserActivityHighlightTextTitleBean = lotteryUserActivityHighlightTextTitleBean;
        int n9 = parcel.readInt();
        if (n9 != 0) {
            lotteryUserActivityHighlightTextTitleBean2 = LotteryUserActivityHighlightTextTitleBean.CREATOR.createFromParcel(parcel);
        }
        lotteryUserActivityHighlightTextTitleBean2 = lotteryUserActivityHighlightTextTitleBean2;
        LotteryUserActivityTitleBean lotteryUserActivityTitleBean = new LotteryUserActivityTitleBean(lotteryUserActivityHighlightTextTitleBean, lotteryUserActivityHighlightTextTitleBean2);
        return lotteryUserActivityTitleBean;
    }

    public final LotteryUserActivityTitleBean[] b(int n8) {
        return new LotteryUserActivityTitleBean[n8];
    }
}

