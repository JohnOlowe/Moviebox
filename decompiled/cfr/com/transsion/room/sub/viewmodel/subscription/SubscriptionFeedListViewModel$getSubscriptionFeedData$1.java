/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.sub.viewmodel.subscription;

import androidx.lifecycle.b0;
import com.tn.lib.net.bean.BaseDto;
import com.transsion.room.sub.viewmodel.subscription.SubscriptionFeedListViewModel;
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

final class SubscriptionFeedListViewModel$getSubscriptionFeedData$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ String $cursor;
    int label;
    final /* synthetic */ SubscriptionFeedListViewModel this$0;

    SubscriptionFeedListViewModel$getSubscriptionFeedData$1(SubscriptionFeedListViewModel subscriptionFeedListViewModel, String string2, Continuation continuation) {
        this.this$0 = subscriptionFeedListViewModel;
        this.$cursor = string2;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        SubscriptionFeedListViewModel subscriptionFeedListViewModel = this.this$0;
        String string2 = this.$cursor;
        object = new SubscriptionFeedListViewModel$getSubscriptionFeedData$1(subscriptionFeedListViewModel, string2, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (SubscriptionFeedListViewModel$getSubscriptionFeedData$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((SubscriptionFeedListViewModel$getSubscriptionFeedData$1)object).invokeSuspend(object2);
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
        Object object3;
        block6: {
            object3 = IntrinsicsKt.f();
            boolean bl2 = this.label;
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
                object = SubscriptionFeedListViewModel.d((SubscriptionFeedListViewModel)object);
                object2 = a.a;
                object2 = ((vg.a$a)object2).a();
                charSequence = this.$cursor;
                charSequence = String.valueOf(charSequence);
                int n8 = SubscriptionFeedListViewModel.c();
                this.label = bl;
                object = object.b((String)object2, (String)charSequence, n8, this);
                if (object != object3) break block6;
                return object3;
            }
            catch (Exception exception2) {}
        }
        object = (BaseDto)object;
        object3 = ((BaseDto)object).getData();
        object2 = new StringBuilder();
        charSequence = "Feed List: ";
        ((StringBuilder)object2).append((String)charSequence);
        ((StringBuilder)object2).append(object3);
        object3 = this.this$0;
        object3 = ((SubscriptionFeedListViewModel)object3).e();
        object = ((BaseDto)object).getData();
        ((b0)object3).n(object);
        return Unit.a;
        exception2.printStackTrace();
        object3 = lg.a.a;
        object2 = SubscriptionFeedListViewModel.class.getSimpleName();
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

