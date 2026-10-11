/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.spwaitkiller;

import java.util.LinkedList;
import kotlin.jvm.internal.Intrinsics;

public final class ProxyFinishersList
extends LinkedList {
    private final LinkedList sFinishers;

    public ProxyFinishersList(LinkedList linkedList) {
        Intrinsics.h(linkedList, "sFinishers");
        this.sFinishers = linkedList;
    }

    public boolean add(Object object) {
        return this.sFinishers.add(object);
    }

    public boolean isEmpty() {
        return true;
    }

    public Object poll() {
        return null;
    }

    public Object remove() {
        return super.remove();
    }

    public boolean remove(Object object) {
        return this.sFinishers.remove(object);
    }
}

