/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.util;

import com.transsnet.downloader.util.DownloadUtil;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$ObjectRef;

public final class r
implements Function1 {
    public final /* synthetic */ Ref$ObjectRef a;

    public /* synthetic */ r(Ref$ObjectRef ref$ObjectRef) {
        this.a = ref$ObjectRef;
    }

    public final Object invoke(Object object) {
        Ref$ObjectRef ref$ObjectRef = this.a;
        object = (String)object;
        return DownloadUtil.a(ref$ObjectRef, (String)object);
    }
}

