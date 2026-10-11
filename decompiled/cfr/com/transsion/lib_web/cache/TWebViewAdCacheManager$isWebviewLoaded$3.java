/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.lib_web.cache;

import android.os.Handler;
import android.os.Looper;
import com.transsion.lib_web.cache.TWebViewAdCacheManager$isWebviewLoaded$3$1$1;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.n;
import kotlinx.coroutines.n0;

final class TWebViewAdCacheManager$isWebviewLoaded$3
extends SuspendLambda
implements Function2 {
    private /* synthetic */ Object L$0;
    int label;

    TWebViewAdCacheManager$isWebviewLoaded$3(Continuation continuation) {
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        TWebViewAdCacheManager$isWebviewLoaded$3 tWebViewAdCacheManager$isWebviewLoaded$3 = new TWebViewAdCacheManager$isWebviewLoaded$3(continuation);
        tWebViewAdCacheManager$isWebviewLoaded$3.L$0 = object;
        return tWebViewAdCacheManager$isWebviewLoaded$3;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (TWebViewAdCacheManager$isWebviewLoaded$3)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((TWebViewAdCacheManager$isWebviewLoaded$3)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final Object invokeSuspend(Object object) {
        Object object2 = IntrinsicsKt.f();
        int n8 = this.label;
        int n9 = 1;
        if (n8 != 0) {
            if (n8 == n9) {
                object2 = (n0)this.L$0;
                ResultKt.b(object);
                return object;
            }
            object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            throw object;
        }
        ResultKt.b(object);
        this.L$0 = object = (n0)this.L$0;
        this.label = n9;
        Object object3 = IntrinsicsKt.c(this);
        Object object4 = new CancellableContinuationImpl((Continuation)object3, n9);
        ((CancellableContinuationImpl)object4).initCancellability();
        object3 = Looper.getMainLooper();
        Handler handler = new Handler((Looper)object3);
        object3 = new TWebViewAdCacheManager$isWebviewLoaded$3$1$1((n0)object, (n)object4);
        handler.post((Runnable)object3);
        object = ((CancellableContinuationImpl)object4).getResult();
        object4 = IntrinsicsKt.f();
        if (object == object4) {
            DebugProbesKt.c(this);
        }
        if (object != object2) return object;
        return object2;
    }
}

