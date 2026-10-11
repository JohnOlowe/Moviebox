/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.payment.lib.strategy;

import com.android.billingclient.api.Purchase;
import com.transsion.payment.lib.strategy.GoogleStrategy;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.u0;

final class GoogleStrategy$purchasesUpdatedListener$1$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ List $purchases;
    Object L$0;
    int label;
    final /* synthetic */ GoogleStrategy this$0;

    GoogleStrategy$purchasesUpdatedListener$1$1(List list2, GoogleStrategy googleStrategy, Continuation continuation) {
        this.$purchases = list2;
        this.this$0 = googleStrategy;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        List list2 = this.$purchases;
        GoogleStrategy googleStrategy = this.this$0;
        object = new GoogleStrategy$purchasesUpdatedListener$1$1(list2, googleStrategy, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (GoogleStrategy$purchasesUpdatedListener$1$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((GoogleStrategy$purchasesUpdatedListener$1$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        boolean bl;
        Iterator iterator;
        int n8;
        Object object2;
        block5: {
            block6: {
                int n9;
                block2: {
                    block3: {
                        block4: {
                            object2 = IntrinsicsKt.f();
                            int n10 = this.label;
                            n8 = 2;
                            n9 = 1;
                            if (n10 == 0) break block2;
                            if (n10 == n9) break block3;
                            if (n10 != n8) break block4;
                            iterator = (Iterator)this.L$0;
                            ResultKt.b(object);
                            break block5;
                        }
                        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        throw object;
                    }
                    ResultKt.b(object);
                    break block6;
                }
                ResultKt.b(object);
                this.label = n9;
                long l8 = 1000L;
                object = u0.a(l8, this);
                if (object == object2) {
                    return object2;
                }
            }
            object = this.$purchases.iterator();
            iterator = object;
        }
        while (bl = iterator.hasNext()) {
            object = (Purchase)iterator.next();
            GoogleStrategy googleStrategy = this.this$0;
            this.L$0 = iterator;
            this.label = n8;
            if ((object = GoogleStrategy.p(googleStrategy, (Purchase)object, this)) != object2) continue;
            return object2;
        }
        return Unit.a;
    }
}

