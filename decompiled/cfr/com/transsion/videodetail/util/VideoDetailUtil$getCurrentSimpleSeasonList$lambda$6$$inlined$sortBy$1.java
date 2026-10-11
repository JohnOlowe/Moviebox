/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.videodetail.util;

import com.transsion.videodetail.bean.VideoDetailMediaSource;
import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt;

public final class VideoDetailUtil$getCurrentSimpleSeasonList$lambda$6$$inlined$sortBy$1
implements Comparator {
    public final int compare(Object object, Object object2) {
        object = ((VideoDetailMediaSource)object).getEp();
        object2 = ((VideoDetailMediaSource)object2).getEp();
        return ComparisonsKt.d((Comparable)object, (Comparable)object2);
    }
}

