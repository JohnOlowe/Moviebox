/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader;

import android.content.Context;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsnet.downloader.DownloadManagerApi;
import com.transsnet.downloader.DownloadManagerApi$playNow$1;
import kotlin.jvm.functions.Function1;

public final class t
implements Function1 {
    public final /* synthetic */ DownloadManagerApi a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ String c;

    public /* synthetic */ t(DownloadManagerApi downloadManagerApi, Context context, String string2) {
        this.a = downloadManagerApi;
        this.b = context;
        this.c = string2;
    }

    public final Object invoke(Object object) {
        DownloadManagerApi downloadManagerApi = this.a;
        Context context = this.b;
        String string2 = this.c;
        object = (DownloadBean)object;
        return DownloadManagerApi$playNow$1.a(downloadManagerApi, context, string2, (DownloadBean)object);
    }
}

