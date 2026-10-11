/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.login.phone;

import com.transsnet.login.phone.LoginPhoneViewModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class LoginPhoneViewModel$getCountry$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ String $spCode;
    int label;
    final /* synthetic */ LoginPhoneViewModel this$0;

    LoginPhoneViewModel$getCountry$1(LoginPhoneViewModel loginPhoneViewModel, String string2, Continuation continuation) {
        this.this$0 = loginPhoneViewModel;
        this.$spCode = string2;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        LoginPhoneViewModel loginPhoneViewModel = this.this$0;
        String string2 = this.$spCode;
        object = new LoginPhoneViewModel$getCountry$1(loginPhoneViewModel, string2, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (LoginPhoneViewModel$getCountry$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((LoginPhoneViewModel$getCountry$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 == 0) {
            ResultKt.b(object);
            object = this.this$0;
            String string2 = this.$spCode;
            object = LoginPhoneViewModel.g((LoginPhoneViewModel)object, string2);
            LoginPhoneViewModel.h(this.this$0).n(object);
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

