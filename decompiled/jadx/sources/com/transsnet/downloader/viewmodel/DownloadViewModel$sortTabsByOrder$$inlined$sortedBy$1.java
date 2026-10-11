package com.transsnet.downloader.viewmodel;

import java.util.Comparator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class DownloadViewModel$sortTabsByOrder$$inlined$sortedBy$1<T> implements Comparator {
    final /* synthetic */ DownloadViewModel this$0;

    public DownloadViewModel$sortTabsByOrder$$inlined$sortedBy$1(DownloadViewModel downloadViewModel) {
        this.this$0 = downloadViewModel;
    }

    public final int compare(T t11, T t12) {
        int indexOf = this.this$0.Z().indexOf(((Map.Entry) t11).getKey());
        int i11 = Integer.MAX_VALUE;
        if (indexOf < 0) {
            indexOf = Integer.MAX_VALUE;
        }
        Integer valueOf = Integer.valueOf(indexOf);
        int indexOf2 = this.this$0.Z().indexOf(((Map.Entry) t12).getKey());
        if (indexOf2 >= 0) {
            i11 = indexOf2;
        }
        return ComparisonsKt.d(valueOf, Integer.valueOf(i11));
    }
}
