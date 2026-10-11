/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.payment.lib.strategy;

import com.transsion.payment.lib.bean.SkuBean;
import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt;

public final class GoogleStrategy$checkProductDetailParams$1$2$1$1$invokeSuspend$$inlined$sortBy$1
implements Comparator {
    public final int compare(Object object, Object object2) {
        object = ((SkuBean)object).getCoin();
        Integer n8 = null;
        if (object != null) {
            int n9 = Integer.parseInt((String)object);
            object = n9;
        } else {
            boolean bl = false;
            object = null;
        }
        object2 = ((SkuBean)object2).getCoin();
        if (object2 != null) {
            int n10 = Integer.parseInt((String)object2);
            n8 = n10;
        }
        return ComparisonsKt.d((Comparable)object, n8);
    }
}

