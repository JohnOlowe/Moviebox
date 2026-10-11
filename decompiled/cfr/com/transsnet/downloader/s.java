/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader;

import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsnet.downloader.DownloadManagerApi;
import kotlin.jvm.functions.Function0;

public final class s
implements Function0 {
    public final /* synthetic */ String a;
    public final /* synthetic */ String b;
    public final /* synthetic */ Subject c;
    public final /* synthetic */ String d;
    public final /* synthetic */ String e;
    public final /* synthetic */ String f;
    public final /* synthetic */ String g;
    public final /* synthetic */ String h;
    public final /* synthetic */ int i;
    public final /* synthetic */ boolean j;
    public final /* synthetic */ FragmentManager k;
    public final /* synthetic */ DownloadManagerApi l;
    public final /* synthetic */ FragmentActivity m;

    public /* synthetic */ s(String string2, String string3, Subject subject, String string4, String string5, String string6, String string7, String string8, int n8, boolean bl, FragmentManager fragmentManager, DownloadManagerApi downloadManagerApi, FragmentActivity fragmentActivity) {
        this.a = string2;
        this.b = string3;
        this.c = subject;
        this.d = string4;
        this.e = string5;
        this.f = string6;
        this.g = string7;
        this.h = string8;
        this.i = n8;
        this.j = bl;
        this.k = fragmentManager;
        this.l = downloadManagerApi;
        this.m = fragmentActivity;
    }

    public final Object invoke() {
        String string2 = this.a;
        String string3 = this.b;
        Subject subject = this.c;
        String string4 = this.d;
        String string5 = this.e;
        String string6 = this.f;
        String string7 = this.g;
        String string8 = this.h;
        int n8 = this.i;
        boolean bl = this.j;
        FragmentManager fragmentManager = this.k;
        DownloadManagerApi downloadManagerApi = this.l;
        FragmentActivity fragmentActivity = this.m;
        return DownloadManagerApi.e(string2, string3, subject, string4, string5, string6, string7, string8, n8, bl, fragmentManager, downloadManagerApi, fragmentActivity);
    }
}

