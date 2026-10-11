/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.wrapperad;

import com.transsion.ad.strategy.a;
import com.transsion.baselib.report.l$a;

public final class WrapperAdProvider$initAd$4$a
implements l$a {
    WrapperAdProvider$initAd$4$a() {
    }

    public void onBackgroundStatusChange(boolean bl) {
        if (bl) {
            a a9 = a.a;
            a9.b();
        } else {
            a a10 = a.a;
            a10.a();
        }
    }
}

