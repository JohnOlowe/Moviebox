/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.impl.client;

import com.transsion.transfer.androidasync.http.AsyncHttpClient$j;
import com.transsion.transfer.androidasync.http.k;
import com.transsion.transfer.impl.client.TransferClient;
import com.transsion.transfer.impl.client.TransferClient$a;
import kotlin.jvm.functions.Function1;

public final class TransferClient$d
extends AsyncHttpClient$j {
    final /* synthetic */ Function1 a;

    TransferClient$d(Function1 function1) {
        this.a = function1;
    }

    public void d(Exception exception, k object, String charSequence) {
        object = TransferClient.t;
        ((TransferClient$a)object).j();
        object = exception != null ? exception.getMessage() : null;
        charSequence = new StringBuilder();
        ((StringBuilder)charSequence).append("onCompleted: sendServerCreateNotify , e:");
        ((StringBuilder)charSequence).append((String)object);
        this.a.invoke(exception);
    }
}

