/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.util;

import com.transsnet.downloader.util.DownloadTransferUtils;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;

public final class l
implements Function1 {
    public final /* synthetic */ List a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Function1 c;

    public /* synthetic */ l(List list2, int n8, Function1 function1) {
        this.a = list2;
        this.b = n8;
        this.c = function1;
    }

    public final Object invoke(Object object) {
        List list2 = this.a;
        int n8 = this.b;
        Function1 function1 = this.c;
        object = (Map)object;
        return DownloadTransferUtils.a(list2, n8, function1, (Map)object);
    }
}

