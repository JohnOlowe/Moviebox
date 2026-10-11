package com.transsion.mpush.core.interceptor;

import com.transsion.mpush.core.interceptor.LocalFrequencyController;
import java.util.Comparator;
import kotlin.Metadata;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class LocalFrequencyController$ensurePushTimeAscOrder$$inlined$sortedBy$1<T> implements Comparator {
    public final int compare(T t11, T t12) {
        return ComparisonsKt.d(Integer.valueOf(((LocalFrequencyController.a) t11).b()), Integer.valueOf(((LocalFrequencyController.a) t12).b()));
    }
}
