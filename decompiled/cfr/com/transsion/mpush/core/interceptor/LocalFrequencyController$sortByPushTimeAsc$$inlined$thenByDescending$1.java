/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.mpush.core.interceptor;

import com.transsion.mpush.api.LocalPushMessage;
import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt;

public final class LocalFrequencyController$sortByPushTimeAsc$$inlined$thenByDescending$1
implements Comparator {
    final /* synthetic */ Comparator $this_thenByDescending;

    public LocalFrequencyController$sortByPushTimeAsc$$inlined$thenByDescending$1(Comparator comparator) {
        this.$this_thenByDescending = comparator;
    }

    public final int compare(Object object, Object object2) {
        Comparator comparator = this.$this_thenByDescending;
        int n8 = comparator.compare(object, object2);
        if (n8 == 0) {
            object2 = ((LocalPushMessage)object2).getReceiveTime();
            long l8 = ((LocalPushMessage)object).getReceiveTime();
            object = l8;
            n8 = ComparisonsKt.d((Comparable)object2, (Comparable)object);
        }
        return n8;
    }
}

