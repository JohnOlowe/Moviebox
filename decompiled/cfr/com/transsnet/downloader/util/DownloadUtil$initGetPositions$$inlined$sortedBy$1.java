/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.util;

import com.transsion.moviedetailapi.bean.ResourcesSeason;
import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt;

public final class DownloadUtil$initGetPositions$$inlined$sortedBy$1
implements Comparator {
    public final int compare(Object object, Object object2) {
        object = ((ResourcesSeason)object).getSe();
        object2 = ((ResourcesSeason)object2).getSe();
        return ComparisonsKt.d((Comparable)object, (Comparable)object2);
    }
}

