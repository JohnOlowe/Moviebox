/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.flow.event;

import android.app.Application;
import com.transsnet.flow.event.c;
import com.transsnet.flow.event.d;
import kotlin.jvm.internal.Intrinsics;

public final class b {
    public static final b a;
    public static Application b;
    private static c c;

    static {
        b b9;
        a = b9 = new b();
    }

    private b() {
    }

    public final Application a() {
        Application application = b;
        if (application != null) {
            return application;
        }
        Intrinsics.z("application");
        return null;
    }

    public final c b() {
        return c;
    }

    public final void c(Application object) {
        Intrinsics.h(object, "application");
        a.d((Application)object);
        c = object = new d();
    }

    public final void d(Application application) {
        Intrinsics.h(application, "<set-?>");
        b = application;
    }
}

