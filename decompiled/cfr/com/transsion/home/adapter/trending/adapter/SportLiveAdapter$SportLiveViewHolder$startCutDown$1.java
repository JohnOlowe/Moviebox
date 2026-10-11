/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.trending.adapter;

import androidx.lifecycle.Lifecycle$State;
import androidx.lifecycle.RepeatOnLifecycleKt;
import androidx.lifecycle.u;
import com.transsion.home.adapter.trending.adapter.SportLiveAdapter$SportLiveViewHolder;
import com.transsion.home.adapter.trending.adapter.SportLiveAdapter$SportLiveViewHolder$startCutDown$1$1;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class SportLiveAdapter$SportLiveViewHolder$startCutDown$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ u $lifecycleOwner;
    int label;
    final /* synthetic */ SportLiveAdapter$SportLiveViewHolder this$0;

    SportLiveAdapter$SportLiveViewHolder$startCutDown$1(u u8, SportLiveAdapter$SportLiveViewHolder sportLiveAdapter$SportLiveViewHolder, Continuation continuation) {
        this.$lifecycleOwner = u8;
        this.this$0 = sportLiveAdapter$SportLiveViewHolder;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        u u8 = this.$lifecycleOwner;
        SportLiveAdapter$SportLiveViewHolder sportLiveAdapter$SportLiveViewHolder = this.this$0;
        object = new SportLiveAdapter$SportLiveViewHolder$startCutDown$1(u8, sportLiveAdapter$SportLiveViewHolder, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (SportLiveAdapter$SportLiveViewHolder$startCutDown$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((SportLiveAdapter$SportLiveViewHolder$startCutDown$1)object).invokeSuspend(object2);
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
            object = this.$lifecycleOwner;
            Lifecycle$State lifecycle$State = Lifecycle$State.RESUMED;
            SportLiveAdapter$SportLiveViewHolder sportLiveAdapter$SportLiveViewHolder = this.this$0;
            SportLiveAdapter$SportLiveViewHolder$startCutDown$1$1 sportLiveAdapter$SportLiveViewHolder$startCutDown$1$1 = new SportLiveAdapter$SportLiveViewHolder$startCutDown$1$1(sportLiveAdapter$SportLiveViewHolder, null);
            this.label = n9;
            object = RepeatOnLifecycleKt.b((u)object, lifecycle$State, sportLiveAdapter$SportLiveViewHolder$startCutDown$1$1, this);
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

