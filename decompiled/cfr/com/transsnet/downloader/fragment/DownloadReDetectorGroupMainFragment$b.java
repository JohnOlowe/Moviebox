/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment;

import com.transsion.memberapi.MemberCheckResult;
import com.transsnet.downloader.fragment.DownloadReDetectorGroupMainFragment;
import kotlin.jvm.internal.Intrinsics;
import zm.a;
import zm.a$a;

public final class DownloadReDetectorGroupMainFragment$b
implements a {
    final /* synthetic */ DownloadReDetectorGroupMainFragment a;

    DownloadReDetectorGroupMainFragment$b(DownloadReDetectorGroupMainFragment downloadReDetectorGroupMainFragment) {
        this.a = downloadReDetectorGroupMainFragment;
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
        DownloadReDetectorGroupMainFragment.k1(this.a);
    }

    public void f(MemberCheckResult memberCheckResult) {
        a$a.a(this, memberCheckResult);
    }

    public void onFail(String string2) {
        Intrinsics.h(string2, "errorMsg");
        a$a.b(this, string2);
        lg.a$a a$a = lg.a.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("DownloadReDetectorGroupMainFragment --> onSelectAllClickIfNeed() --> \u5267\u96c6\u5168\u9009 --> ");
        stringBuilder.append(string2);
        String string3 = stringBuilder.toString();
        lg.a$a.f(a$a, "co_mem", string3, false, 4, null);
    }
}

