package com.transsnet.login.phone;

import com.transsnet.loginapi.bean.Country;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;
import yy.a;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsnet.login.phone.LoginPhoneViewModel$checkPhoneNum$1", f = "LoginPhoneViewModel.kt", l = {}, m = "invokeSuspend")
/* compiled from: source */
final class LoginPhoneViewModel$checkPhoneNum$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $phoneNum;
    int label;
    final /* synthetic */ LoginPhoneViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    LoginPhoneViewModel$checkPhoneNum$1(LoginPhoneViewModel loginPhoneViewModel, String str, Continuation<? super LoginPhoneViewModel$checkPhoneNum$1> continuation) {
        super(2, continuation);
        this.this$0 = loginPhoneViewModel;
        this.$phoneNum = str;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LoginPhoneViewModel$checkPhoneNum$1(this.this$0, this.$phoneNum, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.f();
        if (this.label == 0) {
            ResultKt.b(obj);
            Country a11 = a.f77576a.a(this.this$0.b(), this.$phoneNum);
            if (a11 != null) {
                String str = this.$phoneNum;
                LoginPhoneViewModel loginPhoneViewModel = this.this$0;
                String substring = str.substring(a11.getCode().length() + 1, str.length());
                Intrinsics.g(substring, "substring(...)");
                loginPhoneViewModel.f72367c.n(substring);
                loginPhoneViewModel.f72366b.n(a11);
            }
            return Unit.f74408a;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((LoginPhoneViewModel$checkPhoneNum$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
