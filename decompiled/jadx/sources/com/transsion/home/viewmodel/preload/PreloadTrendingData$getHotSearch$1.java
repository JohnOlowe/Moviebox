package com.transsion.home.viewmodel.preload;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.home.viewmodel.preload.PreloadTrendingData$getHotSearch$1", f = "PreloadTrendingData.kt", l = {411}, m = "invokeSuspend")
/* compiled from: source */
final class PreloadTrendingData$getHotSearch$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ PreloadTrendingData this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    PreloadTrendingData$getHotSearch$1(PreloadTrendingData preloadTrendingData, Continuation<? super PreloadTrendingData$getHotSearch$1> continuation) {
        super(2, continuation);
        this.this$0 = preloadTrendingData;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        PreloadTrendingData$getHotSearch$1 preloadTrendingData$getHotSearch$1 = new PreloadTrendingData$getHotSearch$1(this.this$0, continuation);
        preloadTrendingData$getHotSearch$1.L$0 = obj;
        return preloadTrendingData$getHotSearch$1;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v9, resolved type: com.transsion.home.bean.HotSubjectEntity} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v20, resolved type: com.transsion.home.bean.HotSubjectEntity} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v21, resolved type: com.transsion.home.bean.HotSubjectEntity} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r1 = r9.label
            r2 = 1
            if (r1 == 0) goto L_0x001e
            if (r1 != r2) goto L_0x0016
            java.lang.Object r0 = r9.L$0
            com.transsion.home.viewmodel.preload.PreloadTrendingData r0 = (com.transsion.home.viewmodel.preload.PreloadTrendingData) r0
            kotlin.ResultKt.b(r10)     // Catch:{ all -> 0x0013 }
            goto L_0x003f
        L_0x0013:
            r10 = move-exception
            goto L_0x0083
        L_0x0016:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L_0x001e:
            kotlin.ResultKt.b(r10)
            java.lang.Object r10 = r9.L$0
            kotlinx.coroutines.n0 r10 = (kotlinx.coroutines.n0) r10
            com.transsion.home.viewmodel.preload.PreloadTrendingData r10 = r9.this$0
            kotlin.Result$Companion r1 = kotlin.Result.Companion     // Catch:{ all -> 0x0013 }
            ol.e r3 = r10.f1837d     // Catch:{ all -> 0x0013 }
            r9.L$0 = r10     // Catch:{ all -> 0x0013 }
            r9.label = r2     // Catch:{ all -> 0x0013 }
            r4 = 0
            r5 = 2
            r7 = 1
            r8 = 0
            r6 = r9
            java.lang.Object r1 = ol.e.a.a(r3, r4, r5, r6, r7, r8)     // Catch:{ all -> 0x0013 }
            if (r1 != r0) goto L_0x003d
            return r0
        L_0x003d:
            r0 = r10
            r10 = r1
        L_0x003f:
            com.tn.lib.net.bean.BaseDto r10 = (com.tn.lib.net.bean.BaseDto) r10     // Catch:{ all -> 0x0013 }
            java.lang.String r1 = r10.getCode()     // Catch:{ all -> 0x0013 }
            java.lang.String r2 = "0"
            boolean r1 = kotlin.jvm.internal.Intrinsics.c(r1, r2)     // Catch:{ all -> 0x0013 }
            r2 = 0
            if (r1 == 0) goto L_0x0070
            androidx.lifecycle.b0 r0 = r0.H()     // Catch:{ all -> 0x0013 }
            java.lang.Object r1 = r10.getData()     // Catch:{ all -> 0x0013 }
            r0.n(r1)     // Catch:{ all -> 0x0013 }
            java.lang.Object r10 = r10.getData()     // Catch:{ all -> 0x0013 }
            java.lang.String r10 = com.blankj.utilcode.util.o.j(r10)     // Catch:{ all -> 0x0013 }
            if (r10 == 0) goto L_0x007e
            com.transsion.baselib.report.launch.b r0 = com.transsion.baselib.report.launch.b.f1681a     // Catch:{ all -> 0x0013 }
            com.tencent.mmkv.MMKV r0 = r0.b()     // Catch:{ all -> 0x0013 }
            java.lang.String r1 = "hot_search_words"
            r0.putString(r1, r10)     // Catch:{ all -> 0x0013 }
        L_0x006e:
            r2 = r10
            goto L_0x007e
        L_0x0070:
            com.transsion.home.bean.HotSubjectEntity r10 = r0.I()     // Catch:{ all -> 0x0013 }
            if (r10 == 0) goto L_0x007e
            androidx.lifecycle.b0 r0 = r0.H()     // Catch:{ all -> 0x0013 }
            r0.n(r10)     // Catch:{ all -> 0x0013 }
            goto L_0x006e
        L_0x007e:
            java.lang.Object r10 = kotlin.Result.m1constructorimpl(r2)     // Catch:{ all -> 0x0013 }
            goto L_0x008d
        L_0x0083:
            kotlin.Result$Companion r0 = kotlin.Result.Companion
            java.lang.Object r10 = kotlin.ResultKt.a(r10)
            java.lang.Object r10 = kotlin.Result.m1constructorimpl(r10)
        L_0x008d:
            com.transsion.home.viewmodel.preload.PreloadTrendingData r0 = r9.this$0
            java.lang.Throwable r10 = kotlin.Result.m4exceptionOrNullimpl(r10)
            if (r10 != 0) goto L_0x0096
            goto L_0x00a3
        L_0x0096:
            com.transsion.home.bean.HotSubjectEntity r10 = r0.I()
            if (r10 == 0) goto L_0x00a3
            androidx.lifecycle.b0 r0 = r0.H()
            r0.n(r10)
        L_0x00a3:
            kotlin.Unit r10 = kotlin.Unit.f74408a
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.home.viewmodel.preload.PreloadTrendingData$getHotSearch$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((PreloadTrendingData$getHotSearch$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
