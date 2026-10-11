/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.androidasync;

import com.transsion.transfer.androidasync.c;
import java.util.LinkedList;
import java.util.WeakHashMap;
import java.util.concurrent.Semaphore;

class ThreadQueue
extends LinkedList {
    private static final WeakHashMap a;
    Semaphore queueSemaphore;
    c waiter;

    static {
        WeakHashMap weakHashMap;
        a = weakHashMap = new WeakHashMap();
    }

    ThreadQueue() {
        Semaphore semaphore;
        this.queueSemaphore = semaphore = new Semaphore(0);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    static ThreadQueue getOrCreateThreadQueue(Thread thread) {
        WeakHashMap weakHashMap = a;
        synchronized (weakHashMap) {
            Throwable throwable2;
            block4: {
                Object object;
                block3: {
                    try {
                        object = weakHashMap.get(thread);
                        object = (ThreadQueue)object;
                        if (object != null) break block3;
                        object = new Object();
                        weakHashMap.put(thread, object);
                    }
                    catch (Throwable throwable2) {
                        break block4;
                    }
                }
                return object;
            }
            throw throwable2;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    static void release(c c9) {
        WeakHashMap weakHashMap = a;
        synchronized (weakHashMap) {
            Throwable throwable2;
            block5: {
                try {
                    boolean bl;
                    Object object = weakHashMap.values();
                    object = object.iterator();
                    while (bl = object.hasNext()) {
                        Object object2 = object.next();
                        object2 = (ThreadQueue)object2;
                        c c10 = ((ThreadQueue)object2).waiter;
                        if (c10 != c9) continue;
                        object2 = ((ThreadQueue)object2).queueSemaphore;
                        ((Semaphore)object2).release();
                    }
                }
                catch (Throwable throwable2) {
                    break block5;
                }
                return;
            }
            throw throwable2;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean add(Runnable runnable2) {
        synchronized (this) {
            return super.add(runnable2);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public Runnable remove() {
        synchronized (this) {
            Throwable throwable2;
            block4: {
                try {
                    boolean bl = this.isEmpty();
                    if (bl) {
                        return null;
                    }
                }
                catch (Throwable throwable2) {
                    break block4;
                }
                Object object = super.remove();
                return (Runnable)object;
            }
            throw throwable2;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean remove(Object object) {
        synchronized (this) {
            return super.remove(object);
        }
    }
}

