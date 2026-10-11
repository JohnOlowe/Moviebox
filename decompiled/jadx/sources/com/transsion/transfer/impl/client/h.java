package com.transsion.transfer.impl.client;

import com.transsion.transfer.androidasync.http.AsyncHttpClient;
import com.transsion.transfer.androidasync.http.b0;
import kotlin.jvm.functions.Function2;

/* compiled from: source */
public final /* synthetic */ class h implements AsyncHttpClient.k {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TransferClient f67839a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Function2 f67840b;

    public /* synthetic */ h(TransferClient transferClient, Function2 function2) {
        this.f67839a = transferClient;
        this.f67840b = function2;
    }

    public final void a(Exception exc, b0 b0Var) {
        TransferClient.X(this.f67839a, this.f67840b, exc, b0Var);
    }
}
