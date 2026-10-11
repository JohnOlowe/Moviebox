package com.transsion.ad.ps.activate;

import java.util.Comparator;
import kotlin.Metadata;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class PSActivateManager$special$$inlined$compareByDescending$1<T> implements Comparator {
    public final int compare(T t11, T t12) {
        Double ecpm = ((PsActivateBean) t12).getECPM();
        Double valueOf = Double.valueOf(0.0d);
        if (ecpm == null) {
            ecpm = valueOf;
        }
        Double ecpm2 = ((PsActivateBean) t11).getECPM();
        if (ecpm2 != null) {
            valueOf = ecpm2;
        }
        return ComparisonsKt.d(ecpm, valueOf);
    }
}
