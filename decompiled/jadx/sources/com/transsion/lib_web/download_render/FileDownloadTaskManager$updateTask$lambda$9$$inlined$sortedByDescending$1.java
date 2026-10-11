package com.transsion.lib_web.download_render;

import java.util.Comparator;
import jm.a;
import kotlin.Metadata;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
/* compiled from: source */
public final class FileDownloadTaskManager$updateTask$lambda$9$$inlined$sortedByDescending$1<T> implements Comparator {
    public final int compare(T t11, T t12) {
        long j11;
        Long priority = ((a) t12).a().getPriority();
        long j12 = Long.MIN_VALUE;
        if (priority != null) {
            j11 = priority.longValue();
        } else {
            j11 = Long.MIN_VALUE;
        }
        Long valueOf = Long.valueOf(j11);
        Long priority2 = ((a) t11).a().getPriority();
        if (priority2 != null) {
            j12 = priority2.longValue();
        }
        return ComparisonsKt.d(valueOf, Long.valueOf(j12));
    }
}
