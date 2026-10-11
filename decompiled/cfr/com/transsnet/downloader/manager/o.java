/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.manager;

import com.transsion.baselib.db.download.DownloadBean;
import com.transsnet.downloader.manager.DownloadManagerImpl;
import java.util.List;
import kotlin.jvm.functions.Function1;

public final class o
implements Function1 {
    public final /* synthetic */ DownloadBean a;
    public final /* synthetic */ DownloadManagerImpl b;
    public final /* synthetic */ int c;
    public final /* synthetic */ List d;
    public final /* synthetic */ Function1 e;
    public final /* synthetic */ String f;

    public /* synthetic */ o(DownloadBean downloadBean, DownloadManagerImpl downloadManagerImpl, int n8, List list2, Function1 function1, String string2) {
        this.a = downloadBean;
        this.b = downloadManagerImpl;
        this.c = n8;
        this.d = list2;
        this.e = function1;
        this.f = string2;
    }

    public final Object invoke(Object object) {
        DownloadBean downloadBean = this.a;
        DownloadManagerImpl downloadManagerImpl = this.b;
        int n8 = this.c;
        List list2 = this.d;
        Function1 function1 = this.e;
        String string2 = this.f;
        boolean bl = (Boolean)object;
        return DownloadManagerImpl.N(downloadBean, downloadManagerImpl, n8, list2, function1, string2, bl);
    }
}

