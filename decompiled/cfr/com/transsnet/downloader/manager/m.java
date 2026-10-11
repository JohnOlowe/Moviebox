/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.manager;

import com.transsnet.downloader.manager.DownloadManagerImpl;
import kotlin.jvm.functions.Function1;

public final class m
implements Function1 {
    public final /* synthetic */ Function1 a;
    public final /* synthetic */ DownloadManagerImpl b;

    public /* synthetic */ m(Function1 function1, DownloadManagerImpl downloadManagerImpl) {
        this.a = function1;
        this.b = downloadManagerImpl;
    }

    public final Object invoke(Object object) {
        Function1 function1 = this.a;
        DownloadManagerImpl downloadManagerImpl = this.b;
        boolean bl = (Boolean)object;
        return DownloadManagerImpl.M(function1, downloadManagerImpl, bl);
    }
}

