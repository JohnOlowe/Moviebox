package com.transsion.ad.bidding.base;

import java.util.Comparator;
import kotlin.Metadata;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class AbsAdBidding$getMaxEcpmBiddingPlanList$$inlined$compareByDescending$1<T> implements Comparator {
    public final int compare(T t11, T t12) {
        Double ecpm = ((BiddingIntermediateMaterialBean) t12).getEcpm();
        Double valueOf = Double.valueOf(Double.MIN_VALUE);
        if (ecpm == null) {
            ecpm = valueOf;
        }
        Double ecpm2 = ((BiddingIntermediateMaterialBean) t11).getEcpm();
        if (ecpm2 != null) {
            valueOf = ecpm2;
        }
        return ComparisonsKt.d(ecpm, valueOf);
    }
}
