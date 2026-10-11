/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.fissionapi;

import com.transsion.fissionapi.IFissionProvider;

public abstract class IFissionProvider$a {
    public static /* synthetic */ void a(IFissionProvider object, boolean bl, int n8, Object object2) {
        if (object2 == null) {
            if ((n8 &= 1) != 0) {
                bl = false;
            }
            object.i(bl);
            return;
        }
        object = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: checkFissionConfig");
        throw object;
    }
}

