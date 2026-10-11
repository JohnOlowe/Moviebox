package com.transsion.member;

import androidx.activity.OnBackPressedDispatcher;
import androidx.fragment.app.FragmentActivity;
import bg.c;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.transsion.memberapi.IMemberApi;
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
import zm.k;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.member.MemberFragment$handlePurchaseSucceed$1", f = "MemberFragment.kt", l = {}, m = "invokeSuspend")
/* compiled from: source */
final class MemberFragment$handlePurchaseSucceed$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $buttonTitle;
    final /* synthetic */ String $title;
    int label;
    final /* synthetic */ MemberFragment this$0;

    /* compiled from: source */
    public static final class a implements k {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ MemberFragment f55247a;

        a(MemberFragment memberFragment) {
            this.f55247a = memberFragment;
        }

        public void b() {
            OnBackPressedDispatcher onBackPressedDispatcher;
            if (!(this.f55247a.getActivity() instanceof MemberActivity)) {
                Navigator.x(TheRouter.c("/main/tab").F("tabIndex", 0), this.f55247a.requireContext(), (c) null, 2, (Object) null);
                return;
            }
            FragmentActivity activity = this.f55247a.getActivity();
            if (activity != null && (onBackPressedDispatcher = activity.getOnBackPressedDispatcher()) != null) {
                onBackPressedDispatcher.l();
            }
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    MemberFragment$handlePurchaseSucceed$1(MemberFragment memberFragment, String str, String str2, Continuation<? super MemberFragment$handlePurchaseSucceed$1> continuation) {
        super(2, continuation);
        this.this$0 = memberFragment;
        this.$title = str;
        this.$buttonTitle = str2;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MemberFragment$handlePurchaseSucceed$1(this.this$0, this.$title, this.$buttonTitle, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.f();
        if (this.label == 0) {
            ResultKt.b(obj);
            if (!Intrinsics.c(this.this$0.getActivity(), com.blankj.utilcode.util.a.b()) || !this.this$0.isVisible()) {
                return Unit.f74408a;
            }
            IMemberApi iMemberApi = (IMemberApi) TheRouter.d(IMemberApi.class, new Object[0]);
            if (iMemberApi != null) {
                FragmentActivity activity = this.this$0.getActivity();
                String str = this.$title;
                String str2 = "";
                if (str == null) {
                    str = str2;
                }
                String str3 = this.$buttonTitle;
                if (str3 != null) {
                    str2 = str3;
                }
                iMemberApi.y(activity, str, str2, new a(this.this$0));
            }
            return Unit.f74408a;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((MemberFragment$handlePurchaseSucceed$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
