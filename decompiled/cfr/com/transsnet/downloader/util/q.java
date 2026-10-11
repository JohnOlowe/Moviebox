/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.util;

import com.transsnet.downloader.util.DownloadUtil;
import kotlin.jvm.functions.Function2;

public final class q
implements Function2 {
    public final /* synthetic */ Function2 a;

    public /* synthetic */ q(Function2 function2) {
        this.a = function2;
    }

    public final Object invoke(Object object, Object object2) {
        Function2 function2 = this.a;
        long l8 = (Long)object;
        long l9 = (Long)object2;
        return DownloadUtil.f(function2, l8, l9);
    }
}

