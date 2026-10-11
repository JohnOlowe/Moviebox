/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.viewmodel.preload;

import androidx.lifecycle.b0;
import com.blankj.utilcode.util.o;
import com.tencent.mmkv.MMKV;
import com.tn.lib.net.bean.BaseDto;
import com.transsion.baselib.report.launch.b;
import com.transsion.home.viewmodel.preload.PreloadTrendingData;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;
import ol.e;
import ol.e$a;

final class PreloadTrendingData$getHotSearch$1
extends SuspendLambda
implements Function2 {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ PreloadTrendingData this$0;

    PreloadTrendingData$getHotSearch$1(PreloadTrendingData preloadTrendingData, Continuation continuation) {
        this.this$0 = preloadTrendingData;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        PreloadTrendingData preloadTrendingData = this.this$0;
        PreloadTrendingData$getHotSearch$1 preloadTrendingData$getHotSearch$1 = new PreloadTrendingData$getHotSearch$1(preloadTrendingData, continuation);
        preloadTrendingData$getHotSearch$1.L$0 = object;
        return preloadTrendingData$getHotSearch$1;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (PreloadTrendingData$getHotSearch$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((PreloadTrendingData$getHotSearch$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object invokeSuspend(Object object) {
        Throwable throwable2;
        Object object2;
        block11: {
            Object object3;
            int n8;
            int n9;
            block10: {
                block12: {
                    object2 = IntrinsicsKt.f();
                    n9 = this.label;
                    n8 = 1;
                    if (n9 != 0) {
                        if (n9 != n8) {
                            object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            throw object;
                        }
                        object2 = (PreloadTrendingData)this.L$0;
                        try {
                            ResultKt.b(object);
                            break block10;
                        }
                        finally {
                            break block11;
                        }
                    }
                    ResultKt.b(object);
                    object = (n0)this.L$0;
                    object = this.this$0;
                    try {
                        object3 = Result.Companion;
                        e e9 = PreloadTrendingData.n((PreloadTrendingData)object);
                        this.L$0 = object;
                        this.label = n8;
                        int n10 = 2;
                        int n11 = 1;
                        object3 = e$a.a(e9, null, n10, this, n11, null);
                        if (object3 != object2) break block12;
                        return object2;
                    }
                    catch (Throwable throwable2) {}
                }
                object2 = object;
                object = object3;
            }
            object = (BaseDto)object;
            object3 = ((BaseDto)object).getCode();
            Object object4 = "0";
            n9 = Intrinsics.c(object3, object4) ? 1 : 0;
            n8 = 0;
            object4 = null;
            if (n9 != 0) {
                object2 = ((PreloadTrendingData)object2).H();
                object3 = ((BaseDto)object).getData();
                ((b0)object2).n(object3);
                object = ((BaseDto)object).getData();
                object = o.j(object);
                if (object == null) return Result.constructor-impl(object4);
                object2 = b.a;
                object2 = ((b)object2).b();
                object3 = "hot_search_words";
                ((MMKV)object2).putString((String)object3, (String)object);
            } else {
                object = PreloadTrendingData.l((PreloadTrendingData)object2);
                if (object == null) return Result.constructor-impl(object4);
                object2 = ((PreloadTrendingData)object2).H();
                ((b0)object2).n(object);
            }
            object4 = object;
            return Result.constructor-impl(object4);
        }
        object2 = Result.Companion;
        object = Result.constructor-impl(ResultKt.a(throwable2));
        object2 = this.this$0;
        object = Result.exceptionOrNull-impl(object);
        if (object == null) {
            return Unit.a;
        }
        object = PreloadTrendingData.l((PreloadTrendingData)object2);
        if (object == null) return Unit.a;
        object2 = ((PreloadTrendingData)object2).H();
        ((b0)object2).n(object);
        return Unit.a;
    }
}

