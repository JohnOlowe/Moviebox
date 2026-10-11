/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.ps.activate;

import com.transsion.ad.ps.activate.PsActivateBean;
import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt;

public final class PSActivateManager$special$$inlined$compareByDescending$1
implements Comparator {
    public final int compare(Object object, Object object2) {
        object2 = ((PsActivateBean)object2).getECPM();
        double d9 = 0.0;
        Object object3 = d9;
        if (object2 == null) {
            object2 = object3;
        }
        object = ((PsActivateBean)object).getECPM();
        if (object != null) {
            object3 = object;
        }
        return ComparisonsKt.d((Comparable)object2, (Comparable)object3);
    }
}

