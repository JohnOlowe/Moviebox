/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.viewmodel;

import android.content.Context;
import com.transsion.shorttv.viewmodel.ShortTvViewModel;
import com.transsion.shorttv.viewmodel.ShortTvViewModel$loadCache$1$1;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;

final class ShortTvViewModel$loadCache$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ Context $context;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ ShortTvViewModel this$0;

    ShortTvViewModel$loadCache$1(ShortTvViewModel shortTvViewModel, Context context, Continuation continuation) {
        this.this$0 = shortTvViewModel;
        this.$context = context;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        ShortTvViewModel shortTvViewModel = this.this$0;
        Context context = this.$context;
        ShortTvViewModel$loadCache$1 shortTvViewModel$loadCache$1 = new ShortTvViewModel$loadCache$1(shortTvViewModel, context, continuation);
        shortTvViewModel$loadCache$1.L$0 = object;
        return shortTvViewModel$loadCache$1;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (ShortTvViewModel$loadCache$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((ShortTvViewModel$loadCache$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 == 0) {
            ResultKt.b(object);
            Object object2 = object = this.L$0;
            object2 = (n0)object;
            object = this.this$0;
            Context context = this.$context;
            ShortTvViewModel$loadCache$1$1 shortTvViewModel$loadCache$1$1 = new ShortTvViewModel$loadCache$1$1((ShortTvViewModel)object, context, null);
            i.d((n0)object2, null, null, shortTvViewModel$loadCache$1$1, 3, null);
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

