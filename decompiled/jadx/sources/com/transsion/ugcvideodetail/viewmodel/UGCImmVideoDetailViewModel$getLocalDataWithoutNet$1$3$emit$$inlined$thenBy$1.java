package com.transsion.ugcvideodetail.viewmodel;

import com.transsion.baselib.db.download.DownloadBean;
import java.util.Comparator;
import kotlin.Metadata;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class UGCImmVideoDetailViewModel$getLocalDataWithoutNet$1$3$emit$$inlined$thenBy$1<T> implements Comparator {
    final /* synthetic */ Comparator $this_thenBy;

    public UGCImmVideoDetailViewModel$getLocalDataWithoutNet$1$3$emit$$inlined$thenBy$1(Comparator comparator) {
        this.$this_thenBy = comparator;
    }

    public final int compare(T t11, T t12) {
        int compare = this.$this_thenBy.compare(t11, t12);
        if (compare != 0) {
            return compare;
        }
        Integer valueOf = Integer.valueOf(((DownloadBean) t11).getResourcePosition());
        int i11 = null;
        if (valueOf.intValue() <= 0) {
            valueOf = null;
        }
        if (valueOf == null) {
            valueOf = Integer.MAX_VALUE;
        }
        Integer valueOf2 = Integer.valueOf(((DownloadBean) t12).getResourcePosition());
        if (valueOf2.intValue() > 0) {
            i11 = valueOf2;
        }
        if (i11 == null) {
            i11 = Integer.MAX_VALUE;
        }
        return ComparisonsKt.d(valueOf, i11);
    }
}
