/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.impl.client;

import com.transsion.transfer.androidasync.http.AsyncHttpClient$j;
import com.transsion.transfer.androidasync.http.k;
import com.transsion.transfer.impl.client.TransferClient;
import com.transsion.transfer.impl.client.TransferClient$a;

public final class TransferClient$e
extends AsyncHttpClient$j {
    TransferClient$e() {
    }

    public void d(Exception object, k object2, String string2) {
        object2 = TransferClient.t;
        ((TransferClient$a)object2).j();
        object = object != null ? ((Throwable)object).getMessage() : null;
        object2 = new StringBuilder();
        ((StringBuilder)object2).append("onCompleted: notifyServerClientSpaceLimit ,");
        ((StringBuilder)object2).append((String)object);
    }
}

