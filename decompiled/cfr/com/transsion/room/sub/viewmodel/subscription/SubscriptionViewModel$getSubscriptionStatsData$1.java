/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.sub.viewmodel.subscription;

import androidx.lifecycle.b0;
import com.tn.lib.net.bean.BaseDto;
import com.transsion.room.sub.viewmodel.subscription.SubscriptionViewModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;
import lg.a$a;
import vg.a;

final class SubscriptionViewModel$getSubscriptionStatsData$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ String $uid;
    int label;
    final /* synthetic */ SubscriptionViewModel this$0;

    SubscriptionViewModel$getSubscriptionStatsData$1(SubscriptionViewModel subscriptionViewModel, String string2, Continuation continuation) {
        this.this$0 = subscriptionViewModel;
        this.$uid = string2;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        SubscriptionViewModel subscriptionViewModel = this.this$0;
        String string2 = this.$uid;
        object = new SubscriptionViewModel$getSubscriptionStatsData$1(subscriptionViewModel, string2, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (SubscriptionViewModel$getSubscriptionStatsData$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((SubscriptionViewModel$getSubscriptionStatsData$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object invokeSuspend(Object object) {
        Exception exception2;
        CharSequence charSequence;
        Object object2;
        boolean bl;
        boolean bl2;
        Object object3;
        block6: {
            object3 = IntrinsicsKt.f();
            bl2 = this.label;
            bl = true;
            if (bl2) {
                if (bl2 != bl) {
                    object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    throw object;
                }
                ResultKt.b(object);
                break block6;
            }
            ResultKt.b(object);
            try {
                object = this.this$0;
                object = SubscriptionViewModel.c((SubscriptionViewModel)object);
                object2 = a.a;
                object2 = ((vg.a$a)object2).a();
                charSequence = this.$uid;
                this.label = bl;
                object = object.a((String)object2, (String)charSequence, this);
                if (object != object3) break block6;
                return object3;
            }
            catch (Exception exception2) {}
        }
        object = (BaseDto)object;
        object3 = this.this$0;
        object3 = ((SubscriptionViewModel)object3).d();
        object = ((BaseDto)object).getData();
        ((b0)object3).n(object);
        return Unit.a;
        object3 = this.this$0.d();
        bl2 = false;
        ((b0)object3).n(null);
        exception2.printStackTrace();
        object3 = lg.a.a;
        object2 = SubscriptionViewModel.class.getSimpleName();
        Intrinsics.g(object2, "getSimpleName(...)");
        String string2 = exception2.getMessage();
        charSequence = new StringBuilder();
        String string3 = "exceptionHandler ";
        ((StringBuilder)charSequence).append(string3);
        ((StringBuilder)charSequence).append(string2);
        string2 = ((StringBuilder)charSequence).toString();
        ((a$a)object3).i((String)object2, string2, bl);
        return Unit.a;
    }
}

