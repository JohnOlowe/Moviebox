package com.transsion.lib_web.cache;

import android.os.Handler;
import android.os.Looper;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.n0;

@SourceDebugExtension
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)Ljava/lang/String;"}, k = 3, mv = {2, 0, 0})
@DebugMetadata(c = "com.transsion.lib_web.cache.TWebViewAdCacheManager$getAdStatus$2", f = "TWebViewAdCacheManager.kt", l = {325}, m = "invokeSuspend")
/* compiled from: source */
final class TWebViewAdCacheManager$getAdStatus$2 extends SuspendLambda implements Function2<n0, Continuation<? super String>, Object> {
    private /* synthetic */ Object L$0;
    int label;

    TWebViewAdCacheManager$getAdStatus$2(Continuation<? super TWebViewAdCacheManager$getAdStatus$2> continuation) {
        super(2, continuation);
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        TWebViewAdCacheManager$getAdStatus$2 tWebViewAdCacheManager$getAdStatus$2 = new TWebViewAdCacheManager$getAdStatus$2(continuation);
        tWebViewAdCacheManager$getAdStatus$2.L$0 = obj;
        return tWebViewAdCacheManager$getAdStatus$2;
    }

    public final Object invokeSuspend(Object obj) {
        Object f11 = IntrinsicsKt.f();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.b(obj);
            n0 n0Var = (n0) this.L$0;
            this.L$0 = n0Var;
            this.label = 1;
            CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.c(this), 1);
            cancellableContinuationImpl.initCancellability();
            new Handler(Looper.getMainLooper()).post(new TWebViewAdCacheManager$getAdStatus$2$1$1(n0Var, cancellableContinuationImpl));
            obj = cancellableContinuationImpl.getResult();
            if (obj == IntrinsicsKt.f()) {
                DebugProbesKt.c(this);
            }
            if (obj == f11) {
                return f11;
            }
        } else if (i11 == 1) {
            n0 n0Var2 = (n0) this.L$0;
            ResultKt.b(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return obj;
    }

    public final Object invoke(n0 n0Var, Continuation<? super String> continuation) {
        return ((TWebViewAdCacheManager$getAdStatus$2) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
