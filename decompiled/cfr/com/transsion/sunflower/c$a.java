/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.sunflower;

import android.app.NotificationManager;
import android.content.Context;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class c$a {
    private c$a() {
    }

    public /* synthetic */ c$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final void a(Context object, int n8) {
        Intrinsics.h(object, "context");
        object = ((Context)object).getSystemService("notification");
        String string2 = "null cannot be cast to non-null type android.app.NotificationManager";
        Intrinsics.f(object, string2);
        object = (NotificationManager)object;
        try {
            ((NotificationManager)object).cancel(n8);
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
        }
    }
}

