/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.mpush.core.renderer;

import android.content.Context;
import com.transsion.mpush.api.PermanentPushMessage;
import com.transsion.mpush.core.renderer.AbsPermanentNotificationRenderer;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class AbsPermanentNotificationRenderer$loadImages$deferredList$1$1$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ Context $context;
    final /* synthetic */ int $index;
    final /* synthetic */ List $messages;
    int label;
    final /* synthetic */ AbsPermanentNotificationRenderer this$0;

    AbsPermanentNotificationRenderer$loadImages$deferredList$1$1$1(List list2, int n8, AbsPermanentNotificationRenderer absPermanentNotificationRenderer, Context context, Continuation continuation) {
        this.$messages = list2;
        this.$index = n8;
        this.this$0 = absPermanentNotificationRenderer;
        this.$context = context;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        List list2 = this.$messages;
        int n8 = this.$index;
        AbsPermanentNotificationRenderer absPermanentNotificationRenderer = this.this$0;
        Context context = this.$context;
        object = new AbsPermanentNotificationRenderer$loadImages$deferredList$1$1$1(list2, n8, absPermanentNotificationRenderer, context, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (AbsPermanentNotificationRenderer$loadImages$deferredList$1$1$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((AbsPermanentNotificationRenderer$loadImages$deferredList$1$1$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final Object invokeSuspend(Object object) {
        Object object2 = IntrinsicsKt.f();
        int n8 = this.label;
        int n9 = 1;
        if (n8 != 0) {
            if (n8 == n9) {
                ResultKt.b(object);
                return object;
            }
            object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            throw object;
        }
        ResultKt.b(object);
        object = this.$messages;
        n8 = this.$index;
        object = ((PermanentPushMessage)object.get(n8)).getImage();
        if (object == null) return null;
        n8 = object.length();
        if (n8 == 0) {
            return null;
        }
        AbsPermanentNotificationRenderer absPermanentNotificationRenderer = this.this$0;
        Context context = this.$context;
        int n10 = absPermanentNotificationRenderer.D();
        Integer n11 = Boxing.d(n10);
        this.label = n9;
        if ((object = absPermanentNotificationRenderer.j(context, (String)object, n11, this)) != object2) return object;
        return object2;
    }
}

