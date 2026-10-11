package com.transsion.rewardscenterapi;

import androidx.annotation.Keep;
import androidx.compose.foundation.e;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\b\u0018\u00002\u00020\u0001B9\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\bHÆ\u0003J;\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0018\u001a\u00020\b2\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÖ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001e"}, d2 = {"Lcom/transsion/rewardscenterapi/UserLotteryInfo;", "Ljava/io/Serializable;", "remain", "", "todayRemain", "totalAcquire", "totalConsume", "existClaimPrice", "", "<init>", "(IIIIZ)V", "getRemain", "()I", "getTodayRemain", "getTotalAcquire", "getTotalConsume", "getExistClaimPrice", "()Z", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "", "hashCode", "toString", "", "RewardsCenterApi_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class UserLotteryInfo implements Serializable {
    private final boolean existClaimPrice;
    private final int remain;
    private final int todayRemain;
    private final int totalAcquire;
    private final int totalConsume;

    public UserLotteryInfo() {
        this(0, 0, 0, 0, false, 31, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ UserLotteryInfo copy$default(UserLotteryInfo userLotteryInfo, int i11, int i12, int i13, int i14, boolean z10, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            i11 = userLotteryInfo.remain;
        }
        if ((i15 & 2) != 0) {
            i12 = userLotteryInfo.todayRemain;
        }
        int i16 = i12;
        if ((i15 & 4) != 0) {
            i13 = userLotteryInfo.totalAcquire;
        }
        int i17 = i13;
        if ((i15 & 8) != 0) {
            i14 = userLotteryInfo.totalConsume;
        }
        int i18 = i14;
        if ((i15 & 16) != 0) {
            z10 = userLotteryInfo.existClaimPrice;
        }
        return userLotteryInfo.copy(i11, i16, i17, i18, z10);
    }

    public final int component1() {
        return this.remain;
    }

    public final int component2() {
        return this.todayRemain;
    }

    public final int component3() {
        return this.totalAcquire;
    }

    public final int component4() {
        return this.totalConsume;
    }

    public final boolean component5() {
        return this.existClaimPrice;
    }

    public final UserLotteryInfo copy(int i11, int i12, int i13, int i14, boolean z10) {
        return new UserLotteryInfo(i11, i12, i13, i14, z10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UserLotteryInfo)) {
            return false;
        }
        UserLotteryInfo userLotteryInfo = (UserLotteryInfo) obj;
        if (this.remain == userLotteryInfo.remain && this.todayRemain == userLotteryInfo.todayRemain && this.totalAcquire == userLotteryInfo.totalAcquire && this.totalConsume == userLotteryInfo.totalConsume && this.existClaimPrice == userLotteryInfo.existClaimPrice) {
            return true;
        }
        return false;
    }

    public final boolean getExistClaimPrice() {
        return this.existClaimPrice;
    }

    public final int getRemain() {
        return this.remain;
    }

    public final int getTodayRemain() {
        return this.todayRemain;
    }

    public final int getTotalAcquire() {
        return this.totalAcquire;
    }

    public final int getTotalConsume() {
        return this.totalConsume;
    }

    public int hashCode() {
        return (((((((this.remain * 31) + this.todayRemain) * 31) + this.totalAcquire) * 31) + this.totalConsume) * 31) + e.a(this.existClaimPrice);
    }

    public String toString() {
        int i11 = this.remain;
        int i12 = this.todayRemain;
        int i13 = this.totalAcquire;
        int i14 = this.totalConsume;
        boolean z10 = this.existClaimPrice;
        return "UserLotteryInfo(remain=" + i11 + ", todayRemain=" + i12 + ", totalAcquire=" + i13 + ", totalConsume=" + i14 + ", existClaimPrice=" + z10 + ")";
    }

    public UserLotteryInfo(int i11, int i12, int i13, int i14, boolean z10) {
        this.remain = i11;
        this.todayRemain = i12;
        this.totalAcquire = i13;
        this.totalConsume = i14;
        this.existClaimPrice = z10;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ UserLotteryInfo(int r5, int r6, int r7, int r8, boolean r9, int r10, kotlin.jvm.internal.DefaultConstructorMarker r11) {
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
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.rewardscenterapi.UserLotteryInfo.<init>(int, int, int, int, boolean, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
