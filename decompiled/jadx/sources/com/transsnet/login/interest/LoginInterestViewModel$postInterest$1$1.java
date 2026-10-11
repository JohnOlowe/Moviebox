package com.transsnet.login.interest;

import com.transsnet.login.R$array;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.n0;
import vy.d;

@SourceDebugExtension
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsnet.login.interest.LoginInterestViewModel$postInterest$1$1", f = "LoginInterestViewModel.kt", l = {}, m = "invokeSuspend")
/* compiled from: source */
final class LoginInterestViewModel$postInterest$1$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ List<Integer> $datas;
    int label;
    final /* synthetic */ LoginInterestViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    LoginInterestViewModel$postInterest$1$1(LoginInterestViewModel loginInterestViewModel, List<Integer> list, Continuation<? super LoginInterestViewModel$postInterest$1$1> continuation) {
        super(2, continuation);
        this.this$0 = loginInterestViewModel;
        this.$datas = list;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LoginInterestViewModel$postInterest$1$1(this.this$0, this.$datas, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.f();
        if (this.label == 0) {
            ResultKt.b(obj);
            String[] stringArray = this.this$0.b().getResources().getStringArray(R$array.interestId);
            Intrinsics.g(stringArray, "getStringArray(...)");
            StringBuilder sb2 = new StringBuilder();
            List<Integer> list = this.$datas;
            int i11 = 0;
            for (Object next : list) {
                int i12 = i11 + 1;
                if (i11 < 0) {
                    CollectionsKt.u();
                }
                sb2.append(stringArray[((Number) next).intValue()]);
                if (i11 < list.size() - 1) {
                    sb2.append(",");
                }
                i11 = i12;
            }
            String sb3 = sb2.toString();
            Intrinsics.g(sb3, "toString(...)");
            d.f2513a.b().putString("login_show_interest", sb3);
            this.this$0.f72321b.n(sb3);
            return Unit.f74408a;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((LoginInterestViewModel$postInterest$1$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
