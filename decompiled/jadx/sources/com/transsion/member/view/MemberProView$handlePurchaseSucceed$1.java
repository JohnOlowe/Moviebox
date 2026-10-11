package com.transsion.member.view;

import androidx.appcompat.app.AppCompatActivity;
import com.therouter.TheRouter;
import com.transsion.memberapi.IMemberApi;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import zm.k;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.member.view.MemberProView$handlePurchaseSucceed$1", f = "MemberProView.kt", l = {}, m = "invokeSuspend")
/* compiled from: source */
final class MemberProView$handlePurchaseSucceed$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $buttonTitle;
    final /* synthetic */ String $title;
    int label;
    final /* synthetic */ MemberProView this$0;

    /* compiled from: source */
    public static final class a implements k {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ MemberProView f55752a;

        a(MemberProView memberProView) {
            this.f55752a = memberProView;
        }

        public void b() {
            Function0 access$getOnPurchaseSucceed$p = this.f55752a.f55728d;
            if (access$getOnPurchaseSucceed$p != null) {
                access$getOnPurchaseSucceed$p.invoke();
            }
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    MemberProView$handlePurchaseSucceed$1(MemberProView memberProView, String str, String str2, Continuation<? super MemberProView$handlePurchaseSucceed$1> continuation) {
        super(2, continuation);
        this.this$0 = memberProView;
        this.$title = str;
        this.$buttonTitle = str2;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MemberProView$handlePurchaseSucceed$1(this.this$0, this.$title, this.$buttonTitle, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.f();
        if (this.label == 0) {
            ResultKt.b(obj);
            AppCompatActivity access$safeActivity = this.this$0.t();
            if (access$safeActivity == null) {
                return Unit.f74408a;
            }
            IMemberApi iMemberApi = (IMemberApi) TheRouter.d(IMemberApi.class, new Object[0]);
            if (iMemberApi != null) {
                iMemberApi.y(access$safeActivity, this.$title, this.$buttonTitle, new a(this.this$0));
            }
            return Unit.f74408a;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((MemberProView$handlePurchaseSucceed$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
