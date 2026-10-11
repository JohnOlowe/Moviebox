/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.web.fragment;

import com.transsion.web.fragment.WebFragmentV2$addJsInterface$2$1;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.c;
import lg.a;
import lg.a$a;

final class WebFragmentV2$addJsInterface$2$1$request$1$2
extends SuspendLambda
implements Function3 {
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;
    final /* synthetic */ WebFragmentV2$addJsInterface$2$1 this$0;

    WebFragmentV2$addJsInterface$2$1$request$1$2(WebFragmentV2$addJsInterface$2$1 var1_1, Continuation continuation) {
        this.this$0 = var1_1;
        super(3, continuation);
    }

    public final Object invoke(c object, Throwable throwable, Continuation continuation) {
        WebFragmentV2$addJsInterface$2$1 webFragmentV2$addJsInterface$2$1 = this.this$0;
        WebFragmentV2$addJsInterface$2$1$request$1$2 webFragmentV2$addJsInterface$2$1$request$1$2 = new WebFragmentV2$addJsInterface$2$1$request$1$2(webFragmentV2$addJsInterface$2$1, continuation);
        webFragmentV2$addJsInterface$2$1$request$1$2.L$0 = object;
        webFragmentV2$addJsInterface$2$1$request$1$2.L$1 = throwable;
        object = Unit.a;
        return webFragmentV2$addJsInterface$2$1$request$1$2.invokeSuspend(object);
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
            object = (c)this.L$0;
            Object object3 = (Throwable)this.L$1;
            a$a a$a = a.a;
            String string2 = this.this$0.getTAG();
            StringBuilder stringBuilder = new StringBuilder();
            String string3 = "requestApiData, error :";
            stringBuilder.append(string3);
            stringBuilder.append(object3);
            object3 = stringBuilder.toString();
            a$a.c(string2, (String)object3, n9 != 0);
            n8 = 0;
            object3 = null;
            this.L$0 = null;
            this.label = n9;
            object = object.emit(null, this);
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

