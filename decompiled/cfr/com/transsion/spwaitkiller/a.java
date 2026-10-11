/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.spwaitkiller;

import com.transsion.spwaitkiller.ProxySWork;
import java.util.LinkedList;

public final class a
implements Runnable {
    public final /* synthetic */ LinkedList a;

    public /* synthetic */ a(LinkedList linkedList) {
        this.a = linkedList;
    }

    public final void run() {
        ProxySWork.a(this.a);
    }
}

