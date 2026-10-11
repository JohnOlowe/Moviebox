package com.transsion.rewardscenter.task.ad;

import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import java.util.Comparator;
import kotlin.Metadata;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class MemberTaskAdHelper$filterAds$$inlined$sortedByDescending$1<T> implements Comparator {
    public final int compare(T t11, T t12) {
        double d11;
        Double ecpm = ((BiddingIntermediateMaterialBean) t12).getEcpm();
        double d12 = 0.0d;
        if (ecpm != null) {
            d11 = ecpm.doubleValue();
        } else {
            d11 = 0.0d;
        }
        Double valueOf = Double.valueOf(d11);
        Double ecpm2 = ((BiddingIntermediateMaterialBean) t11).getEcpm();
        if (ecpm2 != null) {
            d12 = ecpm2.doubleValue();
        }
        return ComparisonsKt.d(valueOf, Double.valueOf(d12));
    }
}
