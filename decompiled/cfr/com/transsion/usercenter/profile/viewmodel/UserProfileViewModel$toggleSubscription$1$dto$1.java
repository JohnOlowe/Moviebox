/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.profile.viewmodel;

import com.transsion.usercenter.profile.c;
import com.transsion.usercenter.profile.c$a;
import com.transsion.usercenter.profile.viewmodel.UserProfileViewModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import okhttp3.RequestBody;

final class UserProfileViewModel$toggleSubscription$1$dto$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ RequestBody $body;
    int label;
    final /* synthetic */ UserProfileViewModel this$0;

    UserProfileViewModel$toggleSubscription$1$dto$1(UserProfileViewModel userProfileViewModel, RequestBody requestBody, Continuation continuation) {
        this.this$0 = userProfileViewModel;
        this.$body = requestBody;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        UserProfileViewModel userProfileViewModel = this.this$0;
        RequestBody requestBody = this.$body;
        object = new UserProfileViewModel$toggleSubscription$1$dto$1(userProfileViewModel, requestBody, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (UserProfileViewModel$toggleSubscription$1$dto$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((UserProfileViewModel$toggleSubscription$1$dto$1)object).invokeSuspend(object2);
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
            c c9 = UserProfileViewModel.f(this.this$0);
            RequestBody requestBody = this.$body;
            this.label = n9;
            int n10 = 1;
            object = c$a.b(c9, null, requestBody, this, n10, null);
            if (object != object2) return object;
            return object2;
        }
        if (n8 == n9) {
            ResultKt.b(object);
            return object;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

