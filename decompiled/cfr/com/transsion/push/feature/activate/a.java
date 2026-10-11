/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.push.feature.activate;

import android.content.Context;
import com.transsion.push.feature.activate.ActivateNotificationRenderer;
import kotlin.jvm.functions.Function0;

public final class a
implements Function0 {
    public final /* synthetic */ ActivateNotificationRenderer a;
    public final /* synthetic */ Context b;

    public /* synthetic */ a(ActivateNotificationRenderer activateNotificationRenderer, Context context) {
        this.a = activateNotificationRenderer;
        this.b = context;
    }

    public final Object invoke() {
        ActivateNotificationRenderer activateNotificationRenderer = this.a;
        Context context = this.b;
        return ActivateNotificationRenderer.H(activateNotificationRenderer, context);
    }
}

