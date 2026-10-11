/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.commercialization.task;

import com.transsion.commercialization.task.DownloadInterceptAdHelper;
import kotlin.jvm.functions.Function1;

public final class e
implements Function1 {
    public final /* synthetic */ DownloadInterceptAdHelper a;

    public /* synthetic */ e(DownloadInterceptAdHelper downloadInterceptAdHelper) {
        this.a = downloadInterceptAdHelper;
    }

    public final Object invoke(Object object) {
        DownloadInterceptAdHelper downloadInterceptAdHelper = this.a;
        int n8 = (Integer)object;
        return DownloadInterceptAdHelper.a(downloadInterceptAdHelper, n8);
    }
}

