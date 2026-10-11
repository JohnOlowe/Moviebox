package com.transsion.shorttv.ad.common;

import com.cloud.tmc.kernel.constants.TmcConstants;
import com.hisavana.common.bean.TAdErrorCode;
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
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.n0;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.shorttv.ad.common.STCommonVideoAdHelper$videoListener$1$onBiddingError$1", f = "STCommonVideoAdHelper.kt", l = {}, m = "invokeSuspend")
/* compiled from: source */
final class STCommonVideoAdHelper$videoListener$1$onBiddingError$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ TAdErrorCode $p0;
    int label;
    final /* synthetic */ STCommonVideoAdHelper this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    STCommonVideoAdHelper$videoListener$1$onBiddingError$1(STCommonVideoAdHelper sTCommonVideoAdHelper, TAdErrorCode tAdErrorCode, Continuation<? super STCommonVideoAdHelper$videoListener$1$onBiddingError$1> continuation) {
        super(2, continuation);
        this.this$0 = sTCommonVideoAdHelper;
        this.$p0 = tAdErrorCode;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new STCommonVideoAdHelper$videoListener$1$onBiddingError$1(this.this$0, this.$p0, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        String str;
        IntrinsicsKt.f();
        if (this.label == 0) {
            ResultKt.b(obj);
            STCommonVideoAdHelper sTCommonVideoAdHelper = this.this$0;
            TAdErrorCode tAdErrorCode = this.$p0;
            try {
                Result.Companion companion = Result.Companion;
                Function3 b11 = sTCommonVideoAdHelper.f64910e;
                if (b11 != null) {
                    Boolean a11 = Boxing.a(false);
                    if (tAdErrorCode != null) {
                        str = Boxing.d(tAdErrorCode.getErrorCode()).toString();
                        if (str == null) {
                        }
                        if (tAdErrorCode == null || (r0 = tAdErrorCode.getErrorMessage()) == null) {
                            String str2 = "";
                        }
                        b11.invoke(a11, str, str2);
                    }
                    str = TmcConstants.COLD_OPEN_TYPE;
                    String str22 = "";
                    b11.invoke(a11, str, str22);
                }
                sTCommonVideoAdHelper.p(1);
                Result.m1constructorimpl(Unit.f74408a);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.Companion;
                Result.m1constructorimpl(ResultKt.a(th2));
            }
            return Unit.f74408a;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((STCommonVideoAdHelper$videoListener$1$onBiddingError$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
