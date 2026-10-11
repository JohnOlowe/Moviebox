/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.viewmodel.preload;

import com.transsion.home.viewmodel.preload.PreloadTrendingData;
import com.transsion.home.viewmodel.preload.PreloadTrendingData$loadOperatingDataFromNet$1$op$1;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;

final class PreloadTrendingData$loadOperatingDataFromNet$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ String $version;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ PreloadTrendingData this$0;

    PreloadTrendingData$loadOperatingDataFromNet$1(PreloadTrendingData preloadTrendingData, String string2, Continuation continuation) {
        this.this$0 = preloadTrendingData;
        this.$version = string2;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        PreloadTrendingData preloadTrendingData = this.this$0;
        String string2 = this.$version;
        PreloadTrendingData$loadOperatingDataFromNet$1 preloadTrendingData$loadOperatingDataFromNet$1 = new PreloadTrendingData$loadOperatingDataFromNet$1(preloadTrendingData, string2, continuation);
        preloadTrendingData$loadOperatingDataFromNet$1.L$0 = object;
        return preloadTrendingData$loadOperatingDataFromNet$1;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (PreloadTrendingData$loadOperatingDataFromNet$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((PreloadTrendingData$loadOperatingDataFromNet$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final Object invokeSuspend(Object object) {
        Object object2 = IntrinsicsKt.f();
        int n8 = this.label;
        int n9 = 1;
        if (n8 != 0) {
            if (n8 != n9) {
                object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                throw object;
            }
            ResultKt.b(object);
        } else {
            ResultKt.b(object);
            Object object3 = object = this.L$0;
            object3 = (n0)object;
            object = this.this$0;
            String string2 = this.$version;
            PreloadTrendingData$loadOperatingDataFromNet$1$op$1 preloadTrendingData$loadOperatingDataFromNet$1$op$1 = new PreloadTrendingData$loadOperatingDataFromNet$1$op$1((PreloadTrendingData)object, string2, null);
            int n10 = 3;
            object = i.d((n0)object3, null, null, preloadTrendingData$loadOperatingDataFromNet$1$op$1, n10, null);
            this.label = n9;
            object = object.join(this);
            if (object == object2) {
                return object2;
            }
        }
        PreloadTrendingData.t(this.this$0, false);
        return Unit.a;
    }
}

