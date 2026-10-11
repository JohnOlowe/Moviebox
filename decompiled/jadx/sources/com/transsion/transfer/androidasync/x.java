package com.transsion.transfer.androidasync;

import java.io.Closeable;
import java.nio.channels.Selector;
import java.util.Set;
import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: source */
class x implements Closeable {

    /* renamed from: a  reason: collision with root package name */
    private Selector f67733a;

    /* renamed from: b  reason: collision with root package name */
    public AtomicBoolean f67734b = new AtomicBoolean(false);

    /* renamed from: c  reason: collision with root package name */
    Semaphore f67735c = new Semaphore(0);

    public x(Selector selector) {
        this.f67733a = selector;
    }

    public void close() {
        this.f67733a.close();
    }

    public Selector d() {
        return this.f67733a;
    }

    public Set h() {
        return this.f67733a.keys();
    }

    public boolean isOpen() {
        return this.f67733a.isOpen();
    }

    public void k() {
        l(0);
    }

    public void l(long j11) {
        try {
            this.f67735c.drainPermits();
            this.f67733a.select(j11);
        } finally {
            this.f67735c.release(Integer.MAX_VALUE);
        }
    }

    public int m() {
        return this.f67733a.selectNow();
    }

    public Set n() {
        return this.f67733a.selectedKeys();
    }

    public boolean o() {
        int i11 = 0;
        while (i11 < 100) {
            try {
                this.f67735c.tryAcquire(10, TimeUnit.MILLISECONDS);
                i11++;
            } catch (InterruptedException unused) {
                return true;
            }
        }
        return false;
    }

    public void p() {
        boolean tryAcquire = this.f67735c.tryAcquire();
        this.f67733a.wakeup();
        if (tryAcquire) {
            if (this.f67734b.getAndSet(true)) {
                this.f67733a.wakeup();
                return;
            }
            try {
                o();
                this.f67733a.wakeup();
            } finally {
                this.f67734b.set(false);
            }
        }
    }
}
