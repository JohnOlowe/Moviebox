package com.transsion.usercenter.setting.labelsfeedback;

import com.tn.lib.net.bean.BaseDto;
import com.transsion.usercenter.setting.labelsfeedback.model.FbDataModel;
import com.transsion.usercenter.setting.labelsfeedback.model.FbOption;
import com.transsion.usercenter.setting.labelsfeedback.model.FbOptionList;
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
import yw.a;
import zg.c;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.usercenter.setting.labelsfeedback.LabelsFeedbackActivity$onCreate$5", f = "LabelsFeedbackActivity.kt", l = {111}, m = "invokeSuspend")
/* compiled from: source */
final class LabelsFeedbackActivity$onCreate$5 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ LabelsFeedbackActivity this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    LabelsFeedbackActivity$onCreate$5(LabelsFeedbackActivity labelsFeedbackActivity, Continuation<? super LabelsFeedbackActivity$onCreate$5> continuation) {
        super(2, continuation);
        this.this$0 = labelsFeedbackActivity;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LabelsFeedbackActivity$onCreate$5(this.this$0, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object f11 = IntrinsicsKt.f();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.b(obj);
            a aVar = (a) c.f2522e.a().h(a.class);
            String a11 = vg.a.f27554a.a();
            this.label = 1;
            obj = aVar.b(a11, this);
            if (obj == f11) {
                return f11;
            }
        } else if (i11 == 1) {
            try {
                ResultKt.b(obj);
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        FbOptionList fbOptionList = (FbOptionList) ((BaseDto) obj).getData();
        if (fbOptionList != null) {
            LabelsFeedbackActivity labelsFeedbackActivity = this.this$0;
            FbDataModel l02 = labelsFeedbackActivity.f69524b;
            if (l02 == null) {
                Intrinsics.z("model");
                l02 = null;
            }
            l02.setOptions(fbOptionList.getLabelList());
            labelsFeedbackActivity.s0().notifyDataSetChanged();
            FbOption.Companion.d(fbOptionList);
        }
        return Unit.f74408a;
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((LabelsFeedbackActivity$onCreate$5) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
