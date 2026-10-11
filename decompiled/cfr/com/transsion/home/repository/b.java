/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.repository;

import com.transsion.baselib.db.home.HomePreferencesIntervalTimeDbBean;
import com.transsion.home.repository.HomePreferencesRepository;
import kotlin.jvm.functions.Function2;

public final class b
implements Function2 {
    public final Object invoke(Object object, Object object2) {
        object = (HomePreferencesIntervalTimeDbBean)object;
        long l8 = (Long)object2;
        return HomePreferencesRepository.c((HomePreferencesIntervalTimeDbBean)object, l8);
    }
}

