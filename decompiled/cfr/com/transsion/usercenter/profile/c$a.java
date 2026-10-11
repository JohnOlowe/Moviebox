/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.profile;

import com.transsion.usercenter.profile.c;
import kotlin.coroutines.Continuation;
import okhttp3.RequestBody;
import vg.a;

public abstract class c$a {
    public static /* synthetic */ Object a(c object, String string2, String string3, Continuation continuation, int n8, Object object2) {
        if (object2 == null) {
            if ((n8 &= 1) != 0) {
                string2 = a.a.a();
            }
            return object.b(string2, string3, continuation);
        }
        object = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getSubscriptionStatus");
        throw object;
    }

    public static /* synthetic */ Object b(c object, String string2, RequestBody requestBody, Continuation continuation, int n8, Object object2) {
        if (object2 == null) {
            if ((n8 &= 1) != 0) {
                string2 = a.a.a();
            }
            return object.a(string2, requestBody, continuation);
        }
        object = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: toggleSubscription");
        throw object;
    }
}

