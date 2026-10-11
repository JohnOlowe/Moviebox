package com.transsion.bean.lottery;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0006\u0010\u000f\u001a\u00020\u0010J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001J\u0016\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0010R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u001c"}, d2 = {"Lcom/transsion/bean/lottery/LotteryUserInfoInfoBean;", "Landroid/os/Parcelable;", "activityId", "", "userLottery", "Lcom/transsion/bean/lottery/LotteryUserActivityInfoUserLotteryBean;", "<init>", "(Ljava/lang/String;Lcom/transsion/bean/lottery/LotteryUserActivityInfoUserLotteryBean;)V", "getActivityId", "()Ljava/lang/String;", "getUserLottery", "()Lcom/transsion/bean/lottery/LotteryUserActivityInfoUserLotteryBean;", "component1", "component2", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "CommercializationApi_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class LotteryUserInfoInfoBean implements Parcelable {
    public static final Parcelable.Creator<LotteryUserInfoInfoBean> CREATOR = new a();
    private final String activityId;
    private final LotteryUserActivityInfoUserLotteryBean userLottery;

    /* compiled from: source */
    public static final class a implements Parcelable.Creator {
        /* renamed from: a */
        public final LotteryUserInfoInfoBean createFromParcel(Parcel parcel) {
            LotteryUserActivityInfoUserLotteryBean lotteryUserActivityInfoUserLotteryBean;
            Intrinsics.h(parcel, "parcel");
            String readString = parcel.readString();
            if (parcel.readInt() == 0) {
                lotteryUserActivityInfoUserLotteryBean = null;
            } else {
                lotteryUserActivityInfoUserLotteryBean = LotteryUserActivityInfoUserLotteryBean.CREATOR.createFromParcel(parcel);
            }
            return new LotteryUserInfoInfoBean(readString, lotteryUserActivityInfoUserLotteryBean);
        }

        /* renamed from: b */
        public final LotteryUserInfoInfoBean[] newArray(int i11) {
            return new LotteryUserInfoInfoBean[i11];
        }
    }

    public LotteryUserInfoInfoBean() {
        this((String) null, (LotteryUserActivityInfoUserLotteryBean) null, 3, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ LotteryUserInfoInfoBean copy$default(LotteryUserInfoInfoBean lotteryUserInfoInfoBean, String str, LotteryUserActivityInfoUserLotteryBean lotteryUserActivityInfoUserLotteryBean, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = lotteryUserInfoInfoBean.activityId;
        }
        if ((i11 & 2) != 0) {
            lotteryUserActivityInfoUserLotteryBean = lotteryUserInfoInfoBean.userLottery;
        }
        return lotteryUserInfoInfoBean.copy(str, lotteryUserActivityInfoUserLotteryBean);
    }

    public final String component1() {
        return this.activityId;
    }

    public final LotteryUserActivityInfoUserLotteryBean component2() {
        return this.userLottery;
    }

    public final LotteryUserInfoInfoBean copy(String str, LotteryUserActivityInfoUserLotteryBean lotteryUserActivityInfoUserLotteryBean) {
        return new LotteryUserInfoInfoBean(str, lotteryUserActivityInfoUserLotteryBean);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LotteryUserInfoInfoBean)) {
            return false;
        }
        LotteryUserInfoInfoBean lotteryUserInfoInfoBean = (LotteryUserInfoInfoBean) obj;
        if (Intrinsics.c(this.activityId, lotteryUserInfoInfoBean.activityId) && Intrinsics.c(this.userLottery, lotteryUserInfoInfoBean.userLottery)) {
            return true;
        }
        return false;
    }

    public final String getActivityId() {
        return this.activityId;
    }

    public final LotteryUserActivityInfoUserLotteryBean getUserLottery() {
        return this.userLottery;
    }

    public int hashCode() {
        int i11;
        String str = this.activityId;
        int i12 = 0;
        if (str == null) {
            i11 = 0;
        } else {
            i11 = str.hashCode();
        }
        int i13 = i11 * 31;
        LotteryUserActivityInfoUserLotteryBean lotteryUserActivityInfoUserLotteryBean = this.userLottery;
        if (lotteryUserActivityInfoUserLotteryBean != null) {
            i12 = lotteryUserActivityInfoUserLotteryBean.hashCode();
        }
        return i13 + i12;
    }

    public String toString() {
        String str = this.activityId;
        LotteryUserActivityInfoUserLotteryBean lotteryUserActivityInfoUserLotteryBean = this.userLottery;
        return "LotteryUserInfoInfoBean(activityId=" + str + ", userLottery=" + lotteryUserActivityInfoUserLotteryBean + ")";
    }

    public final void writeToParcel(Parcel parcel, int i11) {
        Intrinsics.h(parcel, "dest");
        parcel.writeString(this.activityId);
        LotteryUserActivityInfoUserLotteryBean lotteryUserActivityInfoUserLotteryBean = this.userLottery;
        if (lotteryUserActivityInfoUserLotteryBean == null) {
            parcel.writeInt(0);
            return;
        }
        parcel.writeInt(1);
        lotteryUserActivityInfoUserLotteryBean.writeToParcel(parcel, i11);
    }

    public LotteryUserInfoInfoBean(String str, LotteryUserActivityInfoUserLotteryBean lotteryUserActivityInfoUserLotteryBean) {
        this.activityId = str;
        this.userLottery = lotteryUserActivityInfoUserLotteryBean;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ LotteryUserInfoInfoBean(String str, LotteryUserActivityInfoUserLotteryBean lotteryUserActivityInfoUserLotteryBean, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : str, (i11 & 2) != 0 ? null : lotteryUserActivityInfoUserLotteryBean);
    }
}
