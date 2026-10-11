package com.transsion.transfer.impl.client;

import bv.a;
import com.transsion.transfer.androidasync.http.b0;

/* compiled from: source */
public final /* synthetic */ class j implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TransferClient f67842a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ b0 f67843b;

    public /* synthetic */ j(TransferClient transferClient, b0 b0Var) {
        this.f67842a = transferClient;
        this.f67843b = b0Var;
    }

    public final void g(Exception exc) {
        TransferClient.Z(this.f67842a, this.f67843b, exc);
    }
}
