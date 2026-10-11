package com.transsion.rewardscenterapi;

import androidx.annotation.Keep;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\b\u0018\u00002\u00020\u0001BA\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\bHÆ\u0003JC\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bHÖ\u0003J\t\u0010\u001c\u001a\u00020\bHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001e"}, d2 = {"Lcom/transsion/rewardscenterapi/LotteryPrize;", "Ljava/io/Serializable;", "activityId", "", "prizeId", "prizeName", "prizeUrl", "pointCost", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "getActivityId", "()Ljava/lang/String;", "getPrizeId", "getPrizeName", "getPrizeUrl", "getPointCost", "()I", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "toString", "RewardsCenterApi_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class LotteryPrize implements Serializable {
    private final String activityId;
    private final int pointCost;
    private final String prizeId;
    private final String prizeName;
    private final String prizeUrl;

    public LotteryPrize() {
        this((String) null, (String) null, (String) null, (String) null, 0, 31, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ LotteryPrize copy$default(LotteryPrize lotteryPrize, String str, String str2, String str3, String str4, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            str = lotteryPrize.activityId;
        }
        if ((i12 & 2) != 0) {
            str2 = lotteryPrize.prizeId;
        }
        String str5 = str2;
        if ((i12 & 4) != 0) {
            str3 = lotteryPrize.prizeName;
        }
        String str6 = str3;
        if ((i12 & 8) != 0) {
            str4 = lotteryPrize.prizeUrl;
        }
        String str7 = str4;
        if ((i12 & 16) != 0) {
            i11 = lotteryPrize.pointCost;
        }
        return lotteryPrize.copy(str, str5, str6, str7, i11);
    }

    public final String component1() {
        return this.activityId;
    }

    public final String component2() {
        return this.prizeId;
    }

    public final String component3() {
        return this.prizeName;
    }

    public final String component4() {
        return this.prizeUrl;
    }

    public final int component5() {
        return this.pointCost;
    }

    public final LotteryPrize copy(String str, String str2, String str3, String str4, int i11) {
        return new LotteryPrize(str, str2, str3, str4, i11);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LotteryPrize)) {
            return false;
        }
        LotteryPrize lotteryPrize = (LotteryPrize) obj;
        if (Intrinsics.c(this.activityId, lotteryPrize.activityId) && Intrinsics.c(this.prizeId, lotteryPrize.prizeId) && Intrinsics.c(this.prizeName, lotteryPrize.prizeName) && Intrinsics.c(this.prizeUrl, lotteryPrize.prizeUrl) && this.pointCost == lotteryPrize.pointCost) {
            return true;
        }
        return false;
    }

    public final String getActivityId() {
        return this.activityId;
    }

    public final int getPointCost() {
        return this.pointCost;
    }

    public final String getPrizeId() {
        return this.prizeId;
    }

    public final String getPrizeName() {
        return this.prizeName;
    }

    public final String getPrizeUrl() {
        return this.prizeUrl;
    }

    public int hashCode() {
        int i11;
        int i12;
        int i13;
        String str = this.activityId;
        int i14 = 0;
        if (str == null) {
            i11 = 0;
        } else {
            i11 = str.hashCode();
        }
        int i15 = i11 * 31;
        String str2 = this.prizeId;
        if (str2 == null) {
            i12 = 0;
        } else {
            i12 = str2.hashCode();
        }
        int i16 = (i15 + i12) * 31;
        String str3 = this.prizeName;
        if (str3 == null) {
            i13 = 0;
        } else {
            i13 = str3.hashCode();
        }
        int i17 = (i16 + i13) * 31;
        String str4 = this.prizeUrl;
        if (str4 != null) {
            i14 = str4.hashCode();
        }
        return ((i17 + i14) * 31) + this.pointCost;
    }

    public String toString() {
        String str = this.activityId;
        String str2 = this.prizeId;
        String str3 = this.prizeName;
        String str4 = this.prizeUrl;
        int i11 = this.pointCost;
        return "LotteryPrize(activityId=" + str + ", prizeId=" + str2 + ", prizeName=" + str3 + ", prizeUrl=" + str4 + ", pointCost=" + i11 + ")";
    }

    public LotteryPrize(String str, String str2, String str3, String str4, int i11) {
        this.activityId = str;
        this.prizeId = str2;
        this.prizeName = str3;
        this.prizeUrl = str4;
        this.pointCost = i11;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ LotteryPrize(java.lang.String r4, java.lang.String r5, java.lang.String r6, java.lang.String r7, int r8, int r9, kotlin.jvm.internal.DefaultConstructorMarker r10) {
        /*
            r3 = this;
            r10 = r9 & 1
            r0 = 0
            if (r10 == 0) goto L_0x0007
            r10 = r0
            goto L_0x0008
        L_0x0007:
            r10 = r4
        L_0x0008:
            r4 = r9 & 2
            if (r4 == 0) goto L_0x000e
            r1 = r0
            goto L_0x000f
        L_0x000e:
            r1 = r5
        L_0x000f:
            r4 = r9 & 4
            if (r4 == 0) goto L_0x0015
            r2 = r0
            goto L_0x0016
        L_0x0015:
            r2 = r6
        L_0x0016:
            r4 = r9 & 8
            if (r4 == 0) goto L_0x001b
            goto L_0x001c
        L_0x001b:
            r0 = r7
        L_0x001c:
            r4 = r9 & 16
            if (r4 == 0) goto L_0x0021
            r8 = 0
        L_0x0021:
            r9 = r8
            r4 = r3
            r5 = r10
            r6 = r1
            r7 = r2
            r8 = r0
            r4.<init>(r5, r6, r7, r8, r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.rewardscenterapi.LotteryPrize.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, int, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
