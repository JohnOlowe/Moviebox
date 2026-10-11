/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.payment.lib.strategy;

import com.android.billingclient.api.Purchase;
import com.android.billingclient.api.a;
import com.transsion.payment.lib.PaymentService;
import com.transsion.payment.lib.d;
import com.transsion.payment.lib.strategy.GoogleStrategy;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;

final class GoogleStrategy$orderCheck$1$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ List $purchaseList;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ GoogleStrategy this$0;

    GoogleStrategy$orderCheck$1$1(List list2, GoogleStrategy googleStrategy, Continuation continuation) {
        this.$purchaseList = list2;
        this.this$0 = googleStrategy;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        List list2 = this.$purchaseList;
        GoogleStrategy googleStrategy = this.this$0;
        object = new GoogleStrategy$orderCheck$1$1(list2, googleStrategy, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (GoogleStrategy$orderCheck$1$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((GoogleStrategy$orderCheck$1$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final Object invokeSuspend(Object object) {
        Object object2;
        Iterator iterator;
        Object object3 = IntrinsicsKt.f();
        int n8 = this.label;
        int n9 = 1;
        if (n8 != 0) {
            if (n8 != n9) {
                object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                throw object;
            }
            iterator = (Iterator)this.L$1;
            object2 = (GoogleStrategy)this.L$0;
            ResultKt.b(object);
        } else {
            ResultKt.b(object);
            object = this.$purchaseList;
            Intrinsics.e(object);
            object = (Iterable)object;
            iterator = this.this$0;
            object = object.iterator();
            object2 = iterator;
            iterator = object;
        }
        while (true) {
            boolean bl;
            if (!(bl = iterator.hasNext())) {
                return Unit.a;
            }
            object = (Purchase)iterator.next();
            Object object4 = d.a;
            int n10 = ((Purchase)object).e();
            Object object5 = ((Purchase)object).g();
            long l8 = ((Purchase)object).f();
            Object object6 = new StringBuilder();
            String string2 = "fetch purchase result: state ";
            ((StringBuilder)object6).append(string2);
            ((StringBuilder)object6).append(n10);
            Object object7 = " ";
            ((StringBuilder)object6).append((String)object7);
            ((StringBuilder)object6).append((String)object5);
            object5 = " result size: ";
            ((StringBuilder)object6).append((String)object5);
            ((StringBuilder)object6).append(l8);
            String string3 = ((StringBuilder)object6).toString();
            ((d)object4).a(string3);
            int n11 = ((Purchase)object).e();
            if (n11 == n9) continue;
            n11 = ((Purchase)object).e();
            String string4 = ((Purchase)object).g();
            long l9 = ((Purchase)object).f();
            StringBuilder stringBuilder = new StringBuilder();
            String string5 = "\u9047\u5230\u672a\u53d1\u8d27\u8ba2\u5355 fetch purchase result: state ";
            stringBuilder.append(string5);
            stringBuilder.append(n11);
            stringBuilder.append((String)object7);
            stringBuilder.append(string4);
            stringBuilder.append((String)object5);
            stringBuilder.append(l9);
            object7 = stringBuilder.toString();
            ((d)object4).c((String)object7);
            object4 = ((Purchase)object).a();
            n10 = 0;
            object7 = null;
            object6 = object4 != null ? (object4 = ((a)object4).a()) : null;
            string4 = ((Purchase)object).g();
            object4 = "getPurchaseToken(...)";
            Intrinsics.g(string4, (String)object4);
            string2 = ((Purchase)object).b();
            object = ((Purchase)object).d();
            if (object != null) {
                object4 = null;
                object7 = object = object.get(0);
                object7 = (String)object;
            }
            string3 = object7;
            object5 = GoogleStrategy.m((GoogleStrategy)object2);
            this.L$0 = object2;
            this.L$1 = iterator;
            this.label = n9;
            GoogleStrategy$orderCheck$1$1 googleStrategy$orderCheck$1$1 = this;
            object = ((PaymentService)object5).g((String)object7, string4, (String)object6, string2, this);
            if (object == object3) break;
        }
        return object3;
    }
}

