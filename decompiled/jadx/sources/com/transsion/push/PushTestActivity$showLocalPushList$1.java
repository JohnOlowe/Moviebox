package com.transsion.push;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;
import com.google.android.material.bottomsheet.c;
import com.transsion.lib.push.R$id;
import com.transsion.lib.push.R$layout;
import com.transsion.lib.push.R$string;
import com.transsion.mpush.api.LocalPushMessage;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.i;
import kotlinx.coroutines.i0;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.y0;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.push.PushTestActivity$showLocalPushList$1", f = "PushTestActivity.kt", l = {150}, m = "invokeSuspend")
/* compiled from: source */
final class PushTestActivity$showLocalPushList$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ PushTestActivity this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    PushTestActivity$showLocalPushList$1(PushTestActivity pushTestActivity, Continuation<? super PushTestActivity$showLocalPushList$1> continuation) {
        super(2, continuation);
        this.this$0 = pushTestActivity;
    }

    /* access modifiers changed from: private */
    public static final CharSequence d(LocalPushMessage localPushMessage) {
        String messageId = localPushMessage.getMessageId();
        String title = localPushMessage.getTitle();
        String desc = localPushMessage.getDesc();
        String deeplink = localPushMessage.getDeeplink();
        String imageList = localPushMessage.getImageList();
        String style = localPushMessage.getStyle();
        int msgStatus = localPushMessage.getMsgStatus();
        return "msgId=" + messageId + "\ntitle=" + title + "\ndesc=" + desc + "\ndeeplink=" + deeplink + "\nimage=" + imageList + "\nstyle=" + style + "\nstatus=" + msgStatus;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PushTestActivity$showLocalPushList$1(this.this$0, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object f11 = IntrinsicsKt.f();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.b(obj);
            i0 b11 = y0.b();
            PushTestActivity$showLocalPushList$1$list$1 pushTestActivity$showLocalPushList$1$list$1 = new PushTestActivity$showLocalPushList$1$list$1((Continuation<? super PushTestActivity$showLocalPushList$1$list$1>) null);
            this.label = 1;
            obj = i.g(b11, pushTestActivity$showLocalPushList$1$list$1, this);
            if (obj == f11) {
                return f11;
            }
        } else if (i11 == 1) {
            ResultKt.b(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        List list = (List) obj;
        if (list.isEmpty()) {
            PushTestActivity pushTestActivity = this.this$0;
            Toast.makeText(pushTestActivity, pushTestActivity.getString(R$string.push_test_no_local), 0).show();
            return Unit.f74408a;
        }
        String s02 = CollectionsKt.s0(list, "\n\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new p(), 30, (Object) null);
        c cVar = new c(this.this$0);
        View inflate = this.this$0.getLayoutInflater().inflate(R$layout.dialog_push_list, (ViewGroup) null);
        ((TextView) inflate.findViewById(R$id.tvPushListTitle)).setText(this.this$0.getString(R$string.push_test_local_list_title));
        TextView textView = (TextView) inflate.findViewById(R$id.tvPushListContent);
        textView.setText(s02);
        textView.setTextSize(12.0f);
        cVar.setContentView(inflate);
        cVar.show();
        return Unit.f74408a;
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((PushTestActivity$showLocalPushList$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
