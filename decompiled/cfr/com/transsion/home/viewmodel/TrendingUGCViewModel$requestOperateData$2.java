/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.viewmodel;

import com.transsion.home.viewmodel.TrendingUGCViewModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import lg.a;
import lg.a$a;

final class TrendingUGCViewModel$requestOperateData$2
extends SuspendLambda
implements Function2 {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ TrendingUGCViewModel this$0;

    TrendingUGCViewModel$requestOperateData$2(TrendingUGCViewModel trendingUGCViewModel, Continuation continuation) {
        this.this$0 = trendingUGCViewModel;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        TrendingUGCViewModel trendingUGCViewModel = this.this$0;
        TrendingUGCViewModel$requestOperateData$2 trendingUGCViewModel$requestOperateData$2 = new TrendingUGCViewModel$requestOperateData$2(trendingUGCViewModel, continuation);
        trendingUGCViewModel$requestOperateData$2.L$0 = object;
        return trendingUGCViewModel$requestOperateData$2;
    }

    public final Object invoke(Throwable serializable, Continuation object) {
        serializable = (TrendingUGCViewModel$requestOperateData$2)this.create(serializable, (Continuation)object);
        object = Unit.a;
        return ((TrendingUGCViewModel$requestOperateData$2)serializable).invokeSuspend(object);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 == 0) {
            ResultKt.b(object);
            object = (Throwable)this.L$0;
            a$a a$a = a.a;
            object = ((Throwable)object).getMessage();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("request operating cache error ");
            stringBuilder.append((String)object);
            object = stringBuilder.toString();
            a$a.c("PreloadTrending", (String)object, true);
            this.this$0.z().n(null);
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

