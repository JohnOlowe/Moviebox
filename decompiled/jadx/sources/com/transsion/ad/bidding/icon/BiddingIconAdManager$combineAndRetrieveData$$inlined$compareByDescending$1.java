package com.transsion.ad.bidding.icon;

import java.util.Comparator;
import kotlin.Metadata;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class BiddingIconAdManager$combineAndRetrieveData$$inlined$compareByDescending$1<T> implements Comparator {
    public final int compare(T t11, T t12) {
        return ComparisonsKt.d(Double.valueOf(((BiddingWrapperIconBean) t12).getEcpm()), Double.valueOf(((BiddingWrapperIconBean) t11).getEcpm()));
    }
}
