/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.push.utils;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

abstract class ThreadManager$e {
    private static ExecutorService a = Executors.newSingleThreadExecutor();

    static /* synthetic */ ExecutorService a() {
        return a;
    }
}

