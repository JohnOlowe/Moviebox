/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member.dialog;

import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import com.transsion.member.dialog.CheckMemberRightsLoadingDialog;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class CheckMemberRightsLoadingDialog$analysis$1
extends SuspendLambda
implements Function2 {
    int label;
    final /* synthetic */ CheckMemberRightsLoadingDialog this$0;

    CheckMemberRightsLoadingDialog$analysis$1(CheckMemberRightsLoadingDialog checkMemberRightsLoadingDialog, Continuation continuation) {
        this.this$0 = checkMemberRightsLoadingDialog;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        CheckMemberRightsLoadingDialog checkMemberRightsLoadingDialog = this.this$0;
        object = new CheckMemberRightsLoadingDialog$analysis$1(checkMemberRightsLoadingDialog, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (CheckMemberRightsLoadingDialog$analysis$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((CheckMemberRightsLoadingDialog$analysis$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 == 0) {
            ResultKt.b(object);
            object = this.this$0;
            boolean bl = ((Fragment)object).isAdded();
            if (bl && !(bl = ((Fragment)(object = this.this$0)).isDetached())) {
                object = this.this$0;
                ((DialogFragment)object).dismissAllowingStateLoss();
            }
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

