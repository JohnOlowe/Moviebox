/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader;

import androidx.fragment.app.FragmentActivity;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsnet.downloader.DownloadManagerApi;
import kotlin.jvm.functions.Function0;

public final class i
implements Function0 {
    public final /* synthetic */ FragmentActivity a;
    public final /* synthetic */ String b;
    public final /* synthetic */ String c;
    public final /* synthetic */ Subject d;
    public final /* synthetic */ String e;
    public final /* synthetic */ String f;
    public final /* synthetic */ String g;
    public final /* synthetic */ String h;
    public final /* synthetic */ DownloadManagerApi i;

    public /* synthetic */ i(FragmentActivity fragmentActivity, String string2, String string3, Subject subject, String string4, String string5, String string6, String string7, DownloadManagerApi downloadManagerApi) {
        this.a = fragmentActivity;
        this.b = string2;
        this.c = string3;
        this.d = subject;
        this.e = string4;
        this.f = string5;
        this.g = string6;
        this.h = string7;
        this.i = downloadManagerApi;
    }

    public final Object invoke() {
        FragmentActivity fragmentActivity = this.a;
        String string2 = this.b;
        String string3 = this.c;
        Subject subject = this.d;
        String string4 = this.e;
        String string5 = this.f;
        String string6 = this.g;
        String string7 = this.h;
        DownloadManagerApi downloadManagerApi = this.i;
        return DownloadManagerApi.c(fragmentActivity, string2, string3, subject, string4, string5, string6, string7, downloadManagerApi);
    }
}

