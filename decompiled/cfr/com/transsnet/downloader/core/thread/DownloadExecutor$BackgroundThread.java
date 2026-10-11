/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.core.thread;

final class DownloadExecutor$BackgroundThread
extends Thread {
    public DownloadExecutor$BackgroundThread(Runnable runnable2, String string2) {
        super(runnable2, string2);
        this.setPriority(5);
    }
}

