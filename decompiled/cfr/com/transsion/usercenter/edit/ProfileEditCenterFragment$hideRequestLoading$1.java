/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.edit;

import com.transsion.usercenter.edit.ProfileEditCenterFragment;
import com.transsion.usercenter.edit.ProfileEditCenterFragment$hideRequestLoading$1$1;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.y0;

final class ProfileEditCenterFragment$hideRequestLoading$1
extends SuspendLambda
implements Function2 {
    int label;
    final /* synthetic */ ProfileEditCenterFragment this$0;

    ProfileEditCenterFragment$hideRequestLoading$1(ProfileEditCenterFragment profileEditCenterFragment, Continuation continuation) {
        this.this$0 = profileEditCenterFragment;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        ProfileEditCenterFragment profileEditCenterFragment = this.this$0;
        object = new ProfileEditCenterFragment$hideRequestLoading$1(profileEditCenterFragment, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (ProfileEditCenterFragment$hideRequestLoading$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((ProfileEditCenterFragment$hideRequestLoading$1)object).invokeSuspend(object2);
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
            object = y0.c();
            ProfileEditCenterFragment profileEditCenterFragment = this.this$0;
            ProfileEditCenterFragment$hideRequestLoading$1$1 profileEditCenterFragment$hideRequestLoading$1$1 = new ProfileEditCenterFragment$hideRequestLoading$1$1(profileEditCenterFragment, null);
            this.label = n9;
            object = i.g((CoroutineContext)object, profileEditCenterFragment$hideRequestLoading$1$1, this);
            if (object != object2) return Unit.a;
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

