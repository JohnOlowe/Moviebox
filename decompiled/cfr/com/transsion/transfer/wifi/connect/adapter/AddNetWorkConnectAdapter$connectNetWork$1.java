/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.wifi.connect.adapter;

import com.transsion.transfer.wifi.connect.adapter.AddNetWorkConnectAdapter;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

final class AddNetWorkConnectAdapter$connectNetWork$1
extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ AddNetWorkConnectAdapter this$0;

    AddNetWorkConnectAdapter$connectNetWork$1(AddNetWorkConnectAdapter addNetWorkConnectAdapter, Continuation continuation) {
        this.this$0 = addNetWorkConnectAdapter;
        super(continuation);
    }

    public final Object invokeSuspend(Object object) {
        int n8;
        this.result = object;
        this.label = n8 = this.label | -1 << -1;
        return AddNetWorkConnectAdapter.l(this.this$0, this);
    }
}

