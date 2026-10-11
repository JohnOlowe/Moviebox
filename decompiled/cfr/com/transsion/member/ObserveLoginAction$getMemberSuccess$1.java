/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member;

import com.transsion.member.ObserveLoginAction;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import zm.e;

final class ObserveLoginAction$getMemberSuccess$1
extends SuspendLambda
implements Function2 {
    int label;
    final /* synthetic */ ObserveLoginAction this$0;

    ObserveLoginAction$getMemberSuccess$1(ObserveLoginAction observeLoginAction, Continuation continuation) {
        this.this$0 = observeLoginAction;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        ObserveLoginAction observeLoginAction = this.this$0;
        object = new ObserveLoginAction$getMemberSuccess$1(observeLoginAction, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (ObserveLoginAction$getMemberSuccess$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((ObserveLoginAction$getMemberSuccess$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object iterator) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 == 0) {
            ResultKt.b(iterator);
            iterator = ObserveLoginAction.d(this.this$0).iterator();
            while ((n8 = (int)(iterator.hasNext() ? 1 : 0)) != 0) {
                e e9 = (e)iterator.next();
                e9.onMemberStateChange();
            }
            return Unit.a;
        }
        iterator = new Iterator("call to 'resume' before 'invoke' with coroutine");
        throw iterator;
    }
}

