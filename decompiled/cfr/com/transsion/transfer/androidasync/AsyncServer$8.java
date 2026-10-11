/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.androidasync;

import com.transsion.transfer.androidasync.AsyncServer;
import com.transsion.transfer.androidasync.x;
import java.util.PriorityQueue;

class AsyncServer$8
extends Thread {
    final /* synthetic */ AsyncServer this$0;
    final /* synthetic */ PriorityQueue val$queue;
    final /* synthetic */ x val$selector;

    AsyncServer$8(AsyncServer asyncServer, String string2, x x8, PriorityQueue priorityQueue) {
        this.this$0 = asyncServer;
        this.val$selector = x8;
        this.val$queue = priorityQueue;
        super(string2);
    }

    public void run() {
        try {
            Object object = AsyncServer.h();
            Object object2 = this.this$0;
            ((ThreadLocal)object).set(object2);
            object = this.this$0;
            object2 = this.val$selector;
            PriorityQueue priorityQueue = this.val$queue;
            AsyncServer.i((AsyncServer)object, (x)object2, priorityQueue);
            return;
        }
        finally {
            AsyncServer.h().remove();
        }
    }
}

