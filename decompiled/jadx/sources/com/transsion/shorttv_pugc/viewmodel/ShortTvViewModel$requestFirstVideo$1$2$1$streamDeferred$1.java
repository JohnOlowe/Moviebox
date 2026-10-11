package com.transsion.shorttv_pugc.viewmodel;

import com.tn.lib.net.bean.BaseDto;
import com.transsion.shorttv_pugc.ShorttvModel;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.n0;
import rt.a;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "Lcom/transsion/shorttv_pugc/ShorttvModel$PlayStreamItem;", "<anonymous>", "(Lkotlinx/coroutines/n0;)Lcom/transsion/shorttv_pugc/ShorttvModel$PlayStreamItem;"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.shorttv_pugc.viewmodel.ShortTvViewModel$requestFirstVideo$1$2$1$streamDeferred$1", f = "ShortTvViewModel.kt", l = {168}, m = "invokeSuspend")
/* compiled from: source */
final class ShortTvViewModel$requestFirstVideo$1$2$1$streamDeferred$1 extends SuspendLambda implements Function2<n0, Continuation<? super ShorttvModel.PlayStreamItem>, Object> {
    final /* synthetic */ Ref.ObjectRef<String> $ugcVideoIdMutable;
    int label;
    final /* synthetic */ ShortTvViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    ShortTvViewModel$requestFirstVideo$1$2$1$streamDeferred$1(ShortTvViewModel shortTvViewModel, Ref.ObjectRef<String> objectRef, Continuation<? super ShortTvViewModel$requestFirstVideo$1$2$1$streamDeferred$1> continuation) {
        super(2, continuation);
        this.this$0 = shortTvViewModel;
        this.$ugcVideoIdMutable = objectRef;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ShortTvViewModel$requestFirstVideo$1$2$1$streamDeferred$1(this.this$0, this.$ugcVideoIdMutable, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object f11 = IntrinsicsKt.f();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.b(obj);
            this.label = 1;
            obj = a.C0840a.f(this.this$0.f66674a, (String) this.$ugcVideoIdMutable.element, (String) null, this, 2, (Object) null);
            if (obj == f11) {
                return f11;
            }
        } else if (i11 == 1) {
            ResultKt.b(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return ((BaseDto) obj).getData();
    }

    public final Object invoke(n0 n0Var, Continuation<? super ShorttvModel.PlayStreamItem> continuation) {
        return ((ShortTvViewModel$requestFirstVideo$1$2$1$streamDeferred$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
