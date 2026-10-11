/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.publish;

import com.transsion.publish.PublishManager;

public final class h
implements Runnable {
    public final /* synthetic */ String a;
    public final /* synthetic */ PublishManager b;

    public /* synthetic */ h(String string2, PublishManager publishManager) {
        this.a = string2;
        this.b = publishManager;
    }

    public final void run() {
        String string2 = this.a;
        PublishManager publishManager = this.b;
        PublishManager.f(string2, publishManager);
    }
}

