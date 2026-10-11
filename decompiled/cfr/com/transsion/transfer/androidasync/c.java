/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.androidasync;

import com.transsion.transfer.androidasync.ThreadQueue;
import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;

public class c {
    Semaphore a;

    public c() {
        Semaphore semaphore;
        this.a = semaphore = new Semaphore(0);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void a() {
        ThreadQueue threadQueue = ThreadQueue.getOrCreateThreadQueue(Thread.currentThread());
        c c9 = threadQueue.waiter;
        threadQueue.waiter = this;
        Semaphore semaphore = threadQueue.queueSemaphore;
        try {
            Object object = this.a;
            int n8 = ((Semaphore)object).tryAcquire();
            if (n8 != 0) {
                threadQueue.waiter = c9;
                return;
            }
            while (true) {
                if ((object = threadQueue.remove()) == null) {
                    n8 = semaphore.availablePermits();
                    int n9 = 1;
                    n8 = Math.max(n9, n8);
                    semaphore.acquire(n8);
                    object = this.a;
                    n8 = ((Semaphore)object).tryAcquire() ? 1 : 0;
                    if (n8 == 0) continue;
                    threadQueue.waiter = c9;
                    return;
                }
                object.run();
            }
        }
        catch (Throwable throwable) {}
        threadQueue.waiter = c9;
        throw throwable;
    }

    public void b() {
        this.a.release();
        ThreadQueue.release(this);
    }

    /*
     * Exception decompiling
     */
    public boolean c(long var1_1, TimeUnit var3_2) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Back jump on a try block [egrp 11[TRYBLOCK] [11 : 187->197)] java.lang.Throwable
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.insertExceptionBlocks(Op02WithProcessedDataAndRefs.java:2283)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:415)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }
}

