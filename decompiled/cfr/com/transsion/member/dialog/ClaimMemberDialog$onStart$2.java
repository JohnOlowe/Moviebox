/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member.dialog;

import com.transsion.member.dialog.ClaimMemberDialog;
import com.transsion.member.dialog.ClaimMemberDialog$onStart$2$1;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.b;
import kotlinx.coroutines.flow.d;
import kotlinx.coroutines.flow.i1;
import kotlinx.coroutines.n0;

final class ClaimMemberDialog$onStart$2
extends SuspendLambda
implements Function2 {
    final /* synthetic */ i1 $dataFlow;
    int label;
    final /* synthetic */ ClaimMemberDialog this$0;

    ClaimMemberDialog$onStart$2(i1 i12, ClaimMemberDialog claimMemberDialog, Continuation continuation) {
        this.$dataFlow = i12;
        this.this$0 = claimMemberDialog;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        i1 i12 = this.$dataFlow;
        ClaimMemberDialog claimMemberDialog = this.this$0;
        object = new ClaimMemberDialog$onStart$2(i12, claimMemberDialog, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (ClaimMemberDialog$onStart$2)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((ClaimMemberDialog$onStart$2)object).invokeSuspend(object2);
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
            object = this.$dataFlow;
            if (object == null) return Unit.a;
            ClaimMemberDialog claimMemberDialog = this.this$0;
            ClaimMemberDialog$onStart$2$1 claimMemberDialog$onStart$2$1 = new ClaimMemberDialog$onStart$2$1(claimMemberDialog, (i1)object, null);
            this.label = n9;
            if ((object = d.i((b)object, claimMemberDialog$onStart$2$1, this)) != object2) return Unit.a;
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

