package com.transsion.bean.lottery;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0015\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001BC\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\fJ\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\fJ\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\fJ\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\fJ\u0010\u0010\u0018\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0012JJ\u0010\u0019\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0002\u0010\u001aJ\u0006\u0010\u001b\u001a\u00020\u0003J\u0013\u0010\u001c\u001a\u00020\b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eHÖ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001J\t\u0010 \u001a\u00020!HÖ\u0001J\u0016\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u0003R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\fR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000e\u0010\fR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000f\u0010\fR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u0010\u0010\fR\u0015\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012¨\u0006'"}, d2 = {"Lcom/transsion/bean/lottery/LotteryUserActivityInfoUserLotteryBean;", "Landroid/os/Parcelable;", "remain", "", "todayRemain", "totalAcquire", "totalConsume", "existClaimPrice", "", "<init>", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;)V", "getRemain", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getTodayRemain", "getTotalAcquire", "getTotalConsume", "getExistClaimPrice", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;)Lcom/transsion/bean/lottery/LotteryUserActivityInfoUserLotteryBean;", "describeContents", "equals", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "CommercializationApi_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class LotteryUserActivityInfoUserLotteryBean implements Parcelable {
    public static final Parcelable.Creator<LotteryUserActivityInfoUserLotteryBean> CREATOR = new a();
    private final Boolean existClaimPrice;
    private final Integer remain;
    private final Integer todayRemain;
    private final Integer totalAcquire;
    private final Integer totalConsume;

    /* compiled from: source */
    public static final class a implements Parcelable.Creator {
        /* renamed from: a */
        public final LotteryUserActivityInfoUserLotteryBean createFromParcel(Parcel parcel) {
            Integer num;
            Integer num2;
            Integer num3;
            Integer num4;
            Boolean bool;
            boolean z10;
            Intrinsics.h(parcel, "parcel");
            if (parcel.readInt() == 0) {
                num = null;
            } else {
                num = Integer.valueOf(parcel.readInt());
            }
            if (parcel.readInt() == 0) {
                num2 = null;
            } else {
                num2 = Integer.valueOf(parcel.readInt());
            }
            if (parcel.readInt() == 0) {
                num3 = null;
            } else {
                num3 = Integer.valueOf(parcel.readInt());
            }
            if (parcel.readInt() == 0) {
                num4 = null;
            } else {
                num4 = Integer.valueOf(parcel.readInt());
            }
            if (parcel.readInt() == 0) {
                bool = null;
            } else {
                if (parcel.readInt() != 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                bool = Boolean.valueOf(z10);
            }
            return new LotteryUserActivityInfoUserLotteryBean(num, num2, num3, num4, bool);
        }

        /* renamed from: b */
        public final LotteryUserActivityInfoUserLotteryBean[] newArray(int i11) {
            return new LotteryUserActivityInfoUserLotteryBean[i11];
        }
    }

    public LotteryUserActivityInfoUserLotteryBean() {
        this((Integer) null, (Integer) null, (Integer) null, (Integer) null, (Boolean) null, 31, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ LotteryUserActivityInfoUserLotteryBean copy$default(LotteryUserActivityInfoUserLotteryBean lotteryUserActivityInfoUserLotteryBean, Integer num, Integer num2, Integer num3, Integer num4, Boolean bool, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            num = lotteryUserActivityInfoUserLotteryBean.remain;
        }
        if ((i11 & 2) != 0) {
            num2 = lotteryUserActivityInfoUserLotteryBean.todayRemain;
        }
        Integer num5 = num2;
        if ((i11 & 4) != 0) {
            num3 = lotteryUserActivityInfoUserLotteryBean.totalAcquire;
        }
        Integer num6 = num3;
        if ((i11 & 8) != 0) {
            num4 = lotteryUserActivityInfoUserLotteryBean.totalConsume;
        }
        Integer num7 = num4;
        if ((i11 & 16) != 0) {
            bool = lotteryUserActivityInfoUserLotteryBean.existClaimPrice;
        }
        return lotteryUserActivityInfoUserLotteryBean.copy(num, num5, num6, num7, bool);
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

    public final LotteryUserActivityInfoUserLotteryBean copy(Integer num, Integer num2, Integer num3, Integer num4, Boolean bool) {
        return new LotteryUserActivityInfoUserLotteryBean(num, num2, num3, num4, bool);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LotteryUserActivityInfoUserLotteryBean)) {
            return false;
        }
        LotteryUserActivityInfoUserLotteryBean lotteryUserActivityInfoUserLotteryBean = (LotteryUserActivityInfoUserLotteryBean) obj;
        if (Intrinsics.c(this.remain, lotteryUserActivityInfoUserLotteryBean.remain) && Intrinsics.c(this.todayRemain, lotteryUserActivityInfoUserLotteryBean.todayRemain) && Intrinsics.c(this.totalAcquire, lotteryUserActivityInfoUserLotteryBean.totalAcquire) && Intrinsics.c(this.totalConsume, lotteryUserActivityInfoUserLotteryBean.totalConsume) && Intrinsics.c(this.existClaimPrice, lotteryUserActivityInfoUserLotteryBean.existClaimPrice)) {
            return true;
        }
        return false;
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
        int i11;
        int i12;
        int i13;
        int i14;
        Integer num = this.remain;
        int i15 = 0;
        if (num == null) {
            i11 = 0;
        } else {
            i11 = num.hashCode();
        }
        int i16 = i11 * 31;
        Integer num2 = this.todayRemain;
        if (num2 == null) {
            i12 = 0;
        } else {
            i12 = num2.hashCode();
        }
        int i17 = (i16 + i12) * 31;
        Integer num3 = this.totalAcquire;
        if (num3 == null) {
            i13 = 0;
        } else {
            i13 = num3.hashCode();
        }
        int i18 = (i17 + i13) * 31;
        Integer num4 = this.totalConsume;
        if (num4 == null) {
            i14 = 0;
        } else {
            i14 = num4.hashCode();
        }
        int i19 = (i18 + i14) * 31;
        Boolean bool = this.existClaimPrice;
        if (bool != null) {
            i15 = bool.hashCode();
        }
        return i19 + i15;
    }

    public String toString() {
        Integer num = this.remain;
        Integer num2 = this.todayRemain;
        Integer num3 = this.totalAcquire;
        Integer num4 = this.totalConsume;
        Boolean bool = this.existClaimPrice;
        return "LotteryUserActivityInfoUserLotteryBean(remain=" + num + ", todayRemain=" + num2 + ", totalAcquire=" + num3 + ", totalConsume=" + num4 + ", existClaimPrice=" + bool + ")";
    }

    public final void writeToParcel(Parcel parcel, int i11) {
        Intrinsics.h(parcel, "dest");
        Integer num = this.remain;
        if (num == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(num.intValue());
        }
        Integer num2 = this.todayRemain;
        if (num2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(num2.intValue());
        }
        Integer num3 = this.totalAcquire;
        if (num3 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(num3.intValue());
        }
        Integer num4 = this.totalConsume;
        if (num4 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(num4.intValue());
        }
        Boolean bool = this.existClaimPrice;
        if (bool == null) {
            parcel.writeInt(0);
            return;
        }
        parcel.writeInt(1);
        parcel.writeInt(bool.booleanValue() ? 1 : 0);
    }

    public LotteryUserActivityInfoUserLotteryBean(Integer num, Integer num2, Integer num3, Integer num4, Boolean bool) {
        this.remain = num;
        this.todayRemain = num2;
        this.totalAcquire = num3;
        this.totalConsume = num4;
        this.existClaimPrice = bool;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ LotteryUserActivityInfoUserLotteryBean(java.lang.Integer r5, java.lang.Integer r6, java.lang.Integer r7, java.lang.Integer r8, java.lang.Boolean r9, int r10, kotlin.jvm.internal.DefaultConstructorMarker r11) {
        /*
            r4 = this;
            r11 = r10 & 1
            r0 = 0
            if (r11 == 0) goto L_0x0007
            r11 = r0
            goto L_0x0008
        L_0x0007:
            r11 = r5
        L_0x0008:
            r5 = r10 & 2
            if (r5 == 0) goto L_0x000e
            r1 = r0
            goto L_0x000f
        L_0x000e:
            r1 = r6
        L_0x000f:
            r5 = r10 & 4
            if (r5 == 0) goto L_0x0015
            r2 = r0
            goto L_0x0016
        L_0x0015:
            r2 = r7
        L_0x0016:
            r5 = r10 & 8
            if (r5 == 0) goto L_0x001c
            r3 = r0
            goto L_0x001d
        L_0x001c:
            r3 = r8
        L_0x001d:
            r5 = r10 & 16
            if (r5 == 0) goto L_0x0023
            r10 = r0
            goto L_0x0024
        L_0x0023:
            r10 = r9
        L_0x0024:
            r5 = r4
            r6 = r11
            r7 = r1
            r8 = r2
            r9 = r3
            r5.<init>(r6, r7, r8, r9, r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.bean.lottery.LotteryUserActivityInfoUserLotteryBean.<init>(java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.Boolean, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
