package com.transsion.bean.lottery;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0006\u0010\r\u001a\u00020\u000eJ\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u000eHÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\u0016\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u000eR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u001b"}, d2 = {"Lcom/transsion/bean/lottery/LotteryUserActivityTitleBean;", "Landroid/os/Parcelable;", "firstTitle", "Lcom/transsion/bean/lottery/LotteryUserActivityHighlightTextTitleBean;", "secondTitle", "<init>", "(Lcom/transsion/bean/lottery/LotteryUserActivityHighlightTextTitleBean;Lcom/transsion/bean/lottery/LotteryUserActivityHighlightTextTitleBean;)V", "getFirstTitle", "()Lcom/transsion/bean/lottery/LotteryUserActivityHighlightTextTitleBean;", "getSecondTitle", "component1", "component2", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "CommercializationApi_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class LotteryUserActivityTitleBean implements Parcelable {
    public static final Parcelable.Creator<LotteryUserActivityTitleBean> CREATOR = new a();
    private final LotteryUserActivityHighlightTextTitleBean firstTitle;
    private final LotteryUserActivityHighlightTextTitleBean secondTitle;

    /* compiled from: source */
    public static final class a implements Parcelable.Creator {
        /* renamed from: a */
        public final LotteryUserActivityTitleBean createFromParcel(Parcel parcel) {
            LotteryUserActivityHighlightTextTitleBean lotteryUserActivityHighlightTextTitleBean;
            Intrinsics.h(parcel, "parcel");
            LotteryUserActivityHighlightTextTitleBean lotteryUserActivityHighlightTextTitleBean2 = null;
            if (parcel.readInt() == 0) {
                lotteryUserActivityHighlightTextTitleBean = null;
            } else {
                lotteryUserActivityHighlightTextTitleBean = LotteryUserActivityHighlightTextTitleBean.CREATOR.createFromParcel(parcel);
            }
            LotteryUserActivityHighlightTextTitleBean lotteryUserActivityHighlightTextTitleBean3 = lotteryUserActivityHighlightTextTitleBean;
            if (parcel.readInt() != 0) {
                lotteryUserActivityHighlightTextTitleBean2 = LotteryUserActivityHighlightTextTitleBean.CREATOR.createFromParcel(parcel);
            }
            return new LotteryUserActivityTitleBean(lotteryUserActivityHighlightTextTitleBean3, lotteryUserActivityHighlightTextTitleBean2);
        }

        /* renamed from: b */
        public final LotteryUserActivityTitleBean[] newArray(int i11) {
            return new LotteryUserActivityTitleBean[i11];
        }
    }

    public LotteryUserActivityTitleBean(LotteryUserActivityHighlightTextTitleBean lotteryUserActivityHighlightTextTitleBean, LotteryUserActivityHighlightTextTitleBean lotteryUserActivityHighlightTextTitleBean2) {
        this.firstTitle = lotteryUserActivityHighlightTextTitleBean;
        this.secondTitle = lotteryUserActivityHighlightTextTitleBean2;
    }

    public static /* synthetic */ LotteryUserActivityTitleBean copy$default(LotteryUserActivityTitleBean lotteryUserActivityTitleBean, LotteryUserActivityHighlightTextTitleBean lotteryUserActivityHighlightTextTitleBean, LotteryUserActivityHighlightTextTitleBean lotteryUserActivityHighlightTextTitleBean2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            lotteryUserActivityHighlightTextTitleBean = lotteryUserActivityTitleBean.firstTitle;
        }
        if ((i11 & 2) != 0) {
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
        return new LotteryUserActivityTitleBean(lotteryUserActivityHighlightTextTitleBean, lotteryUserActivityHighlightTextTitleBean2);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LotteryUserActivityTitleBean)) {
            return false;
        }
        LotteryUserActivityTitleBean lotteryUserActivityTitleBean = (LotteryUserActivityTitleBean) obj;
        if (Intrinsics.c(this.firstTitle, lotteryUserActivityTitleBean.firstTitle) && Intrinsics.c(this.secondTitle, lotteryUserActivityTitleBean.secondTitle)) {
            return true;
        }
        return false;
    }

    public final LotteryUserActivityHighlightTextTitleBean getFirstTitle() {
        return this.firstTitle;
    }

    public final LotteryUserActivityHighlightTextTitleBean getSecondTitle() {
        return this.secondTitle;
    }

    public int hashCode() {
        int i11;
        LotteryUserActivityHighlightTextTitleBean lotteryUserActivityHighlightTextTitleBean = this.firstTitle;
        int i12 = 0;
        if (lotteryUserActivityHighlightTextTitleBean == null) {
            i11 = 0;
        } else {
            i11 = lotteryUserActivityHighlightTextTitleBean.hashCode();
        }
        int i13 = i11 * 31;
        LotteryUserActivityHighlightTextTitleBean lotteryUserActivityHighlightTextTitleBean2 = this.secondTitle;
        if (lotteryUserActivityHighlightTextTitleBean2 != null) {
            i12 = lotteryUserActivityHighlightTextTitleBean2.hashCode();
        }
        return i13 + i12;
    }

    public String toString() {
        LotteryUserActivityHighlightTextTitleBean lotteryUserActivityHighlightTextTitleBean = this.firstTitle;
        LotteryUserActivityHighlightTextTitleBean lotteryUserActivityHighlightTextTitleBean2 = this.secondTitle;
        return "LotteryUserActivityTitleBean(firstTitle=" + lotteryUserActivityHighlightTextTitleBean + ", secondTitle=" + lotteryUserActivityHighlightTextTitleBean2 + ")";
    }

    public final void writeToParcel(Parcel parcel, int i11) {
        Intrinsics.h(parcel, "dest");
        LotteryUserActivityHighlightTextTitleBean lotteryUserActivityHighlightTextTitleBean = this.firstTitle;
        if (lotteryUserActivityHighlightTextTitleBean == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            lotteryUserActivityHighlightTextTitleBean.writeToParcel(parcel, i11);
        }
        LotteryUserActivityHighlightTextTitleBean lotteryUserActivityHighlightTextTitleBean2 = this.secondTitle;
        if (lotteryUserActivityHighlightTextTitleBean2 == null) {
            parcel.writeInt(0);
            return;
        }
        parcel.writeInt(1);
        lotteryUserActivityHighlightTextTitleBean2.writeToParcel(parcel, i11);
    }
}
