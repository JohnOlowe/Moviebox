package com.transsion.shorttv.viewmodel;

import com.transsion.shorttv.bean.ShortTVItem;
import java.util.Comparator;
import kotlin.Metadata;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class ShortTvViewModel$getShortTvEpisodes$1$invokeSuspend$$inlined$sortedBy$1<T> implements Comparator {
    public final int compare(T t11, T t12) {
        return ComparisonsKt.d(Integer.valueOf(((ShortTVItem) t11).getEp()), Integer.valueOf(((ShortTVItem) t12).getEp()));
    }
}
