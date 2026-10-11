/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.push.feature.sport;

import android.content.Context;
import android.graphics.Bitmap;
import com.transsion.mpush.core.renderer.i;
import com.transsion.push.feature.sport.SportsNotificationRenderer;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class SportsNotificationRenderer$show$1$deferredList$1$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ Context $context;
    final /* synthetic */ String $url;
    int label;
    final /* synthetic */ SportsNotificationRenderer this$0;

    SportsNotificationRenderer$show$1$deferredList$1$1(String string2, SportsNotificationRenderer sportsNotificationRenderer, Context context, Continuation continuation) {
        this.$url = string2;
        this.this$0 = sportsNotificationRenderer;
        this.$context = context;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        String string2 = this.$url;
        SportsNotificationRenderer sportsNotificationRenderer = this.this$0;
        Context context = this.$context;
        object = new SportsNotificationRenderer$show$1$deferredList$1$1(string2, sportsNotificationRenderer, context, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (SportsNotificationRenderer$show$1$deferredList$1$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((SportsNotificationRenderer$show$1$deferredList$1$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public final Object invokeSuspend(Object object) {
        Object object2 = IntrinsicsKt.f();
        int n8 = this.label;
        int n9 = 1;
        if (n8 != 0) {
            if (n8 != n9) {
                object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                throw object;
            }
        } else {
            ResultKt.b(object);
            object = this.$url;
            if (object == null) return null;
            int n10 = object.length();
            if (n10 == 0) return null;
            SportsNotificationRenderer sportsNotificationRenderer = this.this$0;
            Context context = this.$context;
            String string2 = this.$url;
            this.label = n9;
            int n11 = 4;
            object = i.k(sportsNotificationRenderer, context, string2, null, this, n11, null);
            if (object != object2) return (Bitmap)object;
            return object2;
        }
        ResultKt.b(object);
        return (Bitmap)object;
    }
}

