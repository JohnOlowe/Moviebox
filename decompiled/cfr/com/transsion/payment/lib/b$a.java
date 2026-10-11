/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.payment.lib;

import com.transsion.payment.lib.b;

public abstract class b$a {
    public static /* synthetic */ void a(b object, Integer n8, String string2, boolean bl, String string3, int n9, Object object2) {
        if (object2 == null) {
            int n10 = n9 & 1;
            if (n10 != 0) {
                n8 = 0;
            }
            if ((n9 &= 8) != 0) {
                string3 = null;
            }
            object.a(n8, string2, bl, string3);
            return;
        }
        object = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: error");
        throw object;
    }
}

