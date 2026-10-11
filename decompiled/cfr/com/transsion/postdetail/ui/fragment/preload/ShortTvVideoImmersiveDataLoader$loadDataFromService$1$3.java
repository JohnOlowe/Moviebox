/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.fragment.preload;

import com.transsion.postdetail.ui.fragment.preload.ShortTvVideoImmersiveDataLoader;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.c;
import lg.a;
import lg.a$a;

final class ShortTvVideoImmersiveDataLoader$loadDataFromService$1$3
extends SuspendLambda
implements Function3 {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ ShortTvVideoImmersiveDataLoader this$0;

    ShortTvVideoImmersiveDataLoader$loadDataFromService$1$3(ShortTvVideoImmersiveDataLoader shortTvVideoImmersiveDataLoader, Continuation continuation) {
        this.this$0 = shortTvVideoImmersiveDataLoader;
        super(3, continuation);
    }

    public final Object invoke(c object, Throwable object2, Continuation continuation) {
        ShortTvVideoImmersiveDataLoader shortTvVideoImmersiveDataLoader = this.this$0;
        object = new ShortTvVideoImmersiveDataLoader$loadDataFromService$1$3(shortTvVideoImmersiveDataLoader, continuation);
        ((ShortTvVideoImmersiveDataLoader$loadDataFromService$1$3)object).L$0 = object2;
        object2 = Unit.a;
        return ((ShortTvVideoImmersiveDataLoader$loadDataFromService$1$3)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 == 0) {
            ResultKt.b(object);
            object = (Throwable)this.L$0;
            a$a a$a = a.a;
            String string2 = this.this$0.b();
            Intrinsics.g(string2, "<get-TAG>(...)");
            String string3 = String.valueOf(((Throwable)object).getMessage());
            a$a.f(a$a, string2, string3, false, 4, null);
            this.this$0.c(null);
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

