/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.ugc.viewmodel;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.c;

final class UGCDownloadViewModel$loadUGCSingleVideoDataForDownloadImmediately$1$2
extends SuspendLambda
implements Function3 {
    private /* synthetic */ Object L$0;
    int label;

    UGCDownloadViewModel$loadUGCSingleVideoDataForDownloadImmediately$1$2(Continuation continuation) {
        super(3, continuation);
    }

    public final Object invoke(c object, Throwable serializable, Continuation continuation) {
        serializable = new UGCDownloadViewModel$loadUGCSingleVideoDataForDownloadImmediately$1$2(continuation);
        ((UGCDownloadViewModel$loadUGCSingleVideoDataForDownloadImmediately$1$2)serializable).L$0 = object;
        object = Unit.a;
        return ((UGCDownloadViewModel$loadUGCSingleVideoDataForDownloadImmediately$1$2)serializable).invokeSuspend(object);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final Object invokeSuspend(Object object) {
        Object object2 = IntrinsicsKt.f();
        int n8 = this.label;
        int n9 = 1;
        if (n8 == 0) {
            ResultKt.b(object);
            object = (c)this.L$0;
            this.label = n9;
            n8 = 0;
            object = object.emit(null, this);
            if (object != object2) return Unit.a;
            return object2;
        }
        if (n8 == n9) {
            ResultKt.b(object);
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

