/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenter.utils;

import android.content.Context;
import android.content.pm.PackageManager;
import kotlin.jvm.internal.Intrinsics;

public final class o {
    public static final o a;
    private static Context b;
    public static final int c;

    static {
        o o8;
        a = o8 = new o();
        c = 8;
    }

    private o() {
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public final boolean a(Context context, String object) {
        boolean bl;
        Object object2;
        block7: {
            Intrinsics.h(context, "context");
            Intrinsics.h(object, "packageName");
            object2 = b;
            if (object2 == null) {
                this.b(context);
            }
            bl = false;
            context = null;
            try {
                object2 = b;
                if (object2 != null) break block7;
                object2 = "applicationContext";
            }
            catch (Exception exception) {
                return bl;
            }
            Intrinsics.z((String)object2);
            object2 = null;
        }
        object2 = ((Context)object2).getPackageManager();
        object = ((PackageManager)object2).getApplicationInfo((String)object, 0);
        if (object == null) return bl;
        return true;
    }

    public final void b(Context context) {
        Intrinsics.h(context, "context");
        b = context.getApplicationContext();
    }
}

