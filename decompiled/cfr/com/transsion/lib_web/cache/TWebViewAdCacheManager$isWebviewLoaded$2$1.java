/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.lib_web.cache;

import com.transsion.lib_web.cache.TWebViewAdCacheManager;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class TWebViewAdCacheManager$isWebviewLoaded$2$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ String $it;
    int label;

    TWebViewAdCacheManager$isWebviewLoaded$2$1(String string2, Continuation continuation) {
        this.$it = string2;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        String string2 = this.$it;
        object = new TWebViewAdCacheManager$isWebviewLoaded$2$1(string2, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (TWebViewAdCacheManager$isWebviewLoaded$2$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((TWebViewAdCacheManager$isWebviewLoaded$2$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 == 0) {
            ResultKt.b(object);
            object = TWebViewAdCacheManager.a;
            String string2 = this.$it;
            TWebViewAdCacheManager.b((TWebViewAdCacheManager)object, string2);
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

