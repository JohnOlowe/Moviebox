/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.commercialization.task;

import com.transsion.commercialization.pslink.a;
import com.transsion.commercialization.task.AdInterceptDialog;
import zm.b;

public final class AdInterceptDialog$b
implements b {
    final /* synthetic */ AdInterceptDialog a;

    AdInterceptDialog$b(AdInterceptDialog adInterceptDialog) {
        this.a = adInterceptDialog;
    }

    public void a() {
        a a9 = com.transsion.commercialization.pslink.a.a;
        String string2 = this.a.getClassTag();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        stringBuilder.append(" --> startMemberPage() --> onFailed() --> \u5f00\u901a\u4f1a\u5458\u5931\u8d25");
        string2 = stringBuilder.toString();
        a9.a(string2);
    }

    public void onSuccess() {
        a a9 = com.transsion.commercialization.pslink.a.a;
        String string2 = this.a.getClassTag();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        stringBuilder.append(" --> startMemberPage() --> onSuccess() --> \u5f00\u901a\u4f1a\u5458\u6210\u529f\uff0c\u76f4\u63a5\u4e0b\u8f7d\u4e0d\u9700\u8981\u505a\u4efb\u52a1\u4e86");
        string2 = stringBuilder.toString();
        a9.a(string2);
        AdInterceptDialog.w0(this.a, true);
        this.a.dismissAllowingStateLoss();
    }
}

