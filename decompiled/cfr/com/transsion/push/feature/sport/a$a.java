/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.push.feature.sport;

import com.transsion.push.feature.sport.a;
import kotlin.coroutines.Continuation;

public abstract class a$a {
    public static /* synthetic */ Object a(a object, String string2, String string3, Continuation continuation, int n8, Object object2) {
        if (object2 == null) {
            if ((n8 &= 1) != 0) {
                string2 = vg.a.a.a();
            }
            return object.a(string2, string3, continuation);
        }
        object = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getMatchDetail");
        throw object;
    }
}

