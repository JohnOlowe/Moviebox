/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.commercialization.task.treasure;

import com.transsion.commercialization.task.treasure.b;
import kotlin.coroutines.Continuation;
import okhttp3.RequestBody;
import vg.a;

public abstract class b$a {
    public static /* synthetic */ Object a(b object, String string2, String string3, String string4, Continuation continuation, int n8, Object object2) {
        if (object2 == null) {
            int n9 = n8 & 1;
            if (n9 != 0) {
                string2 = a.a.a();
            }
            if ((n9 = n8 & 2) != 0) {
                string3 = null;
            }
            if ((n8 &= 4) != 0) {
                string4 = null;
            }
            return object.b(string2, string3, string4, continuation);
        }
        object = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getLotteryUserActivityInfo");
        throw object;
    }

    public static /* synthetic */ Object b(b object, String string2, String string3, Continuation continuation, int n8, Object object2) {
        if (object2 == null) {
            int n9 = n8 & 1;
            if (n9 != 0) {
                string2 = a.a.a();
            }
            if ((n8 &= 2) != 0) {
                string3 = null;
            }
            return object.a(string2, string3, continuation);
        }
        object = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getLotteryUserInfoEntity");
        throw object;
    }

    public static /* synthetic */ Object c(b object, String string2, RequestBody requestBody, Continuation continuation, int n8, Object object2) {
        if (object2 == null) {
            if ((n8 &= 1) != 0) {
                string2 = a.a.a();
            }
            return object.c(string2, requestBody, continuation);
        }
        object = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: lotteryDraw");
        throw object;
    }
}

