/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.viewmodel;

import androidx.lifecycle.b0;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.postdetail.viewmodel.LocalVideoDetailViewModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class LocalVideoDetailViewModel$fetchMovieData$1$onSuccess$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ Subject $data;
    int label;
    final /* synthetic */ LocalVideoDetailViewModel this$0;

    LocalVideoDetailViewModel$fetchMovieData$1$onSuccess$1(LocalVideoDetailViewModel localVideoDetailViewModel, Subject subject, Continuation continuation) {
        this.this$0 = localVideoDetailViewModel;
        this.$data = subject;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        LocalVideoDetailViewModel localVideoDetailViewModel = this.this$0;
        Subject subject = this.$data;
        object = new LocalVideoDetailViewModel$fetchMovieData$1$onSuccess$1(localVideoDetailViewModel, subject, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (LocalVideoDetailViewModel$fetchMovieData$1$onSuccess$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((LocalVideoDetailViewModel$fetchMovieData$1$onSuccess$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 == 0) {
            ResultKt.b(object);
            object = this.this$0.g();
            Subject subject = this.$data;
            ((b0)object).n(subject);
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

