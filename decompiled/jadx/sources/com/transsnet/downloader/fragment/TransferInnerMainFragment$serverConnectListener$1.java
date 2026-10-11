package com.transsnet.downloader.fragment;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;

/* compiled from: source */
public final class TransferInnerMainFragment$serverConnectListener$1 implements Function4 {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ TransferInnerMainFragment f71163a;

    TransferInnerMainFragment$serverConnectListener$1(TransferInnerMainFragment transferInnerMainFragment) {
        this.f71163a = transferInnerMainFragment;
    }

    public void a(String str, String str2, boolean z10, String str3) {
        Intrinsics.h(str, "clientIp");
        Intrinsics.h(str2, "transferId");
        t1 unused = k.d(o0.a(y0.c()), (CoroutineContext) null, (CoroutineStart) null, new TransferInnerMainFragment$serverConnectListener$1$invoke$1(this.f71163a, z10, (Continuation<? super TransferInnerMainFragment$serverConnectListener$1$invoke$1>) null), 3, (Object) null);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        a((String) obj, (String) obj2, ((Boolean) obj3).booleanValue(), (String) obj4);
        return Unit.f74408a;
    }
}
