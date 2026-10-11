/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.spwaitkiller.test;

import android.util.Log;
import java.util.concurrent.CountDownLatch;

public final class TestSpWaitActivity$mockInsertHeavyWorkToQueuedWork$1
implements Runnable {
    final /* synthetic */ int $blockSeconds;
    final /* synthetic */ CountDownLatch $writtenToDiskLatch;

    TestSpWaitActivity$mockInsertHeavyWorkToQueuedWork$1(int n8, CountDownLatch countDownLatch) {
        this.$blockSeconds = n8;
        this.$writtenToDiskLatch = countDownLatch;
    }

    public void run() {
        String string2 = " on Thread ";
        String string3 = "run work ";
        String string4 = "SpWaitKillerTest";
        Object object = Thread.currentThread();
        object = ((Thread)object).getName();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string3);
        stringBuilder.append(this);
        stringBuilder.append(string2);
        stringBuilder.append((String)object);
        object = " begin";
        stringBuilder.append((String)object);
        object = stringBuilder.toString();
        Log.e(string4, (String)object);
        int n8 = this.$blockSeconds * 1000;
        long l8 = n8;
        Thread.sleep(l8);
        object = this.$writtenToDiskLatch;
        try {
            ((CountDownLatch)object).countDown();
        }
        catch (InterruptedException interruptedException) {
            interruptedException.printStackTrace();
        }
        object = Thread.currentThread().getName();
        stringBuilder = new StringBuilder();
        stringBuilder.append(string3);
        stringBuilder.append(this);
        stringBuilder.append(string2);
        stringBuilder.append((String)object);
        stringBuilder.append(" finish");
        string2 = stringBuilder.toString();
        Log.e(string4, string2);
    }
}

