/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader;

import androidx.fragment.app.FragmentActivity;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsnet.downloader.DownloadManagerApi;
import kotlin.jvm.functions.Function0;

public final class b
implements Function0 {
    public final /* synthetic */ DownloadManagerApi a;
    public final /* synthetic */ FragmentActivity b;
    public final /* synthetic */ Subject c;
    public final /* synthetic */ String d;
    public final /* synthetic */ String e;
    public final /* synthetic */ String f;
    public final /* synthetic */ String g;
    public final /* synthetic */ String h;

    public /* synthetic */ b(DownloadManagerApi downloadManagerApi, FragmentActivity fragmentActivity, Subject subject, String string2, String string3, String string4, String string5, String string6) {
        this.a = downloadManagerApi;
        this.b = fragmentActivity;
        this.c = subject;
        this.d = string2;
        this.e = string3;
        this.f = string4;
        this.g = string5;
        this.h = string6;
    }

    public final Object invoke() {
        DownloadManagerApi downloadManagerApi = this.a;
        FragmentActivity fragmentActivity = this.b;
        Subject subject = this.c;
        String string2 = this.d;
        String string3 = this.e;
        String string4 = this.f;
        String string5 = this.g;
        String string6 = this.h;
        return DownloadManagerApi.i(downloadManagerApi, fragmentActivity, subject, string2, string3, string4, string5, string6);
    }
}

