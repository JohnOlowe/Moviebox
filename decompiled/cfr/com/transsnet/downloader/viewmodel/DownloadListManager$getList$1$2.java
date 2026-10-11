/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.viewmodel;

import com.transsnet.downloader.viewmodel.DownloadListManager;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class DownloadListManager$getList$1$2
extends SuspendLambda
implements Function2 {
    final /* synthetic */ List $dataCompleteAllList;
    int label;
    final /* synthetic */ DownloadListManager this$0;

    DownloadListManager$getList$1$2(DownloadListManager downloadListManager, List list2, Continuation continuation) {
        this.this$0 = downloadListManager;
        this.$dataCompleteAllList = list2;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        DownloadListManager downloadListManager = this.this$0;
        List list2 = this.$dataCompleteAllList;
        object = new DownloadListManager$getList$1$2(downloadListManager, list2, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (DownloadListManager$getList$1$2)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((DownloadListManager$getList$1$2)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 == 0) {
            ResultKt.b(object);
            object = this.this$0;
            List list2 = this.$dataCompleteAllList;
            DownloadListManager.h((DownloadListManager)object, list2);
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

