/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.util;

import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import lg.a;
import lg.a$a;

final class DownloadTransferUtils$getTransferDataList$2$1$2
extends SuspendLambda
implements Function2 {
    final /* synthetic */ Function1 $callback;
    final /* synthetic */ List $fileDataList;
    int label;

    DownloadTransferUtils$getTransferDataList$2$1$2(Function1 function1, List list2, Continuation continuation) {
        this.$callback = function1;
        this.$fileDataList = list2;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        Function1 function1 = this.$callback;
        List list2 = this.$fileDataList;
        object = new DownloadTransferUtils$getTransferDataList$2$1$2(function1, list2, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (DownloadTransferUtils$getTransferDataList$2$1$2)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((DownloadTransferUtils$getTransferDataList$2$1$2)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 == 0) {
            ResultKt.b(object);
            a$a.f(a.a, "Transfer_d", "getTransferDataList-----3", false, 4, null);
            object = this.$callback;
            List list2 = this.$fileDataList;
            object.invoke(list2);
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

