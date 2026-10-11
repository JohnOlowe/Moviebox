/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.push.utils;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

abstract class ThreadManager$d {
    private static ScheduledExecutorService a = Executors.newSingleThreadScheduledExecutor();

    static /* synthetic */ ScheduledExecutorService a() {
        return a;
    }
}

