/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.mpush.core.renderer;

import android.content.Context;
import com.transsion.mpush.core.renderer.AbsPermanentNotificationRenderer;
import kotlin.jvm.functions.Function0;

public final class g
implements Function0 {
    public final /* synthetic */ AbsPermanentNotificationRenderer a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ String c;

    public /* synthetic */ g(AbsPermanentNotificationRenderer absPermanentNotificationRenderer, Context context, String string2) {
        this.a = absPermanentNotificationRenderer;
        this.b = context;
        this.c = string2;
    }

    public final Object invoke() {
        AbsPermanentNotificationRenderer absPermanentNotificationRenderer = this.a;
        Context context = this.b;
        String string2 = this.c;
        return AbsPermanentNotificationRenderer.o(absPermanentNotificationRenderer, context, string2);
    }
}

