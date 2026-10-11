/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.androidasync;

import java.io.Closeable;
import java.io.Serializable;
import java.nio.channels.Selector;
import java.util.Set;
import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

class x
implements Closeable {
    private Selector a;
    public AtomicBoolean b;
    Semaphore c;

    public x(Selector selector) {
        Serializable serializable;
        this.b = serializable = new AtomicBoolean(false);
        super(0);
        this.c = serializable;
        this.a = selector;
    }

    public void close() {
        this.a.close();
    }

    public Selector d() {
        return this.a;
    }

    public Set h() {
        return this.a.keys();
    }

    public boolean isOpen() {
        return this.a.isOpen();
    }

    public void k() {
        this.l(0L);
    }

    public void l(long l8) {
        int n8 = -1 >>> 1;
        try {
            Object object = this.c;
            ((Semaphore)object).drainPermits();
            object = this.a;
            ((Selector)object).select(l8);
            return;
        }
        finally {
            this.c.release(n8);
        }
    }

    public int m() {
        return this.a.selectNow();
    }

    public Set n() {
        return this.a.selectedKeys();
    }

    public boolean o() {
        int n8;
        boolean bl = false;
        for (int i8 = 0; i8 < (n8 = 100); ++i8) {
            Semaphore semaphore = this.c;
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            long l8 = 10;
            try {
                semaphore.tryAcquire(l8, timeUnit);
                continue;
            }
            catch (InterruptedException interruptedException) {
                bl = true;
                break;
            }
        }
        return bl;
    }

    public void p() {
        Serializable serializable = this.c;
        boolean bl = ((Semaphore)serializable).tryAcquire();
        Selector selector = this.a;
        selector.wakeup();
        if (!bl) {
            return;
        }
        serializable = this.b;
        boolean bl2 = true;
        bl = ((AtomicBoolean)serializable).getAndSet(bl2);
        if (bl) {
            this.a.wakeup();
            return;
        }
        bl = false;
        serializable = null;
        try {
            this.o();
            selector = this.a;
            selector.wakeup();
            return;
        }
        finally {
            this.b.set(false);
        }
    }
}

