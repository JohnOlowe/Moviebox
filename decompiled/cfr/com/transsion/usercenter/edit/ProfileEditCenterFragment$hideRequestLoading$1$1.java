/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.edit;

import android.view.View;
import com.transsion.usercenter.edit.ProfileEditCenterFragment;
import fw.n0;
import jg.c;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

final class ProfileEditCenterFragment$hideRequestLoading$1$1
extends SuspendLambda
implements Function2 {
    int label;
    final /* synthetic */ ProfileEditCenterFragment this$0;

    ProfileEditCenterFragment$hideRequestLoading$1$1(ProfileEditCenterFragment profileEditCenterFragment, Continuation continuation) {
        this.this$0 = profileEditCenterFragment;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        ProfileEditCenterFragment profileEditCenterFragment = this.this$0;
        object = new ProfileEditCenterFragment$hideRequestLoading$1$1(profileEditCenterFragment, continuation);
        return object;
    }

    public final Object invoke(kotlinx.coroutines.n0 object, Continuation object2) {
        object = (ProfileEditCenterFragment$hideRequestLoading$1$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((ProfileEditCenterFragment$hideRequestLoading$1$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 == 0) {
            ResultKt.b(object);
            object = (n0)this.this$0.getMViewBinding();
            if (object != null && (object = ((n0)object).h) != null) {
                c.g((View)object);
            }
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

