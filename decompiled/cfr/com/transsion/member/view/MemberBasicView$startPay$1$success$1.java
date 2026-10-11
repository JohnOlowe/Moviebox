/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member.view;

import android.content.Context;
import com.transsion.member.view.MemberBasicView;
import dz.a;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;

final class MemberBasicView$startPay$1$success$1
extends SuspendLambda
implements Function2 {
    int label;
    final /* synthetic */ MemberBasicView this$0;

    MemberBasicView$startPay$1$success$1(MemberBasicView memberBasicView, Continuation continuation) {
        this.this$0 = memberBasicView;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        MemberBasicView memberBasicView = this.this$0;
        object = new MemberBasicView$startPay$1$success$1(memberBasicView, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (MemberBasicView$startPay$1$success$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((MemberBasicView$startPay$1$success$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 == 0) {
            int n9;
            ResultKt.b(object);
            object = MemberBasicView.access$getMLoginApi(this.this$0);
            if (object == null || (n9 = object.a()) != (n8 = 1)) {
                Object object2;
                object = MemberBasicView.access$getMLoginApi(this.this$0);
                if (object != null) {
                    object2 = this.this$0;
                    object.g((a)object2);
                }
                if ((object = MemberBasicView.access$getMLoginApi(this.this$0)) != null) {
                    object2 = this.this$0.getContext();
                    String string2 = "getContext(...)";
                    Intrinsics.g(object2, string2);
                    object.j((Context)object2);
                }
            }
            if ((object = MemberBasicView.access$getPurchaseListener$p(this.this$0)) != null) {
                object.b();
            }
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

