/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.fragment.tab;

import com.therouter.TheRouter;
import com.transsion.home.fragment.tab.TrendingFragment;
import com.transsion.home.fragment.tab.TrendingFragment$initViewModel$2$1;
import com.transsion.memberapi.IMemberApi;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.b;
import kotlinx.coroutines.flow.d;
import kotlinx.coroutines.n0;

final class TrendingFragment$initViewModel$2
extends SuspendLambda
implements Function2 {
    int label;
    final /* synthetic */ TrendingFragment this$0;

    TrendingFragment$initViewModel$2(TrendingFragment trendingFragment, Continuation continuation) {
        this.this$0 = trendingFragment;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        TrendingFragment trendingFragment = this.this$0;
        object = new TrendingFragment$initViewModel$2(trendingFragment, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (TrendingFragment$initViewModel$2)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((TrendingFragment$initViewModel$2)object).invokeSuspend(object2);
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
            object = new Object[]{};
            Object object3 = IMemberApi.class;
            object = (IMemberApi)TheRouter.d(object3, (Object[])object);
            if (object == null) return Unit.a;
            if ((object = object.d()) == null) return Unit.a;
            TrendingFragment trendingFragment = this.this$0;
            object3 = new TrendingFragment$initViewModel$2$1(trendingFragment, null);
            this.label = n9;
            if ((object = d.i((b)object, (Function2)object3, this)) != object2) return Unit.a;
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

