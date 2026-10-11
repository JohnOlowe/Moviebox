/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.commercialization.task;

import com.transsion.commercialization.task.DownloadInterceptDialog;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;

final class DownloadInterceptDialog$onRewardAdClose$1
extends SuspendLambda
implements Function2 {
    int label;
    final /* synthetic */ DownloadInterceptDialog this$0;

    DownloadInterceptDialog$onRewardAdClose$1(DownloadInterceptDialog downloadInterceptDialog, Continuation continuation) {
        this.this$0 = downloadInterceptDialog;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        DownloadInterceptDialog downloadInterceptDialog = this.this$0;
        object = new DownloadInterceptDialog$onRewardAdClose$1(downloadInterceptDialog, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (DownloadInterceptDialog$onRewardAdClose$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((DownloadInterceptDialog$onRewardAdClose$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 == 0) {
            ResultKt.b(object);
            object = DownloadInterceptDialog.z0(this.this$0);
            String string2 = "DownloadInterceptRewarded";
            n8 = Intrinsics.c(object, string2) ? 1 : 0;
            if (n8 != 0) {
                object = this.this$0;
                DownloadInterceptDialog.u0((DownloadInterceptDialog)object);
            } else {
                string2 = "DownloadInterceptInterstitial";
                boolean bl = Intrinsics.c(object, string2);
                if (bl) {
                    DownloadInterceptDialog.G0(this.this$0);
                    object = this.this$0;
                    DownloadInterceptDialog.t0((DownloadInterceptDialog)object);
                }
            }
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

