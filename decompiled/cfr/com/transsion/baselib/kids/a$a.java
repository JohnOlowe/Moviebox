/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baselib.kids;

import com.transsion.baselib.kids.a;
import kotlin.coroutines.Continuation;
import okhttp3.RequestBody;

public abstract class a$a {
    public static /* synthetic */ Object a(a object, String string2, RequestBody requestBody, Continuation continuation, int n8, Object object2) {
        if (object2 == null) {
            if ((n8 &= 1) != 0) {
                string2 = vg.a.a.a();
            }
            return object.a(string2, requestBody, continuation);
        }
        object = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: consumeJudge");
        throw object;
    }
}

