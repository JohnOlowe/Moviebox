package com.transsion.mpush.core.interceptor;

import com.transsion.mpush.api.LocalPushMessage;
import java.util.Comparator;
import kotlin.Metadata;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class LocalFrequencyController$sortByPushTimeAsc$$inlined$compareBy$1<T> implements Comparator {
    public final int compare(T t11, T t12) {
        LocalFrequencyController localFrequencyController = LocalFrequencyController.f56431a;
        Integer a11 = localFrequencyController.e(((LocalPushMessage) t11).getPushTime());
        int i11 = Integer.MAX_VALUE;
        if (a11 == null) {
            a11 = Integer.MAX_VALUE;
        }
        Integer a12 = localFrequencyController.e(((LocalPushMessage) t12).getPushTime());
        if (a12 != null) {
            i11 = a12;
        }
        return ComparisonsKt.d(a11, i11);
    }
}
