/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.core.pool;

import com.transsion.core.log.LogUtils;
import com.transsion.core.pool.TranssionPoolExecutor$UncaughtThrowableStrategy;

final class TranssionPoolExecutor$UncaughtThrowableStrategy$1
extends TranssionPoolExecutor$UncaughtThrowableStrategy {
    protected void handle(Throwable throwable) {
        Object[] objectArray = new Object[]{"Request threw uncaught throwable", throwable};
        LogUtils.d("ZeroPoolExecutor", objectArray);
    }
}

