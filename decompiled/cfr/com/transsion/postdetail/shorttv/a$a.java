/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.shorttv;

import com.transsion.postdetail.shorttv.a;
import kotlin.coroutines.Continuation;
import okhttp3.RequestBody;

public abstract class a$a {
    public static /* synthetic */ Object a(a object, RequestBody requestBody, String string2, Continuation continuation, int n8, Object object2) {
        if (object2 == null) {
            if ((n8 &= 2) != 0) {
                string2 = vg.a.a.a();
            }
            return object.a(requestBody, string2, continuation);
        }
        object = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: favoriteShortTv");
        throw object;
    }
}

