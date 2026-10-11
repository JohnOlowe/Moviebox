package com.transsion.ad.ps.attribution;

import com.transsion.ad.db.pslink.AttributionPoint;
import com.transsion.ad.db.pslink.a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.coroutines.n0;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.ad.ps.attribution.BaseAttributionProvider$insert$2", f = "BaseAttributionProvider.kt", l = {48}, m = "invokeSuspend")
/* compiled from: source */
final class BaseAttributionProvider$insert$2 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $psId;
    final /* synthetic */ String $reportUrl;
    final /* synthetic */ AttributionPoint.AttributionType $type;
    int label;
    final /* synthetic */ BaseAttributionProvider this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    BaseAttributionProvider$insert$2(BaseAttributionProvider baseAttributionProvider, String str, String str2, AttributionPoint.AttributionType attributionType, Continuation<? super BaseAttributionProvider$insert$2> continuation) {
        super(2, continuation);
        this.this$0 = baseAttributionProvider;
        this.$psId = str;
        this.$reportUrl = str2;
        this.$type = attributionType;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BaseAttributionProvider$insert$2(this.this$0, this.$psId, this.$reportUrl, this.$type, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object f11 = IntrinsicsKt.f();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.b(obj);
            a b11 = this.this$0.f();
            AttributionPoint attributionPoint = new AttributionPoint(0, this.$psId, 0, this.$reportUrl, this.$type, System.currentTimeMillis() - 10000, 5, (DefaultConstructorMarker) null);
            this.label = 1;
            if (b11.e(attributionPoint, this) == f11) {
                return f11;
            }
        } else if (i11 == 1) {
            ResultKt.b(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.f74408a;
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((BaseAttributionProvider$insert$2) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
