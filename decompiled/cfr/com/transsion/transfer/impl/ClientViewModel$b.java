/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.impl;

import androidx.lifecycle.b0;
import com.transsion.transfer.impl.ClientViewModel;
import com.transsion.transfer.impl.TaskState;
import com.transsion.transfer.impl.client.TransferClient;
import com.transsion.transfer.impl.f;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.jvm.internal.Intrinsics;
import kv.b;

public final class ClientViewModel$b
implements f {
    final /* synthetic */ ClientViewModel a;

    ClientViewModel$b(ClientViewModel clientViewModel) {
        this.a = clientViewModel;
    }

    public void B(String string2, long l8, long l9) {
        Intrinsics.h(string2, "remoteFilePath");
        jv.b b9 = ClientViewModel.i(this.a);
        TaskState taskState = TaskState.TRANSFERRING;
        Long l10 = l8;
        Long l11 = l9;
        Triple triple = new Triple((Object)taskState, l10, l11);
        Pair pair = new Pair(string2, triple);
        b9.n(pair);
    }

    /*
     * Enabled aggressive block sorting
     */
    public void I(String string2, TaskState taskState, long l8, long l9, long l10, String string3) {
        Pair pair;
        Object object;
        Object object2;
        Intrinsics.h(string2, "remoteFilePath");
        Intrinsics.h((Object)taskState, "state");
        TaskState taskState2 = TaskState.CONNECTING;
        if (taskState == taskState2) {
            b b9 = b.a;
            object2 = TransferClient.t.k();
            b9.h(string2, l9, (String)object2);
        } else {
            TaskState taskState3 = TaskState.FINISH;
            if (taskState == taskState3) {
                b b10 = b.a;
                String string4 = TransferClient.t.k();
                boolean bl = true;
                object = null;
                object2 = string2;
                b10.g(string2, bl, null, l9, l10, string4);
            } else {
                TaskState taskState4;
                TaskState taskState5 = TaskState.ERROR;
                if (taskState == taskState5 || taskState == (taskState4 = TaskState.NO_FILE)) {
                    b b11 = b.a;
                    String string5 = TransferClient.t.k();
                    boolean bl = false;
                    pair = null;
                    object = "file no found";
                    object2 = string2;
                    b11.g(string2, false, (String)object, l8, l10, string5);
                }
            }
        }
        ClientViewModel$b clientViewModel$b = this;
        object2 = ClientViewModel.i(this.a);
        Long l11 = l8;
        Long l12 = l9;
        object = new Triple((Object)taskState, l11, l12);
        pair = new Pair(string2, object);
        ((jv.b)object2).n(pair);
    }

    public void M() {
        Object object = ClientViewModel.h(this.a);
        Object object2 = Boolean.FALSE;
        ((b0)object).n(object2);
        object = b.a;
        object2 = TransferClient.t.k();
        ((b)object).j("normal", (String)object2);
    }

    public void j(int n8) {
        jv.b b9 = ClientViewModel.g(this.a);
        Integer n9 = n8;
        b9.n(n9);
    }

    public void o(String string2) {
        Intrinsics.h(string2, "remoteFilePath");
        jv.b b9 = ClientViewModel.i(this.a);
        Pair pair = new Pair(string2, null);
        b9.n(pair);
    }
}

