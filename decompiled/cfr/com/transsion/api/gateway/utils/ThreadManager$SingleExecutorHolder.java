/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.api.gateway.utils;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ThreadManager$SingleExecutorHolder {
    private static ExecutorService mSingleExecutor = Executors.newSingleThreadExecutor();

    private ThreadManager$SingleExecutorHolder() {
    }

    public static /* synthetic */ ExecutorService access$100() {
        return mSingleExecutor;
    }
}

