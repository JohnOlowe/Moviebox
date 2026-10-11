/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.push;

import android.content.Context;
import android.view.View;
import android.widget.Toast;
import androidx.appcompat.widget.AppCompatButton;
import com.transsion.lib.push.R$string;
import com.transsion.push.PushTestActivity;
import com.transsion.push.f;
import com.transsion.pushapi.TriggerSource;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class PushTestActivity$initView$6$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ AppCompatButton $showScheduleButton;
    int label;
    final /* synthetic */ PushTestActivity this$0;

    PushTestActivity$initView$6$1(AppCompatButton appCompatButton, PushTestActivity pushTestActivity, Continuation continuation) {
        this.$showScheduleButton = appCompatButton;
        this.this$0 = pushTestActivity;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        AppCompatButton appCompatButton = this.$showScheduleButton;
        PushTestActivity pushTestActivity = this.this$0;
        object = new PushTestActivity$initView$6$1(appCompatButton, pushTestActivity, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (PushTestActivity$initView$6$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((PushTestActivity$initView$6$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final Object invokeSuspend(Object object) {
        Object object2 = IntrinsicsKt.f();
        boolean bl = this.label;
        boolean bl2 = true;
        if (bl) {
            if (bl != bl2) {
                object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                throw object;
            }
            ResultKt.b(object);
        } else {
            ResultKt.b(object);
            ((View)this.$showScheduleButton).setEnabled(false);
            object = this.this$0;
            this.label = bl2;
            object = PushTestActivity.b0((PushTestActivity)object, this);
            if (object == object2) {
                return object2;
            }
        }
        object = (Number)object;
        int n8 = ((Number)object).intValue();
        if (n8 <= 0) {
            object = this.this$0;
            int n9 = R$string.push_test_pull_parse_failed;
            object2 = ((Context)object).getString(n9);
            Toast.makeText((Context)object, (CharSequence)object2, 0).show();
            ((View)this.$showScheduleButton).setEnabled(bl2);
            return Unit.a;
        }
        object2 = f.a;
        TriggerSource triggerSource = TriggerSource.APP_INNER;
        ((f)object2).l(triggerSource);
        object2 = this.this$0;
        int n10 = R$string.push_test_pull_done;
        String string2 = ((Context)object2).getString(n10);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        stringBuilder.append(" (");
        stringBuilder.append(n8);
        stringBuilder.append(")");
        object = stringBuilder.toString();
        Toast.makeText((Context)object2, (CharSequence)object, 0).show();
        ((View)this.$showScheduleButton).setEnabled(bl2);
        return Unit.a;
    }
}

