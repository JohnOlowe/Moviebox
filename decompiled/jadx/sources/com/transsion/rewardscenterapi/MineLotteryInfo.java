package com.transsion.rewardscenterapi;

import androidx.annotation.Keep;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\b\u0018\u00002\u00020\u0001B%\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/transsion/rewardscenterapi/MineLotteryInfo;", "Ljava/io/Serializable;", "info", "Lcom/transsion/rewardscenterapi/LotteryInfo;", "priceItems", "", "Lcom/transsion/rewardscenterapi/PriceInfo;", "<init>", "(Lcom/transsion/rewardscenterapi/LotteryInfo;Ljava/util/List;)V", "getInfo", "()Lcom/transsion/rewardscenterapi/LotteryInfo;", "getPriceItems", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RewardsCenterApi_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class MineLotteryInfo implements Serializable {
    private final LotteryInfo info;
    private final List<PriceInfo> priceItems;

    public MineLotteryInfo() {
        this((LotteryInfo) null, (List) null, 3, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ MineLotteryInfo copy$default(MineLotteryInfo mineLotteryInfo, LotteryInfo lotteryInfo, List<PriceInfo> list, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            lotteryInfo = mineLotteryInfo.info;
        }
        if ((i11 & 2) != 0) {
            list = mineLotteryInfo.priceItems;
        }
        return mineLotteryInfo.copy(lotteryInfo, list);
    }

    public final LotteryInfo component1() {
        return this.info;
    }

    public final List<PriceInfo> component2() {
        return this.priceItems;
    }

    public final MineLotteryInfo copy(LotteryInfo lotteryInfo, List<PriceInfo> list) {
        return new MineLotteryInfo(lotteryInfo, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MineLotteryInfo)) {
            return false;
        }
        MineLotteryInfo mineLotteryInfo = (MineLotteryInfo) obj;
        if (Intrinsics.c(this.info, mineLotteryInfo.info) && Intrinsics.c(this.priceItems, mineLotteryInfo.priceItems)) {
            return true;
        }
        return false;
    }

    public final LotteryInfo getInfo() {
        return this.info;
    }

    public final List<PriceInfo> getPriceItems() {
        return this.priceItems;
    }

    public int hashCode() {
        int i11;
        LotteryInfo lotteryInfo = this.info;
        int i12 = 0;
        if (lotteryInfo == null) {
            i11 = 0;
        } else {
            i11 = lotteryInfo.hashCode();
        }
        int i13 = i11 * 31;
        List<PriceInfo> list = this.priceItems;
        if (list != null) {
            i12 = list.hashCode();
        }
        return i13 + i12;
    }

    public String toString() {
        LotteryInfo lotteryInfo = this.info;
        List<PriceInfo> list = this.priceItems;
        return "MineLotteryInfo(info=" + lotteryInfo + ", priceItems=" + list + ")";
    }

    public MineLotteryInfo(LotteryInfo lotteryInfo, List<PriceInfo> list) {
        this.info = lotteryInfo;
        this.priceItems = list;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ MineLotteryInfo(LotteryInfo lotteryInfo, List list, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : lotteryInfo, (i11 & 2) != 0 ? null : list);
    }
}
