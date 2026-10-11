/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.core.thread;

import com.transsnet.downloader.core.thread.DownloadExecutor$BackgroundThread;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.Intrinsics;

public final class DownloadExecutor$a
implements ThreadFactory {
    private final AtomicInteger a;

    DownloadExecutor$a() {
        AtomicInteger atomicInteger;
        this.a = atomicInteger = new AtomicInteger(1);
    }

    public Thread newThread(Runnable runnable2) {
        Intrinsics.h(runnable2, "runnable");
        int n8 = this.a.getAndIncrement();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("or_download_");
        stringBuilder.append(n8);
        String string2 = stringBuilder.toString();
        DownloadExecutor$BackgroundThread downloadExecutor$BackgroundThread = new DownloadExecutor$BackgroundThread(runnable2, string2);
        return downloadExecutor$BackgroundThread;
    }
}

