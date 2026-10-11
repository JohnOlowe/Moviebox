/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.viewmodel;

import com.transsnet.downloader.viewmodel.DownloadResourcesDetectorViewModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class DownloadResourcesDetectorViewModel$getSDCardPathInfo$1
extends SuspendLambda
implements Function2 {
    int label;
    final /* synthetic */ DownloadResourcesDetectorViewModel this$0;

    DownloadResourcesDetectorViewModel$getSDCardPathInfo$1(DownloadResourcesDetectorViewModel downloadResourcesDetectorViewModel, Continuation continuation) {
        this.this$0 = downloadResourcesDetectorViewModel;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        DownloadResourcesDetectorViewModel downloadResourcesDetectorViewModel = this.this$0;
        object = new DownloadResourcesDetectorViewModel$getSDCardPathInfo$1(downloadResourcesDetectorViewModel, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (DownloadResourcesDetectorViewModel$getSDCardPathInfo$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((DownloadResourcesDetectorViewModel$getSDCardPathInfo$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 == 0) {
            ResultKt.b(object);
            DownloadResourcesDetectorViewModel.c(this.this$0);
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

