/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.bean.lottery;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.bean.lottery.LotteryUserActivityHighlightTextTitleBean;
import kotlin.jvm.internal.Intrinsics;

public final class LotteryUserActivityHighlightTextTitleBean$a
implements Parcelable.Creator {
    public final LotteryUserActivityHighlightTextTitleBean a(Parcel object) {
        Intrinsics.h(object, "parcel");
        String string2 = ((Parcel)object).readString();
        object = ((Parcel)object).readString();
        LotteryUserActivityHighlightTextTitleBean lotteryUserActivityHighlightTextTitleBean = new LotteryUserActivityHighlightTextTitleBean(string2, (String)object);
        return lotteryUserActivityHighlightTextTitleBean;
    }

    public final LotteryUserActivityHighlightTextTitleBean[] b(int n8) {
        return new LotteryUserActivityHighlightTextTitleBean[n8];
    }
}

