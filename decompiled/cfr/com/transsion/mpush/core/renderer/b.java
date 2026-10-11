/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.mpush.core.renderer;

import android.content.Context;
import com.transsion.mpush.core.renderer.AbsNotificationRenderer;
import kotlin.jvm.functions.Function0;

public final class b
implements Function0 {
    public final /* synthetic */ AbsNotificationRenderer a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ String c;

    public /* synthetic */ b(AbsNotificationRenderer absNotificationRenderer, Context context, String string2) {
        this.a = absNotificationRenderer;
        this.b = context;
        this.c = string2;
    }

    public final Object invoke() {
        AbsNotificationRenderer absNotificationRenderer = this.a;
        Context context = this.b;
        String string2 = this.c;
        return AbsNotificationRenderer.p(absNotificationRenderer, context, string2);
    }
}

