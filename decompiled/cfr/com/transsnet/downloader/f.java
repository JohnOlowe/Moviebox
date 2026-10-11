/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader;

import androidx.fragment.app.FragmentActivity;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsnet.downloader.DownloadManagerApi;
import kotlin.jvm.functions.Function1;

public final class f
implements Function1 {
    public final /* synthetic */ FragmentActivity a;
    public final /* synthetic */ String b;
    public final /* synthetic */ String c;
    public final /* synthetic */ DownloadBean d;
    public final /* synthetic */ DownloadManagerApi e;
    public final /* synthetic */ String f;
    public final /* synthetic */ String g;

    public /* synthetic */ f(FragmentActivity fragmentActivity, String string2, String string3, DownloadBean downloadBean, DownloadManagerApi downloadManagerApi, String string4, String string5) {
        this.a = fragmentActivity;
        this.b = string2;
        this.c = string3;
        this.d = downloadBean;
        this.e = downloadManagerApi;
        this.f = string4;
        this.g = string5;
    }

    public final Object invoke(Object object) {
        FragmentActivity fragmentActivity = this.a;
        String string2 = this.b;
        String string3 = this.c;
        DownloadBean downloadBean = this.d;
        DownloadManagerApi downloadManagerApi = this.e;
        String string4 = this.f;
        String string5 = this.g;
        Object object2 = object;
        object2 = (DownloadBean)object;
        return DownloadManagerApi.r(fragmentActivity, string2, string3, downloadBean, downloadManagerApi, string4, string5, (DownloadBean)object2);
    }
}

