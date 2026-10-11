/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment;

import com.transsnet.downloader.R$string;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import uh.b;
import uh.b$a;

final class TransferReceivedListFragment$deleteItem$1$1
extends SuspendLambda
implements Function2 {
    int label;

    TransferReceivedListFragment$deleteItem$1$1(Continuation continuation) {
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        object = new TransferReceivedListFragment$deleteItem$1$1(continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (TransferReceivedListFragment$deleteItem$1$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((TransferReceivedListFragment$deleteItem$1$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 == 0) {
            ResultKt.b(object);
            object = b.a;
            n8 = R$string.download_delete_success;
            ((b$a)object).d(n8);
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

