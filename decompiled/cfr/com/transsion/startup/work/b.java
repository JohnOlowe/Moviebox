/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.startup.work;

import com.transsion.push.feature.tpush.IRefreshConfig;
import com.transsion.startup.work.RefreshConfigImpl;

public abstract class b {
    public static final IRefreshConfig a() {
        RefreshConfigImpl refreshConfigImpl = new RefreshConfigImpl();
        return refreshConfigImpl;
    }
}

