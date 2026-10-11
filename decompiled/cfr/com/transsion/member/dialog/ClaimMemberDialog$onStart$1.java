/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member.dialog;

import com.transsion.member.dialog.ClaimMemberDialog;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.u0;

final class ClaimMemberDialog$onStart$1
extends SuspendLambda
implements Function2 {
    int label;
    final /* synthetic */ ClaimMemberDialog this$0;

    ClaimMemberDialog$onStart$1(ClaimMemberDialog claimMemberDialog, Continuation continuation) {
        this.this$0 = claimMemberDialog;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        ClaimMemberDialog claimMemberDialog = this.this$0;
        object = new ClaimMemberDialog$onStart$1(claimMemberDialog, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (ClaimMemberDialog$onStart$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((ClaimMemberDialog$onStart$1)object).invokeSuspend(object2);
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
            object = this.this$0.s0();
            if (object != null) {
                long l8 = ClaimMemberDialog.q0(this.this$0);
                this.label = n9;
                object = u0.a(l8, this);
                if (object == object2) {
                    return object2;
                }
            }
        }
        this.this$0.r0();
        return Unit.a;
    }
}

