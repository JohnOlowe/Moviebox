/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader;

import androidx.fragment.app.FragmentActivity;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsnet.downloader.DownloadManagerApi;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref$ObjectRef;

public final class c
implements Function0 {
    public final /* synthetic */ DownloadManagerApi a;
    public final /* synthetic */ FragmentActivity b;
    public final /* synthetic */ DownloadBean c;
    public final /* synthetic */ String d;
    public final /* synthetic */ Ref$ObjectRef e;
    public final /* synthetic */ String f;
    public final /* synthetic */ String g;

    public /* synthetic */ c(DownloadManagerApi downloadManagerApi, FragmentActivity fragmentActivity, DownloadBean downloadBean, String string2, Ref$ObjectRef ref$ObjectRef, String string3, String string4) {
        this.a = downloadManagerApi;
        this.b = fragmentActivity;
        this.c = downloadBean;
        this.d = string2;
        this.e = ref$ObjectRef;
        this.f = string3;
        this.g = string4;
    }

    public final Object invoke() {
        DownloadManagerApi downloadManagerApi = this.a;
        FragmentActivity fragmentActivity = this.b;
        DownloadBean downloadBean = this.c;
        String string2 = this.d;
        Ref$ObjectRef ref$ObjectRef = this.e;
        String string3 = this.f;
        String string4 = this.g;
        return DownloadManagerApi.g(downloadManagerApi, fragmentActivity, downloadBean, string2, ref$ObjectRef, string3, string4);
    }
}

