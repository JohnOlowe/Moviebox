/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.manager;

import com.transsnet.downloader.manager.StartDownloadHelper;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.c;
import lg.a;
import lg.a$a;

final class StartDownloadHelper$startDownloadResource$1$3
extends SuspendLambda
implements Function3 {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ StartDownloadHelper this$0;

    StartDownloadHelper$startDownloadResource$1$3(StartDownloadHelper startDownloadHelper, Continuation continuation) {
        this.this$0 = startDownloadHelper;
        super(3, continuation);
    }

    public final Object invoke(c object, Throwable object2, Continuation continuation) {
        StartDownloadHelper startDownloadHelper = this.this$0;
        object = new StartDownloadHelper$startDownloadResource$1$3(startDownloadHelper, continuation);
        ((StartDownloadHelper$startDownloadResource$1$3)object).L$0 = object2;
        object2 = Unit.a;
        return ((StartDownloadHelper$startDownloadResource$1$3)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 == 0) {
            ResultKt.b(object);
            Object object2 = object = this.L$0;
            object2 = (Throwable)object;
            a$a a$a = a.a;
            String string2 = StartDownloadHelper.c(this.this$0);
            object = ((Throwable)object2).getMessage();
            if (object == null) {
                object = "";
            }
            a$a.e(a$a, string2, (String)object, (Throwable)object2, false, 8, null);
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

