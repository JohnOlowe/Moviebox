package com.transsion.shorttv_pugc.ui.fragment;

import com.transsion.shorttv_pugc.bean.ShortTvInnerPlayBean;
import com.transsion.shorttv_pugc.viewmodel.ShortTvViewModel;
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

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.shorttv_pugc.ui.fragment.ShortTvDetailListFragment$loadData$1", f = "ShortTvDetailListFragment.kt", l = {477}, m = "invokeSuspend")
/* compiled from: source */
final class ShortTvDetailListFragment$loadData$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ ShortTvDetailListFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    ShortTvDetailListFragment$loadData$1(ShortTvDetailListFragment shortTvDetailListFragment, Continuation<? super ShortTvDetailListFragment$loadData$1> continuation) {
        super(2, continuation);
        this.this$0 = shortTvDetailListFragment;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ShortTvDetailListFragment$loadData$1(this.this$0, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        int i11;
        Object f11 = IntrinsicsKt.f();
        int i12 = this.label;
        if (i12 == 0) {
            ResultKt.b(obj);
            ShortTvViewModel t02 = this.this$0.z0();
            String o02 = this.this$0.f66371n;
            Intrinsics.e(o02);
            t02.e0(o02);
            ShortTvViewModel t03 = this.this$0.z0();
            String s02 = this.this$0.f66369l;
            this.label = 1;
            obj = t03.C(s02, this);
            if (obj == f11) {
                return f11;
            }
        } else if (i12 == 1) {
            ResultKt.b(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ShortTvInnerPlayBean shortTvInnerPlayBean = (ShortTvInnerPlayBean) obj;
        if (shortTvInnerPlayBean != null) {
            i11 = shortTvInnerPlayBean.getPosition();
        } else {
            i11 = 1;
        }
        int max = Math.max(1, i11 - 2);
        ShortTvViewModel t04 = this.this$0.z0();
        String o03 = this.this$0.f66371n;
        Intrinsics.e(o03);
        t04.Z(o03, max, max + 10);
        return Unit.f74408a;
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((ShortTvDetailListFragment$loadData$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
