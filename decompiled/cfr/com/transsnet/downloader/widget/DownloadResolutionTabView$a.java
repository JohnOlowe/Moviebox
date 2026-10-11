/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.widget;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.transsion.memberapi.MemberCheckResult;
import com.transsnet.downloader.widget.DownloadResolutionTabView;
import kotlin.jvm.internal.Intrinsics;
import zm.a;
import zm.a$a;

public final class DownloadResolutionTabView$a
implements a {
    final /* synthetic */ DownloadResolutionTabView a;
    final /* synthetic */ BaseQuickAdapter b;
    final /* synthetic */ int c;

    DownloadResolutionTabView$a(DownloadResolutionTabView downloadResolutionTabView, BaseQuickAdapter baseQuickAdapter, int n8) {
        this.a = downloadResolutionTabView;
        this.b = baseQuickAdapter;
        this.c = n8;
    }

    public void a(MemberCheckResult memberCheckResult) {
        a$a.f(this, memberCheckResult);
    }

    public void b(MemberCheckResult memberCheckResult) {
        a$a.d(this, memberCheckResult);
    }

    public void c(MemberCheckResult memberCheckResult) {
        a$a.g(this, memberCheckResult);
    }

    public void d(MemberCheckResult memberCheckResult) {
        a$a.e(this, memberCheckResult);
    }

    public void e() {
        a$a.c(this);
        DownloadResolutionTabView downloadResolutionTabView = this.a;
        BaseQuickAdapter baseQuickAdapter = this.b;
        Intrinsics.e(baseQuickAdapter);
        int n8 = this.c;
        DownloadResolutionTabView.access$refreshResolutionRes(downloadResolutionTabView, baseQuickAdapter, n8);
    }

    public void f(MemberCheckResult memberCheckResult) {
        a$a.a(this, memberCheckResult);
    }

    public void onFail(String string2) {
        Intrinsics.h(string2, "errorMsg");
        a$a.b(this, string2);
        lg.a$a a$a = lg.a.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("DownloadResolutionTabView --> initRvAndAdapter() --> \u5267\u96c6\u9009\u62e9\u5206\u8fa8\u7387 -->  ");
        stringBuilder.append(string2);
        String string3 = stringBuilder.toString();
        lg.a$a.f(a$a, "co_mem", string3, false, 4, null);
    }
}

