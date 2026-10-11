/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.manager;

import com.transsion.baselib.db.download.DownloadBean;
import com.transsnet.downloader.manager.DownloadManagerImpl;
import kotlin.jvm.functions.Function1;

public final class n
implements Function1 {
    public final /* synthetic */ DownloadManagerImpl a;
    public final /* synthetic */ DownloadBean b;
    public final /* synthetic */ Function1 c;
    public final /* synthetic */ String d;

    public /* synthetic */ n(DownloadManagerImpl downloadManagerImpl, DownloadBean downloadBean, Function1 function1, String string2) {
        this.a = downloadManagerImpl;
        this.b = downloadBean;
        this.c = function1;
        this.d = string2;
    }

    public final Object invoke(Object object) {
        DownloadManagerImpl downloadManagerImpl = this.a;
        DownloadBean downloadBean = this.b;
        Function1 function1 = this.c;
        String string2 = this.d;
        boolean bl = (Boolean)object;
        return DownloadManagerImpl.P(downloadManagerImpl, downloadBean, function1, string2, bl);
    }
}

