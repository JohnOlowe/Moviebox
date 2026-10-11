/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baselib.report;

import android.os.SystemClock;
import com.transsion.baselib.report.g;
import hj.b;
import hj.i;

public abstract class g$a {
    public static b a(g g9) {
        return null;
    }

    public static void b(g object) {
        boolean bl;
        if ((object = object.getLogViewConfig()) != null && (bl = ((b)object).d())) {
            i i8 = i.a;
            i8.B((b)object);
        }
    }

    public static void c(g object) {
        if ((object = object.getLogViewConfig()) != null) {
            long l8 = SystemClock.elapsedRealtime();
            ((b)object).o(l8);
            boolean bl = ((b)object).c();
            if (bl) {
                i i8 = i.a;
                i8.C((b)object);
            }
        }
    }
}

