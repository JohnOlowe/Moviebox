/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.util;

import com.transsnet.downloader.util.DownloadUtil;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$ObjectRef;

public final class p
implements Function1 {
    public final /* synthetic */ Ref$ObjectRef a;

    public /* synthetic */ p(Ref$ObjectRef ref$ObjectRef) {
        this.a = ref$ObjectRef;
    }

    public final Object invoke(Object object) {
        Ref$ObjectRef ref$ObjectRef = this.a;
        object = (String)object;
        return DownloadUtil.e(ref$ObjectRef, (String)object);
    }
}

