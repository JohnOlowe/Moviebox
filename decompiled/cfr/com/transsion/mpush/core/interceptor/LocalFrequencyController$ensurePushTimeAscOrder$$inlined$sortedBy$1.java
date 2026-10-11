/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.mpush.core.interceptor;

import com.transsion.mpush.core.interceptor.LocalFrequencyController$a;
import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt;

public final class LocalFrequencyController$ensurePushTimeAscOrder$$inlined$sortedBy$1
implements Comparator {
    public final int compare(Object object, Object object2) {
        object = ((LocalFrequencyController$a)object).b();
        object2 = ((LocalFrequencyController$a)object2).b();
        return ComparisonsKt.d((Comparable)object, (Comparable)object2);
    }
}

