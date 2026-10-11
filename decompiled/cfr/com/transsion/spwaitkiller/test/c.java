/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.spwaitkiller.test;

import com.transsion.spwaitkiller.test.TestSpWaitActivity;
import java.util.concurrent.CountDownLatch;

public final class c
implements Runnable {
    public final /* synthetic */ CountDownLatch a;

    public /* synthetic */ c(CountDownLatch countDownLatch) {
        this.a = countDownLatch;
    }

    public final void run() {
        TestSpWaitActivity.R(this.a);
    }
}

