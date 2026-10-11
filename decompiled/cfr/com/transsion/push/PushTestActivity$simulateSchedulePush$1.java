/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.push;

import android.content.Context;
import android.widget.Toast;
import com.transsion.lib.push.R$string;
import com.transsion.mpush.api.LocalPushMessage;
import com.transsion.push.PushTestActivity;
import com.transsion.push.PushTestActivity$simulateSchedulePush$1$nextMsg$1;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.y0;
import ln.a;

final class PushTestActivity$simulateSchedulePush$1
extends SuspendLambda
implements Function2 {
    int label;
    final /* synthetic */ PushTestActivity this$0;

    PushTestActivity$simulateSchedulePush$1(PushTestActivity pushTestActivity, Continuation continuation) {
        this.this$0 = pushTestActivity;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        PushTestActivity pushTestActivity = this.this$0;
        object = new PushTestActivity$simulateSchedulePush$1(pushTestActivity, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (PushTestActivity$simulateSchedulePush$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((PushTestActivity$simulateSchedulePush$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final Object invokeSuspend(Object object) {
        Object object2;
        Object object3 = IntrinsicsKt.f();
        int n8 = this.label;
        int n9 = 1;
        if (n8 != 0) {
            if (n8 != n9) {
                object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                throw object;
            }
            ResultKt.b(object);
        } else {
            ResultKt.b(object);
            object = y0.b();
            object2 = new PushTestActivity$simulateSchedulePush$1$nextMsg$1(null);
            this.label = n9;
            object = i.g((CoroutineContext)object, (Function2)object2, this);
            if (object == object3) {
                return object3;
            }
        }
        object = (LocalPushMessage)object;
        object3 = null;
        if (object == null) {
            object = this.this$0;
            n8 = R$string.push_test_no_local;
            object2 = ((Context)object).getString(n8);
            Toast.makeText((Context)object, (CharSequence)object2, 0).show();
            return Unit.a;
        }
        ((LocalPushMessage)object).setMsgStatus(0);
        a.a.n(object);
        object2 = this.this$0;
        object = ((LocalPushMessage)object).getMessageId();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("show msgId=");
        stringBuilder.append((String)object);
        object = stringBuilder.toString();
        Toast.makeText((Context)object2, (CharSequence)object, 0).show();
        return Unit.a;
    }
}

