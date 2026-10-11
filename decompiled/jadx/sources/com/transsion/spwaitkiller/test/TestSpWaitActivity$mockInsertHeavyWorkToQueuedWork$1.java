package com.transsion.spwaitkiller.test;

import android.util.Log;
import java.util.concurrent.CountDownLatch;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016¨\u0006\u0004"}, d2 = {"com/transsion/spwaitkiller/test/TestSpWaitActivity$mockInsertHeavyWorkToQueuedWork$1", "Ljava/lang/Runnable;", "run", "", "SpWaitKiller_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class TestSpWaitActivity$mockInsertHeavyWorkToQueuedWork$1 implements Runnable {
    final /* synthetic */ int $blockSeconds;
    final /* synthetic */ CountDownLatch $writtenToDiskLatch;

    TestSpWaitActivity$mockInsertHeavyWorkToQueuedWork$1(int i11, CountDownLatch countDownLatch) {
        this.$blockSeconds = i11;
        this.$writtenToDiskLatch = countDownLatch;
    }

    public void run() {
        try {
            String name = Thread.currentThread().getName();
            Log.e(TestSpWaitActivity.TAG, "run work " + this + " on Thread " + name + " begin");
            Thread.sleep((long) (this.$blockSeconds * 1000));
            this.$writtenToDiskLatch.countDown();
        } catch (InterruptedException e11) {
            e11.printStackTrace();
        }
        String name2 = Thread.currentThread().getName();
        Log.e(TestSpWaitActivity.TAG, "run work " + this + " on Thread " + name2 + " finish");
    }
}
