/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.impl.client;

import com.transsion.transfer.androidasync.http.AsyncHttpClient$j;
import com.transsion.transfer.androidasync.http.k;
import com.transsion.transfer.impl.client.TransferClient;
import com.transsion.transfer.impl.client.TransferClient$a;
import kotlin.jvm.functions.Function0;

public final class TransferClient$c
extends AsyncHttpClient$j {
    final /* synthetic */ Function0 a;

    TransferClient$c(Function0 function0) {
        this.a = function0;
    }

    public void d(Exception object, k object2, String string2) {
        this.a.invoke();
        object2 = TransferClient.t;
        ((TransferClient$a)object2).j();
        object = object != null ? ((Throwable)object).getMessage() : null;
        object2 = new StringBuilder();
        ((StringBuilder)object2).append("onCompleted: notifyServerClientClose ,");
        ((StringBuilder)object2).append((String)object);
    }
}

