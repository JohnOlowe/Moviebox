/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.api.gateway.utils;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

public class ThreadManager$ScheduledExecutorHolder {
    private static ScheduledExecutorService mScheduledExecutor = Executors.newSingleThreadScheduledExecutor();

    private ThreadManager$ScheduledExecutorHolder() {
    }

    public static /* synthetic */ ScheduledExecutorService access$200() {
        return mScheduledExecutor;
    }
}

