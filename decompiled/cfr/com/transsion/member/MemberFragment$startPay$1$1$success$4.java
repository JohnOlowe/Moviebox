/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member;

import android.content.Context;
import com.transsion.member.MemberFragment;
import dz.a;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;

final class MemberFragment$startPay$1$1$success$4
extends SuspendLambda
implements Function2 {
    int label;
    final /* synthetic */ MemberFragment this$0;

    MemberFragment$startPay$1$1$success$4(MemberFragment memberFragment, Continuation continuation) {
        this.this$0 = memberFragment;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        MemberFragment memberFragment = this.this$0;
        object = new MemberFragment$startPay$1$1$success$4(memberFragment, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (MemberFragment$startPay$1$1$success$4)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((MemberFragment$startPay$1$1$success$4)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 == 0) {
            int n9;
            ResultKt.b(object);
            object = MemberFragment.z0(this.this$0);
            if (object == null || (n9 = object.a()) != (n8 = 1)) {
                Object object2;
                object = MemberFragment.z0(this.this$0);
                if (object != null) {
                    object2 = this.this$0;
                    object.g((a)object2);
                }
                if ((object = MemberFragment.z0(this.this$0)) != null) {
                    object2 = this.this$0.requireContext();
                    String string2 = "requireContext(...)";
                    Intrinsics.g(object2, string2);
                    object.j((Context)object2);
                }
            }
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

