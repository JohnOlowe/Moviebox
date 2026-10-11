/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.viewmodel.preload;

import com.transsion.home.viewmodel.preload.PreloadTrendingData;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class PreloadTrendingData$loadOperatingDataFromNet$1$op$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ String $version;
    int label;
    final /* synthetic */ PreloadTrendingData this$0;

    PreloadTrendingData$loadOperatingDataFromNet$1$op$1(PreloadTrendingData preloadTrendingData, String string2, Continuation continuation) {
        this.this$0 = preloadTrendingData;
        this.$version = string2;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        PreloadTrendingData preloadTrendingData = this.this$0;
        String string2 = this.$version;
        object = new PreloadTrendingData$loadOperatingDataFromNet$1$op$1(preloadTrendingData, string2, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (PreloadTrendingData$loadOperatingDataFromNet$1$op$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((PreloadTrendingData$loadOperatingDataFromNet$1$op$1)object).invokeSuspend(object2);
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
            object = this.this$0;
            String string2 = this.$version;
            this.label = n9;
            object = PreloadTrendingData.p((PreloadTrendingData)object, string2, this);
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

