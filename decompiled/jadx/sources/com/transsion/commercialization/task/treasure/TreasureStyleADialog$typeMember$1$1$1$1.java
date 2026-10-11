package com.transsion.commercialization.task.treasure;

import com.therouter.TheRouter;
import com.transsion.memberapi.IMemberApi;
import com.transsion.memberapi.MemberSource;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import ok.c;
import zm.b;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.commercialization.task.treasure.TreasureStyleADialog$typeMember$1$1$1$1", f = "TreasureStyleADialog.kt", l = {}, m = "invokeSuspend")
/* compiled from: source */
final class TreasureStyleADialog$typeMember$1$1$1$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ TreasureStyleADialog this$0;

    /* compiled from: source */
    public static final class a implements b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ TreasureStyleADialog f53117a;

        a(TreasureStyleADialog treasureStyleADialog) {
            this.f53117a = treasureStyleADialog;
        }

        public void a() {
            c cVar = c.f62876a;
            String classTag = this.f53117a.getClassTag();
            cVar.a(classTag + " --> typeMember() --> 开通会员失败");
        }

        public void onSuccess() {
            ok.b s02 = this.f53117a.f53113f;
            if (s02 != null) {
                s02.onSuccess();
            }
            this.f53117a.dismissAllowingStateLoss();
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TreasureStyleADialog$typeMember$1$1$1$1(TreasureStyleADialog treasureStyleADialog, Continuation<? super TreasureStyleADialog$typeMember$1$1$1$1> continuation) {
        super(2, continuation);
        this.this$0 = treasureStyleADialog;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TreasureStyleADialog$typeMember$1$1$1$1(this.this$0, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.f();
        if (this.label == 0) {
            ResultKt.b(obj);
            IMemberApi iMemberApi = (IMemberApi) TheRouter.d(IMemberApi.class, new Object[0]);
            if (iMemberApi != null) {
                IMemberApi.a.c(iMemberApi, this.this$0.getActivity(), MemberSource.THREE_IN_ONE_POPUP, new a(this.this$0), false, (String) null, 24, (Object) null);
            }
            return Unit.f74408a;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((TreasureStyleADialog$typeMember$1$1$1$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
