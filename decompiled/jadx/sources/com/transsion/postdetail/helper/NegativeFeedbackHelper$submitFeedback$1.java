package com.transsion.postdetail.helper;

import com.tn.lib.net.bean.BaseDto;
import com.transsion.baseui.util.m;
import com.transsion.postdetail.R$string;
import com.transsion.postdetail.bean.NegativeFeedbackRequest;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.n0;
import lg.a;
import xo.b;

@SourceDebugExtension
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.postdetail.helper.NegativeFeedbackHelper$submitFeedback$1", f = "NegativeFeedbackHelper.kt", l = {133}, m = "invokeSuspend")
/* compiled from: source */
final class NegativeFeedbackHelper$submitFeedback$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $actionType;
    final /* synthetic */ String $authorId;
    final /* synthetic */ Function0<Unit> $onSuccess;
    final /* synthetic */ String $postId;
    final /* synthetic */ String $submitToastText;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    NegativeFeedbackHelper$submitFeedback$1(String str, String str2, String str3, String str4, Function0<Unit> function0, Continuation<? super NegativeFeedbackHelper$submitFeedback$1> continuation) {
        super(2, continuation);
        this.$postId = str;
        this.$authorId = str2;
        this.$actionType = str3;
        this.$submitToastText = str4;
        this.$onSuccess = function0;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        NegativeFeedbackHelper$submitFeedback$1 negativeFeedbackHelper$submitFeedback$1 = new NegativeFeedbackHelper$submitFeedback$1(this.$postId, this.$authorId, this.$actionType, this.$submitToastText, this.$onSuccess, continuation);
        negativeFeedbackHelper$submitFeedback$1.L$0 = obj;
        return negativeFeedbackHelper$submitFeedback$1;
    }

    public final Object invokeSuspend(Object obj) {
        Object obj2;
        String str;
        Object f11 = IntrinsicsKt.f();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.b(obj);
            n0 n0Var = (n0) this.L$0;
            String str2 = this.$postId;
            String str3 = this.$authorId;
            String str4 = this.$actionType;
            Result.Companion companion = Result.Companion;
            b b11 = NegativeFeedbackHelper.f57738a.g();
            if (str3 == null || str3.length() <= 0) {
                str = null;
            } else {
                str = str3;
            }
            NegativeFeedbackRequest negativeFeedbackRequest = new NegativeFeedbackRequest(str2, str, str4, (String) null, (String) null, (List) null, (String) null, 120, (DefaultConstructorMarker) null);
            this.label = 1;
            obj = b.a.b(b11, (String) null, negativeFeedbackRequest, this, 1, (Object) null);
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
        obj2 = Result.m1constructorimpl((BaseDto) obj);
        String str5 = this.$submitToastText;
        Function0<Unit> function0 = this.$onSuccess;
        if (Result.m8isSuccessimpl(obj2)) {
            BaseDto baseDto = (BaseDto) obj2;
            if (str5 != null) {
                m.d(str5);
            }
            if (function0 != null) {
                function0.invoke();
            }
            a.f27369a.c(NegativeFeedbackHelper.f57739b, "postNegativeFeedback success: code=" + baseDto.getCode() + ", msg=" + baseDto.getMsg(), true);
        }
        Throwable r14 = Result.m4exceptionOrNullimpl(obj2);
        if (r14 != null) {
            a.f27369a.i(NegativeFeedbackHelper.f57739b, "postNegativeFeedback error: " + r14.getMessage(), true);
            m.e(R$string.post_feedback_fail);
        }
        return Unit.f74408a;
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((NegativeFeedbackHelper$submitFeedback$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
