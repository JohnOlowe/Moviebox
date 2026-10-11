package com.transsion.spwaitkiller.test;

import java.util.concurrent.CountDownLatch;

/* compiled from: source */
public final /* synthetic */ class c implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ CountDownLatch f66709a;

    public /* synthetic */ c(CountDownLatch countDownLatch) {
        this.f66709a = countDownLatch;
    }

    public final void run() {
        TestSpWaitActivity.mockInsertHeavyWorkToQueuedWork$lambda$2(this.f66709a);
    }
}
