package com.transsion.home.fragment.tab;

import androidx.lifecycle.b0;
import com.therouter.TheRouter;
import com.transsion.home.viewmodel.TrendingViewModel;
import com.transsion.memberapi.IMemberApi;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.d;
import kotlinx.coroutines.flow.i1;
import kotlinx.coroutines.n0;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.home.fragment.tab.TrendingFragment$initViewModel$2", f = "TrendingFragment.kt", l = {453}, m = "invokeSuspend")
/* compiled from: source */
final class TrendingFragment$initViewModel$2 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ TrendingFragment this$0;

    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.transsion.home.fragment.tab.TrendingFragment$initViewModel$2$1", f = "TrendingFragment.kt", l = {}, m = "invokeSuspend")
    /* renamed from: com.transsion.home.fragment.tab.TrendingFragment$initViewModel$2$1  reason: invalid class name */
    /* compiled from: source */
    static final class AnonymousClass1 extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {
        /* synthetic */ boolean Z$0;
        int label;

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 r02 = new AnonymousClass1(trendingFragment, continuation);
            r02.Z$0 = ((Boolean) obj).booleanValue();
            return r02;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return invoke(((Boolean) obj).booleanValue(), (Continuation<? super Unit>) (Continuation) obj2);
        }

        public final Object invokeSuspend(Object obj) {
            b0 V;
            IntrinsicsKt.f();
            if (this.label == 0) {
                ResultKt.b(obj);
                boolean z10 = this.Z$0;
                TrendingViewModel X0 = trendingFragment.f1777j;
                if (!(X0 == null || (V = X0.V()) == null)) {
                    V.n(Boxing.a(z10));
                }
                return Unit.f74408a;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(boolean z10, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(Boolean.valueOf(z10), continuation)).invokeSuspend(Unit.f74408a);
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TrendingFragment$initViewModel$2(TrendingFragment trendingFragment, Continuation<? super TrendingFragment$initViewModel$2> continuation) {
        super(2, continuation);
        this.this$0 = trendingFragment;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TrendingFragment$initViewModel$2(this.this$0, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        i1 d11;
        Object f11 = IntrinsicsKt.f();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.b(obj);
            IMemberApi iMemberApi = (IMemberApi) TheRouter.d(IMemberApi.class, new Object[0]);
            if (!(iMemberApi == null || (d11 = iMemberApi.d()) == null)) {
                final TrendingFragment trendingFragment = this.this$0;
                AnonymousClass1 r12 = new AnonymousClass1((Continuation<? super AnonymousClass1>) null);
                this.label = 1;
                if (d.i(d11, r12, this) == f11) {
                    return f11;
                }
            }
        } else if (i11 == 1) {
            ResultKt.b(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.f74408a;
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((TrendingFragment$initViewModel$2) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
