/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.impl.client;

import com.transsion.transfer.androidasync.http.AsyncHttpClient$k;
import com.transsion.transfer.androidasync.http.b0;
import com.transsion.transfer.impl.client.TransferClient;
import kotlin.jvm.functions.Function2;

public final class h
implements AsyncHttpClient$k {
    public final /* synthetic */ TransferClient a;
    public final /* synthetic */ Function2 b;

    public /* synthetic */ h(TransferClient transferClient, Function2 function2) {
        this.a = transferClient;
        this.b = function2;
    }

    public final void a(Exception exception, b0 b02) {
        TransferClient transferClient = this.a;
        Function2 function2 = this.b;
        TransferClient.u(transferClient, function2, exception, b02);
    }
}

