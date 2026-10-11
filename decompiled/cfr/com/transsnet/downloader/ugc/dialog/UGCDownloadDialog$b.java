/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.ugc.dialog;

import com.transsion.memberapi.MemberCheckResult;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import zm.a;
import zm.a$a;

public final class UGCDownloadDialog$b
implements a {
    final /* synthetic */ Function0 a;

    UGCDownloadDialog$b(Function0 function0) {
        this.a = function0;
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
        this.a.invoke();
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

