/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.tinker.lib.custom.download;

import com.transsion.tinker.lib.custom.download.DownloadManager$a;
import com.transsion.tinker.lib.custom.download.PatchDownloadWorker;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

class PatchDownloadWorker$a
implements DownloadManager$a {
    final /* synthetic */ AtomicBoolean a;
    final /* synthetic */ CountDownLatch b;
    final /* synthetic */ AtomicReference c;
    final /* synthetic */ PatchDownloadWorker d;

    PatchDownloadWorker$a(PatchDownloadWorker patchDownloadWorker, AtomicBoolean atomicBoolean, CountDownLatch countDownLatch, AtomicReference atomicReference) {
        this.d = patchDownloadWorker;
        this.a = atomicBoolean;
        this.b = countDownLatch;
        this.c = atomicReference;
    }

    public void a(long l8, long l9) {
    }

    public void b(Exception exception) {
        this.c.set(exception);
        this.b.countDown();
    }

    public void onSuccess(String string2) {
        this.a.set(true);
        this.b.countDown();
    }
}

