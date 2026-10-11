/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.lib_web.download_render;

import java.util.Comparator;
import jm.a;
import kotlin.comparisons.ComparisonsKt;

public final class FileDownloadTaskManager$updateTask$lambda$9$$inlined$sortedByDescending$1
implements Comparator {
    public final int compare(Object object, Object object2) {
        object2 = ((a)object2).a().getPriority();
        long l8 = Long.MIN_VALUE;
        long l9 = object2 != null ? (Long)object2 : l8;
        object2 = l9;
        if ((object = ((a)object).a().getPriority()) != null) {
            l8 = (Long)object;
        }
        object = l8;
        return ComparisonsKt.d((Comparable)object2, (Comparable)object);
    }
}

