/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.push;

import android.app.Dialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;
import com.google.android.material.bottomsheet.c;
import com.transsion.lib.push.R$id;
import com.transsion.lib.push.R$layout;
import com.transsion.lib.push.R$string;
import com.transsion.mpush.api.LocalPushMessage;
import com.transsion.push.PushTestActivity;
import com.transsion.push.PushTestActivity$showLocalPushList$1$list$1;
import com.transsion.push.p;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.y0;

final class PushTestActivity$showLocalPushList$1
extends SuspendLambda
implements Function2 {
    int label;
    final /* synthetic */ PushTestActivity this$0;

    PushTestActivity$showLocalPushList$1(PushTestActivity pushTestActivity, Continuation continuation) {
        this.this$0 = pushTestActivity;
        super(2, continuation);
    }

    public static /* synthetic */ CharSequence a(LocalPushMessage localPushMessage) {
        return PushTestActivity$showLocalPushList$1.d(localPushMessage);
    }

    private static final CharSequence d(LocalPushMessage localPushMessage) {
        String string2 = localPushMessage.getMessageId();
        String string3 = localPushMessage.getTitle();
        String string4 = localPushMessage.getDesc();
        String string5 = localPushMessage.getDeeplink();
        String string6 = localPushMessage.getImageList();
        String string7 = localPushMessage.getStyle();
        int n8 = localPushMessage.getMsgStatus();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("msgId=");
        stringBuilder.append(string2);
        stringBuilder.append("\ntitle=");
        stringBuilder.append(string3);
        stringBuilder.append("\ndesc=");
        stringBuilder.append(string4);
        stringBuilder.append("\ndeeplink=");
        stringBuilder.append(string5);
        stringBuilder.append("\nimage=");
        stringBuilder.append(string6);
        stringBuilder.append("\nstyle=");
        stringBuilder.append(string7);
        stringBuilder.append("\nstatus=");
        stringBuilder.append(n8);
        return stringBuilder.toString();
    }

    public final Continuation create(Object object, Continuation continuation) {
        PushTestActivity pushTestActivity = this.this$0;
        object = new PushTestActivity$showLocalPushList$1(pushTestActivity, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (PushTestActivity$showLocalPushList$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((PushTestActivity$showLocalPushList$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final Object invokeSuspend(Object object) {
        Object object2;
        Object object3 = IntrinsicsKt.f();
        int n8 = this.label;
        int n9 = 0;
        TextView textView = null;
        int n10 = 1;
        if (n8 != 0) {
            if (n8 != n10) {
                object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                throw object;
            }
            ResultKt.b(object);
        } else {
            ResultKt.b(object);
            object = y0.b();
            object2 = new PushTestActivity$showLocalPushList$1$list$1(null);
            this.label = n10;
            object = i.g((CoroutineContext)object, (Function2)object2, this);
            if (object == object3) {
                return object3;
            }
        }
        object = (List)object;
        int n11 = object.isEmpty();
        if (n11 != 0) {
            object = this.this$0;
            n11 = R$string.push_test_no_local;
            object3 = ((Context)object).getString(n11);
            Toast.makeText((Context)object, (CharSequence)object3, 0).show();
            return Unit.a;
        }
        Object object4 = object;
        object4 = (Iterable)object;
        p p8 = new p();
        object = CollectionsKt.s0((Iterable)object4, "\n\n", null, null, 0, null, p8, 30, null);
        object2 = this.this$0;
        object3 = new c((Context)object2);
        object2 = this.this$0.getLayoutInflater();
        n10 = R$layout.dialog_push_list;
        object2 = ((LayoutInflater)object2).inflate(n10, null);
        n9 = R$id.tvPushListTitle;
        textView = (TextView)((View)object2).findViewById(n9);
        object4 = this.this$0;
        int n12 = R$string.push_test_local_list_title;
        object4 = ((Context)object4).getString(n12);
        textView.setText((CharSequence)object4);
        n9 = R$id.tvPushListContent;
        textView = (TextView)((View)object2).findViewById(n9);
        textView.setText((CharSequence)object);
        textView.setTextSize(12.0f);
        ((c)object3).setContentView((View)object2);
        ((Dialog)object3).show();
        return Unit.a;
    }
}

