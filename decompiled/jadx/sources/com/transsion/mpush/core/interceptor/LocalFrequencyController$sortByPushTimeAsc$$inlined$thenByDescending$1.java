package com.transsion.mpush.core.interceptor;

import com.transsion.mpush.api.LocalPushMessage;
import java.util.Comparator;
import kotlin.Metadata;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class LocalFrequencyController$sortByPushTimeAsc$$inlined$thenByDescending$1<T> implements Comparator {
    final /* synthetic */ Comparator $this_thenByDescending;

    public LocalFrequencyController$sortByPushTimeAsc$$inlined$thenByDescending$1(Comparator comparator) {
        this.$this_thenByDescending = comparator;
    }

    public final int compare(T t11, T t12) {
        int compare = this.$this_thenByDescending.compare(t11, t12);
        if (compare != 0) {
            return compare;
        }
        return ComparisonsKt.d(Long.valueOf(((LocalPushMessage) t12).getReceiveTime()), Long.valueOf(((LocalPushMessage) t11).getReceiveTime()));
    }
}
