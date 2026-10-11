package com.transsion.lib_web.cache;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 0, 0})
@DebugMetadata(c = "com.transsion.lib_web.cache.TWebViewAdCacheManager$isWebviewLoaded$2$1", f = "TWebViewAdCacheManager.kt", l = {}, m = "invokeSuspend")
/* compiled from: source */
final class TWebViewAdCacheManager$isWebviewLoaded$2$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $it;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TWebViewAdCacheManager$isWebviewLoaded$2$1(String str, Continuation<? super TWebViewAdCacheManager$isWebviewLoaded$2$1> continuation) {
        super(2, continuation);
        this.$it = str;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TWebViewAdCacheManager$isWebviewLoaded$2$1(this.$it, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.f();
        if (this.label == 0) {
            ResultKt.b(obj);
            TWebViewAdCacheManager.f55093a.g(this.$it);
            return Unit.f74408a;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((TWebViewAdCacheManager$isWebviewLoaded$2$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
