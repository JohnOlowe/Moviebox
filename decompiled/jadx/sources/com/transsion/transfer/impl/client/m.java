package com.transsion.transfer.impl.client;

import com.transsion.transfer.impl.client.TransferClient;
import kotlin.jvm.functions.Function2;

/* compiled from: source */
public final /* synthetic */ class m implements Function2 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TransferClient f67846a;

    public /* synthetic */ m(TransferClient transferClient) {
        this.f67846a = transferClient;
    }

    public final Object invoke(Object obj, Object obj2) {
        return TransferClient.g.c(this.f67846a, ((Boolean) obj).booleanValue(), (String) obj2);
    }
}
