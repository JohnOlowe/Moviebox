package com.transsion.home.viewmodel;

import com.transsion.home.bean.OperateItem;
import java.util.Comparator;
import kotlin.Metadata;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class SubTabViewModel$fetchOperateData$1$1$invokeSuspend$$inlined$sortedBy$1<T> implements Comparator {
    public final int compare(T t11, T t12) {
        return ComparisonsKt.d(((OperateItem) t11).getPosition(), ((OperateItem) t12).getPosition());
    }
}
