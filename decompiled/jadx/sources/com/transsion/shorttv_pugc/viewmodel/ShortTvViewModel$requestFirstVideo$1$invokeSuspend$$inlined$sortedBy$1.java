package com.transsion.shorttv_pugc.viewmodel;

import com.transsion.shorttv_pugc.ShorttvModel;
import java.util.Comparator;
import kotlin.Metadata;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class ShortTvViewModel$requestFirstVideo$1$invokeSuspend$$inlined$sortedBy$1<T> implements Comparator {
    public final int compare(T t11, T t12) {
        return ComparisonsKt.d(Integer.valueOf(((ShorttvModel.UGCVideo) t11).getEp()), Integer.valueOf(((ShorttvModel.UGCVideo) t12).getEp()));
    }
}
