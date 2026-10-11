/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member.dialog;

import com.therouter.TheRouter;
import com.transsion.member.dialog.CheckMemberRightsLoadingDialog;
import com.transsion.member.dialog.a;
import com.transsion.memberapi.IMemberApi;
import com.transsion.memberapi.MemberCheckResult;
import com.transsion.memberapi.MemberSceneType;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class CheckMemberRightsLoadingDialog$checkMember$1
extends SuspendLambda
implements Function2 {
    int label;
    final /* synthetic */ CheckMemberRightsLoadingDialog this$0;

    CheckMemberRightsLoadingDialog$checkMember$1(CheckMemberRightsLoadingDialog checkMemberRightsLoadingDialog, Continuation continuation) {
        this.this$0 = checkMemberRightsLoadingDialog;
        super(2, continuation);
    }

    public static /* synthetic */ Unit a(CheckMemberRightsLoadingDialog checkMemberRightsLoadingDialog, MemberCheckResult memberCheckResult) {
        return CheckMemberRightsLoadingDialog$checkMember$1.d(checkMemberRightsLoadingDialog, memberCheckResult);
    }

    private static final Unit d(CheckMemberRightsLoadingDialog checkMemberRightsLoadingDialog, MemberCheckResult memberCheckResult) {
        boolean bl = checkMemberRightsLoadingDialog.isDetached();
        if (!bl && (bl = checkMemberRightsLoadingDialog.isAdded())) {
            CheckMemberRightsLoadingDialog.p0(checkMemberRightsLoadingDialog, memberCheckResult);
            return Unit.a;
        }
        return Unit.a;
    }

    public final Continuation create(Object object, Continuation continuation) {
        CheckMemberRightsLoadingDialog checkMemberRightsLoadingDialog = this.this$0;
        object = new CheckMemberRightsLoadingDialog$checkMember$1(checkMemberRightsLoadingDialog, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (CheckMemberRightsLoadingDialog$checkMember$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((CheckMemberRightsLoadingDialog$checkMember$1)object).invokeSuspend(object2);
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
            object = new Object[]{};
            Class<IMemberApi> clazz = IMemberApi.class;
            object = (IMemberApi)TheRouter.d(clazz, (Object[])object);
            if (object == null) return Unit.a;
            MemberSceneType memberSceneType = CheckMemberRightsLoadingDialog.r0(this.this$0);
            Integer n10 = CheckMemberRightsLoadingDialog.q0(this.this$0);
            CheckMemberRightsLoadingDialog checkMemberRightsLoadingDialog = this.this$0;
            a a9 = new a(checkMemberRightsLoadingDialog);
            this.label = n9;
            if ((object = object.e(memberSceneType, n10, a9, this)) != object2) return Unit.a;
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

