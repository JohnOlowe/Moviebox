/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.impl;

import androidx.lifecycle.b0;
import com.transsion.transfer.impl.ClientViewModel;
import com.transsion.transfer.impl.client.TransferClient;
import kotlin.jvm.functions.Function3;
import kv.b;

public final class ClientViewModel$a
implements Function3 {
    final /* synthetic */ ClientViewModel a;

    ClientViewModel$a(ClientViewModel clientViewModel) {
        this.a = clientViewModel;
    }

    public void a(String object, boolean bl, String string2) {
        ClientViewModel.j(this.a, (String)object);
        object = ClientViewModel.h(this.a);
        Boolean bl2 = bl;
        ((b0)object).n(bl2);
        if (!bl) {
            object = b.a;
            String string3 = TransferClient.t.k();
            ((b)object).j(string2, string3);
        }
    }
}

