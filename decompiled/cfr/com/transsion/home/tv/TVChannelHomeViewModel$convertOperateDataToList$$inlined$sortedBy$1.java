/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.tv;

import com.transsion.home.bean.OperateItem;
import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt;

public final class TVChannelHomeViewModel$convertOperateDataToList$$inlined$sortedBy$1
implements Comparator {
    public final int compare(Object object, Object object2) {
        object = ((OperateItem)object).getPosition();
        object2 = ((OperateItem)object2).getPosition();
        return ComparisonsKt.d((Comparable)object, (Comparable)object2);
    }
}

