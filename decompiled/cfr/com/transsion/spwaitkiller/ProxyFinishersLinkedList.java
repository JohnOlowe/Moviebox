/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.spwaitkiller;

import java.util.concurrent.ConcurrentLinkedDeque;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.jvm.internal.Intrinsics;

public final class ProxyFinishersLinkedList
extends ConcurrentLinkedDeque {
    private final ConcurrentLinkedQueue sPendingWorkFinishers;

    public ProxyFinishersLinkedList(ConcurrentLinkedQueue concurrentLinkedQueue) {
        Intrinsics.h(concurrentLinkedQueue, "sPendingWorkFinishers");
        this.sPendingWorkFinishers = concurrentLinkedQueue;
    }

    public boolean add(Object object) {
        return this.sPendingWorkFinishers.add(object);
    }

    public boolean isEmpty() {
        return true;
    }

    public Object poll() {
        return null;
    }

    public boolean remove(Object object) {
        return this.sPendingWorkFinishers.remove(object);
    }
}

