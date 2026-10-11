/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.mpush.core.interceptor;

import com.transsion.mpush.api.LocalPushMessage;
import com.transsion.mpush.core.interceptor.LocalFrequencyController;
import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt;

public final class LocalFrequencyController$sortByPushTimeAsc$$inlined$compareBy$1
implements Comparator {
    public final int compare(Object object, Object object2) {
        object = (LocalPushMessage)object;
        LocalFrequencyController localFrequencyController = LocalFrequencyController.a;
        object = ((LocalPushMessage)object).getPushTime();
        object = LocalFrequencyController.a(localFrequencyController, (String)object);
        int n8 = -1 >>> 1;
        Object object3 = n8;
        if (object == null) {
            object = object3;
        }
        object2 = ((LocalPushMessage)object2).getPushTime();
        object2 = LocalFrequencyController.a(localFrequencyController, (String)object2);
        if (object2 != null) {
            object3 = object2;
        }
        return ComparisonsKt.d((Comparable)object, (Comparable)object3);
    }
}

