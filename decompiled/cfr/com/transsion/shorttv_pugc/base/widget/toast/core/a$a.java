/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.base.widget.toast.core;

import android.app.Application;
import com.transsion.shorttv_pugc.base.widget.toast.core.a;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class a$a {
    private a$a() {
    }

    public /* synthetic */ a$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final a a(Application application) {
        Intrinsics.h(application, "application");
        a a9 = new a();
        application.registerActivityLifecycleCallbacks(a9);
        return a9;
    }
}

