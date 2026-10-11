package com.transsion.room.sub.viewmodel.subscription;

import com.tn.lib.net.bean.BaseDto;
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
import lg.a;
import lq.a;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.room.sub.viewmodel.subscription.SubscriptionFeedListViewModel$getSubscriptionFeedData$1", f = "SubscriptionFeedListViewModel.kt", l = {92}, m = "invokeSuspend")
/* compiled from: source */
final class SubscriptionFeedListViewModel$getSubscriptionFeedData$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $cursor;
    int label;
    final /* synthetic */ SubscriptionFeedListViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    SubscriptionFeedListViewModel$getSubscriptionFeedData$1(SubscriptionFeedListViewModel subscriptionFeedListViewModel, String str, Continuation<? super SubscriptionFeedListViewModel$getSubscriptionFeedData$1> continuation) {
        super(2, continuation);
        this.this$0 = subscriptionFeedListViewModel;
        this.$cursor = str;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SubscriptionFeedListViewModel$getSubscriptionFeedData$1(this.this$0, this.$cursor, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object f11 = IntrinsicsKt.f();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.b(obj);
            a d11 = this.this$0.f60639d;
            String a11 = vg.a.f27554a.a();
            String valueOf = String.valueOf(this.$cursor);
            int c11 = SubscriptionFeedListViewModel.f60636g;
            this.label = 1;
            obj = d11.b(a11, valueOf, c11, this);
            if (obj == f11) {
                return f11;
            }
        } else if (i11 == 1) {
            try {
                ResultKt.b(obj);
            } catch (Exception e11) {
                e11.printStackTrace();
                a.C0299a aVar = lg.a.f27369a;
                String simpleName = SubscriptionFeedListViewModel.class.getSimpleName();
                Intrinsics.g(simpleName, "getSimpleName(...)");
                String message = e11.getMessage();
                aVar.i(simpleName, "exceptionHandler " + message, true);
            }
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        BaseDto baseDto = (BaseDto) obj;
        Object data = baseDto.getData();
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Feed List: ");
        sb2.append(data);
        this.this$0.e().n(baseDto.getData());
        return Unit.f74408a;
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((SubscriptionFeedListViewModel$getSubscriptionFeedData$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
