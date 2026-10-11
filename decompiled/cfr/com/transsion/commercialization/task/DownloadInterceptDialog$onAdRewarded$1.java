/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.commercialization.task;

import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import com.transsion.commercialization.task.DownloadInterceptDialog;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class DownloadInterceptDialog$onAdRewarded$1
extends SuspendLambda
implements Function2 {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ DownloadInterceptDialog this$0;

    DownloadInterceptDialog$onAdRewarded$1(DownloadInterceptDialog downloadInterceptDialog, Continuation continuation) {
        this.this$0 = downloadInterceptDialog;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        DownloadInterceptDialog downloadInterceptDialog = this.this$0;
        DownloadInterceptDialog$onAdRewarded$1 downloadInterceptDialog$onAdRewarded$1 = new DownloadInterceptDialog$onAdRewarded$1(downloadInterceptDialog, continuation);
        downloadInterceptDialog$onAdRewarded$1.L$0 = object;
        return downloadInterceptDialog$onAdRewarded$1;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (DownloadInterceptDialog$onAdRewarded$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((DownloadInterceptDialog$onAdRewarded$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 == 0) {
            boolean bl;
            Object object2;
            ResultKt.b(object);
            object = (n0)this.L$0;
            DownloadInterceptDialog.Q0(this.this$0, true);
            object = this.this$0;
            n8 = 2;
            DownloadInterceptDialog.O0((DownloadInterceptDialog)object, n8);
            object = DownloadInterceptDialog.C0(this.this$0);
            if (object != null) {
                n8 = DownloadInterceptDialog.w0(this.this$0);
                object2 = Boxing.d(n8);
                object = (Unit)object.invoke(object2);
            }
            if ((bl = ((Fragment)(object = this.this$0)).isAdded()) && !(bl = ((Fragment)(object = this.this$0)).isDetached()) && !(bl = ((Fragment)(object = this.this$0)).isRemoving())) {
                object = this.this$0;
                object2 = Result.Companion;
                ((DialogFragment)object).dismissAllowingStateLoss();
                object = Unit.a;
                try {
                    Result.constructor-impl(object);
                }
                catch (Throwable throwable) {
                    object2 = Result.Companion;
                    Object object3 = ResultKt.a(throwable);
                    Result.constructor-impl(object3);
                }
                DownloadInterceptDialog.T0(this.this$0);
                return Unit.a;
            }
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

