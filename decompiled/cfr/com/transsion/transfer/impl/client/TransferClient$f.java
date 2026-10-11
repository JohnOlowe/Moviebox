/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.impl.client;

import com.transsion.transfer.androidasync.http.AsyncHttpClient$j;
import com.transsion.transfer.androidasync.http.k;
import com.transsion.transfer.impl.client.TransferClient;
import java.util.List;

public final class TransferClient$f
extends AsyncHttpClient$j {
    final /* synthetic */ List a;

    TransferClient$f(List list2) {
        this.a = list2;
    }

    public void d(Exception object, k object2, String charSequence) {
        TransferClient.t.j();
        object2 = this.a;
        object = object != null ? ((Throwable)object).getMessage() : null;
        charSequence = new StringBuilder();
        ((StringBuilder)charSequence).append("onCompleted: notifyServerTaskFinish:");
        ((StringBuilder)charSequence).append(object2);
        ((StringBuilder)charSequence).append(" ,");
        ((StringBuilder)charSequence).append((String)object);
    }
}

