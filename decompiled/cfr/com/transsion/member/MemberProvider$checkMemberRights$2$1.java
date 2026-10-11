/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member;

import com.tn.lib.net.bean.BaseDto;
import com.transsion.memberapi.MemberCheckResult;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class MemberProvider$checkMemberRights$2$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ Function1 $callback;
    final /* synthetic */ BaseDto $result;
    int label;

    MemberProvider$checkMemberRights$2$1(Function1 function1, BaseDto baseDto, Continuation continuation) {
        this.$callback = function1;
        this.$result = baseDto;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        Function1 function1 = this.$callback;
        BaseDto baseDto = this.$result;
        object = new MemberProvider$checkMemberRights$2$1(function1, baseDto, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (MemberProvider$checkMemberRights$2$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((MemberProvider$checkMemberRights$2$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 == 0) {
            ResultKt.b(object);
            object = this.$callback;
            Object object2 = this.$result;
            if (object2 != null) {
                object2 = (MemberCheckResult)((BaseDto)object2).getData();
            } else {
                n8 = 0;
                object2 = null;
            }
            object.invoke(object2);
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

