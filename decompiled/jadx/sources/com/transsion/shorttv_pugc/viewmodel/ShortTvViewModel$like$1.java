package com.transsion.shorttv_pugc.viewmodel;

import com.tn.lib.net.bean.BaseDto;
import com.transsion.shorttv_pugc.bean.InteractiveRespData;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import rt.a;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.shorttv_pugc.viewmodel.ShortTvViewModel$like$1", f = "ShortTvViewModel.kt", l = {339}, m = "invokeSuspend")
/* compiled from: source */
final class ShortTvViewModel$like$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $hasLike;
    final /* synthetic */ String $ugcVideoId;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ ShortTvViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    ShortTvViewModel$like$1(ShortTvViewModel shortTvViewModel, String str, boolean z10, Continuation<? super ShortTvViewModel$like$1> continuation) {
        super(2, continuation);
        this.this$0 = shortTvViewModel;
        this.$ugcVideoId = str;
        this.$hasLike = z10;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ShortTvViewModel$like$1 shortTvViewModel$like$1 = new ShortTvViewModel$like$1(this.this$0, this.$ugcVideoId, this.$hasLike, continuation);
        shortTvViewModel$like$1.L$0 = obj;
        return shortTvViewModel$like$1;
    }

    public final Object invokeSuspend(Object obj) {
        Object obj2;
        Integer num;
        Object f11 = IntrinsicsKt.f();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.b(obj);
            n0 n0Var = (n0) this.L$0;
            ShortTvViewModel shortTvViewModel = this.this$0;
            String str = this.$ugcVideoId;
            boolean z10 = this.$hasLike;
            Result.Companion companion = Result.Companion;
            a i12 = shortTvViewModel.f66674a;
            this.label = 1;
            obj = a.C0840a.i(i12, (String) null, str, z10 ? 1 : 0, this, 1, (Object) null);
            if (obj == f11) {
                return f11;
            }
        } else if (i11 == 1) {
            try {
                ResultKt.b(obj);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.Companion;
                obj2 = Result.m1constructorimpl(ResultKt.a(th2));
            }
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        InteractiveRespData interactiveRespData = (InteractiveRespData) ((BaseDto) obj).getData();
        if (interactiveRespData != null) {
            num = Boxing.d(interactiveRespData.getLikes());
        } else {
            num = null;
        }
        obj2 = Result.m1constructorimpl(String.valueOf(num));
        if (Result.m8isSuccessimpl(obj2)) {
            String str2 = (String) obj2;
        }
        Result.m4exceptionOrNullimpl(obj2);
        return Unit.f74408a;
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((ShortTvViewModel$like$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
