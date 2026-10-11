package com.transsion.push;

import android.widget.Toast;
import androidx.appcompat.widget.AppCompatButton;
import com.transsion.lib.push.R$string;
import com.transsion.pushapi.TriggerSource;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.push.PushTestActivity$initView$6$1", f = "PushTestActivity.kt", l = {78}, m = "invokeSuspend")
/* compiled from: source */
final class PushTestActivity$initView$6$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ AppCompatButton $showScheduleButton;
    int label;
    final /* synthetic */ PushTestActivity this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    PushTestActivity$initView$6$1(AppCompatButton appCompatButton, PushTestActivity pushTestActivity, Continuation<? super PushTestActivity$initView$6$1> continuation) {
        super(2, continuation);
        this.$showScheduleButton = appCompatButton;
        this.this$0 = pushTestActivity;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PushTestActivity$initView$6$1(this.$showScheduleButton, this.this$0, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object f11 = IntrinsicsKt.f();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.b(obj);
            this.$showScheduleButton.setEnabled(false);
            PushTestActivity pushTestActivity = this.this$0;
            this.label = 1;
            obj = pushTestActivity.s0(this);
            if (obj == f11) {
                return f11;
            }
        } else if (i11 == 1) {
            ResultKt.b(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        int intValue = ((Number) obj).intValue();
        if (intValue <= 0) {
            PushTestActivity pushTestActivity2 = this.this$0;
            Toast.makeText(pushTestActivity2, pushTestActivity2.getString(R$string.push_test_pull_parse_failed), 0).show();
            this.$showScheduleButton.setEnabled(true);
            return Unit.f74408a;
        }
        f.f59682a.l(TriggerSource.APP_INNER);
        PushTestActivity pushTestActivity3 = this.this$0;
        String string = pushTestActivity3.getString(R$string.push_test_pull_done);
        Toast.makeText(pushTestActivity3, string + " (" + intValue + ")", 0).show();
        this.$showScheduleButton.setEnabled(true);
        return Unit.f74408a;
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((PushTestActivity$initView$6$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
