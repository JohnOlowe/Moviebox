/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.payment.lib.strategy;

import com.transsion.payment.lib.b;
import com.transsion.payment.lib.strategy.g;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

public abstract class g$a {
    public static String a(g object) {
        object = object.getClass().getSimpleName();
        Intrinsics.g(object, "getSimpleName(...)");
        return object;
    }

    public static /* synthetic */ void b(g object, Boolean bl, b b9, Function0 function0, int n8, Object object2) {
        if (object2 == null) {
            int n9 = n8 & 1;
            if (n9 != 0) {
                bl = Boolean.TRUE;
            }
            if ((n9 = n8 & 2) != 0) {
                b9 = null;
            }
            if ((n8 &= 4) != 0) {
                function0 = null;
            }
            object.a(bl, b9, function0);
            return;
        }
        object = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: startConnectPlatform");
        throw object;
    }
}

