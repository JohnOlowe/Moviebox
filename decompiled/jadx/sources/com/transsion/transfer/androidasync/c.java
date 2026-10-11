package com.transsion.transfer.androidasync;

import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;

/* compiled from: source */
public class c {

    /* renamed from: a  reason: collision with root package name */
    Semaphore f67339a = new Semaphore(0);

    public void a() {
        ThreadQueue orCreateThreadQueue = ThreadQueue.getOrCreateThreadQueue(Thread.currentThread());
        c cVar = orCreateThreadQueue.waiter;
        orCreateThreadQueue.waiter = this;
        Semaphore semaphore = orCreateThreadQueue.queueSemaphore;
        try {
            if (!this.f67339a.tryAcquire()) {
                while (true) {
                    Runnable remove = orCreateThreadQueue.remove();
                    if (remove == null) {
                        semaphore.acquire(Math.max(1, semaphore.availablePermits()));
                        if (this.f67339a.tryAcquire()) {
                            orCreateThreadQueue.waiter = cVar;
                            return;
                        }
                    } else {
                        remove.run();
                    }
                }
            }
        } finally {
            orCreateThreadQueue.waiter = cVar;
        }
    }

    public void b() {
        this.f67339a.release();
        ThreadQueue.release(this);
    }

    public boolean c(long j11, TimeUnit timeUnit) {
        long convert = TimeUnit.MILLISECONDS.convert(j11, timeUnit);
        ThreadQueue orCreateThreadQueue = ThreadQueue.getOrCreateThreadQueue(Thread.currentThread());
        c cVar = orCreateThreadQueue.waiter;
        orCreateThreadQueue.waiter = this;
        Semaphore semaphore = orCreateThreadQueue.queueSemaphore;
        try {
            if (this.f67339a.tryAcquire()) {
                return true;
            }
            long currentTimeMillis = System.currentTimeMillis();
            while (true) {
                Runnable remove = orCreateThreadQueue.remove();
                if (remove != null) {
                    remove.run();
                } else if (!semaphore.tryAcquire(Math.max(1, semaphore.availablePermits()), convert, TimeUnit.MILLISECONDS)) {
                    orCreateThreadQueue.waiter = cVar;
                    return false;
                } else if (this.f67339a.tryAcquire()) {
                    orCreateThreadQueue.waiter = cVar;
                    return true;
                } else if (System.currentTimeMillis() - currentTimeMillis >= convert) {
                    orCreateThreadQueue.waiter = cVar;
                    return false;
                }
            }
        } finally {
            orCreateThreadQueue.waiter = cVar;
        }
    }
}
