/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.fragment.tab;

import androidx.lifecycle.b0;
import com.transsion.home.fragment.tab.TrendingFragment;
import com.transsion.home.viewmodel.TrendingViewModel;
import java.io.Serializable;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

final class TrendingFragment$initViewModel$2$1
extends SuspendLambda
implements Function2 {
    /* synthetic */ boolean Z$0;
    int label;
    final /* synthetic */ TrendingFragment this$0;

    TrendingFragment$initViewModel$2$1(TrendingFragment trendingFragment, Continuation continuation) {
        this.this$0 = trendingFragment;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        boolean bl;
        TrendingFragment trendingFragment = this.this$0;
        TrendingFragment$initViewModel$2$1 trendingFragment$initViewModel$2$1 = new TrendingFragment$initViewModel$2$1(trendingFragment, continuation);
        trendingFragment$initViewModel$2$1.Z$0 = bl = ((Boolean)object).booleanValue();
        return trendingFragment$initViewModel$2$1;
    }

    public final Object invoke(boolean bl, Continuation object) {
        Serializable serializable = Boolean.valueOf(bl);
        serializable = (TrendingFragment$initViewModel$2$1)this.create(serializable, (Continuation)object);
        object = Unit.a;
        return ((TrendingFragment$initViewModel$2$1)serializable).invokeSuspend(object);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 == 0) {
            ResultKt.b(object);
            boolean bl = this.Z$0;
            Object object2 = TrendingFragment.X0(this.this$0);
            if (object2 != null && (object2 = ((TrendingViewModel)object2).V()) != null) {
                object = Boxing.a(bl);
                ((b0)object2).n(object);
            }
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

