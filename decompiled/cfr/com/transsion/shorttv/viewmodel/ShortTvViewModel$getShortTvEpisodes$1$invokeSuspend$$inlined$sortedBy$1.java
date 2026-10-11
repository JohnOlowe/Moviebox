/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.viewmodel;

import com.transsion.shorttv.bean.ShortTVItem;
import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt;

public final class ShortTvViewModel$getShortTvEpisodes$1$invokeSuspend$$inlined$sortedBy$1
implements Comparator {
    public final int compare(Object object, Object object2) {
        object = ((ShortTVItem)object).getEp();
        object2 = ((ShortTVItem)object2).getEp();
        return ComparisonsKt.d((Comparable)object, (Comparable)object2);
    }
}

