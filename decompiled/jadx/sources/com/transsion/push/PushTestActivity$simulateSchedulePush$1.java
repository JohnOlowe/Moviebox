package com.transsion.push;

import android.widget.Toast;
import com.transsion.lib.push.R$string;
import com.transsion.mpush.api.LocalPushMessage;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.i;
import kotlinx.coroutines.i0;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.y0;
import ln.a;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.push.PushTestActivity$simulateSchedulePush$1", f = "PushTestActivity.kt", l = {127}, m = "invokeSuspend")
/* compiled from: source */
final class PushTestActivity$simulateSchedulePush$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ PushTestActivity this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    PushTestActivity$simulateSchedulePush$1(PushTestActivity pushTestActivity, Continuation<? super PushTestActivity$simulateSchedulePush$1> continuation) {
        super(2, continuation);
        this.this$0 = pushTestActivity;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PushTestActivity$simulateSchedulePush$1(this.this$0, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object f11 = IntrinsicsKt.f();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.b(obj);
            i0 b11 = y0.b();
            PushTestActivity$simulateSchedulePush$1$nextMsg$1 pushTestActivity$simulateSchedulePush$1$nextMsg$1 = new PushTestActivity$simulateSchedulePush$1$nextMsg$1((Continuation<? super PushTestActivity$simulateSchedulePush$1$nextMsg$1>) null);
            this.label = 1;
            obj = i.g(b11, pushTestActivity$simulateSchedulePush$1$nextMsg$1, this);
            if (obj == f11) {
                return f11;
            }
        } else if (i11 == 1) {
            ResultKt.b(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        LocalPushMessage localPushMessage = (LocalPushMessage) obj;
        if (localPushMessage == null) {
            PushTestActivity pushTestActivity = this.this$0;
            Toast.makeText(pushTestActivity, pushTestActivity.getString(R$string.push_test_no_local), 0).show();
            return Unit.f74408a;
        }
        localPushMessage.setMsgStatus(0);
        a.f62636a.n(localPushMessage);
        PushTestActivity pushTestActivity2 = this.this$0;
        String messageId = localPushMessage.getMessageId();
        Toast.makeText(pushTestActivity2, "show msgId=" + messageId, 0).show();
        return Unit.f74408a;
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((PushTestActivity$simulateSchedulePush$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
