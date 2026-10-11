/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.upload.log;

import cw.a;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

final class UploadLoggerManager$packLoggerFile$1$1$1$onSuccess$1
extends Lambda
implements Function1 {
    final /* synthetic */ a $uploadCallback;
    final /* synthetic */ String $url;

    UploadLoggerManager$packLoggerFile$1$1$1$onSuccess$1(a a9, String string2) {
        this.$uploadCallback = a9;
        this.$url = string2;
        super(1);
    }

    public final void invoke(String string2) {
        Intrinsics.h(string2, "logId");
        a a9 = this.$uploadCallback;
        if (a9 != null) {
            String string3 = this.$url;
            String string4 = "";
            a9.b(string2, string3, string4);
        }
    }
}

