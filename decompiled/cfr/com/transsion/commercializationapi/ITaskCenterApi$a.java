/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.commercializationapi;

import com.transsion.commercializationapi.ITaskCenterApi;
import kotlin.coroutines.Continuation;

public abstract class ITaskCenterApi$a {
    public static /* synthetic */ Object a(ITaskCenterApi object, String string2, String string3, boolean bl, Continuation continuation, int n8, Object object2) {
        if (object2 == null) {
            if ((n8 &= 4) != 0) {
                bl = false;
            }
            return object.a(string2, string3, bl, continuation);
        }
        object = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getLotteryUserActivityInfo");
        throw object;
    }
}

