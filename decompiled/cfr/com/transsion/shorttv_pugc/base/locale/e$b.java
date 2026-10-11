/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.base.locale;

import android.app.Activity;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;

final class e$b {
    private final Activity a;
    private Locale b;
    private Locale c;

    public e$b(Activity activity) {
        Intrinsics.h(activity, "activity");
        this.a = activity;
    }

    public final Activity a() {
        return this.a;
    }

    public final Locale b() {
        return this.c;
    }

    public final Locale c() {
        return this.b;
    }

    public final void d(Locale locale) {
        this.c = locale;
    }

    public final void e(Locale locale) {
        this.b = locale;
    }
}

