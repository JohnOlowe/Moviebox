/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.trending.adapter;

import com.transsion.home.adapter.trending.adapter.SportLiveAdapter$SportLiveViewHolder;
import com.transsion.home.bean.LiveListItem;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.u0;

final class SportLiveAdapter$SportLiveViewHolder$startCutDown$1$1
extends SuspendLambda
implements Function2 {
    int label;
    final /* synthetic */ SportLiveAdapter$SportLiveViewHolder this$0;

    SportLiveAdapter$SportLiveViewHolder$startCutDown$1$1(SportLiveAdapter$SportLiveViewHolder sportLiveViewHolder, Continuation continuation) {
        this.this$0 = sportLiveViewHolder;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        SportLiveAdapter$SportLiveViewHolder sportLiveAdapter$SportLiveViewHolder = this.this$0;
        object = new SportLiveAdapter$SportLiveViewHolder$startCutDown$1$1(sportLiveAdapter$SportLiveViewHolder, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (SportLiveAdapter$SportLiveViewHolder$startCutDown$1$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((SportLiveAdapter$SportLiveViewHolder$startCutDown$1$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final Object invokeSuspend(Object object) {
        Object object2 = IntrinsicsKt.f();
        int n8 = this.label;
        int n9 = 1;
        if (n8 != 0) {
            if (n8 != n9) {
                object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                throw object;
            }
            ResultKt.b(object);
        } else {
            ResultKt.b(object);
            this.label = n9;
            long l8 = 1000L;
            object = u0.a(l8, this);
            if (object == object2) {
                return object2;
            }
        }
        object = this.this$0;
        object2 = SportLiveAdapter$SportLiveViewHolder.f((SportLiveAdapter$SportLiveViewHolder)object);
        ((SportLiveAdapter$SportLiveViewHolder)object).j((LiveListItem)object2);
        return Unit.a;
    }
}

