/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.order;

import com.transsion.shorttv.order.a;
import kotlin.coroutines.Continuation;
import okhttp3.RequestBody;

public abstract class a$a {
    public static /* synthetic */ Object a(a object, String string2, RequestBody requestBody, String string3, Continuation continuation, int n8, Object object2) {
        if (object2 == null) {
            if ((n8 &= 1) != 0) {
                string2 = vg.a.a.a();
            }
            return object.a(string2, requestBody, string3, continuation);
        }
        object = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createPayOrderId");
        throw object;
    }

    public static /* synthetic */ Object b(a object, String string2, String string3, String string4, String string5, Continuation continuation, int n8, Object object2) {
        if (object2 == null) {
            if ((n8 &= 1) != 0) {
                string2 = vg.a.a.a();
            }
            return object.b(string2, string3, string4, string5, continuation);
        }
        object = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getPayOrderIdInfo");
        throw object;
    }
}

