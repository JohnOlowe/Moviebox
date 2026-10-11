package com.transsion.rewardscenterapi;

import androidx.annotation.Keep;
import androidx.compose.foundation.e;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\b\u0018\u00002\u00020\u0001B/\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0011\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u0010\u0013\u001a\u00020\bHÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0015\u001a\u00020\b2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001c"}, d2 = {"Lcom/transsion/rewardscenterapi/Redeem;", "Ljava/io/Serializable;", "skuPointList", "", "Lcom/transsion/rewardscenterapi/SkuPoint;", "lotteryPrize", "Lcom/transsion/rewardscenterapi/LotteryPrize;", "hasPaid", "", "<init>", "(Ljava/util/List;Lcom/transsion/rewardscenterapi/LotteryPrize;Z)V", "getSkuPointList", "()Ljava/util/List;", "getLotteryPrize", "()Lcom/transsion/rewardscenterapi/LotteryPrize;", "getHasPaid", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "", "hashCode", "", "toString", "", "RewardsCenterApi_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class Redeem implements Serializable {
    private final boolean hasPaid;
    private final LotteryPrize lotteryPrize;
    private final List<SkuPoint> skuPointList;

    public Redeem() {
        this((List) null, (LotteryPrize) null, false, 7, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ Redeem copy$default(Redeem redeem, List<SkuPoint> list, LotteryPrize lotteryPrize2, boolean z10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            list = redeem.skuPointList;
        }
        if ((i11 & 2) != 0) {
            lotteryPrize2 = redeem.lotteryPrize;
        }
        if ((i11 & 4) != 0) {
            z10 = redeem.hasPaid;
        }
        return redeem.copy(list, lotteryPrize2, z10);
    }

    public final List<SkuPoint> component1() {
        return this.skuPointList;
    }

    public final LotteryPrize component2() {
        return this.lotteryPrize;
    }

    public final boolean component3() {
        return this.hasPaid;
    }

    public final Redeem copy(List<SkuPoint> list, LotteryPrize lotteryPrize2, boolean z10) {
        return new Redeem(list, lotteryPrize2, z10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Redeem)) {
            return false;
        }
        Redeem redeem = (Redeem) obj;
        if (Intrinsics.c(this.skuPointList, redeem.skuPointList) && Intrinsics.c(this.lotteryPrize, redeem.lotteryPrize) && this.hasPaid == redeem.hasPaid) {
            return true;
        }
        return false;
    }

    public final boolean getHasPaid() {
        return this.hasPaid;
    }

    public final LotteryPrize getLotteryPrize() {
        return this.lotteryPrize;
    }

    public final List<SkuPoint> getSkuPointList() {
        return this.skuPointList;
    }

    public int hashCode() {
        int i11;
        List<SkuPoint> list = this.skuPointList;
        int i12 = 0;
        if (list == null) {
            i11 = 0;
        } else {
            i11 = list.hashCode();
        }
        int i13 = i11 * 31;
        LotteryPrize lotteryPrize2 = this.lotteryPrize;
        if (lotteryPrize2 != null) {
            i12 = lotteryPrize2.hashCode();
        }
        return ((i13 + i12) * 31) + e.a(this.hasPaid);
    }

    public String toString() {
        List<SkuPoint> list = this.skuPointList;
        LotteryPrize lotteryPrize2 = this.lotteryPrize;
        boolean z10 = this.hasPaid;
        return "Redeem(skuPointList=" + list + ", lotteryPrize=" + lotteryPrize2 + ", hasPaid=" + z10 + ")";
    }

    public Redeem(List<SkuPoint> list, LotteryPrize lotteryPrize2, boolean z10) {
        this.skuPointList = list;
        this.lotteryPrize = lotteryPrize2;
        this.hasPaid = z10;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ Redeem(List list, LotteryPrize lotteryPrize2, boolean z10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : list, (i11 & 2) != 0 ? null : lotteryPrize2, (i11 & 4) != 0 ? false : z10);
    }
}
