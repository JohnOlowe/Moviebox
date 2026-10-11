/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.util;

import com.transsion.baselib.db.download.DownloadBean;
import com.transsnet.downloader.util.LocalVideoNotExistUtil;
import kotlin.jvm.functions.Function1;
import my.b;

public final class w
implements Function1 {
    public final /* synthetic */ DownloadBean a;
    public final /* synthetic */ Function1 b;

    public /* synthetic */ w(DownloadBean downloadBean, Function1 function1) {
        this.a = downloadBean;
        this.b = function1;
    }

    public final Object invoke(Object object) {
        DownloadBean downloadBean = this.a;
        Function1 function1 = this.b;
        object = (b)object;
        return LocalVideoNotExistUtil.d(downloadBean, function1, (b)object);
    }
}

