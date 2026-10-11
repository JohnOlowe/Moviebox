/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.bean.lottery;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.bean.lottery.LotteryUserActivityHighlightTextTitleBean$a;
import kotlin.jvm.internal.Intrinsics;

public final class LotteryUserActivityHighlightTextTitleBean
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private final String highlightText;
    private final String text;

    static {
        LotteryUserActivityHighlightTextTitleBean$a lotteryUserActivityHighlightTextTitleBean$a = new LotteryUserActivityHighlightTextTitleBean$a();
        CREATOR = lotteryUserActivityHighlightTextTitleBean$a;
    }

    public LotteryUserActivityHighlightTextTitleBean(String string2, String string3) {
        this.text = string2;
        this.highlightText = string3;
    }

    public static /* synthetic */ LotteryUserActivityHighlightTextTitleBean copy$default(LotteryUserActivityHighlightTextTitleBean lotteryUserActivityHighlightTextTitleBean, String string2, String string3, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = lotteryUserActivityHighlightTextTitleBean.text;
        }
        if ((n8 &= 2) != 0) {
            string3 = lotteryUserActivityHighlightTextTitleBean.highlightText;
        }
        return lotteryUserActivityHighlightTextTitleBean.copy(string2, string3);
    }

    public final String component1() {
        return this.text;
    }

    public final String component2() {
        return this.highlightText;
    }

    public final LotteryUserActivityHighlightTextTitleBean copy(String string2, String string3) {
        LotteryUserActivityHighlightTextTitleBean lotteryUserActivityHighlightTextTitleBean = new LotteryUserActivityHighlightTextTitleBean(string2, string3);
        return lotteryUserActivityHighlightTextTitleBean;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof LotteryUserActivityHighlightTextTitleBean;
        if (!bl2) {
            return false;
        }
        object = (LotteryUserActivityHighlightTextTitleBean)object;
        String string2 = this.text;
        String string3 = ((LotteryUserActivityHighlightTextTitleBean)object).text;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        string2 = this.highlightText;
        object = ((LotteryUserActivityHighlightTextTitleBean)object).highlightText;
        boolean bl3 = Intrinsics.c(string2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final String getHighlightText() {
        return this.highlightText;
    }

    public final String getText() {
        return this.text;
    }

    public int hashCode() {
        int n8;
        String string2 = this.text;
        int n9 = 0;
        if (string2 == null) {
            n8 = 0;
            string2 = null;
        } else {
            n8 = string2.hashCode();
        }
        n8 *= 31;
        String string3 = this.highlightText;
        if (string3 != null) {
            n9 = string3.hashCode();
        }
        return n8 + n9;
    }

    public String toString() {
        String string2 = this.text;
        String string3 = this.highlightText;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("LotteryUserActivityHighlightTextTitleBean(text=");
        stringBuilder.append(string2);
        stringBuilder.append(", highlightText=");
        stringBuilder.append(string3);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        String string2 = this.text;
        parcel.writeString(string2);
        string2 = this.highlightText;
        parcel.writeString(string2);
    }
}

