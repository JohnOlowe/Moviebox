/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member.dialog;

import com.transsion.member.a;
import com.transsion.member.dialog.ClaimMemberDialog;
import java.io.Serializable;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.i1;

final class ClaimMemberDialog$onStart$2$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ i1 $dataFlow;
    /* synthetic */ boolean Z$0;
    int label;
    final /* synthetic */ ClaimMemberDialog this$0;

    ClaimMemberDialog$onStart$2$1(ClaimMemberDialog claimMemberDialog, i1 i12, Continuation continuation) {
        this.this$0 = claimMemberDialog;
        this.$dataFlow = i12;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        boolean bl;
        ClaimMemberDialog claimMemberDialog = this.this$0;
        i1 i12 = this.$dataFlow;
        ClaimMemberDialog$onStart$2$1 claimMemberDialog$onStart$2$1 = new ClaimMemberDialog$onStart$2$1(claimMemberDialog, i12, continuation);
        claimMemberDialog$onStart$2$1.Z$0 = bl = ((Boolean)object).booleanValue();
        return claimMemberDialog$onStart$2$1;
    }

    public final Object invoke(boolean bl, Continuation object) {
        Serializable serializable = Boolean.valueOf(bl);
        serializable = (ClaimMemberDialog$onStart$2$1)this.create(serializable, (Continuation)object);
        object = Unit.a;
        return ((ClaimMemberDialog$onStart$2$1)serializable).invokeSuspend(object);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 == 0) {
            ResultKt.b(object);
            boolean bl = this.Z$0;
            if (!bl) {
                object = this.this$0;
                ((ClaimMemberDialog)object).r0();
            }
            object = a.a;
            Object object2 = this.$dataFlow.getValue();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("ClaimMemberDialog hasMemberShip:");
            stringBuilder.append(object2);
            object2 = stringBuilder.toString();
            ((a)object).a((String)object2);
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

