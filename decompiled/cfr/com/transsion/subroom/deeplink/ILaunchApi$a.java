/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subroom.deeplink;

import com.transsion.subroom.deeplink.ILaunchApi;
import io.reactivex.rxjava3.core.j;
import vg.a;

public abstract class ILaunchApi$a {
    public static /* synthetic */ j a(ILaunchApi object, String string2, String string3, int n8, Object object2) {
        if (object2 == null) {
            if ((n8 &= 2) != 0) {
                string3 = a.a.a();
            }
            return object.a(string2, string3);
        }
        object = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getWholeUrl");
        throw object;
    }
}

