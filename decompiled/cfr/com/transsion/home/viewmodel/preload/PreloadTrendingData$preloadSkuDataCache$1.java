/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.viewmodel.preload;

import android.content.Context;
import androidx.lifecycle.b0;
import com.blankj.utilcode.util.o;
import com.transsion.memberapi.SkuData;
import java.lang.reflect.Type;
import kotlin.Result;
import kotlin.Result$Companion;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import zm.g;
import zm.i;

final class PreloadTrendingData$preloadSkuDataCache$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ Context $context;
    int label;

    PreloadTrendingData$preloadSkuDataCache$1(Context context, Continuation continuation) {
        this.$context = context;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        Context context = this.$context;
        object = new PreloadTrendingData$preloadSkuDataCache$1(context, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (PreloadTrendingData$preloadSkuDataCache$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((PreloadTrendingData$preloadSkuDataCache$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object invokeSuspend(Object object) {
        Throwable throwable2;
        block4: {
            block3: {
                IntrinsicsKt.f();
                int n8 = this.label;
                if (n8 != 0) {
                    object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    throw object;
                }
                ResultKt.b(object);
                object = this.$context;
                try {
                    Object object2 = Result.Companion;
                    object2 = new g();
                    object = ((g)object2).a((Context)object);
                    if (object == null) break block3;
                    object2 = SkuData.class;
                    Type[] typeArray = null;
                    typeArray = new Type[]{};
                    object2 = o.h(object2, typeArray);
                    object = o.e((String)object, (Type)object2);
                    object = (SkuData)object;
                    object2 = i.a;
                    object2 = ((i)object2).b();
                    ((b0)object2).n(object);
                }
                catch (Throwable throwable2) {
                    break block4;
                }
            }
            object = Unit.a;
            Result.constructor-impl(object);
            return Unit.a;
        }
        Result$Companion result$Companion = Result.Companion;
        Object object3 = ResultKt.a(throwable2);
        Result.constructor-impl(object3);
        return Unit.a;
    }
}

