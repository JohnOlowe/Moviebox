/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baseui.util;

import android.content.Context;
import android.content.pm.PackageManager;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import kotlin.jvm.internal.Intrinsics;
import oh.h;

public final class a {
    public static final a a;
    public static final int b;

    static {
        a a9;
        a = a9 = new a();
        b = 8;
    }

    private a() {
    }

    public final float a(Context object, float f9) {
        Intrinsics.h(object, "context");
        object = ((Context)object).getApplicationContext().getResources().getDisplayMetrics();
        return TypedValue.applyDimension(1, f9, (DisplayMetrics)object);
    }

    public final int b(Context context) {
        Intrinsics.h(context, "context");
        return h.a.e(context);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public final boolean c(Context object, String string2) {
        boolean bl = false;
        if (object == null) {
            return false;
        }
        object = ((Context)object).getPackageManager();
        try {
            Intrinsics.e(string2);
        }
        catch (Exception exception) {
            return bl;
        }
        object = ((PackageManager)object).getPackageInfo(string2, 0);
        if (object == null) return bl;
        return true;
    }
}

