/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.mpush.api;

import android.content.Context;
import kotlin.coroutines.Continuation;

public interface IFcmMessageInterceptor {
    public Object intercept(Context var1, String var2, Continuation var3);
}

