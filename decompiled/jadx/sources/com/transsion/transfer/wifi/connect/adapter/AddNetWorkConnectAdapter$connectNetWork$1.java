package com.transsion.transfer.wifi.connect.adapter;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.transsion.transfer.wifi.connect.adapter.AddNetWorkConnectAdapter", f = "AddNetWorkConnectAdapter.kt", l = {126}, m = "connectNetWork")
/* compiled from: source */
final class AddNetWorkConnectAdapter$connectNetWork$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ AddNetWorkConnectAdapter this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    AddNetWorkConnectAdapter$connectNetWork$1(AddNetWorkConnectAdapter addNetWorkConnectAdapter, Continuation<? super AddNetWorkConnectAdapter$connectNetWork$1> continuation) {
        super(continuation);
        this.this$0 = addNetWorkConnectAdapter;
    }

    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.n(this);
    }
}
