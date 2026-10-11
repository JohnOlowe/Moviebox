/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.push.feature.activate;

import android.content.Context;
import android.graphics.Bitmap;
import com.blankj.utilcode.util.a0;
import com.transsion.ad.ps.activate.PsActivateBean;
import com.transsion.mpush.api.LocalPushMessage;
import com.transsion.push.feature.activate.ActivateNotificationRenderer;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class ActivateNotificationRenderer$show$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ PsActivateBean $adBean;
    final /* synthetic */ Context $context;
    final /* synthetic */ String $iconUrl;
    final /* synthetic */ LocalPushMessage $message;
    int label;
    final /* synthetic */ ActivateNotificationRenderer this$0;

    ActivateNotificationRenderer$show$1(ActivateNotificationRenderer activateNotificationRenderer, Context context, String string2, LocalPushMessage localPushMessage, PsActivateBean psActivateBean, Continuation continuation) {
        this.this$0 = activateNotificationRenderer;
        this.$context = context;
        this.$iconUrl = string2;
        this.$message = localPushMessage;
        this.$adBean = psActivateBean;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        ActivateNotificationRenderer activateNotificationRenderer = this.this$0;
        Context context = this.$context;
        String string2 = this.$iconUrl;
        LocalPushMessage localPushMessage = this.$message;
        PsActivateBean psActivateBean = this.$adBean;
        object = new ActivateNotificationRenderer$show$1(activateNotificationRenderer, context, string2, localPushMessage, psActivateBean, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (ActivateNotificationRenderer$show$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((ActivateNotificationRenderer$show$1)object).invokeSuspend(object2);
    }

    /*
     * WARNING - void declaration
     * Enabled aggressive block sorting
     */
    public final Object invokeSuspend(Object object) {
        void var4_9;
        Context context;
        Object object2 = IntrinsicsKt.f();
        int n8 = this.label;
        Object var4_7 = null;
        int n9 = 1;
        if (n8 != 0) {
            if (n8 != n9) {
                object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                throw object;
            }
            ResultKt.b(object);
        } else {
            ResultKt.b(object);
            object = this.this$0;
            context = this.$context;
            String string2 = this.$iconUrl;
            this.label = n9;
            object = ActivateNotificationRenderer.K((ActivateNotificationRenderer)object, context, string2, null, this);
            if (object == object2) {
                return object2;
            }
        }
        object = (Bitmap)object;
        if (object != null) {
            Bitmap.Config config = Bitmap.Config.ARGB_8888;
            n8 = 0;
            context = null;
            Bitmap bitmap2 = ((Bitmap)object).copy(config, false);
        }
        object = this.this$0;
        int n10 = a0.a(40.0f);
        object = ActivateNotificationRenderer.J((ActivateNotificationRenderer)object, (Bitmap)var4_9, n10);
        ActivateNotificationRenderer activateNotificationRenderer = this.this$0;
        context = this.$context;
        LocalPushMessage localPushMessage = this.$message;
        PsActivateBean psActivateBean = this.$adBean;
        ActivateNotificationRenderer.I(activateNotificationRenderer, context, localPushMessage, (Bitmap)object, psActivateBean);
        return Unit.a;
    }
}

