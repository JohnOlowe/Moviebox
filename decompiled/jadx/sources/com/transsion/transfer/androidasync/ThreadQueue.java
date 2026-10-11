package com.transsion.transfer.androidasync;

import java.util.LinkedList;
import java.util.WeakHashMap;
import java.util.concurrent.Semaphore;

/* compiled from: source */
class ThreadQueue extends LinkedList<Runnable> {

    /* renamed from: a  reason: collision with root package name */
    private static final WeakHashMap f67308a = new WeakHashMap();
    Semaphore queueSemaphore = new Semaphore(0);
    c waiter;

    ThreadQueue() {
    }

    static ThreadQueue getOrCreateThreadQueue(Thread thread) {
        ThreadQueue threadQueue;
        WeakHashMap weakHashMap = f67308a;
        synchronized (weakHashMap) {
            try {
                threadQueue = (ThreadQueue) weakHashMap.get(thread);
                if (threadQueue == null) {
                    threadQueue = new ThreadQueue();
                    weakHashMap.put(thread, threadQueue);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return threadQueue;
    }

    static void release(c cVar) {
        WeakHashMap weakHashMap = f67308a;
        synchronized (weakHashMap) {
            try {
                for (ThreadQueue threadQueue : weakHashMap.values()) {
                    if (threadQueue.waiter == cVar) {
                        threadQueue.queueSemaphore.release();
                    }
                }
            } finally {
            }
        }
    }

    public boolean add(Runnable runnable) {
        boolean add;
        synchronized (this) {
            add = super.add(runnable);
        }
        return add;
    }

    public boolean remove(Object obj) {
        boolean remove;
        synchronized (this) {
            remove = super.remove(obj);
        }
        return remove;
    }

    public Runnable remove() {
        synchronized (this) {
            try {
                if (isEmpty()) {
                    return null;
                }
                Runnable runnable = (Runnable) super.remove();
                return runnable;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
