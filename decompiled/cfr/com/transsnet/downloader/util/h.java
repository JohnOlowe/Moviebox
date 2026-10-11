/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.util;

import com.therouter.TheRouter;
import com.transsion.memberapi.IPremiumApi;

public final class h {
    public static final h a;

    static {
        h h9;
        a = h9 = new h();
    }

    private h() {
    }

    public final boolean a() {
        boolean bl = false;
        Object object = new Object[]{};
        Class<IPremiumApi> clazz = IPremiumApi.class;
        if ((object = (IPremiumApi)TheRouter.d(clazz, (Object[])object)) != null) {
            bl = object.u();
        }
        return bl;
    }
}

