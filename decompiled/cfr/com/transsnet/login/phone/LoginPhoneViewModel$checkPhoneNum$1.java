/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.login.phone;

import android.content.Context;
import androidx.lifecycle.b0;
import com.transsnet.login.phone.LoginPhoneViewModel;
import com.transsnet.loginapi.bean.Country;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;
import yy.a;

final class LoginPhoneViewModel$checkPhoneNum$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ String $phoneNum;
    int label;
    final /* synthetic */ LoginPhoneViewModel this$0;

    LoginPhoneViewModel$checkPhoneNum$1(LoginPhoneViewModel loginPhoneViewModel, String string2, Continuation continuation) {
        this.this$0 = loginPhoneViewModel;
        this.$phoneNum = string2;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        LoginPhoneViewModel loginPhoneViewModel = this.this$0;
        String string2 = this.$phoneNum;
        object = new LoginPhoneViewModel$checkPhoneNum$1(loginPhoneViewModel, string2, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (LoginPhoneViewModel$checkPhoneNum$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((LoginPhoneViewModel$checkPhoneNum$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 == 0) {
            ResultKt.b(object);
            object = a.a;
            Object object2 = this.this$0.b();
            Object object3 = this.$phoneNum;
            object = ((a)object).a((Context)object2, (String)object3);
            if (object != null) {
                object2 = this.$phoneNum;
                object3 = this.this$0;
                int n9 = ((Country)object).getCode().length() + 1;
                int n10 = ((String)object2).length();
                object2 = ((String)object2).substring(n9, n10);
                Intrinsics.g(object2, "substring(...)");
                b0 b02 = LoginPhoneViewModel.m((LoginPhoneViewModel)object3);
                b02.n(object2);
                object2 = LoginPhoneViewModel.h((LoginPhoneViewModel)object3);
                ((b0)object2).n(object);
            }
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

