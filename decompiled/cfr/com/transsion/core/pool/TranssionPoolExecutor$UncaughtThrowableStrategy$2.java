/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.core.pool;

import com.transsion.core.pool.TranssionPoolExecutor$UncaughtThrowableStrategy;

final class TranssionPoolExecutor$UncaughtThrowableStrategy$2
extends TranssionPoolExecutor$UncaughtThrowableStrategy {
    protected void handle(Throwable throwable) {
        super.handle(throwable);
        if (throwable == null) {
            return;
        }
        RuntimeException runtimeException = new RuntimeException("Request threw uncaught throwable", throwable);
        throw runtimeException;
    }
}

