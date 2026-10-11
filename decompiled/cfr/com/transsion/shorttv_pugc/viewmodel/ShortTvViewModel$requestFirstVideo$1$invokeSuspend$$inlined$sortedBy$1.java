/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.viewmodel;

import com.transsion.shorttv_pugc.ShorttvModel$UGCVideo;
import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt;

public final class ShortTvViewModel$requestFirstVideo$1$invokeSuspend$$inlined$sortedBy$1
implements Comparator {
    public final int compare(Object object, Object object2) {
        object = ((ShorttvModel$UGCVideo)object).getEp();
        object2 = ((ShorttvModel$UGCVideo)object2).getEp();
        return ComparisonsKt.d((Comparable)object, (Comparable)object2);
    }
}

