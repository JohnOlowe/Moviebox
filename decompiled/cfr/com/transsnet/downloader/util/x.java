/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.util;

import com.transsnet.downloader.util.LocalVideoNotExistUtil;
import kotlin.jvm.functions.Function1;

public final class x
implements Function1 {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ int b;

    public /* synthetic */ x(boolean bl, int n8) {
        this.a = bl;
        this.b = n8;
    }

    public final Object invoke(Object object) {
        boolean bl = this.a;
        int n8 = this.b;
        boolean bl2 = (Boolean)object;
        return LocalVideoNotExistUtil.c(bl, n8, bl2);
    }
}

